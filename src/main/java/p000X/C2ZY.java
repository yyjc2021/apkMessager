package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2ZY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2ZY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C2ZY[] A01;
    public static final C2ZY A02;
    public static final C2ZY A03;
    public static final C2ZY A04;
    public static final C2ZY A05;
    public static final C2ZY A06;
    public static final C2ZY A07;
    public static final C2ZY A08;

    static {
        C2ZY c2zy = new C2ZY("NONE", 0);
        A05 = c2zy;
        C2ZY c2zy2 = new C2ZY("SENDING", 1);
        A07 = c2zy2;
        C2ZY c2zy3 = new C2ZY("SENT", 2);
        A08 = c2zy3;
        C2ZY c2zy4 = new C2ZY("DELIVERED", 3);
        A02 = c2zy4;
        C2ZY c2zy5 = new C2ZY("SEEN", 4);
        A06 = c2zy5;
        C2ZY c2zy6 = new C2ZY("FAILED_RETRY", 5);
        A04 = c2zy6;
        C2ZY c2zy7 = new C2ZY("FAILED_NO_RETRY", 6);
        A03 = c2zy7;
        C2ZY[] c2zyArr = {c2zy, c2zy2, c2zy3, c2zy4, c2zy5, c2zy6, c2zy7};
        A01 = c2zyArr;
        A00 = AbstractC269016z.A00(c2zyArr);
    }

    public C2ZY(String str, int i) {
    }

    public static C2ZY valueOf(String str) {
        return (C2ZY) Enum.valueOf(C2ZY.class, str);
    }

    public static C2ZY[] values() {
        return (C2ZY[]) A01.clone();
    }
}
