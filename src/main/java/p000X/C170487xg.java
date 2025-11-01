package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170487xg implements InterfaceC22079AfF {
    @Override // p000X.InterfaceC22079AfF
    public void D9Q(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, EnumC170457xd enumC170457xd, int i, long j) {
        C18P.A1J(fbUserSession, threadKey);
        C24750yX.A0G(enumC170457xd, 6);
        C29120DnT c29120DnT = new C29120DnT(i, 0, j, this, c0x0, threadKey, enumC170457xd);
        ((C166767qn) C1C7.A05(fbUserSession, 68006)).A02(context, c0x0, enumC170457xd.entryPoint, EnumC25928CKa.A02, threadKey, enumC170457xd.sharingFeature, c29120DnT, new AXL(c0x0, fbUserSession, C273318u.A01(context, 82658), threadKey, enumC170457xd, c29120DnT), false);
    }
}
