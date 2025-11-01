package p000X;

import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;

/* loaded from: classes7.dex */
public final class H94 implements InterfaceC44383Kvl {
    public C0Js A00;
    public GLS A01;

    @Override // p000X.InterfaceC44383Kvl
    public void ASW(C36509HWk c36509HWk, HUH huh) {
        C18O.A1K(c36509HWk, 0, huh);
        Object obj = c36509HWk.A03;
        BroadcastFlowMnetItem broadcastFlowMnetItem = (BroadcastFlowMnetItem) obj;
        if (broadcastFlowMnetItem != null) {
            int iIntValue = huh.A03(c36509HWk).intValue();
            if (iIntValue != 0) {
                if (iIntValue == 2) {
                    broadcastFlowMnetItem.toString();
                    this.A01.A01(Long.valueOf(this.A00.now()), obj, AbstractC33349Fo4.A00(broadcastFlowMnetItem));
                    return;
                }
                return;
            }
            broadcastFlowMnetItem.toString();
            GLS gls = this.A01;
            String strA00 = AbstractC33349Fo4.A00(broadcastFlowMnetItem);
            Long lValueOf = Long.valueOf(this.A00.now());
            Integer numA0r = AbstractC22354AkF.A0r();
            gls.A04(numA0r, numA0r, lValueOf, broadcastFlowMnetItem, strA00);
        }
    }
}
