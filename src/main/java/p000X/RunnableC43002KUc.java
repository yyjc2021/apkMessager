package p000X;

import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.KUc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43002KUc implements Runnable {
    public static final String __redex_internal_original_name = "ApplyMontageMediaEffectHelper$3$1";
    public final /* synthetic */ C209529xi A00;
    public final /* synthetic */ R5J A01;

    public RunnableC43002KUc(C209529xi c209529xi, R5J r5j) {
        this.A01 = r5j;
        this.A00 = c209529xi;
    }

    @Override // java.lang.Runnable
    public void run() {
        R5J r5j = this.A01;
        C92384Tq c92384Tq = ((C92144Sn) r5j.A00).A02;
        EffectItem effectItem = (EffectItem) r5j.A01;
        MontageComposerFragment montageComposerFragment = c92384Tq.A00.A05;
        if (montageComposerFragment != null) {
            C42349K4c c42349K4c = montageComposerFragment.A04;
            c42349K4c.A1L.A95(new CompositionInfo(C0RG.A0u, C0RG.A0N, ((BaseItem) effectItem).A09, null, null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1), effectItem, 0, false);
        }
    }
}
