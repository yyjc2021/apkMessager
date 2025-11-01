package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.GuY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35571GuY implements UBW {
    public GLB A00;
    public EVd A01;
    public C34664GdI A02;
    public A2L A03;
    public C48332Ba A04;

    @Override // p000X.UBW
    public void onClick(View view) {
        String str = this.A00.A02;
        if (str == null || str.length() == 0) {
            return;
        }
        User userA0f = ECI.A0f(this.A04, str);
        if (userA0f == null) {
            C18960nH.A0G("BlockPeopleV2ListClickItemListener", "user is null when blocking/unblocking from blocked people list");
            return;
        }
        EVd eVd = this.A01;
        C35601Gvc c35601Gvc = new C35601Gvc(this, 1);
        C35600Gvb c35600Gvb = new C35600Gvb(this, 4);
        C34424GQq c34424GQq = (C34424GQq) AbstractC165617oR.A0l(eVd, 99573);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC165617oR.A0l(eVd, 65552));
        FNA fna = FNA.A04;
        EnumC32502FMu enumC32502FMu = EnumC32502FMu.A02;
        C0X0 c0x0 = eVd.mFragmentManager;
        C24750yX.A0C(c0x0);
        C24750yX.A0G(fbUserSessionA08, 0);
        C2BR c2br = (C2BR) AbstractC93744aC.A0f(c34424GQq.A01, 66826);
        Context context = c34424GQq.A00;
        UserKey userKey = userA0f.A0n;
        C24750yX.A0C(userKey);
        c2br.A00(context, fbUserSessionA08, userKey).A02(new C35090GkQ(c0x0, fbUserSessionA08, fna, enumC32502FMu, c35600Gvb, c34424GQq, c35601Gvc, userA0f));
    }
}
