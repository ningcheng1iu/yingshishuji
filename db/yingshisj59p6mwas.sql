-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: yingshisj59p6mwas
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `yingshisj59p6mwas`
--

/*!40000 DROP DATABASE IF EXISTS `yingshisj59p6mwas`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `yingshisj59p6mwas` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `yingshisj59p6mwas`;

--
-- Table structure for table `chat`
--

DROP TABLE IF EXISTS `chat`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chat` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `adminid` bigint(20) DEFAULT NULL COMMENT '管理员id',
  `ask` longtext COLLATE utf8mb4_unicode_ci COMMENT '提问',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复',
  `isreply` int(11) DEFAULT NULL COMMENT '是否回复',
  `isread` int(11) DEFAULT '0' COMMENT '已读/未读(1:已读,0:未读)',
  `uname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `uimage` longtext COLLATE utf8mb4_unicode_ci COMMENT '用户头像',
  `type` int(11) DEFAULT '1' COMMENT '内容类型(1:文本,2:图片,3:视频,4:文件,5:表情)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='AI客服';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chat`
--

LOCK TABLES `chat` WRITE;
/*!40000 ALTER TABLE `chat` DISABLE KEYS */;
INSERT INTO `chat` VALUES (1,'2026-05-04 01:27:18',1,1,'提问1','回复1',1,1,'用户名1','upload/chat_uimage1.jpg,upload/chat_uimage2.jpg,upload/chat_uimage3.jpg',1),(2,'2026-05-04 01:27:18',2,2,'提问2','回复2',2,2,'用户名2','upload/chat_uimage2.jpg,upload/chat_uimage3.jpg,upload/chat_uimage4.jpg',2),(3,'2026-05-04 01:27:18',3,3,'提问3','回复3',3,3,'用户名3','upload/chat_uimage3.jpg,upload/chat_uimage4.jpg,upload/chat_uimage5.jpg',3),(4,'2026-05-04 01:27:18',4,4,'提问4','回复4',4,4,'用户名4','upload/chat_uimage4.jpg,upload/chat_uimage5.jpg,upload/chat_uimage6.jpg',4),(5,'2026-05-04 01:27:18',5,5,'提问5','回复5',5,5,'用户名5','upload/chat_uimage5.jpg,upload/chat_uimage6.jpg,upload/chat_uimage7.jpg',5),(6,'2026-05-04 01:27:18',6,6,'提问6','回复6',6,6,'用户名6','upload/chat_uimage6.jpg,upload/chat_uimage7.jpg,upload/chat_uimage8.jpg',6),(7,'2026-05-04 01:27:18',7,7,'提问7','回复7',7,7,'用户名7','upload/chat_uimage7.jpg,upload/chat_uimage8.jpg,upload/chat_uimage1.jpg',7),(8,'2026-05-04 01:27:18',8,8,'提问8','回复8',8,8,'用户名8','upload/chat_uimage8.jpg,upload/chat_uimage1.jpg,upload/chat_uimage2.jpg',8);
/*!40000 ALTER TABLE `chat` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(200) DEFAULT NULL COMMENT '配置参数值',
  `url` varchar(500) DEFAULT NULL COMMENT 'url',
  `type` int(11) DEFAULT NULL COMMENT '参数类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'picture1','upload/picture1.jpg',NULL,1),(2,'picture2','upload/picture2.jpg',NULL,1),(3,'picture3','upload/picture3.jpg',NULL,1),(11,'baidu','{\"appId\":\"49214550\",\"apiKey\":\"7Otjpv2kn0ljQk45qXOXh5MO\",\"secretKey\":\"BMfbXRbTIVaB4C3SbRTtGqDv1wHDvyXS\"}',NULL,2),(14,'deepseek','{\"key\":\"sk-961af215e60e4f269c2808b3a55eb9e8\"}',NULL,2),(21,'bLoginBackgroundImg','',NULL,3),(22,'bRegisterBackgroundImg','',NULL,3),(23,'bIndexBackgroundImg','',NULL,3),(24,'bTopLogo','',NULL,3),(25,'bHomeLogo','',NULL,3),(26,'fLoginBackgroundImg','',NULL,3),(27,'fRegisterBackgroudImg','',NULL,3),(28,'fTopLogo','',NULL,3);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussshujixinxi`
--

DROP TABLE IF EXISTS `discussshujixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussshujixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `score` double DEFAULT NULL COMMENT '评分',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='书籍信息评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussshujixinxi`
--

LOCK TABLES `discussshujixinxi` WRITE;
/*!40000 ALTER TABLE `discussshujixinxi` DISABLE KEYS */;
INSERT INTO `discussshujixinxi` VALUES (1,'2026-05-04 01:33:03',7,14,'upload/yonghu_touxiang4.jpg','001','<p>测试</p>',4,NULL,0,0,1,NULL,NULL,'是');
/*!40000 ALTER TABLE `discussshujixinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `forum`
--

DROP TABLE IF EXISTS `forum`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `forum` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `delflag` int(11) DEFAULT '0' COMMENT '是否删除(1:是,0:否)',
  `typename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '分类名称',
  `title` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '帖子标题',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '帖子内容',
  `parentid` bigint(20) DEFAULT NULL COMMENT '父节点id',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `isdone` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '状态',
  `istop` int(11) DEFAULT '0' COMMENT '是否置顶',
  `toptime` datetime DEFAULT NULL COMMENT '置顶时间',
  `cover` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `isanon` int(11) DEFAULT '0' COMMENT '是否匿名(1:是,0:否)',
  `userid` bigint(20) DEFAULT NULL COMMENT '用户id',
  PRIMARY KEY (`id`),
  KEY `typename` (`typename`),
  CONSTRAINT `forum_ibfk_1` FOREIGN KEY (`typename`) REFERENCES `forumtype` (`typename`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='论坛';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `forum`
--

LOCK TABLES `forum` WRITE;
/*!40000 ALTER TABLE `forum` DISABLE KEYS */;
INSERT INTO `forum` VALUES (1,'2026-05-04 01:27:18',0,'分类名称1','帖子标题1','帖子内容1',0,'用户名1','upload/forum_avatarurl1.jpg,upload/forum_avatarurl2.jpg,upload/forum_avatarurl3.jpg','开放',0,'2026-05-04 09:27:18','upload/forum_cover1.jpg,upload/forum_cover2.jpg,upload/forum_cover3.jpg',1,1),(2,'2026-05-04 01:27:18',0,'分类名称2','帖子标题2','帖子内容2',0,'用户名2','upload/forum_avatarurl2.jpg,upload/forum_avatarurl3.jpg,upload/forum_avatarurl4.jpg','开放',0,'2026-05-04 09:27:18','upload/forum_cover2.jpg,upload/forum_cover3.jpg,upload/forum_cover4.jpg',2,2),(3,'2026-05-04 01:27:18',0,'分类名称3','帖子标题3','帖子内容3',0,'用户名3','upload/forum_avatarurl3.jpg,upload/forum_avatarurl4.jpg,upload/forum_avatarurl5.jpg','开放',0,'2026-05-04 09:27:18','upload/forum_cover3.jpg,upload/forum_cover4.jpg,upload/forum_cover5.jpg',3,3),(4,'2026-05-04 01:27:18',0,'分类名称4','帖子标题4','帖子内容4',0,'用户名4','upload/forum_avatarurl4.jpg,upload/forum_avatarurl5.jpg,upload/forum_avatarurl6.jpg','开放',0,'2026-05-04 09:27:18','upload/forum_cover4.jpg,upload/forum_cover5.jpg,upload/forum_cover6.jpg',4,4),(5,'2026-05-04 01:27:18',0,'分类名称5','帖子标题5','帖子内容5',0,'用户名5','upload/forum_avatarurl5.jpg,upload/forum_avatarurl6.jpg,upload/forum_avatarurl7.jpg','开放',0,'2026-05-04 09:27:18','upload/forum_cover5.jpg,upload/forum_cover6.jpg,upload/forum_cover7.jpg',5,5),(6,'2026-05-04 01:27:18',0,'分类名称6','帖子标题6','帖子内容6',0,'用户名6','upload/forum_avatarurl6.jpg,upload/forum_avatarurl7.jpg,upload/forum_avatarurl8.jpg','开放',0,'2026-05-04 09:27:18','upload/forum_cover6.jpg,upload/forum_cover7.jpg,upload/forum_cover8.jpg',6,6),(7,'2026-05-04 01:27:18',0,'分类名称7','帖子标题7','帖子内容7',0,'用户名7','upload/forum_avatarurl7.jpg,upload/forum_avatarurl8.jpg,upload/forum_avatarurl1.jpg','开放',0,'2026-05-04 09:27:18','upload/forum_cover7.jpg,upload/forum_cover8.jpg,upload/forum_cover1.jpg',7,7),(8,'2026-05-04 01:27:18',0,'分类名称8','帖子标题8','帖子内容8',0,'用户名8','upload/forum_avatarurl8.jpg,upload/forum_avatarurl1.jpg,upload/forum_avatarurl2.jpg','开放',0,'2026-05-04 09:27:18','upload/forum_cover8.jpg,upload/forum_cover1.jpg,upload/forum_cover2.jpg',8,8);
/*!40000 ALTER TABLE `forum` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `forumreport`
--

DROP TABLE IF EXISTS `forumreport`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `forumreport` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `forumid` bigint(20) DEFAULT NULL COMMENT '论坛id',
  `title` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '帖子标题',
  `userid` bigint(20) NOT NULL COMMENT '举报用户id',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '举报用户名',
  `reporteduserid` bigint(20) NOT NULL COMMENT '被举报用户id',
  `reportedusername` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '被举报用户名',
  `reason` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '举报原因',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片补充',
  `handleadvise` longtext COLLATE utf8mb4_unicode_ci COMMENT '处理建议',
  `status` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '处理中' COMMENT '状态',
  `reporttype` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '主题帖举报' COMMENT '举报类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='论坛举报';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `forumreport`
--

LOCK TABLES `forumreport` WRITE;
/*!40000 ALTER TABLE `forumreport` DISABLE KEYS */;
INSERT INTO `forumreport` VALUES (1,'2026-05-04 01:27:18',1,'帖子标题1',1,'举报用户名1',1,'被举报用户名1','举报原因1','upload/forumreport_picture1.jpg,upload/forumreport_picture2.jpg,upload/forumreport_picture3.jpg','处理建议1','处理中','主题帖举报'),(2,'2026-05-04 01:27:18',2,'帖子标题2',2,'举报用户名2',2,'被举报用户名2','举报原因2','upload/forumreport_picture2.jpg,upload/forumreport_picture3.jpg,upload/forumreport_picture4.jpg','处理建议2','处理中','主题帖举报'),(3,'2026-05-04 01:27:18',3,'帖子标题3',3,'举报用户名3',3,'被举报用户名3','举报原因3','upload/forumreport_picture3.jpg,upload/forumreport_picture4.jpg,upload/forumreport_picture5.jpg','处理建议3','处理中','主题帖举报'),(4,'2026-05-04 01:27:18',4,'帖子标题4',4,'举报用户名4',4,'被举报用户名4','举报原因4','upload/forumreport_picture4.jpg,upload/forumreport_picture5.jpg,upload/forumreport_picture6.jpg','处理建议4','处理中','主题帖举报'),(5,'2026-05-04 01:27:18',5,'帖子标题5',5,'举报用户名5',5,'被举报用户名5','举报原因5','upload/forumreport_picture5.jpg,upload/forumreport_picture6.jpg,upload/forumreport_picture7.jpg','处理建议5','处理中','主题帖举报'),(6,'2026-05-04 01:27:18',6,'帖子标题6',6,'举报用户名6',6,'被举报用户名6','举报原因6','upload/forumreport_picture6.jpg,upload/forumreport_picture7.jpg,upload/forumreport_picture8.jpg','处理建议6','处理中','主题帖举报'),(7,'2026-05-04 01:27:18',7,'帖子标题7',7,'举报用户名7',7,'被举报用户名7','举报原因7','upload/forumreport_picture7.jpg,upload/forumreport_picture8.jpg,upload/forumreport_picture1.jpg','处理建议7','处理中','主题帖举报'),(8,'2026-05-04 01:27:18',8,'帖子标题8',8,'举报用户名8',8,'被举报用户名8','举报原因8','upload/forumreport_picture8.jpg,upload/forumreport_picture1.jpg,upload/forumreport_picture2.jpg','处理建议8','处理中','主题帖举报');
/*!40000 ALTER TABLE `forumreport` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `forumtype`
--

DROP TABLE IF EXISTS `forumtype`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `forumtype` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `typename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '分类名称',
  PRIMARY KEY (`id`),
  KEY `forumtype_29z2` (`typename`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='论坛类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `forumtype`
--

LOCK TABLES `forumtype` WRITE;
/*!40000 ALTER TABLE `forumtype` DISABLE KEYS */;
INSERT INTO `forumtype` VALUES (1,'2026-05-04 01:27:18','分类名称1'),(2,'2026-05-04 01:27:18','分类名称2'),(3,'2026-05-04 01:27:18','分类名称3'),(4,'2026-05-04 01:27:18','分类名称4'),(5,'2026-05-04 01:27:18','分类名称5'),(6,'2026-05-04 01:27:18','分类名称6'),(7,'2026-05-04 01:27:18','分类名称7'),(8,'2026-05-04 01:27:18','分类名称8');
/*!40000 ALTER TABLE `forumtype` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `news`
--

DROP TABLE IF EXISTS `news`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `news` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `introduction` longtext COLLATE utf8mb4_unicode_ci COMMENT '简介',
  `picture` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容',
  `name` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '发布人',
  `headportrait` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统公告';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `news`
--

LOCK TABLES `news` WRITE;
/*!40000 ALTER TABLE `news` DISABLE KEYS */;
INSERT INTO `news` VALUES (1,'2026-05-04 01:27:18','新书上架科技类图书推荐','新增科技类热门图书','upload/news_picture1.jpg','图书馆新增人工智能编程网络安全等科技类图书共300册在一楼新书区集中陈列读者可凭借阅证借阅借阅期限45天','图书馆采编部','upload/news_headportrait1.jpg',1,1,1),(2,'2026-05-04 01:27:18','图书馆延时开放通知','冬季延时开放安排','upload/news_picture2.jpg','图书馆冬季延时开放11月1日起周一至周五开放时间延长至22点周末开放时间为9点至18点电子阅览室24小时开放','图书馆办公室','upload/news_headportrait2.jpg',2,2,2),(3,'2026-05-04 01:27:18','图书修补服务开通','破损图书免费修补','upload/news_picture3.jpg','图书馆开通图书修补服务读者可将破损图书送至一楼服务台工作人员免费修补包括封面修复内页粘贴等修补完成后通知领取','图书馆技术部','upload/news_headportrait3.jpg',3,3,3),(4,'2026-05-04 01:27:18','古籍修复成果展','修复古籍集中展示','upload/news_picture4.jpg','古籍修复成果展在二楼展厅开展集中展示30册修复完成的古籍涵盖明清时期文献展示古籍修复工艺读者可现场参观禁止拍照','图书馆特藏部','upload/news_headportrait4.jpg',4,4,4),(5,'2026-05-04 01:27:18','图书借阅积分翻倍活动','借阅图书积分翻倍','upload/news_picture5.jpg','10月25日至11月10日期间读者借阅图书可享积分翻倍每借阅1本获2积分积分可兑换书签借阅特权等礼品','图书馆读者服务部','upload/news_headportrait5.jpg',5,5,5),(6,'2026-05-04 01:27:18','世界读书日预热活动','读书日活动预告','upload/news_picture6.jpg','世界读书日预热活动启动10月25日至11月23日参与图书打卡分享活动可积累积分兑换读书日专属礼品包括图书文创等','图书馆办公室','upload/news_headportrait6.jpg',6,6,6),(7,'2026-05-04 01:27:18','电子图书免费阅读活动','万册电子图书免费读','upload/news_picture7.jpg','图书馆电子数据库新增万册免费电子图书涵盖小说科普教育等类别读者可登录官网或APP免费阅读下载支持离线缓存','图书馆信息技术部','upload/news_headportrait7.jpg',7,7,7),(8,'2026-05-04 01:27:18','图书证挂失补办通知','图书证挂失补办流程','upload/news_picture8.jpg','图书证丢失读者需及时到一楼服务台挂失挂失后可申请补办需携带身份证缴纳10元工本费3个工作日后领取新证','图书馆读者服务部','upload/news_headportrait8.jpg',8,8,8);
/*!40000 ALTER TABLE `news` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sensitivewords`
--

DROP TABLE IF EXISTS `sensitivewords`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sensitivewords` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `content` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '台独,黄,毒,赌,黑鬼,重男轻女,滚粗,算命,抢,装13,大男人,小女人,洋鬼子,回回,高丽棒子,杂种,男尊女卑,东亚病夫,xx天见效,台独,黄,毒,赌,黑鬼,重男轻女,滚粗,算命,抢,装13,大男人,小女人,洋鬼子,回回,高丽棒子,杂种' COMMENT '内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='敏感词';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sensitivewords`
--

LOCK TABLES `sensitivewords` WRITE;
/*!40000 ALTER TABLE `sensitivewords` DISABLE KEYS */;
INSERT INTO `sensitivewords` VALUES (1,'2026-05-04 01:27:18','台独,黄,毒,赌,黑鬼,重男轻女,滚粗,算命,抢,装13,大男人,小女人,洋鬼子,回回,高丽棒子,杂种,男尊女卑,东亚病夫,xx天见效,台独,黄,毒,赌,黑鬼,重男轻女,滚粗,算命,抢,装13,大男人,小女人,洋鬼子,回回,高丽棒子,杂种');
/*!40000 ALTER TABLE `sensitivewords` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shujifenlei`
--

DROP TABLE IF EXISTS `shujifenlei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shujifenlei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shujifenlei` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '书籍分类',
  PRIMARY KEY (`id`),
  UNIQUE KEY `shujifenlei` (`shujifenlei`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='书籍分类';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shujifenlei`
--

LOCK TABLES `shujifenlei` WRITE;
/*!40000 ALTER TABLE `shujifenlei` DISABLE KEYS */;
INSERT INTO `shujifenlei` VALUES (1,'2026-05-04 01:27:18','历史通俗'),(2,'2026-05-04 01:27:18','心理小说'),(3,'2026-05-04 01:27:18','爱情小说'),(4,'2026-05-04 01:27:18','古典小说'),(5,'2026-05-04 01:27:18','科幻小说'),(6,'2026-05-04 01:27:18','侦探小说'),(7,'2026-05-04 01:27:18','历史小说'),(8,'2026-05-04 01:27:18','奇幻小说');
/*!40000 ALTER TABLE `shujifenlei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shujixinxi`
--

DROP TABLE IF EXISTS `shujixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shujixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shujimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '书籍名称',
  `shujifenlei` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '书籍分类',
  `tushutupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '图书图片',
  `zuozhe` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '作者',
  `guojia` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '国家',
  `shujitese` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '书籍特色',
  `yeshu` int(11) DEFAULT NULL COMMENT '页数',
  `shujiwenjian` longtext COLLATE utf8mb4_unicode_ci COMMENT '书籍文件',
  `shipin` longtext COLLATE utf8mb4_unicode_ci COMMENT '视频',
  `fabushijian` date DEFAULT NULL COMMENT '发布时间',
  `shujixiangqing` longtext COLLATE utf8mb4_unicode_ci COMMENT '书籍详情',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `clicktime` datetime DEFAULT NULL COMMENT '最近点击时间',
  `clicknum` int(11) DEFAULT '0' COMMENT '点击次数',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `totalscore` double DEFAULT '0' COMMENT '评分',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='书籍信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shujixinxi`
--

LOCK TABLES `shujixinxi` WRITE;
/*!40000 ALTER TABLE `shujixinxi` DISABLE KEYS */;
INSERT INTO `shujixinxi` VALUES (1,'2026-05-04 01:27:18','明朝那些事儿','历史通俗','upload/shujixinxi_明朝那些事儿1.jpg,upload/shujixinxi_明朝那些事儿2.jpg,upload/shujixinxi_明朝那些事儿3.jpg','当年明月','中国','史料翔实与通俗可读性结合',428,'','','2026-05-04','以幽默语言讲述明朝从建立到灭亡的历史','005','林小雨','是','',1,1,'2026-05-04 09:27:18',1,0,0,1),(2,'2026-05-04 01:27:18','红与黑','心理小说','upload/shujixinxi_红与黑1.jpg,upload/shujixinxi_红与黑2.jpg,upload/shujixinxi_红与黑3.jpg','司汤达','法国','深刻的心理刻画与社会批判',345,'','','2026-05-04','于连通过个人奋斗跨越阶级最终失败的故事','007','李思远','是','',2,2,'2026-05-04 09:27:18',2,0,0,2),(3,'2026-05-04 01:27:18','傲慢与偏见','爱情小说','upload/shujixinxi_傲慢与偏见1.jpg,upload/shujixinxi_傲慢与偏见2.jpg,upload/shujixinxi_傲慢与偏见3.jpg','简・奥斯汀','英国','细腻的人物心理描写',459,'','','2026-05-04','伊丽莎白与达西因傲慢与偏见产生的爱情纠葛','004','赵子轩','是','',3,3,'2026-05-04 09:27:18',6,0,0,3),(4,'2026-05-04 01:27:18','红楼梦','古典小说','upload/shujixinxi_红楼梦1.jpg,upload/shujixinxi_红楼梦2.jpg,upload/shujixinxi_红楼梦3.jpg','曹雪芹','中国','细腻的人物塑造与文化底蕴',156,'','','2026-05-04','四大家族兴衰中贾宝玉等贵族子弟的生活','001','张嘉怡','是','',4,4,'2026-05-04 09:27:18',4,0,0,4),(5,'2026-05-04 01:27:18','三体','科幻小说','upload/shujixinxi_三体1.jpg,upload/shujixinxi_三体2.jpg,upload/shujixinxi_三体3.jpg','刘慈欣','中国','硬核科幻与哲学思考结合',215,'','','2026-05-04','地球文明与三体文明的宇宙级对抗','002','张明','是','',5,5,'2026-05-04 09:27:18',5,0,0,5),(6,'2026-05-04 01:27:18','福尔摩斯探案集','侦探小说','upload/shujixinxi_福尔摩斯探案集1.jpg,upload/shujixinxi_福尔摩斯探案集2.jpg,upload/shujixinxi_福尔摩斯探案集3.jpg','阿瑟・柯南・道尔','英国','严密的逻辑推理与悬疑设置',369,'','','2026-05-04','福尔摩斯与华生合作破解各类疑难案件','006','郑晓琳','是','',6,6,'2026-05-04 09:27:18',9,0,0,6),(7,'2026-05-04 01:27:18','战争与和平','历史小说','upload/shujixinxi_战争与和平1.jpg,upload/shujixinxi_战争与和平2.jpg,upload/shujixinxi_战争与和平3.jpg','列夫・托尔斯泰','俄国','宏大历史与个人命运结合',437,'','','2026-05-04','以拿破仑战争为背景展现四大贵族家族的命运沉浮','003','陈浩','是','',7,7,'2026-05-04 09:27:18',12,1,4,7),(8,'2026-05-04 01:27:18','哈利波特与火焰杯','奇幻小说','upload/shujixinxi_哈利波特与火焰杯1.jpg,upload/shujixinxi_哈利波特与火焰杯2.jpg,upload/shujixinxi_哈利波特与火焰杯3.jpg','J.K.罗琳','英国','复杂的情节与魔法世界构建',394,'','','2026-05-04','哈利在霍格沃茨参加三强争霸赛并直面伏地魔回归','008','胡宇','是','',8,8,'2026-05-04 09:27:18',9,0,0,8);
/*!40000 ALTER TABLE `shujixinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `storeup`
--

DROP TABLE IF EXISTS `storeup`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `storeup` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `refid` bigint(20) DEFAULT NULL COMMENT '外键id',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '表名',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `type` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '1' COMMENT '类型',
  `inteltype` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '推荐类型',
  `remark` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `storeup`
--

LOCK TABLES `storeup` WRITE;
/*!40000 ALTER TABLE `storeup` DISABLE KEYS */;
INSERT INTO `storeup` VALUES (2,'2026-05-04 01:31:09',14,8,'shujixinxi','哈利波特与火焰杯','upload/shujixinxi_哈利波特与火焰杯1.jpg','51',NULL,NULL),(7,'2026-05-04 01:31:26',14,6,'shujixinxi','福尔摩斯探案集','upload/shujixinxi_福尔摩斯探案集1.jpg','51',NULL,NULL),(10,'2026-05-04 01:34:11',14,3,'shujixinxi','傲慢与偏见','upload/shujixinxi_傲慢与偏见1.jpg','51',NULL,NULL),(11,'2026-05-04 01:34:22',14,7,'shujixinxi','战争与和平','upload/shujixinxi_战争与和平1.jpg','51',NULL,NULL);
/*!40000 ALTER TABLE `storeup` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(500) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,14,'001','yonghu','用户','1ca2eokqxdf7umnn8fs4499mv9qzp0bm','2026-05-04 01:29:57','2026-05-04 02:29:57'),(2,1,'admin','users','管理员','tfz19wlprec7qm7ph7p2sxolgirosfke','2026-05-04 01:33:14','2026-05-04 02:33:14');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '管理员' COMMENT '角色',
  `image` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2026-05-04 01:27:18','admin','admin','管理员','upload/image1.jpg');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yonghu`
--

DROP TABLE IF EXISTS `yonghu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yonghu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yonghuzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户账号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `yonghuxingming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户姓名',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `lianxifangshi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系方式',
  `shujifenlei` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '书籍分类',
  `status` int(11) DEFAULT '0' COMMENT '状态',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yonghuzhanghao` (`yonghuzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yonghu`
--

LOCK TABLES `yonghu` WRITE;
/*!40000 ALTER TABLE `yonghu` DISABLE KEYS */;
INSERT INTO `yonghu` VALUES (11,'2026-05-04 01:27:18','005','123456','林小雨','upload/yonghu_touxiang1.jpg','男','13290123456','书籍分类1',0),(12,'2026-05-04 01:27:18','007','123456','李思远','upload/yonghu_touxiang2.jpg','女','13187654321','书籍分类2',0),(13,'2026-05-04 01:27:18','004','123456','赵子轩','upload/yonghu_touxiang3.jpg','男','15012345678','书籍分类3',0),(14,'2026-05-04 01:27:18','001','123456','张嘉怡','upload/yonghu_touxiang4.jpg','男','13812345678','书籍分类4',0),(15,'2026-05-04 01:27:18','002','123456','张明','upload/yonghu_touxiang5.jpg','女','15212345678','书籍分类5',0),(16,'2026-05-04 01:27:18','006','123456','郑晓琳','upload/yonghu_touxiang6.jpg','男','13890123456','书籍分类6',0),(17,'2026-05-04 01:27:18','003','123456','陈浩','upload/yonghu_touxiang7.jpg','男','13987654321','书籍分类7',0),(18,'2026-05-04 01:27:18','008','123456','胡宇','upload/yonghu_touxiang8.jpg','男','15187654321','书籍分类8',0);
/*!40000 ALTER TABLE `yonghu` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-06 12:44:04
CREATE TABLE `friend` (
                          `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
                          `userid` bigint(20) DEFAULT NULL COMMENT '用户id',
                          `friendid` bigint(20) DEFAULT NULL COMMENT '好友id',
                          `status` int(11) DEFAULT '0' COMMENT '好友状态(0:待验证,1:已通过,2:已拒绝)',
                          `addtime` datetime DEFAULT NULL COMMENT '添加时间',
                          `passtime` datetime DEFAULT NULL COMMENT '通过时间',
                          PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='好友关系';

CREATE TABLE `friend_chat` (
                               `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
                               `senduserid` bigint(20) DEFAULT NULL COMMENT '发送者id',
                               `receiveuserid` bigint(20) DEFAULT NULL COMMENT '接收者id',
                               `content` text COMMENT '消息内容',
                               `type` int(11) DEFAULT '1' COMMENT '内容类型(1:文本,2:图片,3:视频,4:文件)',
                               `isread` int(11) DEFAULT '0' COMMENT '是否已读(0:未读,1:已读)',
                               `addtime` datetime DEFAULT NULL COMMENT '发送时间',
                               PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='好友聊天记录';