package p000X;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IrI */
/* loaded from: classes8.dex */
public final class C39568IrI extends AbstractC39634IsO {
    public static final String __redex_internal_original_name = "FeedbackBadResultsLauncherFragment";
    public Function0 A00;
    public InterfaceC44565Kyl A01;
    public final C0K4 A02;
    public final C0K4 A03;

    public C39568IrI() {
        C43761Kkj c43761Kkj = new C43761Kkj(this, 16);
        Integer num = C0RG.A0C;
        this.A03 = C43761Kkj.A01(num, c43761Kkj, 17);
        this.A02 = C43761Kkj.A01(num, new C43761Kkj(this, 15), 18);
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        KKK kkkA0D;
        int iA02 = C0DX.A02(137715524);
        super.onDestroy();
        InterfaceC44565Kyl interfaceC44565Kyl = this.A01;
        if (interfaceC44565Kyl != null && (kkkA0D = A0D()) != null) {
            kkkA0D.Cpk(interfaceC44565Kyl);
        }
        C0DX.A08(-745280774, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39619Is9.class);
        KKK kkkA0D = A0D();
        if (kkkA0D != null) {
            C36944Hfu c36944Hfu = new C36944Hfu(view, 3);
            this.A01 = c36944Hfu;
            kkkA0D.A7y(c36944Hfu);
        }
    }
}
