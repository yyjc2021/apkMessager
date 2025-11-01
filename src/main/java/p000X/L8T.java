package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.screenshot.ScreenshotContentObserver;

/* loaded from: classes9.dex */
public abstract class L8T implements C45X {
    public final Context A00;
    public final C1GO A03 = (C1GO) C272118f.A01(65725);
    public final C96214f1 A05 = (C96214f1) C272118f.A01(131231);
    public final ScreenshotContentObserver A02 = (ScreenshotContentObserver) C272118f.A01(131232);
    public final OYU A06 = (OYU) C272118f.A01(131229);
    public final L77 A04 = (L77) C272118f.A01(65777);
    public final C273418w A01 = C273518x.A00(131233);

    public L8T(Context context) {
        this.A00 = context;
    }

    private final void A00() {
        Context context = this.A00;
        if (!((C105614xb) C273418w.A0D(this.A01)).A00(AbstractC93754aD.A0M(context))) {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            ScreenshotContentObserver screenshotContentObserver = this.A02;
            if (screenshotContentObserver == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            contentResolver.registerContentObserver(uri, true, screenshotContentObserver);
        }
        ScreenshotContentObserver screenshotContentObserver2 = this.A02;
        if (screenshotContentObserver2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        screenshotContentObserver2.A00 = this;
    }

    private final boolean A01() {
        L77 l77 = this.A04;
        if (l77 != null) {
            return l77.A09(AbstractC105624xc.A00(this.A00, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}));
        }
        throw AnonymousClass001.A0O();
    }

    public void A02() {
        C47655Mm0 c47655Mm0 = ((M0p) this).A00;
        if (c47655Mm0 != null) {
            LLK llk = c47655Mm0.A00;
            if (llk.A0S != null) {
                llk.A0T(MJR.A2B, C0RG.A00);
            }
        }
    }

    public final void A03() {
        AbstractC22360AkL.A1B(this.A01, AbstractC93754aD.A0M(this.A00));
        if (C18N.A1X(C1CO.A03(), 72341890808225664L) || A01()) {
            A00();
            OYU oyu = this.A06;
            if (oyu == null) {
                throw AnonymousClass001.A0O();
            }
            oyu.C0K("Manually started screenshot detector.");
        }
    }

    public final void A04() {
        Context context = this.A00;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
        C0M4 c0m4 = this.A01.A00;
        c0m4.get();
        if (((C105614xb) c0m4.get()).A00(fbUserSessionA0M)) {
            return;
        }
        c0m4.get();
        if (C18N.A1X(C1CO.A05(fbUserSessionA0M), 72341890808225664L) || A01()) {
            ScreenshotContentObserver screenshotContentObserver = this.A02;
            if (screenshotContentObserver == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            screenshotContentObserver.A06.get();
            if (!C18N.A1X(C1CO.A03(), 72341890808356738L) || screenshotContentObserver.A00 == this) {
                screenshotContentObserver.A00 = null;
            }
            if (!((C105614xb) c0m4.get()).A00(fbUserSessionA0M)) {
                context.getContentResolver().unregisterContentObserver(screenshotContentObserver);
            }
            OYU oyu = this.A06;
            if (oyu == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            oyu.C0J();
        }
    }

    public final void A05() {
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(this.A00);
        C0M4 c0m4 = this.A01.A00;
        c0m4.get();
        if (((C105614xb) c0m4.get()).A00(fbUserSessionA0M)) {
            return;
        }
        c0m4.get();
        if (C18N.A1X(C1CO.A05(fbUserSessionA0M), 72341890808225664L) || A01()) {
            A00();
            OYU oyu = this.A06;
            if (oyu == null) {
                throw AnonymousClass001.A0O();
            }
            oyu.C0K("App returned from background.");
        }
    }

    public final void A06() {
        ScreenshotContentObserver screenshotContentObserver = this.A02;
        if (screenshotContentObserver == null) {
            throw AnonymousClass001.A0O();
        }
        screenshotContentObserver.A01 = "screenshots";
    }

    @Override // p000X.C45X
    public void init() {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int i2;
        int iA03 = C0DX.A03(1025822104);
        if (!A01()) {
            OYU oyu = this.A06;
            if (oyu != null) {
                oyu.C9J("READ_EXTERNAL_STORAGE permission not granted.");
                C96214f1 c96214f1 = this.A05;
                if (c96214f1 != null) {
                    C2R7 c2r7A0H = ECF.A0H("screenshot_detection_failed");
                    c2r7A0H.A0E("failure_reason", "permission_check_failed");
                    C125485vS.A00(AbstractC44810L6p.A09(c96214f1.A00)).A03(c2r7A0H);
                    i2 = -1395163048;
                    C0DX.A09(i2, iA03);
                    return;
                }
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 895981385;
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -1713326079;
            }
            C0DX.A09(i, iA03);
            throw illegalStateExceptionA0P;
        }
        C1GO c1go = this.A03;
        if (c1go != null) {
            if (c1go.A0I()) {
                OYU oyu2 = this.A06;
                if (oyu2 != null) {
                    oyu2.C9J("App is in the background.");
                    i2 = 1285470739;
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = -1776126068;
                }
            } else {
                C96214f1 c96214f12 = this.A05;
                if (c96214f12 != null) {
                    C125485vS.A00(AbstractC44810L6p.A09(c96214f12.A00)).A03(ECF.A0H("screenshot_detection_started"));
                    i2 = 1285470739;
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = -675217060;
                }
            }
            C0DX.A09(i2, iA03);
            return;
        }
        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
        i = -1067058503;
        C0DX.A09(i, iA03);
        throw illegalStateExceptionA0P;
    }
}
