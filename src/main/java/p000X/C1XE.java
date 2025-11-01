package p000X;

import android.content.Context;
import android.hardware.input.InputManager;
import android.os.Build;
import android.os.Handler;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* renamed from: X.1XE */
/* loaded from: classes2.dex */
public class C1XE {
    public WeakReference A01;
    public final Handler A02;
    public final C02P A03;
    public final FbSharedPreferences A04;
    public final L77 A05;
    public final Context A07;
    public final WindowManager A08;
    public long A00 = ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS;
    public final Runnable A06 = new Runnable() { // from class: X.1XG
        public static final String __redex_internal_original_name = "DebugOverlayController$1";

        public C1XG() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference weakReference = this.A00.A01;
            if (weakReference.get() != null) {
                C65962yk c65962yk = (C65962yk) weakReference.get();
                c65962yk.A01.clear();
                C65962yk.A00(c65962yk);
                c65962yk.setVisibility(8);
            }
        }
    };

    public C1XE() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        WindowManager windowManager = (WindowManager) C28231Dh.A01(contextA00, 131208);
        Handler handler = (Handler) AbstractC272018e.A05(16396);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        L77 l77 = (L77) C272118f.A01(65777);
        this.A03 = (C02P) C272118f.A01(131141);
        this.A08 = windowManager;
        this.A07 = contextA00;
        this.A02 = handler;
        this.A04 = fbSharedPreferences;
        this.A05 = l77;
    }

    private void A00(WindowManager.LayoutParams layoutParams) {
        if (Build.VERSION.SDK_INT >= 31) {
            Context context = this.A07;
            if (context.getSystemService(InputManager.class) != null) {
                layoutParams.alpha = ((InputManager) context.getSystemService(InputManager.class)).getMaximumObscuringOpacityForTouch();
            }
        }
    }

    public C65962yk A01() {
        C65962yk c65962yk = new C65962yk(this.A07);
        if (this.A03 == C02P.A0X) {
            c65962yk.A00 = false;
            C65962yk.A00(c65962yk);
            c65962yk.setTypeface(c65962yk.getTypeface(), 1);
            c65962yk.setBackgroundColor(-16777216);
            c65962yk.setTextColor(-1);
            c65962yk.setTextSize(10.0f);
            this.A00 = 16000L;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2038, 24, -3);
        layoutParams.gravity = 51;
        A00(layoutParams);
        this.A08.addView(c65962yk, layoutParams);
        return c65962yk;
    }

    public void A02() {
        WeakReference weakReference = this.A01;
        if (weakReference == null || weakReference.get() == null) {
            this.A01 = new WeakReference(A01());
        }
    }

    public void A03(FbUserSession fbUserSession, C28R c28r, String str) {
        WeakReference weakReference = this.A01;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        C65962yk c65962yk = (C65962yk) weakReference.get();
        LinkedList linkedList = c65962yk.A01;
        C3Ao c3Ao = new C3Ao();
        c3Ao.A01 = str;
        c3Ao.A00 = c28r;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        linkedList.addFirst(c3Ao);
        if (linkedList.size() > 40) {
            linkedList.removeLast();
        }
        C65962yk.A00(c65962yk);
    }

    public void A04(C28R c28r, String str) {
        if (this.A04.Ac7((C28051Cd) C28S.A00.A06(c28r.A02), false) && this.A05.A0B()) {
            FbUserSession fbUserSessionA04 = C1BN.A04(this.A07);
            Handler handler = this.A02;
            Runnable runnable = this.A06;
            handler.removeCallbacks(runnable);
            handler.post(new C3ZW(fbUserSessionA04, this, c28r, str));
            handler.postDelayed(runnable, this.A00);
        }
    }

    public void A05(C28R c28r, String str, Object... objArr) {
        if (C18N.A1W(this.A04, C18N.A0S(C28S.A00, c28r.A02)) && this.A05.A0B()) {
            FbUserSession fbUserSessionA04 = C1BN.A04(this.A07);
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, objArr);
            Handler handler = this.A02;
            Runnable runnable = this.A06;
            handler.removeCallbacks(runnable);
            handler.post(new C3ZW(fbUserSessionA04, this, c28r, strLocaleSafe));
            handler.postDelayed(runnable, this.A00);
        }
    }
}
