package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.writewithai.controller.C0155xec0908c5;
import com.facebook.messaging.msys.thread.writewithai.controller.WriteWithAiComposerController$fetchRewriteSuggestions$2;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.7sr */
/* loaded from: classes5.dex */
public final class C167637sr {
    public InterfaceC880948m A00;
    public final C273418w A01 = C273318u.A00(83272);
    public final C273418w A02 = C273318u.A00(68072);

    @NeverInline
    public final void A00() {
        InterfaceC880948m interfaceC880948m = this.A00;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
    }

    public final void A01(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, EAW eaw, Integer num, String str, Function2 function2, Function3 function3, boolean z) {
        C24750yX.A0G(lifecycleOwner, 1);
        C18O.A1N(str, 3, threadKey);
        C24750yX.A0G(c70z, 8);
        InterfaceC880948m interfaceC880948m = this.A00;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        C0155xec0908c5 c0155xec0908c5 = new C0155xec0908c5(CoroutineExceptionHandler.Key, function3);
        this.A00 = AbstractC42681u7.A02(null, C0AQ.A02(AbstractC43031uk.A02(C0RG.A00), c0155xec0908c5), new WriteWithAiComposerController$fetchRewriteSuggestions$2(context, fbUserSession, threadKey, this, c70z, eaw, num, str, null, function2, function3, z), AbstractC43061un.A00(lifecycleOwner, AbstractC43031uk.A01()), 2);
    }
}
