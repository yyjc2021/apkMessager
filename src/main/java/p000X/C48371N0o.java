package p000X;

import androidx.fragment.app.Fragment;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.N0o */
/* loaded from: classes9.dex */
public final class C48371N0o {
    public AbstractC57294Skh A00;
    public C58563TSr A01;
    public C46883MUi A02;
    public C48701NLn A03;
    public OXA A04;
    public MPX A05;
    public Executor A06;

    public static C48371N0o A00(OXA oxa, MPX mpx, Executor executor) {
        C48371N0o c48371N0o = new C48371N0o();
        c48371N0o.A06 = executor;
        c48371N0o.A02 = null;
        c48371N0o.A00 = null;
        c48371N0o.A01 = null;
        c48371N0o.A04 = oxa;
        c48371N0o.A05 = mpx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48371N0o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01(Fragment fragment) {
        O1X o1x;
        C46883MUi c46883MUi = this.A02;
        if (c46883MUi != null) {
            C06D.A02(fragment);
            Executor executor = this.A06;
            AbstractC57294Skh abstractC57294Skh = this.A00;
            C06D.A02(abstractC57294Skh);
            C48701NLn c48701NLn = new C48701NLn(abstractC57294Skh, fragment, executor);
            this.A03 = c48701NLn;
            C58563TSr c58563TSr = this.A01;
            if (c58563TSr == null) {
                C48701NLn.A00(null, c46883MUi, c48701NLn);
                return;
            } else {
                c48701NLn.A02(c58563TSr, c46883MUi);
                return;
            }
        }
        NNO nnoA02 = C95914eP.A09().A02(fragment);
        MPX mpx = this.A05;
        Executor executor2 = this.A06;
        OXA oxa = this.A04;
        if (executor2 == null || oxa == null) {
            o1x = new O1X();
        } else {
            O1W o1w = new O1W();
            o1w.A01 = executor2;
            o1w.A00 = oxa;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            o1x = o1w;
        }
        NNO.A01(o1x, mpx, nnoA02);
    }
}
