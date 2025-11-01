package com.instagram.common.notifications.push.intf;

import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class PushChannelType {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PushChannelType[] A01;
    public static final PushChannelType A02;
    public static final PushChannelType A03;
    public static final PushChannelType A04;
    public static final PushChannelType A05;
    public static final PushChannelType A06;
    public static final PushChannelType A07;
    public static final PushChannelType A08;
    public static final PushChannelType A09;
    public static final PushChannelType A0A;
    public static final PushChannelType A0B;

    @Deprecated(message = "multiple sync path sources now exist: IRIS, MEM")
    public static final PushChannelType A0C;
    public final String type;

    static {
        PushChannelType pushChannelType = new PushChannelType("NONE", 0, "none");
        A0A = pushChannelType;
        PushChannelType pushChannelType2 = new PushChannelType("AMAZON", 1, "android_adm");
        A02 = pushChannelType2;
        PushChannelType pushChannelType3 = new PushChannelType("GCM", 2, "android_gcm");
        A05 = pushChannelType3;
        PushChannelType pushChannelType4 = new PushChannelType("FBNS", 3, "android_mqtt");
        A03 = pushChannelType4;
        PushChannelType pushChannelType5 = new PushChannelType("NOKIA", 4, "android_nokia");
        A09 = pushChannelType5;
        PushChannelType pushChannelType6 = new PushChannelType("FCM", 5, "android_fcm");
        A04 = pushChannelType6;
        PushChannelType pushChannelType7 = new PushChannelType("MSYS", 6, DGWRegionHintManager.SERVICE_KEY_MSYS);
        A08 = pushChannelType7;
        PushChannelType pushChannelType8 = new PushChannelType("LOCAL", 7, "local");
        A06 = pushChannelType8;
        PushChannelType pushChannelType9 = new PushChannelType("REALTIME_LOCAL_NOTIFICATION", 8, "realtime_local_notification");
        A0B = pushChannelType9;
        PushChannelType pushChannelType10 = new PushChannelType("SYNC", 9, "sync");
        A0C = pushChannelType10;
        PushChannelType pushChannelType11 = new PushChannelType("MEM", 10, "mem");
        A07 = pushChannelType11;
        PushChannelType[] pushChannelTypeArr = {pushChannelType, pushChannelType2, pushChannelType3, pushChannelType4, pushChannelType5, pushChannelType6, pushChannelType7, pushChannelType8, pushChannelType9, pushChannelType10, pushChannelType11, new PushChannelType("IRIS", 11, "iris")};
        A01 = pushChannelTypeArr;
        A00 = AbstractC269016z.A00(pushChannelTypeArr);
    }

    public PushChannelType(String str, int i, String str2) {
        this.type = str2;
    }

    public static PushChannelType valueOf(String str) {
        return (PushChannelType) Enum.valueOf(PushChannelType.class, str);
    }

    public static PushChannelType[] values() {
        return (PushChannelType[]) A01.clone();
    }
}
