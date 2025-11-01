package p000X;

import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* loaded from: classes7.dex */
public final class G88 {
    public final /* synthetic */ EWJ A00;

    public G88(EWJ ewj) {
        this.A00 = ewj;
    }

    public void A00() {
        EWJ ewj = this.A00;
        C6HV c6hv = C6HV.A0O;
        ((AbstractC186918qp) C273418w.A0D(ewj.A0B)).A03(true, true);
        C273418w.A0G(ewj.A0D);
        C6HZ c6hz = C6HZ.A04;
        AbstractC10200Or.A09(ewj.getContext(), MontageComposerActivity.A1A(ewj.requireContext(), AbstractC147896v0.A02(ewj.requireContext(), (C81463qK) C273418w.A0D(ewj.A0C), c6hz, c6hv), NavigationTrigger.A03("messenger_montage_list")));
    }
}
