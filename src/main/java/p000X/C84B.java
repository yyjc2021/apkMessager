package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.84B, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84B implements InterfaceC22350AkB {
    public static final Set A06;
    public final Context A02;
    public final FbUserSession A03;
    public final ThreadKey A04;
    public final EnumC93794aH A05;
    public final C273418w A01 = C273318u.A00(66261);
    public final C273418w A00 = C273518x.A00(69414);

    static {
        Set setSingleton = Collections.singleton("XMA_OPEN_NATIVE");
        C24750yX.A0C(setSingleton);
        A06 = setSingleton;
    }

    public C84B(Context context, FbUserSession fbUserSession, ThreadKey threadKey, EnumC93794aH enumC93794aH) {
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A05 = enumC93794aH;
        this.A04 = threadKey;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        Uri uri;
        C24750yX.A0G(view, 0);
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        Set set = A06;
        String str = c130906Du.A06;
        if (!set.contains(str) || c130906Du.A00 == null || (uri = c130906Du.A01) == null || !AbstractC18130li.A0V(C24750yX.A03(uri), "fb://timeline_review", false)) {
            return false;
        }
        String str2 = ((AbstractC187088rA) c113955Wf).A08;
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A00);
        FbUserSession fbUserSession = this.A03;
        String strA01 = C34421GQn.A01();
        int iA01 = AbstractC187088rA.A01(c113955Wf, (C34421GQn) c0m4A0I.get(), str2, strA01);
        boolean zA1S = AnonymousClass001.A1S(c113955Wf.B09(AnonymousClass690.A00));
        C34421GQn c34421GQn = (C34421GQn) c0m4A0I.get();
        ThreadKey threadKey = this.A04;
        c34421GQn.A02(threadKey, str2, str, iA01, zA1S, true);
        ((C187228rQ) C273418w.A0D(this.A01)).A03(this.A02, uri, fbUserSession, threadKey, this.A05, c113955Wf, strA01);
        return true;
    }
}
