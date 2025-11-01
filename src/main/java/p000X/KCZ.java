package p000X;

import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes8.dex */
public final class KCZ implements InterfaceC22103Afl {
    public final /* synthetic */ C39197Iiv A00;
    public final /* synthetic */ C41865Jql A01;
    public final /* synthetic */ CompositionInfo A02;

    public KCZ(C39197Iiv c39197Iiv, C41865Jql c41865Jql, CompositionInfo compositionInfo) {
        this.A01 = c41865Jql;
        this.A00 = c39197Iiv;
        this.A02 = compositionInfo;
    }

    @Override // p000X.InterfaceC22103Afl
    public void C1X(EffectItem effectItem) {
        C24750yX.A0G(effectItem, 0);
        C41865Jql c41865Jql = this.A01;
        if (c41865Jql.A0G != null) {
            ((AbstractC36549HYc) c41865Jql.A06.get()).A02(new C42556KCc(0, c41865Jql, this.A02, effectItem), effectItem);
        }
        AbstractC36549HYc.A00(c41865Jql.A05, c41865Jql.A06, this.A00, effectItem);
    }

    @Override // p000X.InterfaceC22103Afl
    public void C1d(EffectItem effectItem, Throwable th) {
        C24750yX.A0G(effectItem, 0);
        C39197Iiv c39197Iiv = this.A00;
        C41865Jql c41865Jql = this.A01;
        AbstractC36549HYc.A00(c41865Jql.A05, c41865Jql.A06, c39197Iiv, effectItem);
    }
}
