package p000X;

import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;

/* loaded from: classes6.dex */
public final class D0K {
    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final User A00(Member member, int i) {
        boolean z;
        C24750yX.A0G(member, 1);
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A04(String.valueOf(member.A03));
        c1cpA0g.A0v = member.A0B;
        c1cpA0g.A1H = member.A0C;
        c1cpA0g.A0w = member.A0A;
        c1cpA0g.A1O = member.A0G;
        boolean z2 = member.A0R;
        c1cpA0g.A1W = z2 ? "page" : "user";
        c1cpA0g.A0P = C1CR.A03;
        c1cpA0g.A03(C0RG.A01);
        boolean z3 = member.A0L;
        c1cpA0g.A1q = z3;
        if (z2) {
            z = z3;
        }
        c1cpA0g.A2A = z;
        c1cpA0g.A0h = new PicSquare(new PicSquareUrlWithSize(i, member.A0D), null, null);
        c1cpA0g.A0X = member.A00();
        return new User(c1cpA0g);
    }
}
