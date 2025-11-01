package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.77e */
/* loaded from: classes4.dex */
public final class C77e implements InterfaceC30531Og {
    public final LifecycleOwner A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final ThreadKey A07;
    public final Context A08;

    public C77e(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        this.A08 = context;
        this.A01 = fbUserSession;
        this.A07 = threadKey;
        this.A00 = lifecycleOwner;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65700);
        this.A02 = C273318u.A00(67734);
        this.A03 = C273518x.A00(65663);
        this.A06 = C273318u.A00(66216);
        this.A05 = C273318u.A00(68481);
    }

    public static final void A00(C77e c77e, String str, String str2) {
        c77e.A05.A00.get();
        if (C113375Tn.A03(c77e.A01)) {
            ((FbSharedPreferences) c77e.A03.A00.get()).edit().putBoolean(C28061Ce.A01.A03(AbstractC113395Tp.A02, str).A06(AbstractC10760Rg.A0O(str2, '/', '/')), true).commit();
        }
    }

    public static final void A01(C77e c77e, String str, String str2) {
        c77e.A05.A00.get();
        if (C113375Tn.A02(c77e.A01)) {
            C18N.A1I(C273418w.A0A(c77e.A03), C28061Ce.A01.A03(AbstractC113395Tp.A03, str).A06(AbstractC10760Rg.A0O(str2, '/', '/')), true);
        }
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnViewCreated")) {
            throw C18P.A0c(str);
        }
        ((E9N) C272118f.A01(65894)).AU7(this.A07).observe(this.A00, new C30186ECd(new C186608qJ(this, 30), 1));
    }
}
