package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GKs */
/* loaded from: classes7.dex */
public final class C34378GKs {
    public int A01;
    public final C273418w A02 = AbstractC165607oQ.A0L();
    public int A00 = -1;

    public static final void A00(C34378GKs c34378GKs) {
        C273418w.A0C(c34378GKs.A02).markerEnd(628364651, c34378GKs.A00, (short) 4);
        c34378GKs.A00 = -1;
        c34378GKs.A01 = 0;
    }

    public final void A01(FbUserSession fbUserSession, String str) {
        C24750yX.A0I(fbUserSession, str);
        C273418w.A0C(this.A02).markerAnnotate(628364651, this.A00, AbstractC36434HSp.A00(425), str);
        C273418w.A0C(this.A02).markerEnd(628364651, this.A00, (short) 3);
        this.A00 = -1;
        this.A01 = 0;
    }

    public final void A02(String str) {
        C24750yX.A0G(str, 1);
        if (this.A00 != str.hashCode()) {
            A00(this);
        } else {
            C273418w.A0C(this.A02).markerPoint(628364651, this.A00, "local_fetch_start");
            C273418w.A0C(this.A02).markerPoint(628364651, this.A00, AbstractC10760Rg.A0Z(AbstractC10760Rg.A0V("remote_fetch_bundle_", this.A01), "_start"));
        }
    }
}
