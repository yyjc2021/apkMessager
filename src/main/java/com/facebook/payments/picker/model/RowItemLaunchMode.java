package com.facebook.payments.picker.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonCreator;
import p000X.AbstractC44814L6t;

@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public enum RowItemLaunchMode {
    SELECTABLE,
    /* JADX INFO: Fake field, exist only in values array */
    OPENABLE;

    @JsonCreator
    public static RowItemLaunchMode forValue(String str) {
        return (RowItemLaunchMode) AbstractC44814L6t.A0h(RowItemLaunchMode.class, SELECTABLE, str);
    }
}
