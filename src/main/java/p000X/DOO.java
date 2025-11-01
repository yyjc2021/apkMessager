package p000X;

import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class DOO implements EAE {
    public final /* synthetic */ C23368B5o A00;

    public DOO(C23368B5o c23368B5o) {
        this.A00 = c23368B5o;
    }

    public static C23953BSq A00(C0K4 c0k4) {
        return (C23953BSq) ((C0WF) ((C23106AxD) c0k4.getValue()).A08.getValue()).getValue();
    }

    @Override // p000X.EAE
    public void Bwp(Integer num) {
        C81463qK c81463qK = (C81463qK) AbstractC272018e.A05(83179);
        C272118f.A01(99981);
        C6HV c6hv = C6HV.A0c;
        C6HZ c6hzA00 = C34301GHf.A00(c6hv);
        C23368B5o c23368B5o = this.A00;
        AbstractC10200Or.A09(c23368B5o.getContext(), MontageComposerActivity.A1A(c23368B5o.requireContext(), AbstractC147896v0.A02(c23368B5o.requireContext(), c81463qK, c6hzA00, c6hv), NavigationTrigger.A00(C51R.A7I, "people_tab")));
        CLL cll = (CLL) A00(c23368B5o.A0D).A00;
        C27802D5c c27802D5c = (C27802D5c) C273418w.A0D(c23368B5o.A0B);
        C24750yX.A0G(cll, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27802D5c.A00), "messenger_pymm_click_event");
        if (c62112rgA0A.isSampled()) {
            C2KO c2koA00 = C27802D5c.A00(cll);
            B1C b1c = new B1C();
            AbstractC22358AkJ.A15(C2KN.A0O, c2koA00, b1c);
            B1E b1e = new B1E();
            b1e.A01(EnumC81693qi.A0Y, "type");
            B1G b1g = new B1G();
            b1g.A01(C2KS.A06, "type");
            AbstractC22363AkO.A1A(b1g, b1e, b1c, c62112rgA0A, "button");
        }
    }

    @Override // p000X.EAE
    public void CFj(EJ2 ej2, Integer num, HashMap map, long j) {
        C23368B5o c23368B5o = this.A00;
        C0K4 c0k4 = c23368B5o.A0D;
        CLL cll = (CLL) A00(c0k4).A00;
        ImmutableList immutableList = (ImmutableList) ((BTN) A00(c0k4).A03).A00;
        Number number = (Number) map.get("position");
        int iIntValue = number != null ? number.intValue() : -1;
        Number number2 = (Number) map.get("num_items");
        int iIntValue2 = number2 != null ? number2.intValue() : -1;
        DAH dah = (DAH) c23368B5o.A0C.getValue();
        C22415AlF c22415AlFA00 = C22415AlF.A00(c23368B5o, 45);
        C18P.A1I(immutableList, cll);
        C145666r4 c145666r4 = (C145666r4) C273318u.A05(dah.A00, 82787);
        FV2 fv2A00 = ((C3LE) AbstractC272018e.A05(100785)).A00(immutableList, j);
        C34365GKb c34365GKbA02 = c145666r4.A02(dah.A03, EnumC143056mU.A0M);
        c34365GKbA02.A0L = fv2A00.A01;
        c34365GKbA02.A01 = fv2A00.A00;
        c34365GKbA02.A09 = new F1U(c22415AlFA00, 3);
        c34365GKbA02.A02(dah.A01);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C27802D5c) C273418w.A0D(dah.A08)).A00), "messenger_pymm_click_event");
        if (c62112rgA0A.isSampled()) {
            C2KO c2koA00 = C27802D5c.A00(cll);
            B1C b1c = new B1C();
            AbstractC22358AkJ.A15(C2KN.A0O, c2koA00, b1c);
            B1J b1j = new B1J();
            AbstractC22359AkK.A1F(b1j, iIntValue);
            B1G b1g = new B1G();
            AbstractC22352AkD.A1A(C2KS.A16, b1g);
            b1g.A06("num_items", C18N.A0l(iIntValue2));
            AbstractC22363AkO.A1A(b1g, b1j, b1c, c62112rgA0A, "ranking");
        }
    }

    @Override // p000X.EAE
    public void CIn(UserKey userKey, long j) {
    }
}
