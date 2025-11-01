package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class D1E {
    public static final void A00(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey, C6XG c6xg, Function1 function1, boolean z) {
        boolean zA0V = C24750yX.A0V(fbUserSession, context);
        C24750yX.A0G(function1, 8);
        AJu aJu = new AJu(fbUserSession, AbstractC22359AkK.A0J(), EnumC147146tj.A07);
        GeneratedStickersSearchFragment generatedStickersSearchFragmentA00 = AbstractC26600CgP.A00(threadKey, String.valueOf(c6xg != null ? c6xg.A00 : null), null, z);
        if (c0x0 == null) {
            throw AnonymousClass001.A0O();
        }
        generatedStickersSearchFragmentA00.A1H(c0x0, "generated_sticker_fragment_tag", zA0V);
        if (lifecycleOwner != null) {
            c0x0.A1M(new DG7(aJu, function1), lifecycleOwner, "result_arg_request_key");
        }
    }
}
