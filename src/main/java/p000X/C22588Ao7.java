package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.nux.ThreadDetailsNuxFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Ao7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22588Ao7 implements InterfaceC30531Og {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final Context A03;
    public final FbUserSession A04;
    public final InterfaceC90084Ig A05;

    @NeverInline
    public C22588Ao7(Context context, FbUserSession fbUserSession, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0W(fbUserSession, context, interfaceC90084Ig);
        this.A04 = fbUserSession;
        this.A03 = context;
        this.A05 = interfaceC90084Ig;
    }

    public static final void A00(C22588Ao7 c22588Ao7, FbSharedPreferences fbSharedPreferences) {
        C0X0 c0x0BjJ = c22588Ao7.A05.BjJ();
        if (c0x0BjJ == null || c0x0BjJ.A1S() || c0x0BjJ.A0B) {
            return;
        }
        new ThreadDetailsNuxFragment().A0x(c0x0BjJ, "ThreadDetailsNuxFragment");
        AbstractC22359AkK.A1Q(fbSharedPreferences.edit(), C28440Dad.A06);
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
            if (fbSharedPreferencesA0W.Ac7(C28440Dad.A06, false)) {
                return;
            }
            if (!this.A00) {
                ((C5Rw) C273318u.A05(this.A03, 99300)).A02(onThreadOpened.A01).A03(new DLw(this, fbSharedPreferencesA0W, 5));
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
