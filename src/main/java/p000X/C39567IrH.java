package p000X;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IrH */
/* loaded from: classes8.dex */
public final class C39567IrH extends AbstractC39634IsO {
    public static final String __redex_internal_original_name = "ImagineVideoLauncherFragment";
    public Function1 A00;
    public final C0K4 A01;
    public final C0K4 A02;

    public C39567IrH() {
        C43760Kki c43760KkiA01 = C43760Kki.A01(this, 10);
        Integer num = C0RG.A0C;
        this.A01 = C43760Kki.A00(num, c43760KkiA01, 12);
        this.A02 = C43760Kki.A00(num, C43760Kki.A01(this, 11), 13);
        this.A00 = C43940Kno.A00;
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39632IsM.class);
        KKK kkkA0D = A0D();
        if (kkkA0D != null) {
            kkkA0D.A7y(new C36944Hfu(view, 4));
        }
    }
}
