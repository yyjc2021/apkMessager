package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.9YL */
/* loaded from: classes5.dex */
public final class C9YL extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YL[] A01;
    public static final C9YL A02;
    public static final C9YL A03;
    public static final C9YL A04;
    public static final C9YL A05;
    public static final C9YL A06;
    public static final C9YL A07;
    public static final C9YL A08;
    public static final C9YL A09;

    static {
        C9YL c9yl = new C9YL("Actions", 0);
        A02 = c9yl;
        C9YL c9yl2 = new C9YL("AdditionalControl", 1);
        A03 = c9yl2;
        C9YL c9yl3 = new C9YL("InCall", 2);
        A04 = c9yl3;
        C9YL c9yl4 = new C9YL("NotJoined", 3);
        A05 = c9yl4;
        C9YL c9yl5 = new C9YL("PendingApprovals", 4);
        A06 = c9yl5;
        C9YL c9yl6 = new C9YL("RaisedHand", 5);
        A07 = c9yl6;
        C9YL c9yl7 = new C9YL("ViewJoinRequests", 6);
        A09 = c9yl7;
        C9YL c9yl8 = new C9YL("ViewInvitedPeople", 7);
        A08 = c9yl8;
        C9YL[] c9ylArr = {c9yl, c9yl2, c9yl3, c9yl4, c9yl5, c9yl6, c9yl7, c9yl8};
        A01 = c9ylArr;
        A00 = AbstractC269016z.A00(c9ylArr);
    }

    public C9YL(String str, int i) {
        super(str, i);
    }

    public static C9YL valueOf(String str) {
        return (C9YL) Enum.valueOf(C9YL.class, str);
    }

    public static C9YL[] values() {
        return (C9YL[]) A01.clone();
    }
}
