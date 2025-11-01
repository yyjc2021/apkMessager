package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.editing.DoodleControlsLayout;

/* loaded from: classes8.dex */
public final class IZH extends AbstractC41979JtA {
    public FbUserSession A00;
    public C0M4 A01;
    public C6HZ A02;
    public JZM A03;
    public C43961wV A04;

    public static void A00(IZH izh, C6HZ c6hz) {
        View viewA01;
        AnonymousClass066.A00(izh.A03);
        boolean zA0R = izh.A0R(c6hz, izh.A03);
        C43961wV c43961wV = izh.A04;
        if (zA0R) {
            ((DoodleControlsLayout) c43961wV.A01()).A0V();
            boolean z = izh.A03.A02;
            viewA01 = c43961wV.A01();
            if (z) {
                ((DoodleControlsLayout) viewA01).A07.A01();
                return;
            }
        } else {
            if (!c43961wV.A05()) {
                return;
            }
            ((DoodleControlsLayout) c43961wV.A01()).A0U();
            viewA01 = c43961wV.A01();
        }
        ((DoodleControlsLayout) viewA01).A07.A00();
    }

    @Override // p000X.AbstractC41979JtA
    public void A09() {
        A00(this, this.A02);
    }

    @Override // p000X.AbstractC41979JtA
    public void A0C() {
        A00(this, this.A02);
    }
}
