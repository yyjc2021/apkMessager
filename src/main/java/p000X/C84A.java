package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.84A, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84A implements InterfaceC22350AkB {
    public static final Set A02;
    public final C84C A00;
    public final C84B A01;

    static {
        Set setSingleton = Collections.singleton("XMA_OPEN_NATIVE");
        C24750yX.A0C(setSingleton);
        A02 = setSingleton;
    }

    public C84A(Context context, LifecycleCoroutineScope lifecycleCoroutineScope, FbUserSession fbUserSession, ThreadKey threadKey, EnumC93794aH enumC93794aH, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(interfaceC90084Ig, 4);
        C24750yX.A0G(enumC93794aH, 5);
        C24750yX.A0G(threadKey, 6);
        this.A01 = new C84B(context, fbUserSession, threadKey, enumC93794aH);
        this.A00 = new C84C(context, lifecycleCoroutineScope, fbUserSession, threadKey, interfaceC90084Ig);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        String string;
        Uri uri;
        C24750yX.A0G(view, 0);
        C18P.A1I(c113955Wf, c130906Du);
        if (!A02.contains(c130906Du.A06)) {
            return false;
        }
        if (c130906Du.A00 != null && (uri = c130906Du.A01) != null && AbstractC18130li.A0V(C24750yX.A03(uri), "fb://timeline_review", false)) {
            return this.A01.Bv0(view, c130906Du, c113955Wf);
        }
        Uri uri2 = c130906Du.A01;
        if (uri2 == null || (string = uri2.toString()) == null || !AbstractC18130li.A0V(string, "fb-messenger://ai_lookup_entity", false)) {
            return false;
        }
        return this.A00.Bv0(view, c130906Du, c113955Wf);
    }
}
