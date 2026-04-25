import React, { useEffect, useState } from "react";
import api from "./axios";

function Dashboard() {
  const [data, setData] = useState(null);

  useEffect(() => {
    const fetchData = () => {
      api.get("/auth/stats")
        .then(res => setData(res.data))
        .catch(err => console.log(err));
    };

    fetchData();

    // 🔥 auto refresh
    const interval = setInterval(fetchData, 2000);

    return () => clearInterval(interval);
  }, []);

  if (!data) return <h2>Loading...</h2>;

  return (
    <div>
      <h2>User: {data.user}</h2>
      <h2>Requests: {data.requests}</h2>
      <h2>Limit: {data.limit}</h2>
    </div>
  );
}

export default Dashboard;