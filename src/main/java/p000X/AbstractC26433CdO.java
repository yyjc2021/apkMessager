package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.CdO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26433CdO {
    public static final void A00(InterfaceC875145m interfaceC875145m, ThreadKey threadKey, String str) {
        C24750yX.A0G(threadKey, 1);
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        bundleA0A.putString("entry_point_key", str);
        bundleA0A.putParcelable("prefilled_magic_word_key", null);
        bundleA0A.putBoolean("hide_title_bar", false);
        B53 b53 = new B53();
        b53.setArguments(bundleA0A);
        AbstractC22352AkD.A17(b53, interfaceC875145m, "magic_words_fragment_tag");
    }
}
