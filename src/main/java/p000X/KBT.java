package p000X;

import android.view.View;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class KBT implements InterfaceC44438Kwg {
    public final /* synthetic */ C41865Jql A00;

    public KBT(C41865Jql c41865Jql) {
        this.A00 = c41865Jql;
    }

    @Override // p000X.InterfaceC44438Kwg
    public void Bp3(Integer num) {
        if (num == C0RG.A00) {
            this.A00.A01.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44438Kwg
    public void Bp7(Integer num) {
        if (num == C0RG.A00) {
            C41865Jql c41865Jql = this.A00;
            C37505Hs0 c37505Hs0 = c41865Jql.A0H;
            ImmutableList immutableList = c37505Hs0.A02;
            BaseItem baseItem = (immutableList == null || immutableList.isEmpty()) ? null : (BaseItem) c37505Hs0.A02.get(0);
            C24750yX.A0K(baseItem, "null cannot be cast to non-null type com.facebook.messaging.montage.model.art.BaseItem");
            c41865Jql.A0J = baseItem;
            C44C c44cA0l = c41865Jql.A0L.A0l(0);
            if (c44cA0l != null) {
                View view = c44cA0l.A0I;
                C24750yX.A0B(view);
                if (view instanceof C39197Iiv) {
                    BaseItem baseItem2 = c41865Jql.A0J;
                    C24750yX.A0K(baseItem2, "null cannot be cast to non-null type com.facebook.messaging.montage.model.art.BaseItem");
                    CompositionInfo compositionInfoA00 = C41865Jql.A00(c41865Jql, baseItem2);
                    BaseItem baseItem3 = c41865Jql.A0J;
                    if (!(baseItem3 instanceof ArtItem)) {
                        if (baseItem3 instanceof EffectItem) {
                            C24750yX.A0K(baseItem3, ECE.A00(626));
                            C273418w.A0J(c41865Jql.A0A, new KJP(3, compositionInfoA00, view, baseItem3, c41865Jql), Kb3.A00(ECH.A0p(c41865Jql.A07), baseItem3, c41865Jql, 4));
                            return;
                        }
                        return;
                    }
                    C24750yX.A0K(baseItem3, "null cannot be cast to non-null type com.facebook.messaging.montage.model.art.ArtItem");
                    ArtItem artItem = (ArtItem) baseItem3;
                    JYU jyu = c41865Jql.A0G;
                    if (jyu != null) {
                        jyu.A00(artItem, compositionInfoA00, null);
                        JVY jvy = c41865Jql.A0I;
                        if (jvy != null) {
                            jvy.A00(artItem);
                        }
                    }
                }
            }
        }
    }
}
