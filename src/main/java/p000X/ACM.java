package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public final class ACM implements InterfaceC22103Afl {
    public final /* synthetic */ C175488Hc A00;

    public ACM(C175488Hc c175488Hc) {
        this.A00 = c175488Hc;
    }

    @Override // p000X.InterfaceC22103Afl
    public void C1X(EffectItem effectItem) {
        C24750yX.A0G(effectItem, 0);
        C175488Hc c175488Hc = this.A00;
        List list = C175488Hc.A0a;
        Iterator it = c175488Hc.A0W.iterator();
        while (it.hasNext()) {
            ((InterfaceC22093Afb) it.next()).C1X(effectItem);
        }
        A0L.A00(effectItem, C273418w.A0D(c175488Hc.A0F));
        C8HU.A02(C175488Hc.A00(c175488Hc), null, effectItem, "rtc_effect_download_complete", (String) AbstractC93754aD.A0l(66270));
    }

    @Override // p000X.InterfaceC22103Afl
    public void C1d(EffectItem effectItem, Throwable th) {
        C24750yX.A0I(effectItem, th);
        C175488Hc c175488Hc = this.A00;
        if (C175488Hc.A03(c175488Hc)) {
            ((C35261ff) C273418w.A0D(c175488Hc.A0D)).A01(AbstractC10760Rg.A1C("rtc_msqrd_asset_download.error.", th));
        }
        Iterator it = c175488Hc.A0W.iterator();
        while (it.hasNext()) {
            ((InterfaceC22093Afb) it.next()).C1c(effectItem);
        }
        A0L.A00(effectItem, C273418w.A0D(c175488Hc.A0F));
    }
}
