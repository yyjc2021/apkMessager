package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.84J, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84J implements InterfaceC22350AkB {
    public static final Set A02;
    public final Context A00;
    public final FbUserSession A01;

    static {
        Set setSingleton = Collections.singleton("view_legacy_community_sidechat");
        C24750yX.A0C(setSingleton);
        A02 = setSingleton;
    }

    @NeverInline
    public C84J(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        C24750yX.A0G(view, 0);
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        if (A02.contains(c130906Du.A06)) {
            String str = ((AbstractC187088rA) c113955Wf).A08;
            Uri uri = c130906Du.A00;
            if (uri != null) {
                GJf.A00.A00(this.A00, uri, view, this.A01, str);
                return true;
            }
        }
        return false;
    }
}
