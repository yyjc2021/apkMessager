package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class AVL implements Runnable {
    public static final String __redex_internal_original_name = "CallPresenter$applyEffect$1";
    public final /* synthetic */ C201139gT A00;
    public final /* synthetic */ EffectItem A01;
    public final /* synthetic */ C8GH A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ String A05;

    public AVL(C201139gT c201139gT, EffectItem effectItem, C8GH c8gh, Integer num, Integer num2, String str) {
        this.A00 = c201139gT;
        this.A02 = c8gh;
        this.A01 = effectItem;
        this.A04 = num;
        this.A03 = num2;
        this.A05 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C201139gT c201139gT = this.A00;
        C8GH c8gh = this.A02;
        c201139gT.A00(((Fragment) C8r3.A0N(c8gh)).requireContext(), new AVC(this.A01, c8gh, this.A04, this.A03, this.A05));
    }
}
