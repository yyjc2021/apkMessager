package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.83y, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C83y implements InterfaceC22350AkB {
    public static final Set A06;
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final EnumC93794aH A04;
    public final FbUserSession A05;

    static {
        Set setSingleton = Collections.singleton("xma_view_event");
        C24750yX.A0C(setSingleton);
        A06 = setSingleton;
    }

    public C83y(Context context, FbUserSession fbUserSession, ThreadKey threadKey, EnumC93794aH enumC93794aH) {
        C18Q.A0J(1, context, enumC93794aH, threadKey, fbUserSession);
        this.A00 = context;
        this.A04 = enumC93794aH;
        this.A03 = threadKey;
        this.A05 = fbUserSession;
        this.A02 = C273318u.A00(66261);
        this.A01 = AbstractC165607oQ.A0O();
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        C18P.A1I(c113955Wf, c130906Du);
        Set set = A06;
        String str = c130906Du.A06;
        if (set.contains(str)) {
            Uri uri = c130906Du.A00;
            if (uri == null && (uri = c130906Du.A01) == null) {
                C273418w.A06(this.A01).DBI("FbEventCtaHandler", AbstractC10760Rg.A0Z("GenericXmaAction without a uri of type ", str));
            } else if (C24750yX.areEqual(str, "xma_view_event")) {
                ((C187228rQ) C273418w.A0D(this.A02)).A03(this.A00, uri, this.A05, this.A03, this.A04, c113955Wf, null);
                return true;
            }
        }
        return false;
    }
}
