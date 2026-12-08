package com.g2rain.infra.enums;


import com.g2rain.common.exception.ErrorCode;
import com.g2rain.common.exception.ErrorKind;

/**
 * @author alpha
 * @since 2025/12/28
 */
public enum InfraErrorCode implements ErrorCode {

    SNOWFLAKE_WORKER_ID_FAIL("infra.40001", ErrorKind.INVALID_ARGUMENT, "雪花 workerId 获取失败"),
    WORKER_ID_INVALID("infra.40002", ErrorKind.INVALID_ARGUMENT, "当前 雪花 workerId 无效, 请等待重新抢号"),
    CLOCK_BACKWARD("infra.40003", ErrorKind.INVALID_ARGUMENT, "时钟回拨超过允许范围"),
    BIZ_TAG_NOT_FOUND("infra.40004", ErrorKind.NOT_FOUND, "业务号段不存在或未初始化"),
    SEGMENT_NOT_READY("infra.40005", ErrorKind.INVALID_ARGUMENT, "号段资源未准备好"),
    SEGMENT_UPDATE_FAILED("infra.40006", ErrorKind.INVALID_ARGUMENT, "数据库号段更新失败"),
    SEGMENT_NOT_FOUND("infra.40007", ErrorKind.NOT_FOUND, "数据库号段记录不存在"),
    DEL_COMMON_TAG_ILLEGAL("infra.40008", ErrorKind.INVALID_ARGUMENT, "不允许 COMMON 数据"),
    DEL_DICT_USAGE_ILLEGAL("infra.40009", ErrorKind.INVALID_ARGUMENT, "存在字典明细, 不允许删除字典用途");

    private final String code;

    private final ErrorKind kind;

    private final String messageTemplate;

    /**
     * 构造系统错误码
     *
     * @param code            错误码（遵循4xxx客户端错误，5xxx服务器错误）
     * @param kind            语义类别
     * @param messageTemplate 消息模板（支持{0:param}顺序占位符或{key}键值对占位符）
     */
    InfraErrorCode(String code, ErrorKind kind, String messageTemplate) {
        this.code = code;
        this.kind = kind;
        this.messageTemplate = messageTemplate;
    }

    @Override
    public String code() {
        return code;
    }

    @Override
    public ErrorKind kind() {
        return kind;
    }

    @Override
    public String messageTemplate() {
        return messageTemplate;
    }
}
