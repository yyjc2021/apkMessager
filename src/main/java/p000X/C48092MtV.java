package p000X;

import android.content.Context;
import com.facebook.auth.viewercontext.ViewerContext;

/* renamed from: X.MtV */
/* loaded from: classes9.dex */
public final class C48092MtV {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public static final void A00(C99824lL c99824lL, C48092MtV c48092MtV, String str, OXO oxo) {
        ViewerContext viewerContextA0C = AbstractC44813L6s.A0C(c48092MtV.A03);
        if (C24750yX.areEqual(viewerContextA0C, ViewerContext.A01)) {
            C273418w.A06(c48092MtV.A02).DBI("attribution_sdk:GraphQLAttributionEventsClient", AbstractC10760Rg.A0Z("viewer context is null for event ", str));
            oxo.C4d(AbstractC10760Rg.A0Z("viewer context is null for event ", str), null);
            return;
        }
        c99824lL.A00 = viewerContextA0C;
        C1OB c1obA02 = C1O9.A02(AbstractC165627oS.A0L().A06(viewerContextA0C));
        C24750yX.A0F(c1obA02);
        c1obA02.ASc(new C49365Nmp(c48092MtV, str, oxo), new C49378Nn2(c48092MtV, oxo, str, 0), c99824lL, C273418w.A0E(c48092MtV.A01));
    }
}
