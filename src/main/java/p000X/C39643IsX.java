package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* renamed from: X.IsX */
/* loaded from: classes8.dex */
public final class C39643IsX extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "MEmuLauncherFragment";
    public Function1 A00;
    public boolean A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;

    public C39643IsX() {
        C43761Kkj c43761Kkj = new C43761Kkj(this, 34);
        Integer num = C0RG.A0C;
        this.A04 = C43761Kkj.A01(num, c43761Kkj, 41);
        this.A0A = C43761Kkj.A01(num, new C43761Kkj(this, 40), 42);
        this.A07 = C43761Kkj.A01(num, new C43761Kkj(this, 37), 43);
        this.A03 = C43761Kkj.A01(num, C43615KiL.A00, 44);
        this.A09 = C43761Kkj.A01(num, new C43761Kkj(this, 39), 45);
        this.A02 = C43761Kkj.A01(num, new C43761Kkj(this, 33), 46);
        this.A05 = C43761Kkj.A01(num, new C43761Kkj(this, 35), 47);
        this.A06 = C43761Kkj.A01(num, new C43761Kkj(this, 36), 48);
        C43746KkU c43746KkUA00 = C43746KkU.A00(this, 3);
        C0K4 c0k4A00 = AnonymousClass016.A00(num, C43746KkU.A00(C43746KkU.A00(this, 0), 1));
        this.A0B = AbstractC22352AkD.A0C(C43746KkU.A00(c0k4A00, 2), c43746KkUA00, C43752Kka.A00(null, c0k4A00, 9), AbstractC93734aB.A1G(AbstractC37452Hqt.class));
        this.A08 = C43761Kkj.A01(num, new C43761Kkj(this, 38), 49);
    }

    public static final void A02(C39643IsX c39643IsX) {
        if (!AbstractC36439HSu.A0l(c39643IsX.A0A).A0E) {
            c39643IsX.A0H(null);
        } else {
            c39643IsX.A0G(AbstractC36435HSq.A1E(((AbstractC39424Ioo) c39643IsX).A02));
            c39643IsX.A0I(C43924KnY.A00);
        }
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        Function1 function1;
        int iA02 = C0DX.A02(2017156139);
        super.onDestroy();
        if (!this.A01 && (function1 = this.A00) != null) {
            function1.invoke(new C39594Irk(null));
        }
        C0K4 c0k4 = this.A0B;
        AbstractC36435HSq.A1B(c0k4).A06();
        AbstractC37452Hqt abstractC37452HqtA1B = AbstractC36435HSq.A1B(c0k4);
        EnumC40068Izi enumC40068Izi = abstractC37452HqtA1B instanceof C39563Ir4 ? ((C39563Ir4) abstractC37452HqtA1B).A02 : ((C39562Ir3) abstractC37452HqtA1B).A02;
        if (enumC40068Izi != null) {
            C41916Jrg c41916Jrg = (C41916Jrg) this.A07.getValue();
            AbstractC37452Hqt abstractC37452HqtA1B2 = AbstractC36435HSq.A1B(c0k4);
            C41916Jrg.A00(EnumC40075Izp.A0F, null, null, enumC40068Izi, null, null, null, c41916Jrg, null, null, null, null, null, abstractC37452HqtA1B2 instanceof C39563Ir4 ? ((C39563Ir4) abstractC37452HqtA1B2).A0P : ((C39562Ir3) abstractC37452HqtA1B2).A0Q);
        }
        this.A01 = false;
        C0DX.A08(-205762800, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws JSONException {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C0K4 c0k4 = this.A0A;
        if (AbstractC36439HSu.A0l(c0k4).A03 != C0RG.A0C) {
            C41916Jrg.A02(EnumC40075Izp.A0g, (C41916Jrg) this.A07.getValue());
        }
        AbstractC36435HSq.A1B(this.A0B).A07(AbstractC36439HSu.A0l(c0k4));
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        AbstractC75223cg abstractC75223cg = AbstractC42631u1.A00;
        C43335Kdc.A03(this, abstractC75223cg, lifecycleScope, 21);
        C43335Kdc.A03(this, abstractC75223cg, LifecycleOwnerKt.getLifecycleScope(this), 22);
        C43335Kdc.A03(this, abstractC75223cg, LifecycleOwnerKt.getLifecycleScope(this), 23);
    }
}
