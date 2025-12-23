package com.learn.mineai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MineaiApplication {

	/**
	 * 这个项目的目标
	 * 基于spring ai alibaba框架和阿里百炼平台实现一个带有记忆功能和私有数据的客服AI
	 *
	 * rag数据导入方法,向量数据库使用postgresql,聊天记忆使用postgresql
	 * 提供一个聊天页面
	 *
	 * 模块化,提供上传私有数据训练rag的接口(规定格式),
	 *
	 * 数据库配置,并提供完整建表建库sql
	 * @param args
	 */
	public static void main(String[] args) {
		SpringApplication.run(MineaiApplication.class, args);
	}

}
