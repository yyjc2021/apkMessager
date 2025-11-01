package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KHA implements InterfaceC44468KxA {
    public Context A00;
    public Fragment A01;
    public FbUserSession A02;
    public C273418w A03;
    public InterfaceC44356KvJ A04;

    @Override // p000X.InterfaceC44468KxA
    public AbstractC39108Igg ALe() {
        C273418w.A0G(this.A03);
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        Fragment fragment = this.A01;
        InterfaceC44356KvJ interfaceC44356KvJ = this.A04;
        AbstractC165637oT.A1P(fbUserSession, context, interfaceC44356KvJ);
        C39104Igc c39104Igc = new C39104Igc(context);
        c39104Igc.A02 = fbUserSession;
        c39104Igc.A00 = context;
        c39104Igc.A01 = fragment;
        c39104Igc.A04 = interfaceC44356KvJ;
        c39104Igc.A03 = C273318u.A01(context, 98486);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39104Igc;
    }

    @Override // p000X.InterfaceC44468KxA
    public Class B6S() {
        return C39104Igc.class;
    }
}
