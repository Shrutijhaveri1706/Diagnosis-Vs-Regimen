import { useEffect, useState } from "react";
import api from "../services/api";

export default function Drugs() {

  const [drugs, setDrugs] = useState([]);

  useEffect(() => {
    loadDrugs();
  }, []);

  async function loadDrugs() {
    const response = await api.get("/drugs");
    setDrugs(response.data);
  }

  return (
    <div>
      <h1>Oncology Drug Database</h1>

      {drugs.map(drug => (
        <div key={drug.id} className="card">

          <h2>{drug.generic_name}</h2>

          <p>
            <b>Brand:</b> {drug.brand_name}
          </p>

          <p>
            <b>Target:</b> {drug.target}
          </p>

          <p>
            <b>MOA:</b> {drug.mechanism_of_action}
          </p>

          <p>
            <b>FDA Status:</b> {drug.fda_status}
          </p>

        </div>
      ))}
    </div>
  );
}