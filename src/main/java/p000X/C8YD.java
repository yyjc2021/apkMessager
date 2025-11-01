package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8YD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8YD {
    public static final C8YD[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ C8YD[] A02;
    public static final C8YD A03;
    public static final C8YD A04;
    public static final C8YD A05;
    public static final C8YD A06;
    public static final C8YD A07;
    public static final C8YD A08;
    public static final C8YD A09;
    public static final C8YD A0A;
    public static final C8YD A0B;
    public static final C8YD A0C;

    static {
        C8YD c8yd = new C8YD("SENDING", 0);
        A09 = c8yd;
        C8YD c8yd2 = new C8YD("SENT", 1);
        A0A = c8yd2;
        C8YD c8yd3 = new C8YD("DELIVERED", 2);
        A03 = c8yd3;
        C8YD c8yd4 = new C8YD("SENT_WITH_HIDDEN_SEND_RECEIPT", 3);
        A0B = c8yd4;
        C8YD c8yd5 = new C8YD("READ", 4);
        A07 = c8yd5;
        C8YD c8yd6 = new C8YD("SEEN_GROUP", 5);
        A08 = c8yd6;
        C8YD c8yd7 = new C8YD("HIDDEN", 6);
        A06 = c8yd7;
        C8YD c8yd8 = new C8YD("FAILED", 7);
        A04 = c8yd8;
        C8YD c8yd9 = new C8YD("FAILED_NON_RETRYABLE", 8);
        A05 = c8yd9;
        C8YD c8yd10 = new C8YD("TINCAN_THREAD_PARTICIPANTS_CHANGED", 9);
        A0C = c8yd10;
        C8YD[] c8ydArr = {c8yd, c8yd2, c8yd3, c8yd4, c8yd5, c8yd6, c8yd7, c8yd8, c8yd9, c8yd10};
        A02 = c8ydArr;
        A01 = AbstractC269016z.A00(c8ydArr);
        A00 = values();
    }

    public C8YD(String str, int i) {
    }

    public static C8YD valueOf(String str) {
        return (C8YD) Enum.valueOf(C8YD.class, str);
    }

    public static C8YD[] values() {
        return (C8YD[]) A02.clone();
    }
}
