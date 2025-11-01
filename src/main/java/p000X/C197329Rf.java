package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Rf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197329Rf extends AbstractC191338zW {
    public long A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public ThreadKey A0A;
    public C21077A1o A0B;

    public final C21077A1o A0d(AbstractC90674Kz abstractC90674Kz) {
        C21077A1o c21077A1o = this.A0B;
        if (c21077A1o != null) {
            return c21077A1o;
        }
        ThreadKey threadKey = this.A0A;
        if (threadKey == null) {
            return null;
        }
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        Context context = this.A01;
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A06);
        C137926d9 c137926d9 = new C137926d9(threadKey.A19());
        long j = this.A00;
        AbstractC64482w2 abstractC64482w2 = (AbstractC64482w2) C273418w.A0D(this.A03);
        AbstractC165637oT.A1P(context, fbUserSession, migColorSchemeA0o);
        C21077A1o c21077A1o2 = new C21077A1o();
        c21077A1o2.A01 = context;
        c21077A1o2.A02 = fbUserSession;
        c21077A1o2.A05 = threadKey;
        c21077A1o2.A06 = migColorSchemeA0o;
        c21077A1o2.A09 = c137926d9;
        c21077A1o2.A00 = j;
        c21077A1o2.A08 = abstractC64482w2;
        c21077A1o2.A03 = abstractC90674Kz;
        c21077A1o2.A0B = C187138rF.A00(C0RG.A0C, c21077A1o2, 24);
        c21077A1o2.A0D = AYK.A00;
        c21077A1o2.A0C = AYJ.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c21077A1o2;
        return c21077A1o2;
    }
}
