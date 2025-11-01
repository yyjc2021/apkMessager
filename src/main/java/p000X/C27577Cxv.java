package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.Cxv */
/* loaded from: classes6.dex */
public final class C27577Cxv {
    public final C273418w A00 = C273518x.A00(66885);

    public final void A00(FbUserSession fbUserSession, PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA06;
        C6IC c6icA14;
        AbstractC93764aE.A13(fbUserSession, str, playerOrigin);
        C0M4 c0m4 = this.A00.A00;
        C167327sI c167327sIA062 = ((C131276Fw) c0m4.get()).A06(playerOrigin, str);
        if ((c167327sIA062 != null ? c167327sIA062.B6L() : null) == C6IX.A06 || (c167327sIA06 = ((C131276Fw) c0m4.get()).A06(playerOrigin, str)) == null || (c6icA14 = c167327sIA06.A14()) == null) {
            return;
        }
        c6icA14.A0A(new C6IF(EnumC105054wK.A2g));
    }

    public final void A01(FbUserSession fbUserSession, PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA06;
        boolean zA1a = AbstractC22361AkM.A1a(fbUserSession, str, playerOrigin);
        C0M4 c0m4 = this.A00.A00;
        C167327sI c167327sIA062 = ((C131276Fw) c0m4.get()).A06(playerOrigin, str);
        if ((c167327sIA062 != null ? c167327sIA062.B6L() : null) == C6IX.A08 || (c167327sIA06 = ((C131276Fw) c0m4.get()).A06(playerOrigin, str)) == null) {
            return;
        }
        c167327sIA06.A0Z = zA1a;
        C6IC c6icA14 = c167327sIA06.A14();
        if (c6icA14 != null) {
            c6icA14.A0A(new C6JU(EnumC105054wK.A2g, -1));
        }
    }
}
