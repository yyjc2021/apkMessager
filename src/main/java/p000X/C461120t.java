package p000X;

import android.app.Activity;
import android.os.Build;
import com.facebook.common.time.RealtimeSinceBootClock;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.20t */
/* loaded from: classes2.dex */
public final class C461120t {
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final C273418w A05 = C273518x.A00(65663);
    public final AtomicBoolean A07 = new AtomicBoolean(false);
    public final C273418w A06 = C273518x.A00(65753);
    public final C273418w A04 = C273518x.A00(67665);

    public static final void A00(Activity activity, C461120t c461120t, boolean z) {
        String action = activity.getIntent().getAction();
        String stringExtra = activity.getIntent().getStringExtra("trigger") != null ? activity.getIntent().getStringExtra("trigger") : "";
        boolean booleanExtra = activity.getIntent().hasExtra("is_message_forward_or_room_call_create") ? activity.getIntent().getBooleanExtra("is_message_forward_or_room_call_create", false) : false;
        boolean booleanExtra2 = activity.getIntent().hasExtra("is_from_room_call_create_chat_heads") ? activity.getIntent().getBooleanExtra("is_from_room_call_create_chat_heads", false) : false;
        if ("com.facebook.orca.notify.ACTION_DIRECT_REPLY".equals(action) || "com.facebook.orca.notify.ACTION_LIKE".equals(action) || (!(stringExtra == null || stringExtra.length() == 0 || !stringExtra.equals("chathead_menu")) || booleanExtra || booleanExtra2)) {
            int i = c461120t.A00;
            int i2 = i - 1;
            if (z) {
                i2 = i + 1;
            }
            c461120t.A00 = i2;
        }
    }

    public final void A01() {
        if (((C1UO) C273418w.A0D(this.A04)).A01()) {
            this.A01 = true;
        }
    }

    public final void A02() {
        if (this.A01 || !this.A07.get()) {
            return;
        }
        C1BN.A09();
        C0M4 c0m4 = this.A05.A00;
        C48c c48cA0U = C18P.A0U(c0m4);
        C28051Cd c28051Cd = C1UP.A06;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c48cA0U.CkB(c28051Cd, timeUnit.toSeconds(((RealtimeSinceBootClock) C273418w.A0D(this.A06)).now()));
        c48cA0U.commit();
        C48c c48cA0U2 = C18P.A0U(c0m4);
        c48cA0U2.CkB(C1UP.A05, timeUnit.toSeconds(System.currentTimeMillis()));
        c48cA0U2.commit();
    }

    public final void A03() {
        if (this.A01) {
            this.A01 = false;
            return;
        }
        if (((C1UO) this.A04.A00.get()).A01()) {
            C0M4 c0m4 = this.A05.A00;
            int iAtr = C18N.A0R(c0m4).Atr(C1UP.A04, 0);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long seconds = timeUnit.toSeconds(((RealtimeSinceBootClock) C273418w.A0D(this.A06)).now());
            long seconds2 = timeUnit.toSeconds(System.currentTimeMillis());
            this.A07.set(Math.max(seconds - C18N.A0R(c0m4).AxM(C1UP.A06, seconds), seconds2 - C18N.A0R(c0m4).AxM(C1UP.A05, seconds2)) < ((long) iAtr));
        }
    }

    public final void A04(Activity activity) {
        String str = "Could not invoke setDisablePreviewScreenshots().";
        C0M4 c0m4 = this.A04.A00;
        if (((C1UO) c0m4.get()).A01()) {
            if (Build.VERSION.SDK_INT >= 33) {
                activity.setRecentsScreenshotEnabled(!((C1UO) c0m4.get()).A01());
                return;
            }
            try {
                Method method = Activity.class.getMethod("setDisablePreviewScreenshots", Boolean.TYPE);
                method.setAccessible(true);
                method.invoke(activity, Boolean.valueOf(((C1UO) c0m4.get()).A01()));
            } catch (IllegalAccessException | InvocationTargetException e) {
                e = e;
                C18960nH.A0Q("AuthAppLockState", e, str);
            } catch (NoSuchMethodException e2) {
                e = e2;
                str = "Could not get setDisablePreviewScreenshots().";
                C18960nH.A0Q("AuthAppLockState", e, str);
            }
        }
    }

    @NeverInline
    public final boolean A05() {
        return (!((C1UO) C273418w.A0D(this.A04)).A01() || this.A07.get() || this.A01) ? false : true;
    }
}
