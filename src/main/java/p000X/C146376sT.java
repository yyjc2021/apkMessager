package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6sT */
/* loaded from: classes4.dex */
public final class C146376sT {
    public boolean A00;
    public final FbUserSession A01;
    public final C4EB A02;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A03 = C273518x.A00(98397);
    public final List A06 = new ArrayList();

    public C146376sT(Context context) {
        this.A04 = C27791Ba.A00(context, 65619);
        C273418w c273418wA01 = C273318u.A01(context, 65552);
        this.A05 = c273418wA01;
        FbUserSession fbUserSession = C19p.A07;
        this.A01 = C1BN.A06((InterfaceC90234Iy) c273418wA01.A00.get());
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) this.A04.A00.get()));
        c1Dq.A05(new C187628sF(this, 7), "com.facebook.zero.ZERO_RATING_STATE_CHANGED");
        this.A02 = c1Dq.A02();
        this.A00 = A02();
    }

    public static final void A00(C146376sT c146376sT) {
        if (c146376sT.A00 != c146376sT.A02()) {
            c146376sT.A00 = c146376sT.A02();
            Iterator it = c146376sT.A06.iterator();
            while (it.hasNext()) {
                ((InterfaceC163257k9) it.next()).C0e(c146376sT.A02());
            }
        }
    }

    public void A01(InterfaceC163257k9 interfaceC163257k9) {
        C24750yX.A0G(interfaceC163257k9, 0);
        this.A06.add(interfaceC163257k9);
        C4EB c4eb = this.A02;
        if (c4eb.BaV()) {
            return;
        }
        c4eb.Cm1();
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06((InterfaceC90234Iy) this.A05.A00.get());
        A00(this);
    }

    public boolean A02() {
        C0M4 c0m4 = this.A03.A00;
        return ((AbstractC90794Lp) c0m4.get()).A0R() || ((AbstractC90794Lp) c0m4.get()).A0T();
    }
}
