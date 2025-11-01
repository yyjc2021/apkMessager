package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class AVC implements Runnable {
    public static final String __redex_internal_original_name = "CallPresenter$applyEffect$1$1";
    public final /* synthetic */ EffectItem A00;
    public final /* synthetic */ C8GH A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ String A04;

    public AVC(EffectItem effectItem, C8GH c8gh, Integer num, Integer num2, String str) {
        this.A01 = c8gh;
        this.A00 = effectItem;
        this.A03 = num;
        this.A02 = num2;
        this.A04 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8GH.A04(this.A00, this.A01, this.A03, this.A02, this.A04);
    }
}
