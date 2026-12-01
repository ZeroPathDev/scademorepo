const axios = require('axios');
const groupBy = require('lodash/groupBy');
const { buttonClass } = require('@web-platform/ui-kit');

async function loadUsersByRole(baseUrl) {
  const { data } = await axios.get(`${baseUrl}/api/users`, { timeout: 5000 });
  return groupBy(data, (user) => user.role);
}

function renderToolbar() {
  return `<button class="${buttonClass({ primary: true })}">Invite user</button>`;
}

module.exports = { loadUsersByRole, renderToolbar };
