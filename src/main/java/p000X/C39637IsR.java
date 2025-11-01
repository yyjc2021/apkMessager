package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;

/* renamed from: X.IsR */
/* loaded from: classes8.dex */
public final class C39637IsR extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "AiPlannerFragment";
    public final String A00 = __redex_internal_original_name;
    public final C0K4 A01;

    public C39637IsR() {
        C43759Kkh c43759KkhA01 = C43759Kkh.A01(this, 8);
        C0K4 c0k4A00 = C43759Kkh.A00(C0RG.A0C, C43759Kkh.A01(this, 9), 10);
        this.A01 = AbstractC22352AkD.A0C(C43759Kkh.A01(c0k4A00, 11), c43759KkhA01, HUP.A00(null, c0k4A00, 47), AbstractC93734aB.A1G(AbstractC37458Hr3.class));
    }

    public final C42023Ju0 A0J() {
        String string;
        Resources resources;
        C42023Ju0 c42023Ju0A1E = AbstractC36435HSq.A1E(((AbstractC39424Ioo) this).A02);
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null || (string = resources.getString(2132026679)) == null) {
            string = "";
        }
        return C42023Ju0.A00(null, null, c42023Ju0A1E, null, null, string, null, 16252902, 0L, true, false, false, true);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39606Irw.class);
        A0G(A0J());
    }
}
