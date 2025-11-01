package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class DEk implements View.OnClickListener {
    public final FbUserSession A00;
    public final /* synthetic */ KCP A01;

    public DEk(FbUserSession fbUserSession, KCP kcp) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = kcp;
        this.A00 = fbUserSession;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        int iA05 = C0DX.A05(-1118635910);
        KCP kcp = this.A01;
        C28210DQi c28210DQi = new C28210DQi(this.A00, kcp, 0);
        C0X0 c0x0 = kcp.A04;
        C32799FcA c32799FcAA00 = AbstractC26520Cet.A00(c0x0);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(kcp.A06);
        C24750yX.A0G(migColorSchemeA0o, 0);
        c32799FcAA00.A04 = migColorSchemeA0o;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Context context = kcp.A02;
        arrayListA0t.add(new C28204DQc(EnumC34131dQ.A7h, kcp, AbstractC93744aC.A0k(context.getResources(), 2132025395), R.id._name_removed__res_0x7f0b12df));
        arrayListA0t.add(new C28204DQc(EnumC34131dQ.A1h, kcp, AbstractC93744aC.A0k(context.getResources(), 2132025396), R.id._name_removed__res_0x7f0b12ef));
        D5Q d5qA00 = D5Q.A00(c32799FcAA00, c28210DQi, C18N.A0d(arrayListA0t));
        kcp.A0E = d5qA00;
        d5qA00.A03();
        c0x0.A0s();
        D5Q d5q = kcp.A0E;
        if (d5q != null) {
            d5q.A02();
        }
        C0DX.A0B(-500145491, iA05);
    }
}
