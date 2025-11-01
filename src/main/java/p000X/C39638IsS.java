package p000X;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IsS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39638IsS extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "NuxLauncherFragment";
    public Function0 A00;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, C43765Kkn.A03(C43765Kkn.A03(this, 38), 39));
    public final C41782JnS A01 = AbstractC33121bL.A05("IMPLEMENTATION").A00;

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-2016527841);
        super.onDestroy();
        Function0 function0 = this.A00;
        if (function0 == null) {
            C24750yX.A0O("onNuxed");
            throw C0RU.createAndThrow();
        }
        function0.invoke();
        C0DX.A08(-383112932, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39628IsI.class);
    }
}
