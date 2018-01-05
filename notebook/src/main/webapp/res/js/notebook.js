webpackJsonp([0],[
/* 0 */,
/* 1 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


Object.defineProperty(exports, "__esModule", {
    value: true
});
var loginParam = exports.loginParam = {
    "login": "登录",
    "register": "注册"
};

var userParam = exports.userParam = {
    "userName": "",
    "password": ""
};

var textParam = exports.textParam = {
    "text": "text",
    "event": "input"
};

var timeParam = exports.timeParam = {
    "time": "time",
    "createTime": 0
};

/***/ }),
/* 2 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


Object.defineProperty(exports, "__esModule", {
    value: true
});

var _createClass = function () { function defineProperties(target, props) { for (var i = 0; i < props.length; i++) { var descriptor = props[i]; descriptor.enumerable = descriptor.enumerable || false; descriptor.configurable = true; if ("value" in descriptor) descriptor.writable = true; Object.defineProperty(target, descriptor.key, descriptor); } } return function (Constructor, protoProps, staticProps) { if (protoProps) defineProperties(Constructor.prototype, protoProps); if (staticProps) defineProperties(Constructor, staticProps); return Constructor; }; }();

var _dom = __webpack_require__(5);

var _dom2 = _interopRequireDefault(_dom);

var _error = __webpack_require__(3);

var _error2 = _interopRequireDefault(_error);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

function _classCallCheck(instance, Constructor) { if (!(instance instanceof Constructor)) { throw new TypeError("Cannot call a class as a function"); } }

var POJO = function () {
    function POJO(form) {
        var _this = this;

        _classCallCheck(this, POJO);

        this.data = new Map();
        this.type = "form";
        if (form) {
            if (typeof form === 'string' && JSON.parse(form)) {
                this.strToMap(form);
                return;
            }
            if (!form instanceof _dom2["default"]) {
                (0, _error2["default"])(form + " is not the instance of Dom");
            } else if (form.tagName.toString().toLowerCase() !== 'form') {
                (0, _error2["default"])(form + " is not a form");
            }
            form.getChildren().forEach(function (input) {
                if (input.getAttr("tagName") === "input" && input.getAttr("type") === "text" || input.getAttr("type") === "password") {
                    var key = input.getAttr("name");
                    var value = input.getValue();
                    if (key && value && key !== '') {
                        _this.data.set(key, value);
                    }
                }
            });
        }
    }

    _createClass(POJO, [{
        key: 'changeType',
        value: function changeType(type) {
            this.type = type;
        }
    }, {
        key: 'setType',
        value: function setType(type) {
            this.type = type;
        }
    }, {
        key: 'getType',
        value: function getType(type) {
            return this.type;
        }
    }, {
        key: 'get',
        value: function get(key) {
            if (typeof key !== 'string') {
                (0, _error2["default"])(key + " is a string");
            }
            return this.data.get(key);
        }
    }, {
        key: 'append',
        value: function append(key, value) {
            if (typeof key !== 'string') {
                (0, _error2["default"])(key + " is not a string");
            }
            if (null != value && 'string' === typeof value) {
                value = value.toString().trim();
            }
            this.data.set(key.trim(), value);
        }
    }, {
        key: 'forEach',
        value: function forEach(func) {
            return this.data.forEach(func);
        }
    }, {
        key: 'toString',
        value: function toString() {
            if (this.type === 'form') {
                var result = '';
                this.data.forEach(function (value, key) {
                    result += key + '=' + encodeURIComponent(value) + '&';
                });
                return result.substring(0, result.length - 1);
            } else if (this.type = 'json') {
                var _result = {};
                this.data.forEach(function (value, key) {
                    _result[key] = value;
                });
                return JSON.stringify(_result);
            }
        }
    }, {
        key: 'getFormData',
        value: function getFormData() {
            if (!window.FormData) {
                return null;
            }
            var fd = new FormData();
            this.data.forEach(function (value, key) {
                fd.append(key, value);
            });
            return fd;
        }
    }, {
        key: 'strToMap',
        value: function strToMap(json) {
            var jsonObj = JSON.parse(json);
            for (var key in jsonObj) {
                if ('string' === typeof jsonObj[key]) {
                    var jsonStr = jsonObj[key].toString().trim();
                    if (jsonStr.charAt(0) == '[') {
                        this.append(key, jsonStr.slice(1, -1).split(','));
                    } else if (jsonStr.charAt(0) == '{') {
                        this.append(key, JSON.parse(jsonStr));
                    } else {
                        this.append(key, jsonStr);
                    }
                } else {
                    this.append(key, jsonObj[key]);
                }
            }
        }
    }]);

    return POJO;
}();

exports["default"] = POJO;

/***/ }),
/* 3 */,
/* 4 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


Object.defineProperty(exports, "__esModule", {
    value: true
});

var _createClass = function () { function defineProperties(target, props) { for (var i = 0; i < props.length; i++) { var descriptor = props[i]; descriptor.enumerable = descriptor.enumerable || false; descriptor.configurable = true; if ("value" in descriptor) descriptor.writable = true; Object.defineProperty(target, descriptor.key, descriptor); } } return function (Constructor, protoProps, staticProps) { if (protoProps) defineProperties(Constructor.prototype, protoProps); if (staticProps) defineProperties(Constructor, staticProps); return Constructor; }; }();

var _error = __webpack_require__(3);

var _error2 = _interopRequireDefault(_error);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

function _classCallCheck(instance, Constructor) { if (!(instance instanceof Constructor)) { throw new TypeError("Cannot call a class as a function"); } }

var DataBase = function () {
    function DataBase() {
        _classCallCheck(this, DataBase);

        // this.map = new Map();
        this.judgement = window.sessionStorage && function () {
            try {
                sessionStorage.getItem("test");
                return true;
            } catch (quotaExceededError) {
                console.error("cant support Storage");
                return false;
            }
        }();
        this.sessionStorage = window.sessionStorage;
    }

    _createClass(DataBase, [{
        key: "save",
        value: function save(key, value) {
            if (this.judgement) {
                if (typeof key !== 'string') {
                    (0, _error2["default"])(key + "is not a string");
                }
                value = JSON.stringify(value);
                this.sessionStorage.setItem(key, value);
            }
        }
    }, {
        key: "find",
        value: function find(key) {
            if (this.judgement) {
                if (typeof key !== 'string') {
                    (0, _error2["default"])(key + "is not a string");
                }
                return JSON.parse(this.sessionStorage.getItem(key));
            }
        }
    }, {
        key: "delete",
        value: function _delete(key) {
            if (this.judgement) {
                if (typeof key !== 'string') {
                    (0, _error2["default"])(key + "is not a string");
                }
                return this.sessionStorage.removeItem(key);
            }
        }
    }]);

    return DataBase;
}();

exports["default"] = new DataBase();

/***/ }),
/* 5 */,
/* 6 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


Object.defineProperty(exports, "__esModule", {
    value: true
});

var _error = __webpack_require__(3);

var _error2 = _interopRequireDefault(_error);

var _content_type = __webpack_require__(21);

var _content_type2 = _interopRequireDefault(_content_type);

var _pojo = __webpack_require__(2);

var _pojo2 = _interopRequireDefault(_pojo);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

var ajax = function ajax(_ref) {
    var url = _ref.url,
        param = _ref.param,
        _ref$type = _ref.type,
        type = _ref$type === undefined ? "GET" : _ref$type,
        _ref$contentType = _ref.contentType,
        contentType = _ref$contentType === undefined ? "form" : _ref$contentType,
        _ref$original = _ref.original,
        original = _ref$original === undefined ? false : _ref$original,
        _ref$async = _ref.async,
        async = _ref$async === undefined ? true : _ref$async,
        _ref$cache = _ref.cache,
        cache = _ref$cache === undefined ? true : _ref$cache,
        _ref$acceptFunc = _ref.acceptFunc,
        acceptFunc = _ref$acceptFunc === undefined ? function (data) {
        if (data) {
            console.log(data);
        }
    } : _ref$acceptFunc,
        _ref$failFunc = _ref.failFunc,
        failFunc = _ref$failFunc === undefined ? function (err) {
        if (err) {
            if (err.get && err.get("message")) {
                alert(err.get("message"));
            } else {
                alert(err);
            }
        } else {
            (0, _error2["default"])("请检查网络连接，或尝试刷新页面");
        }
    } : _ref$failFunc;

    if (!url) {
        (0, _error2["default"])("url is null");
        return;
    }
    if (param && param instanceof _pojo2["default"]) {
        param.changeType(contentType);
    }
    contentType = (0, _content_type2["default"])(contentType);
    var xhr = window.XMLHttpRequest ? new XMLHttpRequest() : new ActiveXObject("Microsoft.XMLHttp");
    type = type.toUpperCase();
    xhr.open(type, encodeURI(url), async);
    if (contentType) {
        xhr.setRequestHeader("Content-Type", contentType);
    }
    if (!cache) {
        xhr.setRequestHeader('If-Modified-Since', '0');
    }
    xhr.onreadystatechange = function () {
        if (xhr.readyState === 4) {
            if (xhr.status === 200) {
                if (original) {
                    acceptFunc(xhr.responseText);
                    return;
                }
                var responseText = decodeURI(xhr.responseText);
                if (responseText.indexOf("{") == -1) {
                    acceptFunc(responseText);
                } else {
                    var pojo = null;
                    try {
                        pojo = new _pojo2["default"](responseText);
                    } catch (JSONPraseError) {
                        acceptFunc(responseText);
                        return;
                    }
                    if (pojo.get("status") === "accept") {
                        acceptFunc(pojo);
                    } else {
                        failFunc(pojo);
                    }
                }
            } else {
                failFunc();
            }
        }
    };
    if (xhr.onerror) {
        xhr.onerror = function () {
            failFunc();
        };
    }
    if (param) {
        if (param instanceof _pojo2["default"]) {
            xhr.send(param.toString());
        } else {
            xhr.send(param);
        }
    } else {
        xhr.send();
    }
};

exports["default"] = ajax;

/***/ }),
/* 7 */,
/* 8 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


Object.defineProperty(exports, "__esModule", {
    value: true
});

var _param = __webpack_require__(1);

var _ajax = __webpack_require__(6);

var _ajax2 = _interopRequireDefault(_ajax);

var _pojo = __webpack_require__(2);

var _pojo2 = _interopRequireDefault(_pojo);

var _fail = __webpack_require__(9);

var _fail2 = _interopRequireDefault(_fail);

var _mask = __webpack_require__(10);

var _database = __webpack_require__(4);

var _database2 = _interopRequireDefault(_database);

var _get = __webpack_require__(22);

var _get2 = _interopRequireDefault(_get);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

function login(data) {
    (0, _ajax2["default"])({
        "url": "/notebook/user/display_login",
        "type": "POST",
        "contentType": "json",
        "param": data,
        "acceptFunc": function acceptFunc(respData) {
            if (respData && respData instanceof _pojo2["default"]) {
                _param.userParam.userName = data.get("userName");
                _param.userParam.password = data.get("password");
                (0, _get2["default"])();
                _database2["default"].save("userName", _param.userParam.userName);
                _database2["default"].save("password", _param.userParam.password);
                (0, _mask.hideMask)();
            }
        },
        "failFunc": _fail2["default"]
    });
}

exports["default"] = function (status, data) {
    if (status === _param.loginParam.login) {
        login(data);
    } else {
        (0, _ajax2["default"])({
            "url": "/notebook/user/register",
            "type": "POST",
            "contentType": "json",
            "param": data,
            "acceptFunc": function acceptFunc(respData) {
                if (respData && respData instanceof _pojo2["default"]) {
                    alert("注册成功并将自动登录");
                    login(data);
                }
            },
            "failFunc": _fail2["default"]
        });
    }
};

/***/ }),
/* 9 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


Object.defineProperty(exports, "__esModule", {
    value: true
});

var _pojo = __webpack_require__(2);

var _pojo2 = _interopRequireDefault(_pojo);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

exports["default"] = function (data) {
    if (data && data instanceof _pojo2["default"]) {
        alert(data.get("message"));
    }
};

/***/ }),
/* 10 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


Object.defineProperty(exports, "__esModule", {
    value: true
});
exports.hideMask = hideMask;
exports.showMask = showMask;

var _selector = __webpack_require__(0);

var _selector2 = _interopRequireDefault(_selector);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

function hideMask() {
    _selector2["default"].getElement("#mask").hide();
    _selector2["default"].getElement("#loginAndRegister").hide();
}

function showMask() {
    _selector2["default"].getElement("#mask").show();
    _selector2["default"].getElement("#loginAndRegister").show();
}

/***/ }),
/* 11 */,
/* 12 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


__webpack_require__(13);

__webpack_require__(14);

__webpack_require__(20);

__webpack_require__(23);

__webpack_require__(24);

__webpack_require__(25);

__webpack_require__(26);

if (false) {
  module.hot.accept();
}

/***/ }),
/* 13 */
/***/ (function(module, exports) {

// removed by extract-text-webpack-plugin

/***/ }),
/* 14 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


var _selector = __webpack_require__(0);

var _selector2 = _interopRequireDefault(_selector);

var _param = __webpack_require__(1);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

setTimeout(function () {
    var switchBtn = _selector2["default"].getElement("#switchBtn");
    var title = _selector2["default"].getElement("#title");
    var submitBtn = _selector2["default"].getElement("#submitBtn");
    switchBtn.addListener("click", function (_ref) {
        var context = _ref.context,
            value = _ref.value;

        context.hide();
        var status = "";
        if ("没有帐号?切换注册" === value) {
            status = _param.loginParam.register;
        } else {
            status = _param.loginParam.login;
        }
        title.setValue(status);
        submitBtn.setValue(status);
    });
});

/***/ }),
/* 15 */,
/* 16 */,
/* 17 */,
/* 18 */,
/* 19 */,
/* 20 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


var _selector = __webpack_require__(0);

var _selector2 = _interopRequireDefault(_selector);

var _pojo = __webpack_require__(2);

var _pojo2 = _interopRequireDefault(_pojo);

var _login = __webpack_require__(8);

var _login2 = _interopRequireDefault(_login);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

setTimeout(function () {
    var userName = _selector2["default"].getElement("#userName");
    var password = _selector2["default"].getElement("#password");
    var submitBtn = _selector2["default"].getElement("#submitBtn");
    submitBtn.addListener("click", function (_ref) {
        var value = _ref.value;

        if (!userName.getValue() || "" === userName.getValue() || !password.getValue() || "" === password.getValue()) {
            alert("用户名和密码不能为空");
        }
        var param = new _pojo2["default"]();
        param.setType("json");
        param.append("userName", userName.getValue());
        param.append("password", password.getValue());
        (0, _login2["default"])(value, param);
    });
});

/***/ }),
/* 21 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


Object.defineProperty(exports, "__esModule", {
    value: true
});

exports["default"] = function (type) {
    var contentType = '';
    if (type) {
        switch (type) {
            case "form":
            default:
                contentType = "application/x-www-form-urlencoded;";
                break;
            case "file":
                break;
            case "json":
                contentType = "application/json";
                break;
            case "xml":
                contentType = "text/xml";
                break;
        }
    }
    return contentType;
};

/***/ }),
/* 22 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


Object.defineProperty(exports, "__esModule", {
    value: true
});

var _param = __webpack_require__(1);

var _ajax = __webpack_require__(6);

var _ajax2 = _interopRequireDefault(_ajax);

var _pojo = __webpack_require__(2);

var _pojo2 = _interopRequireDefault(_pojo);

var _selector = __webpack_require__(0);

var _selector2 = _interopRequireDefault(_selector);

var _database = __webpack_require__(4);

var _database2 = _interopRequireDefault(_database);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

exports["default"] = function () {
    var noteEdit = _selector2["default"].getElement("#noteEdit");
    var param = new _pojo2["default"]();
    param.append("userName", _param.userParam.userName);
    param.append("isDraft", true);
    (0, _ajax2["default"])({
        "url": "/notebook/user/get_note_or_draft_list",
        "type": "POST",
        "param": param,
        "acceptFunc": function acceptFunc(data) {
            if (data && data instanceof _pojo2["default"]) {
                var notebookArr = data.get("noteList");
                if (notebookArr && 0 != notebookArr.length) {
                    var orderNoteBookArr = notebookArr.sort(function (a, b) {
                        return a.noteCreateTime - b.noteCreateTime;
                    });
                    notebookArr = orderNoteBookArr;
                    var serverTime = notebookArr[0].noteCreateTime;
                    if (_param.timeParam.createTime > serverTime && _database2["default"] && _database2["default"].find(_param.textParam.text)) {
                        var value = _database2["default"].find(_param.textParam.text);
                        noteEdit.setValue(value);
                    } else if (notebookArr[notebookArr.length - 1]) {
                        var note = notebookArr[notebookArr.length - 1];
                        _param.timeParam.createTime = note.noteCreateTime;
                        noteEdit.setValue(note.noteContent);
                        _database2["default"].save(_param.timeParam.time, _param.timeParam.createTime);
                        _database2["default"].save(_param.textParam.text, noteEdit.getValue());
                    }
                }
            }
        }
    });
};

/***/ }),
/* 23 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


var _selector = __webpack_require__(0);

var _selector2 = _interopRequireDefault(_selector);

var _ajax = __webpack_require__(6);

var _ajax2 = _interopRequireDefault(_ajax);

var _pojo = __webpack_require__(2);

var _pojo2 = _interopRequireDefault(_pojo);

var _fail = __webpack_require__(9);

var _fail2 = _interopRequireDefault(_fail);

var _param = __webpack_require__(1);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

setTimeout(function () {
    var saveBtn = _selector2["default"].getElement("#saveBtn");
    var noteEdit = _selector2["default"].getElement("#noteEdit");
    saveBtn.addListener("click", function () {
        var noteValue = noteEdit.getAttr("value");
        var param = new _pojo2["default"]();
        param.setType("json");
        param.append("noteTitle", Math.random());
        param.append("noteContent", noteValue);
        param.append("isDraft", true);
        param.append("userName", _param.userParam.userName);
        (0, _ajax2["default"])({
            "url": "/notebook/user/add_note_or_draft",
            "type": "POST",
            "contentType": "json",
            "param": param,
            "acceptFunc": function acceptFunc() {
                alert("保存成功");
            },
            "failFunc": _fail2["default"]
        });
    });
});

/***/ }),
/* 24 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


var _selector = __webpack_require__(0);

var _selector2 = _interopRequireDefault(_selector);

var _database = __webpack_require__(4);

var _database2 = _interopRequireDefault(_database);

var _mask = __webpack_require__(10);

var _param = __webpack_require__(1);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

setTimeout(function () {
    var exitBtn = _selector2["default"].getElement("#exitBtn");
    var noteEdit = _selector2["default"].getElement("#noteEdit");
    exitBtn.addListener("click", function () {
        noteEdit.setValue("");
        _database2["default"]["delete"]("userName");
        _database2["default"]["delete"]("password");
        _database2["default"]["delete"]("time");
        _database2["default"]["delete"]("text");
        _param.userParam.password = null;
        _param.userParam.userName = null;
        (0, _mask.showMask)();
    });
});

/***/ }),
/* 25 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


var _selector = __webpack_require__(0);

var _selector2 = _interopRequireDefault(_selector);

var _database = __webpack_require__(4);

var _database2 = _interopRequireDefault(_database);

var _param = __webpack_require__(1);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

setTimeout(function () {
    var noteEdit = _selector2["default"].getElement("#noteEdit");
    noteEdit.addListener("input", function (_ref) {
        var value = _ref.value;

        if (value && "" !== value) {
            _database2["default"].save(_param.textParam.text, value);
            _database2["default"].save(_param.timeParam.time, new Date().getTime());
        }
    }, false);
    if (_database2["default"] && _database2["default"].find(_param.timeParam.time)) {
        _param.timeParam.createTime = _database2["default"].find(_param.timeParam.time);
    }
});

/***/ }),
/* 26 */
/***/ (function(module, exports, __webpack_require__) {

"use strict";


var _database = __webpack_require__(4);

var _database2 = _interopRequireDefault(_database);

var _param = __webpack_require__(1);

var _login = __webpack_require__(8);

var _login2 = _interopRequireDefault(_login);

var _pojo = __webpack_require__(2);

var _pojo2 = _interopRequireDefault(_pojo);

function _interopRequireDefault(obj) { return obj && obj.__esModule ? obj : { "default": obj }; }

setTimeout(function () {
    if (_database2["default"] && _database2["default"].find("userName")) {
        _param.userParam.userName = _database2["default"].find("userName");
        _param.userParam.password = _database2["default"].find("password");
        if (_param.userParam.userName && _param.userParam.password) {
            var param = new _pojo2["default"]();
            param.setType("json");
            param.append("userName", _param.userParam.userName);
            param.append("password", _param.userParam.password);
            (0, _login2["default"])(_param.loginParam.login, param);
        }
    }
});

/***/ })
],[12]);