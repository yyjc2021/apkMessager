package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.6HY */
/* loaded from: classes4.dex */
public final class C6HY extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6HY[] A01;
    public static final C6HY A02;
    public static final C6HY A03;
    public static final C6HY A04;
    public static final C6HY A05;
    public static final C6HY A06;
    public static final C6HY A07;
    public static final C6HY A08;
    public static final C6HY A09;

    static {
        C6HY c6hy = new C6HY("INBOX", 0);
        A05 = c6hy;
        C6HY c6hy2 = new C6HY("INBOX_ACTIVITY", 1);
        A06 = c6hy2;
        C6HY c6hy3 = new C6HY("DIALOG", 2);
        A03 = c6hy3;
        C6HY c6hy4 = new C6HY("ACTIVITY", 3);
        A02 = c6hy4;
        C6HY c6hy5 = new C6HY("THREAD_FRAGMENT", 4);
        A09 = c6hy5;
        C6HY c6hy6 = new C6HY("MEDIA_EDITOR", 5);
        A07 = c6hy6;
        C6HY c6hy7 = new C6HY("QR_CODE", 6);
        A08 = c6hy7;
        C6HY c6hy8 = new C6HY("EB_NETWORK_VERIFICATION_QR_CODE", 7);
        A04 = c6hy8;
        C6HY[] c6hyArr = {c6hy, c6hy2, c6hy3, c6hy4, c6hy5, c6hy6, c6hy7, c6hy8};
        A01 = c6hyArr;
        A00 = AbstractC269016z.A00(c6hyArr);
    }

    public C6HY(String str, int i) {
        super(str, i);
    }

    public static C6HY valueOf(String str) {
        return (C6HY) Enum.valueOf(C6HY.class, str);
    }

    public static C6HY[] values() {
        return (C6HY[]) A01.clone();
    }
}
