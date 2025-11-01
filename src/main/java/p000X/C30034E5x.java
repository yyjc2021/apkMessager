package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.RealtimeSinceBootClock;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.E5x, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C30034E5x extends AbstractC30035E5y {
    public static final String __redex_internal_original_name = "MsgrAccessLibraryDebugFragment";
    public AccountManager A00;
    public FbUserSession A01;
    public List A02;
    public List A03;
    public List A04;
    public List A05;
    public Account[] A06;
    public final C0Js A07;
    public final C273418w A08;
    public final C273418w A09;
    public final List A0A;
    public final List A0B;
    public final C56t A0C;

    public C30034E5x() {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        this.A07 = realtimeSinceBootClock;
        this.A08 = C273518x.A00(83307);
        this.A09 = C273518x.A00(83308);
        this.A0A = AnonymousClass001.A0t();
        this.A0B = AnonymousClass001.A0t();
        this.A0C = new C56t(new C1082556j());
    }

    @NeverInline
    public static void A01(C30034E5x c30034E5x, C41795Jni c41795Jni) {
        c41795Jni.A00("latest_fetch_time", String.valueOf(c30034E5x.A07.now()));
    }

    public C41795Jni A0F(int i) {
        int iA02 = AbstractC30035E5y.A02(this, i);
        C41795Jni c41795JniA05 = AbstractC30035E5y.A05("", new JRA("Fetch SSO Settings", new C22457Alx(iA02, 14, this)), iA02);
        if (i > 0) {
            Iterator it = this.A0A.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                C41795Jni c41795Jni = new C41795Jni("", AnonymousClass001.A0t(), C18N.A10(), null, null, 0);
                c41795Jni.A00("sso cache", strA0h);
                c41795JniA05.A01(c41795Jni);
            }
        }
        return c41795JniA05;
    }

    public C41795Jni A0G(int i) {
        int iA02 = AbstractC30035E5y.A02(this, i);
        C41795Jni c41795JniA05 = AbstractC30035E5y.A05("", new JRA("Fetch Waffle Holdout Status", new C22457Alx(iA02, 16, this)), iA02);
        if (i > 0) {
            Iterator it = this.A0B.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                C41795Jni c41795Jni = new C41795Jni("", AnonymousClass001.A0t(), C18N.A10(), null, null, 0);
                c41795Jni.A00("waffle holdout status", strA0h);
                c41795JniA05.A01(c41795Jni);
            }
        }
        return c41795JniA05;
    }

    @Override // p000X.AbstractC37439Hqf, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 832934913);
        this.A01 = C18P.A0L(this);
        AccountManager accountManager = AccountManager.get(requireContext());
        this.A00 = accountManager;
        if (accountManager == null) {
            str = "accountManager";
        } else {
            this.A06 = accountManager.getAccountsByType(C18M.A00(42));
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession != null) {
                ((AbstractC30035E5y) this).A00 = fbUserSession;
                View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
                C0DX.A08(-1710175904, iA05);
                return viewOnCreateView;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
