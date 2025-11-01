package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.litho.LithoView;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ion, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39423Ion extends AbstractC37438Hqe {
    public static final String __redex_internal_original_name = "TaskFragment";
    public boolean A00;
    public final C0K4 A01;

    public C39423Ion() {
        C43745KkT c43745KkTA00 = C43745KkT.A00(this, 4);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C43745KkT.A00(C43745KkT.A00(this, 0), 1));
        this.A01 = AbstractC22352AkD.A0C(C43745KkT.A00(c0k4A00, 2), c43745KkTA00, C43763Kkl.A00(null, c0k4A00, 19), AbstractC93734aB.A1G(TaskViewModel.class));
    }

    public static final KL5 A01(C39423Ion c39423Ion) {
        if (c39423Ion.A08() instanceof KL5) {
            InterfaceC44164Ks8 interfaceC44164Ks8A08 = c39423Ion.A08();
            C24750yX.A0K(interfaceC44164Ks8A08, "null cannot be cast to non-null type com.meta.metaai.shared.litho.ui.bottomsheet.MetaAiContainer");
            return (KL5) interfaceC44164Ks8A08;
        }
        InterfaceC44164Ks8 interfaceC44164Ks8A082 = c39423Ion.A08();
        if (interfaceC44164Ks8A082 != null) {
            return new KL5(interfaceC44164Ks8A082);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2147431411);
        Context contextRequireContext = requireContext();
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        LithoView lithoViewA01 = AbstractC41938Js5.A01(contextRequireContext, this, AbstractC41938Js5.A03(requireContext(), enumC39955Ixc, A01(this), KL3.A00(this).A00, C43765Kkn.A03(this, 48)), enumC39955Ixc);
        C0DX.A08(-1786958501, iA02);
        return lithoViewA01;
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        InterfaceC44496Kxd interfaceC44496Kxd;
        Object value;
        HT5 ht5;
        int iA02 = C0DX.A02(1288247985);
        if (this.A00) {
            TaskViewModel taskViewModelA0v = AbstractC36437HSs.A0v(this);
            C0WC c0wc = taskViewModelA0v.A06;
            if (((HT5) c0wc.getValue()).A05 instanceof C39685ItD) {
                do {
                    value = c0wc.getValue();
                    J1H j1h = ((HT5) c0wc.getValue()).A05;
                    C41972Jsm c41972Jsm = new C41972Jsm(null, null, C43707Kjp.A00, C43708Kjq.A00);
                    ht5 = new HT5();
                    ht5.A05 = j1h;
                    ht5.A02 = null;
                    ht5.A01 = null;
                    ht5.A07 = null;
                    ht5.A06 = null;
                    ht5.A03 = null;
                    ht5.A04 = null;
                    ht5.A00 = c41972Jsm;
                    ht5.A08 = false;
                } while (!AbstractC36436HSr.A1Z(value, ht5, c0wc));
            } else {
                C22384Akk c22384Akk = taskViewModelA0v.A02;
                C22384Akk.A02(C22384Akk.A00(c22384Akk.A02.A01), EnumC40070Izk.A04, null, c22384Akk);
                TaskViewModel.A0A = null;
                TaskViewModel.A09 = null;
            }
        }
        KL3 kl3 = (KL3) ((InterfaceC30062E6z) this.A08.getValue());
        if (kl3 != null && (interfaceC44496Kxd = kl3.A00.A01) != null) {
            interfaceC44496Kxd.C07("TaskLauncher");
        }
        super.onDestroy();
        C0DX.A08(1781862032, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Object value;
        HT5 ht5A0l;
        C39680It8 c39680It8;
        C24750yX.A0G(view, 0);
        InterfaceC44496Kxd interfaceC44496Kxd = KL3.A00(this).A01;
        if (interfaceC44496Kxd != null) {
            interfaceC44496Kxd.CeE("TaskLauncher");
        }
        if (C39671Isz.A00(this).A07) {
            String str = KL3.A00(this).A02.A0B;
            if (str != null) {
                TaskViewModel taskViewModelA0v = AbstractC36437HSs.A0v(this);
                if (HT5.A00(taskViewModelA0v.A06) == null) {
                    AbstractC42681u7.A02(null, null, new C43311Kcy(taskViewModelA0v, str, null, 12), taskViewModelA0v.A00, 3);
                }
            }
        } else {
            TaskViewModel taskViewModelA0v2 = AbstractC36437HSs.A0v(this);
            String str2 = KL3.A00(this).A02.A0A;
            TaskViewModel.A07(taskViewModelA0v2, null);
            if (str2 == null || str2.length() == 0) {
                C0WC c0wc = taskViewModelA0v2.A06;
                do {
                } while (!c0wc.AH4(c0wc.getValue(), HT5.A01(null, null, C39681It9.A00, null, null, AbstractC36436HSr.A0l(c0wc), null, null, 479)));
                C43329KdW.A02(taskViewModelA0v2, taskViewModelA0v2.A00, 31);
            } else {
                C0WC c0wc2 = taskViewModelA0v2.A06;
                do {
                    value = c0wc2.getValue();
                    ht5A0l = AbstractC36436HSr.A0l(c0wc2);
                    c39680It8 = new C39680It8();
                    c39680It8.A00 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } while (!c0wc2.AH4(value, HT5.A01(null, null, c39680It8, null, null, ht5A0l, null, null, 479)));
            }
        }
        TaskViewModel taskViewModelA0v3 = AbstractC36437HSs.A0v(this);
        boolean z = C39671Isz.A00(this).A07;
        C22384Akk c22384Akk = taskViewModelA0v3.A02;
        C22384Akk.A02(C22384Akk.A00(c22384Akk.A02.A01), EnumC40070Izk.A05, z ? CO1.A06 : CO1.A03, c22384Akk);
        C43329KdW.A02(this, LifecycleOwnerKt.getLifecycleScope(this), 28);
    }
}
