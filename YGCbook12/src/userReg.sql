DROP TABLE IF EXISTS `hobby`;
DROP TABLE IF EXISTS `userinfo`;

CREATE TABLE `userinfo` (
  `id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(12) NOT NULL,
  `sex` char(1) DEFAULT NULL,
  `major` char(2) DEFAULT NULL,
  `intro` varchar(255) DEFAULT NULL,
  `delFlg` varchar(1) DEFAULT '0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8;

CREATE TABLE `hobby` (
  `id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `hobby` int(10) unsigned NOT NULL COMMENT '爱好',
  PRIMARY KEY (`id`),
  KEY `idx_username` (`username`),
  CONSTRAINT `hobby_ibfk_1` FOREIGN KEY (`username`) REFERENCES `userinfo` (`username`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8;
