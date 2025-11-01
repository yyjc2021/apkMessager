package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Isb */
/* loaded from: classes8.dex */
public final class C39647Isb extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "EditLauncherFragment";
    public C39012Iek A00;
    public ImagineGeneratedMedia A01;
    public JTa A02;
    public Function1 A03;
    public Function1 A04;
    public Function1 A05;
    public final C41689Jlq A06;
    public final String A07 = __redex_internal_original_name;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C09a A0F;

    public C39647Isb() {
        C09a c09aA00 = C09a.A00();
        C24750yX.A0C(c09aA00);
        this.A0F = c09aA00;
        C43758Kkg c43758KkgA01 = C43758Kkg.A01(this, 26);
        Integer num = C0RG.A0C;
        this.A0C = C43758Kkg.A00(num, c43758KkgA01, 30);
        this.A09 = C43758Kkg.A00(num, C43758Kkg.A01(this, 22), 31);
        this.A08 = C43758Kkg.A00(num, C43758Kkg.A01(this, 21), 32);
        this.A0A = C43758Kkg.A00(num, C43758Kkg.A01(this, 23), 33);
        this.A06 = new C41689Jlq(LifecycleOwnerKt.getLifecycleScope(this));
        this.A0B = C43758Kkg.A00(num, C43758Kkg.A01(this, 24), 34);
        this.A0D = C43758Kkg.A00(num, C43758Kkg.A01(this, 27), 35);
        this.A0E = C43758Kkg.A00(num, C43758Kkg.A01(this, 29), 36);
    }

    public static final C41775JnL A02(C39647Isb c39647Isb) {
        int i;
        Context contextRequireContext = c39647Isb.requireContext();
        C0K4 c0k4 = c39647Isb.A0C;
        if (AbstractC36435HSq.A1C(c0k4).A09 == C0RG.A00) {
            i = 2132026469;
        } else if (AbstractC36435HSq.A1C(c0k4).A09 == C0RG.A0C) {
            i = 2132026492;
        } else if (AbstractC36435HSq.A1C(c0k4).A09 == C0RG.A01) {
            i = 2132026480;
        } else {
            if (AbstractC36435HSq.A1C(c0k4).A09 != C0RG.A0N) {
                throw AnonymousClass001.A0L("Unexpected action button");
            }
            i = 2132026486;
        }
        String strA0t = C18N.A0t(contextRequireContext, i);
        Integer num = C0RG.A01;
        C36628Had c36628HadA00 = C36628Had.A00(c39647Isb, 35);
        return new C41775JnL(null, EnumC40033Iyx.A2O, EnumC40033Iyx.A2G, EnumC40028Iys.A0P, strA0t, num, strA0t, c36628HadA00, true);
    }

    @NeverInline
    public static final void A03(C39647Isb c39647Isb, Function1 function1) {
        View view = c39647Isb.mView;
        if (view != null) {
            new C40846JUy().A00(null, view, function1);
        }
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1633498489);
        super.onDestroy();
        if (this.A00 != null) {
            Context context = getContext();
            if (context != null) {
                context.unregisterReceiver(this.A00);
            }
            this.A00 = null;
        }
        C0DX.A08(-890484904, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (this.A00 == null) {
            this.A00 = new C39012Iek(new C43346Kdu(this, 12));
            C23940wd.A04(getContext(), this.A00);
        }
        KKK kkkA0D = A0D();
        if (kkkA0D != null) {
            this.A02 = new JTa(kkkA0D);
            C43335Kdc.A04(this, LifecycleOwnerKt.getLifecycleScope(this), 13);
        }
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39617Is7.class);
        A0G(AbstractC36435HSq.A1E(this.A0A));
        C43335Kdc.A04(this, LifecycleOwnerKt.getLifecycleScope(this), 12);
    }
}
