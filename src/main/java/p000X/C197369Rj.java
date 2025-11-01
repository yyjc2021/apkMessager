package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Rj */
/* loaded from: classes5.dex */
public final class C197369Rj extends AbstractC191338zW {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C188518uc A0C;
    public InterfaceC78183kB A0D;
    public UserKey A0E;

    public static final void A00(C197369Rj c197369Rj, AbstractC186988qx abstractC186988qx) {
        CallModel callModelA01 = AbstractC186988qx.A01(abstractC186988qx);
        if (callModelA01 != null) {
            c197369Rj.A0d(C18N.A0a(callModelA01.selfParticipant.userId));
        }
        boolean zA1X = AbstractC165637oT.A1X(c197369Rj.A05);
        Context context = c197369Rj.A01;
        Resources resources = context.getResources();
        int i = C01882._name_removed__res_0x7f190030;
        if (zA1X) {
            i = C01882._name_removed__res_0x7f190038;
        }
        int dimensionPixelSize = resources.getDimensionPixelSize(i);
        String strA0k = AbstractC93744aC.A0k(context.getResources(), C8J0.A00(c197369Rj.A03) ? 2132032365 : 2132032364);
        boolean zA1X2 = AbstractC165637oT.A1X(c197369Rj.A05);
        C273418w.A0G(c197369Rj.A07);
        boolean z = !AbstractC165637oT.A1X(c197369Rj.A05);
        boolean z2 = true;
        if ((!AbstractC165627oS.A0k(c197369Rj.A04).D9H() || AbstractC165637oT.A0a(c197369Rj.A04).A02 != 1) && AbstractC165637oT.A0a(c197369Rj.A04).A02 != 0) {
            z2 = false;
        }
        int i2 = c197369Rj.A00;
        boolean z3 = (i2 == 3 || i2 == 0) ? false : true;
        InterfaceC78183kB interfaceC78183kB = c197369Rj.A0D;
        C21224ADf c21224ADf = new C21224ADf();
        c21224ADf.A04 = z3;
        c21224ADf.A03 = strA0k;
        c21224ADf.A01 = dimensionPixelSize;
        c21224ADf.A00 = 1.3f;
        c21224ADf.A05 = z2;
        c21224ADf.A06 = zA1X2;
        c21224ADf.A07 = true;
        c21224ADf.A08 = z;
        c21224ADf.A02 = interfaceC78183kB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c197369Rj.A0a(c21224ADf);
    }

    public final void A0d(UserKey userKey) {
        if (userKey.equals(this.A0E)) {
            return;
        }
        this.A0E = userKey;
        SettableFuture settableFutureA02 = ((C8BU) C273418w.A0D(this.A08)).A02(this.A02, userKey);
        C273418w.A0J(this.A0B, new C191138zB(this, 8), settableFutureA02);
    }
}
