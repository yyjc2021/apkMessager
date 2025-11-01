package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.H6k, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35898H6k implements InterfaceC22350AkB {
    public static final Set A03 = C18N.A13("xma_open_native");
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;

    @NeverInline
    public C35898H6k(Context context) {
        C24750yX.A0G(context, 1);
        this.A02 = context;
        this.A00 = C273318u.A00(101006);
        this.A01 = C273318u.A00(132786);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        Uri uri;
        C24750yX.A0G(c130906Du, 2);
        if (!A03.contains(c130906Du.A06) || (uri = c130906Du.A01) == null) {
            return false;
        }
        String authority = uri.getAuthority();
        C0M4 c0m4 = this.A00.A00;
        c0m4.get();
        if (!C24750yX.areEqual(authority, AnonymousClass000.A00(47))) {
            return false;
        }
        FbUserSession fbUserSessionA02 = C1BN.A02();
        AbstractC165617oR.A19(this.A01, fbUserSessionA02, 0);
        if (C18N.A1X(C1CO.A08(), 36317474656432712L) || AbstractC14510di.A00(uri.getScheme())) {
            return false;
        }
        return ((AbstractC32952Ffu) c0m4.get()).A03(this.A02, uri, fbUserSessionA02, new CallToActionContextParams(new GJL()), null);
    }
}
