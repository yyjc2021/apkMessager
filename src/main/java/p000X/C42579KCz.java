package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;

/* renamed from: X.KCz */
/* loaded from: classes8.dex */
public final class C42579KCz implements InterfaceC44445Kwn {
    public Context A00;
    public ViewGroup A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C197179Qq A06;
    public InterfaceC44288Ku9 A07;
    public InterfaceC36407HRh A08;
    public ProgressBar A09;

    public static final ProgressBar A00(C42579KCz c42579KCz) {
        if (c42579KCz.A09 == null) {
            ViewGroup viewGroup = c42579KCz.A01;
            View viewA0C = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0077);
            C24750yX.A0K(viewA0C, "null cannot be cast to non-null type android.widget.ProgressBar");
            ProgressBar progressBar = (ProgressBar) viewA0C;
            c42579KCz.A09 = progressBar;
            viewGroup.addView(progressBar);
        }
        ProgressBar progressBar2 = c42579KCz.A09;
        if (progressBar2 != null) {
            return progressBar2;
        }
        throw AnonymousClass001.A0O();
    }

    public static final void A01(C42579KCz c42579KCz, EffectItem effectItem) {
        if (c42579KCz.A07.Ahb() == EnumC131556Ha.A06) {
            c42579KCz.A08.A95(new CompositionInfo(C0RG.A0u, C0RG.A0N, ((BaseItem) effectItem).A09, null, null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1), effectItem, 0, false);
        }
    }

    @Override // p000X.InterfaceC44445Kwn
    public void AE4() {
        this.A06.AEA();
        A00(this).setVisibility(8);
    }

    @Override // p000X.InterfaceC44445Kwn
    public void BeQ() {
        C197179Qq c197179Qq = this.A06;
        ((AbstractC36548HYb) c197179Qq).A00 = new C37829HyO(this);
        c197179Qq.A0A(((C41733Jme) C273418w.A0D(this.A03)).A02(ImmutableList.m411of((Object) "118767162366310")));
    }
}
