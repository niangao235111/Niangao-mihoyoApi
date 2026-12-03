package com.niangao.mihoyo.modules.wish.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

/**
 * full 为空或 false 时只读取比本地最新记录更新的一页；
 * 上次任务未完整结束或上一次是导入时，服务端自动退回全量回扫。
 */
public record WishSyncRequest(@NotNull @Valid WishRoleRequest role, @Size(max=12000) String historyUrl, Boolean full) {
        public WishSyncRequest(WishRoleRequest role, String historyUrl) { this(role, historyUrl, null); }
        @Override public String toString() { return "WishSync[redacted]"; }
    }
