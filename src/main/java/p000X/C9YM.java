package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.9YM */
/* loaded from: classes5.dex */
public final class C9YM extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YM[] A01;
    public static final C9YM A02;
    public static final C9YM A03;
    public static final C9YM A04;
    public static final C9YM A05;
    public static final C9YM A06;
    public static final C9YM A07;
    public static final C9YM A08;
    public static final C9YM A09;
    public static final C9YM A0A;
    public static final C9YM A0B;
    public static final C9YM A0C;
    public static final C9YM A0D;

    static {
        C9YM c9ym = new C9YM("Self", 0);
        A0B = c9ym;
        C9YM c9ym2 = new C9YM("InCall", 1);
        A03 = c9ym2;
        C9YM c9ym3 = new C9YM("NotJoined", 2);
        A06 = c9ym3;
        C9YM c9ym4 = new C9YM("ReportToAdmin", 3);
        A09 = c9ym4;
        C9YM c9ym5 = new C9YM("ReportToFB", 4);
        A0A = c9ym5;
        C9YM c9ym6 = new C9YM("FeedbackAndReport", 5);
        A02 = c9ym6;
        C9YM c9ym7 = new C9YM("InvitePeople", 6);
        A04 = c9ym7;
        C9YM c9ym8 = new C9YM("PendingApproval", 7);
        A07 = c9ym8;
        C9YM c9ym9 = new C9YM("RaisedHand", 8);
        A08 = c9ym9;
        C9YM c9ym10 = new C9YM("ViewJoinRequests", 9);
        A0D = c9ym10;
        C9YM c9ym11 = new C9YM("ViewInvitedPeople", 10);
        A0C = c9ym11;
        C9YM c9ym12 = new C9YM("None", 11);
        A05 = c9ym12;
        C9YM[] c9ymArr = {c9ym, c9ym2, c9ym3, c9ym4, c9ym5, c9ym6, c9ym7, c9ym8, c9ym9, c9ym10, c9ym11, c9ym12};
        A01 = c9ymArr;
        A00 = AbstractC269016z.A00(c9ymArr);
    }

    public C9YM(String str, int i) {
        super(str, i);
    }

    public static C9YM valueOf(String str) {
        return (C9YM) Enum.valueOf(C9YM.class, str);
    }

    public static C9YM[] values() {
        return (C9YM[]) A01.clone();
    }
}
