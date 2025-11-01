package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Cwi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27526Cwi {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02 = AbstractC22354AkF.A0P();

    public AbstractC27526Cwi(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 99695);
    }

    public boolean A00(Context context, CJB cjb, CLO clo) {
        C24750yX.A0G(cjb, 2);
        AbstractC27649CzK abstractC27649CzKA00 = ((CWO) C273418w.A0D(this.A01)).A00(clo);
        return abstractC27649CzKA00 != null && cjb == abstractC27649CzKA00.A02;
    }
}
