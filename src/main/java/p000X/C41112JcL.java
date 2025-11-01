package p000X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;

/* renamed from: X.JcL */
/* loaded from: classes8.dex */
public final class C41112JcL {
    public static final void A00(C0X0 c0x0, LifecycleOwner lifecycleOwner, ThreadKey threadKey, HOP hop, String str, String str2) {
        AbstractC93764aE.A0k(1, c0x0, lifecycleOwner, hop);
        GeneratedStickerSearchFragment generatedStickerSearchFragment = new GeneratedStickerSearchFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("thread_key", threadKey);
        bundleA0G.putString(AbstractC22351AkC.A00(81), C18O.A0e());
        bundleA0G.putString("thread_session_id", str2);
        generatedStickerSearchFragment.setArguments(bundleA0G);
        generatedStickerSearchFragment.A0x(c0x0, str);
        c0x0.A1M(new C34550GbN(hop, 6), lifecycleOwner, "generated_sticker_search_result");
    }
}
