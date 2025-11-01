package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2Mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC50882Mq {
    public static final EnumC50882Mq[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC50882Mq[] A02;
    public static final EnumC50882Mq A03;
    public static final EnumC50882Mq A04;
    public static final EnumC50882Mq A05;
    public static final EnumC50882Mq A06;
    public static final EnumC50882Mq A07;
    public final int value;

    static {
        EnumC50882Mq enumC50882Mq = new EnumC50882Mq("NONE", 0, 0);
        A03 = enumC50882Mq;
        EnumC50882Mq enumC50882Mq2 = new EnumC50882Mq("VOICE_CALL", 1, 1);
        A07 = enumC50882Mq2;
        EnumC50882Mq enumC50882Mq3 = new EnumC50882Mq("VIDEO_CALL", 2, 2);
        A06 = enumC50882Mq3;
        EnumC50882Mq enumC50882Mq4 = new EnumC50882Mq("RECENT_VOICE_CALL", 3, 3);
        A05 = enumC50882Mq4;
        EnumC50882Mq enumC50882Mq5 = new EnumC50882Mq("RECENT_VIDEO_CALL", 4, 4);
        A04 = enumC50882Mq5;
        EnumC50882Mq[] enumC50882MqArr = {enumC50882Mq, enumC50882Mq2, enumC50882Mq3, enumC50882Mq4, enumC50882Mq5};
        A02 = enumC50882MqArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC50882MqArr);
        A01 = c268916yA00;
        A00 = (EnumC50882Mq[]) c268916yA00.toArray(new EnumC50882Mq[0]);
    }

    public EnumC50882Mq(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC50882Mq valueOf(String str) {
        return (EnumC50882Mq) Enum.valueOf(EnumC50882Mq.class, str);
    }

    public static EnumC50882Mq[] values() {
        return (EnumC50882Mq[]) A02.clone();
    }
}
