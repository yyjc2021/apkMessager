package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.digest.p023ui.MetaAiDigestFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.84L, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84L implements InterfaceC22350AkB {
    public static final Set A04;
    public final C273418w A00;
    public final ThreadKey A01;
    public final InterfaceC90084Ig A02;
    public final FbUserSession A03;

    static {
        Set setSingleton = Collections.singleton("xma_meta_ai_digest_see_summary");
        C24750yX.A0C(setSingleton);
        A04 = setSingleton;
    }

    @NeverInline
    public C84L(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0W(interfaceC90084Ig, fbUserSession, threadKey);
        this.A02 = interfaceC90084Ig;
        this.A03 = fbUserSession;
        this.A01 = threadKey;
        this.A00 = C273518x.A00(67762);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        Uri uri;
        C24750yX.A0G(c130906Du, 2);
        Set set = A04;
        String str = c130906Du.A06;
        if (!set.contains(str)) {
            return false;
        }
        if (!C24750yX.areEqual(str, "xma_meta_ai_digest_see_summary") || !C18N.A1X(C273418w.A09(this.A00), 36326326583450663L) || (uri = c130906Du.A00) == null) {
            return true;
        }
        try {
            String host = uri.getHost();
            if (host == null || !host.endsWith(AnonymousClass000.A00(160)) || !C24750yX.areEqual(uri.getPath(), "/messenger/meta-ai-digest")) {
                return true;
            }
            String queryParameter = uri.getQueryParameter("digest_id");
            if (queryParameter == null) {
                return true;
            }
            long jA0x = this.A01.A0x();
            MetaAiDigestFragment metaAiDigestFragment = new MetaAiDigestFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("meta_ai_digest_id", queryParameter);
            bundleA0G.putLong("meta_ai_digest_thread_id", jA0x);
            metaAiDigestFragment.setArguments(bundleA0G);
            C0X0 c0x0BjJ = this.A02.BjJ();
            if (c0x0BjJ == null) {
                return true;
            }
            metaAiDigestFragment.A0x(c0x0BjJ, "MetaAiDigestFragment");
            return true;
        } catch (UnsupportedOperationException e) {
            C18960nH.A0H("MetaAiDigestXmaCtaHandler", AnonymousClass001.A0Z(uri, "Failed to parse digest_id from actionUri: ", AnonymousClass001.A0k()), e);
            return true;
        }
    }
}
