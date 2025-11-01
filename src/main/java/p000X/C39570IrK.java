package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IrK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39570IrK extends AbstractC39634IsO {
    public static final String __redex_internal_original_name = "CanvasLauncherFragment";
    public C39012Iek A00;
    public Function0 A01;
    public Function0 A02;
    public Function1 A03;
    public Function1 A04;
    public InterfaceC44565Kyl A05;
    public final C41689Jlq A06;
    public final String A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C09a A0B;

    public C39570IrK() {
        C43576Khh c43576Khh = C43576Khh.A00;
        Integer num = C0RG.A0C;
        this.A08 = C43747KkV.A00(num, c43576Khh, 2);
        this.A0A = C43747KkV.A00(num, new C43747KkV(this, 1), 3);
        this.A07 = __redex_internal_original_name;
        this.A06 = new C41689Jlq(LifecycleOwnerKt.getLifecycleScope(this));
        this.A09 = C43747KkV.A00(num, new C43749KkX(this, 49), 4);
        C09a c09aA00 = C09a.A00();
        C24750yX.A0C(c09aA00);
        this.A0B = c09aA00;
    }

    @NeverInline
    public static final void A02(C39570IrK c39570IrK, Function1 function1) {
        View view = c39570IrK.mView;
        if (view != null) {
            new C40846JUy().A00(null, view, function1);
        }
    }

    @Override // p000X.AbstractC39634IsO, p000X.AbstractC39424Ioo
    public void A0H(Function0 function0) {
        if (isAdded()) {
            super.A0H(C43751KkZ.A00(function0, this, 34));
        }
    }

    public final void A0J() {
        if (AbstractC36435HSq.A19(this.A0A).A0P) {
            A0I(null);
        } else {
            A0H(null);
        }
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        KKK kkkA0D;
        int iA02 = C0DX.A02(-337549212);
        super.onDestroy();
        if (this.A00 != null) {
            Context context = getContext();
            if (context != null) {
                context.unregisterReceiver(this.A00);
            }
            this.A00 = null;
        }
        InterfaceC44565Kyl interfaceC44565Kyl = this.A05;
        if (interfaceC44565Kyl != null && (kkkA0D = A0D()) != null) {
            kkkA0D.Cpk(interfaceC44565Kyl);
        }
        C0DX.A08(-2029896505, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        KKK kkkA0D = A0D();
        if (kkkA0D != null) {
            kkkA0D.A7y((C42884KPg) this.A08.getValue());
        }
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39626IsG.class);
        C43334Kdb.A04(this, LifecycleOwnerKt.getLifecycleScope(this), 32);
        if (this.A00 == null) {
            this.A00 = new C39012Iek(new C43346Kdu(this, 2));
            C23940wd.A04(getContext(), this.A00);
        }
        ((C41789Jna) this.A09.getValue()).A02();
        KKK kkkA0D2 = A0D();
        if (kkkA0D2 != null) {
            C42883KPf c42883KPf = new C42883KPf(view, this);
            this.A05 = c42883KPf;
            kkkA0D2.A7y(c42883KPf);
        }
    }
}
