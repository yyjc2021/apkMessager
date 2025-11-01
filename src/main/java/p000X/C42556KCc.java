package p000X;

import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.base.Preconditions;

/* renamed from: X.KCc */
/* loaded from: classes8.dex */
public final class C42556KCc implements InterfaceC44282Ku3 {

    /* renamed from: $t */
    public final int f2392$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C42556KCc(int i, Object obj, Object obj2, Object obj3) {
        this.f2392$t = i;
        this.A02 = obj;
        this.A01 = obj3;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC44282Ku3
    public final void C1W() {
        EffectItem effectItem;
        CompositionInfo compositionInfo;
        JYU jyu;
        switch (this.f2392$t) {
            case 0:
                C41865Jql c41865Jql = (C41865Jql) this.A02;
                JYU jyu2 = c41865Jql.A0G;
                if (jyu2 != null) {
                    jyu2.A01((CompositionInfo) this.A00, (EffectItem) this.A01);
                }
                JVY jvy = c41865Jql.A0I;
                if (jvy != null) {
                    jvy.A00((BaseItem) this.A01);
                    return;
                }
                return;
            case 1:
                C41865Jql c41865Jql2 = (C41865Jql) this.A02;
                JYU jyu3 = c41865Jql2.A0G;
                if (jyu3 != null) {
                    EffectItem effectItem2 = (EffectItem) this.A01;
                    jyu3.A01((CompositionInfo) this.A00, effectItem2);
                    JVY jvy2 = c41865Jql2.A0I;
                    if (jvy2 != null) {
                        jvy2.A00(effectItem2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                CircularArtPickerView circularArtPickerView = (CircularArtPickerView) this.A00;
                effectItem = (EffectItem) this.A01;
                compositionInfo = (CompositionInfo) this.A02;
                if (circularArtPickerView.A0D != null && CircularArtPickerView.A05(circularArtPickerView)) {
                    jyu = circularArtPickerView.A0D;
                    break;
                } else {
                    return;
                }
                break;
            default:
                C42554KCa c42554KCa = (C42554KCa) this.A00;
                effectItem = (EffectItem) this.A01;
                compositionInfo = (CompositionInfo) this.A02;
                CircularArtPickerView circularArtPickerView2 = c42554KCa.A03;
                if (CircularArtPickerView.A05(circularArtPickerView2)) {
                    jyu = circularArtPickerView2.A0D;
                    Preconditions.checkNotNull(jyu);
                    break;
                } else {
                    return;
                }
        }
        jyu.A01(compositionInfo, effectItem);
    }
}
