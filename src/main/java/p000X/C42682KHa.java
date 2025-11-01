package p000X;

import android.view.View;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.orca.R;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.KHa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42682KHa implements InterfaceC76013eM {
    public final /* synthetic */ C41865Jql A00;

    public C42682KHa(C41865Jql c41865Jql) {
        this.A00 = c41865Jql;
    }

    @Override // p000X.InterfaceC76013eM
    public void CAM(View view, int i) {
        C41865Jql c41865Jql = this.A00;
        if (c41865Jql.A0G != null) {
            Object tag = view.getTag(R.id._name_removed__res_0x7f0b0ed7);
            C24750yX.A0K(tag, "null cannot be cast to non-null type com.facebook.messaging.montage.model.art.BaseItem");
            BaseItem baseItem = (BaseItem) tag;
            CompositionInfo compositionInfoA00 = C41865Jql.A00(c41865Jql, baseItem);
            view.performHapticFeedback(1);
            if (!(baseItem instanceof ArtItem)) {
                if (baseItem instanceof EffectItem) {
                    ListenableFuture listenableFutureA00 = Kb3.A00(ECH.A0p(c41865Jql.A07), baseItem, c41865Jql, 3);
                    C273418w.A0J(c41865Jql.A0A, new KJP(2, compositionInfoA00, view, baseItem, c41865Jql), listenableFutureA00);
                    return;
                }
                return;
            }
            ArtItem artItem = (ArtItem) baseItem;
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
