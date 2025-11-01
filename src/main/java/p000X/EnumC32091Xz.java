package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1Xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC32091Xz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32091Xz[] A01;
    public static final EnumC32091Xz A02;
    public static final EnumC32091Xz A03;
    public static final EnumC32091Xz A04;
    public static final EnumC32091Xz A05;
    public static final EnumC32091Xz A06;
    public static final EnumC32091Xz A07;

    static {
        EnumC32091Xz enumC32091Xz = new EnumC32091Xz("MQTT_DISCONNECTED", 0);
        A03 = enumC32091Xz;
        EnumC32091Xz enumC32091Xz2 = new EnumC32091Xz("MQTT_CONNECTED_WAITING_FOR_PRESENCE", 1);
        A02 = enumC32091Xz2;
        EnumC32091Xz enumC32091Xz3 = new EnumC32091Xz("PRESENCE_MAP_RECEIVED", 2);
        A04 = enumC32091Xz3;
        EnumC32091Xz enumC32091Xz4 = new EnumC32091Xz("TP_DISABLED", 3);
        A05 = enumC32091Xz4;
        EnumC32091Xz enumC32091Xz5 = new EnumC32091Xz("TP_WAITING_FOR_FULL_LIST", 4);
        A07 = enumC32091Xz5;
        EnumC32091Xz enumC32091Xz6 = new EnumC32091Xz("TP_FULL_LIST_RECEIVED", 5);
        A06 = enumC32091Xz6;
        EnumC32091Xz[] enumC32091XzArr = {enumC32091Xz, enumC32091Xz2, enumC32091Xz3, enumC32091Xz4, enumC32091Xz5, enumC32091Xz6};
        A01 = enumC32091XzArr;
        A00 = AbstractC269016z.A00(enumC32091XzArr);
    }

    public EnumC32091Xz(String str, int i) {
    }

    public static EnumC32091Xz valueOf(String str) {
        return (EnumC32091Xz) Enum.valueOf(EnumC32091Xz.class, str);
    }

    public static EnumC32091Xz[] values() {
        return (EnumC32091Xz[]) A01.clone();
    }
}
