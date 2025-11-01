package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import redex.C$StoreFenceHelper;

/* renamed from: X.DSj */
/* loaded from: classes6.dex */
public final class C28263DSj implements InterfaceC22008Ae5 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ Doc A01;
    public final /* synthetic */ C21440AMu A02;
    public final /* synthetic */ boolean A03;

    public C28263DSj(FbUserSession fbUserSession, Doc doc, C21440AMu c21440AMu, boolean z) {
        this.A03 = z;
        this.A01 = doc;
        this.A02 = c21440AMu;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC22008Ae5
    public final void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
        C24750yX.A0G(c41681s6, 0);
        boolean z = this.A03;
        if (z || this.A01.A00 != 3) {
            Context contextA00 = C41681s6.A00(c41681s6);
            C48654NEs c48654NEs = new C48654NEs();
            c48654NEs.A00 = contextA00;
            c48654NEs.A01 = C273318u.A00(67727);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c48654NEs.A02(this.A00, this.A01, null, z);
            return;
        }
        C21440AMu c21440AMu = this.A02;
        FbUserSession fbUserSession = this.A00;
        Context contextA002 = C41681s6.A00(c41681s6);
        MigColorScheme migColorScheme = c21440AMu.A00;
        AbstractC272018e.A05(68401);
        C273418w c273418wA00 = C273318u.A00(66261);
        C24750yX.A0I(contextA002, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(contextA002, migColorScheme);
        AbstractC22354AkF.A12(contextA002, c23061AwO, 2132025053);
        AbstractC22354AkF.A11(contextA002, c23061AwO, 2132025052);
        c23061AwO.A0G(DDD.A00, contextA002.getString(2132021612));
        c23061AwO.A0E(new DBX(12, contextA002, fbUserSession, c273418wA00), contextA002.getString(2132024630));
        c23061AwO.A03();
    }
}
