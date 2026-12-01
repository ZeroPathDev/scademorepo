const clsx = require('clsx');

function buttonClass({ primary = false, disabled = false } = {}) {
  return clsx('btn', { 'btn-primary': primary, 'btn-disabled': disabled });
}

module.exports = { buttonClass };
