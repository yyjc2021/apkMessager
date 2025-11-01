package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.nux.ThreadDetailsNuxFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Dad, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28440Dad implements InterfaceC30531Og {
    public static final C28051Cd A06 = C1DM.A1h;
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final Context A03;
    public final FbUserSession A04;
    public final InterfaceC163717ku A05;

    @NeverInline
    public C28440Dad(Context context, FbUserSession fbUserSession, InterfaceC163717ku interfaceC163717ku) {
        C24750yX.A0G(interfaceC163717ku, 3);
        this.A04 = fbUserSession;
        this.A03 = context;
        this.A05 = interfaceC163717ku;
    }

    public static final void A00(C28440Dad c28440Dad, FbSharedPreferences fbSharedPreferences) {
        C0X0 childFragmentManager = c28440Dad.A05.getChildFragmentManager();
        if (childFragmentManager.A1S() || childFragmentManager.A0B) {
            return;
        }
        new ThreadDetailsNuxFragment().A0x(childFragmentManager, "ThreadDetailsNuxFragment");
        AbstractC22354AkF.A1X(fbSharedPreferences.edit(), A06, true);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        int iHashCode = str.hashCode();
        if (iHashCode != -1991585123) {
            if (iHashCode != -812952152) {
                if (iHashCode == 1942735149 && str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                    this.A01 = zA0Q;
                    return;
                }
            } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                this.A01 = false;
                return;
            }
        } else if (AbstractC22353AkE.A1b(str)) {
            OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
            C24750yX.A0G(onThreadOpened, 0);
            FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
            boolean zAc7 = fbSharedPreferencesA0W.Ac7(A06, false);
            ThreadKey threadKey = onThreadOpened.A01;
            if (zAc7 || threadKey.A16() || threadKey.A17()) {
                return;
            }
            if (!this.A00) {
                ((C5Rw) C273318u.A05(this.A03, 99300)).A02(threadKey).A03(new DLw(this, fbSharedPreferencesA0W, 6));
                return;
            } else {
                if (this.A02) {
                    A00(this, fbSharedPreferencesA0W);
                    return;
                }
                return;
            }
        }
        throw C18P.A0c(str);
    }
}
