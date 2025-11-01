package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.litho.LithoView;
import com.facebook.resources.p103ui.FbProgressBar;
import java.util.List;

/* loaded from: classes8.dex */
public final class KX0 implements Runnable {
    public static final String __redex_internal_original_name = "AvatarTabView$renderStickerStatus$3";
    public final /* synthetic */ J0S A00;
    public final /* synthetic */ C38992Ie8 A01;
    public final /* synthetic */ List A02;

    public KX0(J0S j0s, C38992Ie8 c38992Ie8, List list) {
        this.A01 = c38992Ie8;
        this.A00 = j0s;
        this.A02 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41790Jnc c41790Jnc;
        AbstractC40115J1e abstractC40115J1e;
        C38992Ie8 c38992Ie8 = this.A01;
        FbProgressBar fbProgressBar = c38992Ie8.A0J;
        fbProgressBar.setVisibility(8);
        RecyclerView recyclerView = c38992Ie8.A04;
        recyclerView.setVisibility(8);
        LithoView lithoView = c38992Ie8.A0F;
        lithoView.setVisibility(8);
        LithoView lithoView2 = c38992Ie8.A0G;
        lithoView2.setVisibility(8);
        J0S j0s = this.A00;
        if (j0s instanceof C39051IfN) {
            recyclerView.setVisibility(0);
            if (!((C39051IfN) j0s).A01.isEmpty()) {
                c41790Jnc = (C41790Jnc) C273418w.A0D(c38992Ie8.A0B);
                abstractC40115J1e = C37883HzZ.A00;
                c41790Jnc.A01(abstractC40115J1e);
            }
        } else if (C24750yX.areEqual(j0s, C39053IfP.A00)) {
            fbProgressBar.setVisibility(0);
        } else {
            if (C24750yX.areEqual(j0s, C39052IfO.A00)) {
                lithoView.setVisibility(0);
                c41790Jnc = (C41790Jnc) C273418w.A0D(c38992Ie8.A0B);
                abstractC40115J1e = C37880HzW.A00;
            } else {
                if (!C24750yX.areEqual(j0s, C39054IfQ.A00)) {
                    throw C18N.A16();
                }
                lithoView2.setVisibility(0);
                c41790Jnc = (C41790Jnc) C273418w.A0D(c38992Ie8.A0B);
                abstractC40115J1e = C37882HzY.A00;
            }
            c41790Jnc.A01(abstractC40115J1e);
        }
        AbstractC56454S8e abstractC56454S8e = (AbstractC56454S8e) C273418w.A0D(c38992Ie8.A06);
        List list = this.A02;
        abstractC56454S8e.A00.A00(new KT3(c38992Ie8), list);
    }
}
