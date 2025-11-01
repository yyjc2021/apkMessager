package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.2MT */
/* loaded from: classes2.dex */
public final class C2MT extends Enum {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ C2MT[] A02;
    public static final C2MT A03;
    public static final C2MT A04;
    public static final C2MT A05;
    public final int value;

    static {
        C2MT c2mt = new C2MT("NORMAL", 0, 0);
        A03 = c2mt;
        C2MT c2mt2 = new C2MT("PAUSED", 1, 1);
        A04 = c2mt2;
        C2MT c2mt3 = new C2MT("PAUSED_AND_UPGRADED_TO_COMMUNITY", 2, 2);
        A05 = c2mt3;
        C2MT[] c2mtArr = {c2mt, c2mt2, c2mt3, new C2MT("UPGRADED_TO_COMMUNITY_AND_TO_BE_PAUSED", 3, 3)};
        A02 = c2mtArr;
        A01 = AbstractC269016z.A00(c2mtArr);
        A00 = AnonymousClass016.A00(C0RG.A01, C2MU.A00);
    }

    public C2MT(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static C2MT valueOf(String str) {
        return (C2MT) Enum.valueOf(C2MT.class, str);
    }

    public static C2MT[] values() {
        return (C2MT[]) A02.clone();
    }
}
