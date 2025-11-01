package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public final class DSG implements S2B {

    /* renamed from: $t */
    public final int f1308$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final boolean A09;

    public DSG(C0X0 c0x0, Pj5 pj5, C2KN c2kn, C2KO c2ko, FbUserSession fbUserSession, DB5 db5, EnumC25897CIv enumC25897CIv, C1CQ c1cq, User user, int i, boolean z) {
        this.f1308$t = i;
        this.A08 = db5;
        this.A00 = fbUserSession;
        this.A01 = c0x0;
        this.A07 = user;
        this.A03 = c1cq;
        this.A04 = enumC25897CIv;
        this.A05 = c2kn;
        this.A06 = c2ko;
        this.A02 = pj5;
        this.A09 = z;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        C24750yX.A0G(view, 0);
        DB5 db5 = (DB5) this.A08;
        FbUserSession fbUserSession = (FbUserSession) this.A00;
        C0X0 c0x0 = (C0X0) this.A01;
        User user = (User) this.A07;
        C24750yX.A0F(user);
        C1CQ c1cq = (C1CQ) this.A03;
        C24750yX.A0F(c1cq);
        EnumC25897CIv enumC25897CIv = (EnumC25897CIv) this.A04;
        C2KN c2kn = (C2KN) this.A05;
        C2KO c2ko = (C2KO) this.A06;
        Pj5 pj5 = (Pj5) this.A02;
        boolean z = this.A09;
        DAU dau = (DAU) AbstractC93744aC.A0f(db5.A01, 82533);
        String str = enumC25897CIv.ordinal() != 1 ? "MESSENGER_THREADVIEW_GROUP_MEMBERS_COMMUNITY_CHATS" : "MESSENGER_THREADVIEW_GROUP_MEMBERS";
        if (c0x0 != null) {
            int iOrdinal = c1cq.ordinal();
            if (iOrdinal == 5) {
                String str2 = user.A17;
                C24750yX.A0C(str2);
                DB5.A04(c0x0, str2);
                Context context = db5.A00;
                C24750yX.A0B(context);
                dau.A07(context, c2kn, c2ko, fbUserSession, null, new C28179DPd(view, db5, 0), user, str, z);
                return;
            }
            if (iOrdinal == 3) {
                String str3 = user.A17;
                C24750yX.A0C(str3);
                DB5.A04(c0x0, str3);
                dau.A08(c0x0, pj5, c2kn, c2ko, fbUserSession, null, new C28179DPd(view, db5, 1), user, null, z);
                return;
            }
            if (iOrdinal == 4) {
                Context context2 = db5.A00;
                C24750yX.A0B(context2);
                dau.A06(context2, c2kn, c2ko, fbUserSession, null, new C28179DPd(view, db5, 2), user, str, z);
            }
        }
    }
}
