package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.1bO */
/* loaded from: classes2.dex */
public final class C33151bO {
    public final FbUserSession A00;
    public final C273418w A01;
    public final Context A02;

    public C33151bO(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67554);
    }

    public final boolean A00() {
        Integer numA00 = C33171bQ.A00((C33171bQ) this.A01.A00.get(), true);
        Context context = this.A02;
        C24750yX.A0B(context);
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        return numA00 == C0RG.A01 || (numA00 == C0RG.A0C && AbstractC33231bW.A00(resources));
    }
}
