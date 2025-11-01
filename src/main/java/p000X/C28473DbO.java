package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.DbO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28473DbO implements HOZ {
    public final /* synthetic */ HeterogeneousMap A00;

    public C28473DbO(HeterogeneousMap heterogeneousMap) {
        this.A00 = heterogeneousMap;
    }

    @Override // p000X.HOZ
    public final void onClick(View view) {
        String str;
        C24750yX.A0G(view, 0);
        BR5 br5 = (BR5) this.A00.A00(BR5.A03);
        Long l = null;
        if (br5 != null) {
            str = br5.A01;
            l = br5.A00;
        } else {
            str = null;
        }
        D8F d8f = (D8F) AbstractC272018e.A05(82352);
        long jA0A = AbstractC93754aD.A0A(l);
        C56332fO c56332fOA01 = D8F.A01(d8f);
        if (C0JZ.A00(c56332fOA01)) {
            AbstractC22362AkN.A1E(c56332fOA01, "thread_details_remix_button_clicked", jA0A);
        }
        String strValueOf = String.valueOf(l);
        C2ON c2on = C2ON.A09;
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        C24750yX.A0G(interfaceC875145mA00, 3);
        C23357B5d c23357B5d = new C23357B5d();
        Bundle bundleA0G = C18N.A0G();
        if (str != null) {
            bundleA0G.putString("UGCRemixFragment.bot_creator_name", str);
        }
        if (strValueOf != null) {
            bundleA0G.putString("UGCRemixFragment.persona_id", strValueOf);
        }
        AbstractC22364AkP.A0n(bundleA0G, c2on);
        c23357B5d.setArguments(bundleA0G);
        AbstractC22352AkD.A18(c23357B5d, interfaceC875145mA00, C23357B5d.__redex_internal_original_name);
    }
}
