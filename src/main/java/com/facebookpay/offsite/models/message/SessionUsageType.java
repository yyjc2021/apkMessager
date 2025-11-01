package com.facebookpay.offsite.models.message;

import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class SessionUsageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SessionUsageType[] $VALUES;
    public static final SessionUsageType ON_SESSION = new SessionUsageType("ON_SESSION", 0);
    public static final SessionUsageType OFF_SESSION = new SessionUsageType("OFF_SESSION", 1);

    public static final /* synthetic */ SessionUsageType[] $values() {
        return new SessionUsageType[]{ON_SESSION, OFF_SESSION};
    }

    static {
        SessionUsageType[] sessionUsageTypeArr$values = $values();
        $VALUES = sessionUsageTypeArr$values;
        $ENTRIES = AbstractC269016z.A00(sessionUsageTypeArr$values);
    }

    public SessionUsageType(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SessionUsageType valueOf(String str) {
        return (SessionUsageType) Enum.valueOf(SessionUsageType.class, str);
    }

    public static SessionUsageType[] values() {
        return (SessionUsageType[]) $VALUES.clone();
    }
}
