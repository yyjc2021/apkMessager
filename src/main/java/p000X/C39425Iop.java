package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.dsp.core.ColorData;
import com.facebook.litho.LithoView;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Iop, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39425Iop extends AbstractC37438Hqe {
    public static final String __redex_internal_original_name = "TaskManagementFragment";
    public boolean A00;
    public final C0K4 A01;

    public C39425Iop() {
        C43745KkT c43745KkTA00 = C43745KkT.A00(this, 18);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C43745KkT.A00(C43745KkT.A00(this, 14), 15));
        this.A01 = AbstractC22352AkD.A0C(C43745KkT.A00(c0k4A00, 16), c43745KkTA00, C43763Kkl.A00(null, c0k4A00, 21), AbstractC93734aB.A1G(TaskViewModel.class));
    }

    public static final KL5 A01(C39425Iop c39425Iop) {
        if (c39425Iop.A08() instanceof KL5) {
            InterfaceC44164Ks8 interfaceC44164Ks8A08 = c39425Iop.A08();
            C24750yX.A0K(interfaceC44164Ks8A08, "null cannot be cast to non-null type com.meta.metaai.shared.litho.ui.bottomsheet.MetaAiContainer");
            return (KL5) interfaceC44164Ks8A08;
        }
        InterfaceC44164Ks8 interfaceC44164Ks8A082 = c39425Iop.A08();
        if (interfaceC44164Ks8A082 != null) {
            return new KL5(interfaceC44164Ks8A082);
        }
        throw AnonymousClass001.A0O();
    }

    public static final void A02(C39425Iop c39425Iop, Integer num, boolean z) {
        C39671Isz c39671IszA00 = KL3.A00(c39425Iop);
        C0K4 c0k4 = c39425Iop.A01;
        TaskViewModel.A07((TaskViewModel) c0k4.getValue(), num);
        C40982JaC c40982JaC = c39671IszA00.A02;
        C39673It1 c39673It1 = C39673It1.A00;
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0V;
        Integer num2 = C0RG.A00;
        String string = c39425Iop.requireContext().getString(z ? 2132026421 : 2132026383);
        JZR jzr = ((TaskViewModel) c0k4.getValue()).A04.A02.A03;
        C18O.A1M(c39673It1, 2, num2);
        C24750yX.A0G(jzr, 11);
        C41779JnP c41779JnP = new C41779JnP();
        c41779JnP.A00 = 100.0f;
        c41779JnP.A02 = c39673It1;
        c41779JnP.A0A = false;
        c41779JnP.A04 = num2;
        c41779JnP.A01 = enumC40032Iyw;
        c41779JnP.A05 = string;
        c41779JnP.A07 = z;
        c41779JnP.A06 = true;
        c41779JnP.A09 = true;
        c41779JnP.A08 = false;
        c41779JnP.A03 = jzr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str = c40982JaC.A04;
        String str2 = c40982JaC.A03;
        String str3 = c40982JaC.A0B;
        String str4 = c40982JaC.A09;
        boolean z2 = c40982JaC.A0E;
        String str5 = c40982JaC.A06;
        String str6 = c40982JaC.A05;
        String str7 = c40982JaC.A08;
        String str8 = c40982JaC.A0A;
        boolean z3 = c40982JaC.A0H;
        boolean z4 = c40982JaC.A0F;
        CKR ckr = c40982JaC.A01;
        MetaAILoggingParams metaAILoggingParams = c40982JaC.A00;
        Function1 function1 = c40982JaC.A0D;
        Function0 function0 = c40982JaC.A0C;
        boolean z5 = c40982JaC.A0I;
        String str9 = c40982JaC.A07;
        boolean z6 = c40982JaC.A0G;
        C24750yX.A0G(str, 0);
        C18O.A1P(str2, 1, str7);
        AbstractC22357AkI.A1Q(ckr, 12, metaAILoggingParams);
        C40982JaC c40982JaC2 = new C40982JaC();
        c40982JaC2.A04 = str;
        c40982JaC2.A03 = str2;
        c40982JaC2.A0B = str3;
        c40982JaC2.A09 = str4;
        c40982JaC2.A0E = z2;
        c40982JaC2.A06 = str5;
        c40982JaC2.A05 = str6;
        c40982JaC2.A08 = str7;
        c40982JaC2.A0A = str8;
        c40982JaC2.A02 = c41779JnP;
        c40982JaC2.A0H = z3;
        c40982JaC2.A0F = z4;
        c40982JaC2.A01 = ckr;
        c40982JaC2.A00 = metaAILoggingParams;
        c40982JaC2.A0D = function1;
        c40982JaC2.A0C = function0;
        c40982JaC2.A0I = z5;
        c40982JaC2.A07 = str9;
        c40982JaC2.A0G = z6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context contextRequireContext = c39425Iop.requireContext();
        AnonymousClass473 anonymousClass473A09 = c39425Iop.A09();
        LE0 le0 = LE0.A00;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
        ColorData colorDataA00 = AbstractC40517JHk.A00(c39425Iop.requireContext(), EnumC40033Iyx.A1i);
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        LFq lFq = LG4.A0b;
        AbstractC47449MiJ.A00(contextRequireContext, AbstractC44828L7k.A01(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, LEA.A03, LG4.A0a, lFq, le0, enumC39955Ixc, null, null, false, true), new KL3(new C39671Isz(c39671IszA00.A00, c39671IszA00.A01, c40982JaC2), ((KL3) c39425Iop.A07()).A01), anonymousClass473A09, C43706Kjo.A00);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1714039924);
        Context contextRequireContext = requireContext();
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        LithoView lithoViewA01 = AbstractC41938Js5.A01(contextRequireContext, this, AbstractC41938Js5.A03(requireContext(), enumC39955Ixc, A01(this), (AnonymousClass473) this.A09.getValue(), C43745KkT.A00(this, 13)), enumC39955Ixc);
        lithoViewA01.setOnClickListener(K05.A00);
        C0DX.A08(-75199152, iA02);
        return lithoViewA01;
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        InterfaceC44496Kxd interfaceC44496Kxd;
        int iA02 = C0DX.A02(475266476);
        if (this.A00) {
            this.A01.getValue();
            TaskViewModel.A0A = null;
            TaskViewModel.A09 = null;
        }
        KL3 kl3 = (KL3) ((InterfaceC30062E6z) this.A08.getValue());
        if (kl3 != null && (interfaceC44496Kxd = kl3.A00.A01) != null) {
            interfaceC44496Kxd.C07("TaskManagementLauncher");
        }
        super.onDestroy();
        C0DX.A08(1446096591, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Object value;
        HT5 ht5A0l;
        ArrayList arrayListA0u;
        C24750yX.A0G(view, 0);
        InterfaceC44496Kxd interfaceC44496Kxd = KL3.A00(this).A01;
        if (interfaceC44496Kxd != null) {
            interfaceC44496Kxd.CeE("TaskManagementLauncher");
        }
        TaskViewModel taskViewModel = (TaskViewModel) this.A01.getValue();
        C0WC c0wc = taskViewModel.A06;
        do {
            value = c0wc.getValue();
            ht5A0l = AbstractC36436HSr.A0l(c0wc);
            arrayListA0u = AnonymousClass001.A0u(10);
            int iA09 = 0;
            do {
                KPI kpi = new KPI();
                kpi.A00 = iA09;
                iA09 = ECK.A09(kpi, arrayListA0u, iA09);
            } while (iA09 < 10);
        } while (!c0wc.AH4(value, HT5.A01(null, null, null, null, new C39685ItD(arrayListA0u), ht5A0l, null, null, 510)));
        C43329KdW.A02(taskViewModel, taskViewModel.A00, 32);
        C43329KdW.A02(this, LifecycleOwnerKt.getLifecycleScope(this), 30);
    }
}
