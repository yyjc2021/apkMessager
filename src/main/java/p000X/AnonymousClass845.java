package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.845, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass845 implements InterfaceC22350AkB {
    public static final Set A04;
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final ThreadKey A03;

    static {
        Set setSingleton = Collections.singleton("xma_gaming_update");
        C24750yX.A0C(setSingleton);
        A04 = setSingleton;
    }

    @NeverInline
    public AnonymousClass845(Context context, ThreadKey threadKey) {
        C18P.A1I(context, threadKey);
        this.A00 = context;
        this.A03 = threadKey;
        this.A01 = C273318u.A00(66261);
        this.A02 = C273318u.A00(132786);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        if (A04.contains(c130906Du.A06)) {
            FbUserSession fbUserSessionA02 = C1BN.A02();
            Uri uri = c130906Du.A00;
            if (!AbstractC18130li.A0V(String.valueOf(uri), "fb://hzw_launcher", false)) {
                AbstractC165617oR.A19(this.A02, fbUserSessionA02, 0);
                if (!C18N.A1X(C1CO.A08(), 36317474656432712L)) {
                    Context context = this.A00;
                    C27791Ba.A02(context, 114980);
                    if (!C18N.A1X(C1CO.A08(), 36311152491170704L)) {
                        AbstractC202719jT.A00(context, uri, fbUserSessionA02, this.A03, c113955Wf, null, "CustomUpdateGenericCtaHandler");
                        return true;
                    }
                    if (uri != null && !AbstractC14510di.A00(uri.getScheme())) {
                        ((C187228rQ) C273418w.A0D(this.A01)).A04(context, uri, fbUserSessionA02, C6BL.A00(this.A03));
                        return true;
                    }
                }
            } else if (uri != null) {
                GCR gcr = (GCR) C272118f.A01(99754);
                String queryParameter = uri.getQueryParameter("world_id");
                if (queryParameter != null) {
                    gcr.A00(FMO.QUICKSILVER, EnumC56834SXw.A03, null, queryParameter, null, null);
                }
                ((C187228rQ) C273418w.A0D(this.A01)).A04(this.A00, uri, fbUserSessionA02, C6BL.A00(this.A03));
                return true;
            }
        }
        return false;
    }
}
