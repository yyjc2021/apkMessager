package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6qE */
/* loaded from: classes4.dex */
public final class C145216qE {
    public final C0M4 A00 = new C271918d(49373);

    public LithoView A00(final InterfaceC163847l9 interfaceC163847l9) {
        return ((C145246qI) this.A00.get()).A05(new InterfaceC163857lA() { // from class: X.6rH
            @Override // p000X.InterfaceC163857lA
            public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                return interfaceC163847l9.Cpl(c41681s6, obj);
            }

            @Override // p000X.InterfaceC163857lA
            public /* bridge */ /* synthetic */ C1GB Cq1(C41681s6 c41681s6, Object obj) {
                return interfaceC163847l9.Cq0(c41681s6);
            }
        });
    }

    @NeverInline
    public void A01() {
        ((C145246qI) this.A00.get()).A08();
    }

    public void A02() {
        ((C145246qI) this.A00.get()).A0B(null);
    }

    public void A03(Context context, LifecycleOwner lifecycleOwner, C41681s6 c41681s6, LoggingConfiguration loggingConfiguration, C4N1 c4n1) {
        ((C145246qI) this.A00.get()).A09(context, lifecycleOwner, c41681s6, loggingConfiguration, c4n1);
    }

    public void A04(FbFragmentActivity fbFragmentActivity, LoggingConfiguration loggingConfiguration, C4N1 c4n1) {
        C145246qI c145246qI = (C145246qI) this.A00.get();
        C145286qN c145286qN = (C145286qN) AbstractC272018e.A05(49374);
        fbFragmentActivity.getIntent().getExtras();
        C145246qI.A02(fbFragmentActivity, null, loggingConfiguration, c145286qN, c4n1, c145246qI, null);
        fbFragmentActivity.A5G(c145246qI.A03.A09);
        fbFragmentActivity.A5G(c145246qI.A0C);
    }

    public void A05(C62082rd c62082rd, LoggingConfiguration loggingConfiguration, C4N1 c4n1) {
        ((C145246qI) this.A00.get()).A0A(c62082rd, loggingConfiguration, c4n1, null);
    }
}
