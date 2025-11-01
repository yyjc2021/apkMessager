package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p000X.C0YF;
import p000X.C101804pE;
import p000X.C101914pP;
import p000X.C101934pR;
import p000X.C101944pS;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class WorkManagerInitializer implements C0YF {
    static {
        C101804pE.A00("WrkMgrInitializer");
    }

    @Override // p000X.C0YF
    public /* bridge */ /* synthetic */ Object create(Context context) {
        C101804pE.A01();
        C101944pS c101944pS = new C101944pS(new C101934pR());
        C24750yX.A0G(context, 0);
        C101914pP.A01(context, c101944pS);
        C101914pP c101914pPA00 = C101914pP.A00(context);
        C24750yX.A0C(c101914pPA00);
        return c101914pPA00;
    }

    @Override // p000X.C0YF
    public List dependencies() {
        return Collections.emptyList();
    }
}
