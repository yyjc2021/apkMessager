package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes8.dex */
public final class IZC extends AbstractC41979JtA {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public LithoView A04;
    public KDA A05;

    public static C22509Amn A00(final IZC izc, final Boolean bool) {
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(izc.A00);
        C89744Gn c89744Gn = new C89744Gn(new C1GF(c41681s6A0L, new C4AQ() { // from class: X.K9j
            @Override // p000X.C4AQ
            public final C44F Amq() {
                return new C42479K9d(this.A00, bool);
            }
        }), C1GE.A02, null, -1);
        return new C22509Amn(izc.A01, c89744Gn, null, AbstractC22354AkF.A0i(izc.A03), bool.booleanValue());
    }
}
