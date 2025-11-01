package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1tY */
/* loaded from: classes2.dex */
public final class C42351tY {
    public final List A00;

    public C42351tY() {
        List listSingletonList = Collections.singletonList(C273318u.A00(67446).A00.get());
        C24750yX.A0C(listSingletonList);
        this.A00 = listSingletonList;
    }

    public final void A00(FbUserSession fbUserSession, C33951d4 c33951d4) {
        if (C18N.A1X(C1CO.A05(fbUserSession), 72340344619930379L)) {
            for (C1tZ c1tZ : this.A00) {
                if (c33951d4 == null) {
                    ((AbstractC90794Lp) C273418w.A0D(c1tZ.A02)).A0L(c1tZ.A05);
                    c1tZ.A00 = null;
                } else {
                    c1tZ.A00 = c33951d4;
                    ((AbstractC90794Lp) C273418w.A0D(c1tZ.A02)).A0K(c1tZ.A05);
                }
            }
        }
    }
}
