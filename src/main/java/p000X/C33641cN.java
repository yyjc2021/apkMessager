package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1cN */
/* loaded from: classes2.dex */
public final class C33641cN {
    public static final Set A0P;
    public long A00;
    public C4EB A01;
    public C4EB A02;
    public C4EB A03;
    public C4EB A04;
    public AbstractC63282tf A05;
    public DialogC37024HhJ A06;
    public String A07;
    public final Context A08;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0G;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final AtomicBoolean A0N;
    public volatile boolean A0O;
    public final C273418w A0B = C273518x.A00(66262);
    public final C273418w A09 = C273518x.A00(67309);
    public final C273418w A0F = C273318u.A00(98516);
    public final C273418w A0A = C273518x.A00(67075);
    public final C273418w A0H = C273518x.A00(66011);
    public final C273418w A0M = C273518x.A00(65936);

    static {
        ImmutableSet immutableSetA03 = ImmutableSet.A03(C33651cP.A01, C33651cP.A10);
        C24750yX.A0C(immutableSetA03);
        A0P = immutableSetA03;
    }

    public C33641cN() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A08 = contextA00;
        this.A0D = C27791Ba.A00(contextA00, 65622);
        this.A0G = C273518x.A00(16422);
        this.A0J = C273318u.A00(16420);
        this.A0L = C273518x.A00(16398);
        this.A0C = C273318u.A00(67304);
        this.A0E = C273318u.A00(98458);
        this.A0K = C273518x.A00(66013);
        this.A0N = new AtomicBoolean(true);
        this.A0I = C273318u.A00(114906);
    }

    public static final void A00(Activity activity, C33641cN c33641cN) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString(AnonymousClass000.A00(138), AnonymousClass000.A00(145));
        bundleA0G.putString("session_expired_dialog_timestamp", String.valueOf(c33641cN.A00));
        ((C30781Pp) C273418w.A0D(c33641cN.A0A)).A02(activity, bundleA0G);
        activity.finish();
    }

    public static final void A01(final Activity activity, final C33641cN c33641cN, final FbUserSession fbUserSession, String str, int i) {
        C0M4 c0m4 = c33641cN.A0I.A00;
        C70413Kw c70413Kw = (C70413Kw) c0m4.get();
        String str2 = c33641cN.A07;
        C39B c39b = C39B.CLIENT_SESSION_ERROR_HANDLING;
        C70413Kw.A00(c70413Kw, C39F.SESSION_EXPIRATION_NO_AUTH_INIT, c39b, str2 != null ? C18O.A0c(str2) : null, null);
        LZ3 lz3 = new LZ3(activity, 0);
        lz3.A00 = 0;
        Iterator it = lz3.iterator();
        if (it.hasNext()) {
            AbstractC63852ut abstractC63852ut = (AbstractC63852ut) it.next();
            abstractC63852ut.A00();
            AbstractC59872nh.A00(abstractC63852ut, 0, abstractC63852ut.A01 << 8);
            throw C0RU.createAndThrow();
        }
        C0NH c0nhA0O = C18P.A0O();
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "fb4a_login_session_termination_exception");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("user_id", ((FbUserSessionImpl) C273418w.A05(c33641cN.A0H)).A00);
            c62112rgA0A.A7f("device_id", C30851Pw.A01(C272118f.A01(114698)));
            c62112rgA0A.A6X(TraceFieldType.ErrorCode, C18N.A0l(i));
            c62112rgA0A.A7f("error_message", str == null ? AbstractC22351AkC.A00(8) : str);
            c62112rgA0A.Beo();
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("errorCode %s errorMessage %s", Integer.valueOf(i), str);
        C09E c09e = new C09E();
        c09e.A02 = "session termination exception";
        c09e.A03 = strLocaleSafe;
        c09e.A00 = LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
        c0nhA0O.DBH(new C09D(c09e));
        if (activity.isFinishing()) {
            return;
        }
        DialogC37024HhJ dialogC37024HhJ = c33641cN.A06;
        if ((dialogC37024HhJ == null || !dialogC37024HhJ.isShowing()) && !c33641cN.A0O) {
            if (C18N.A1X(C1CO.A08(), 36324101790389440L)) {
                C70413Kw c70413Kw2 = (C70413Kw) c0m4.get();
                String str3 = c33641cN.A07;
                C70413Kw.A00(c70413Kw2, C39F.SESSION_EXPIRATION_SKIP_LOGOUT_DIALOG, c39b, str3 != null ? C18O.A0c(str3) : null, null);
                A00(activity, c33641cN);
                return;
            }
            c33641cN.A00 = System.currentTimeMillis();
            ((C44955LEa) AbstractC272018e.A05(131282)).A02(MJG.A0Y, ((FbUserSessionImpl) C273418w.A05(c33641cN.A0H)).A00);
            final C37893Hzj c37893Hzj = new C37893Hzj(activity);
            c37893Hzj.A03(2132018817);
            c33641cN.A0O = true;
            C70413Kw c70413Kw3 = (C70413Kw) c0m4.get();
            String str4 = c33641cN.A07;
            C70413Kw.A00(c70413Kw3, C39F.SESSION_EXPIRATION_DIALOG_SHOWN, c39b, str4 != null ? C18O.A0c(str4) : null, null);
            c37893Hzj.A02(2132018815);
            c37893Hzj.A05(new DialogInterface.OnClickListener() { // from class: X.3Mx
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    C33641cN c33641cN2 = c33641cN;
                    Set set = C33641cN.A0P;
                    C70413Kw c70413Kw4 = (C70413Kw) C273418w.A0D(c33641cN2.A0I);
                    String str5 = c33641cN2.A07;
                    C70413Kw.A00(c70413Kw4, C39F.SESSION_EXPIRATION_DIALOG_SHOWN, C39B.CLIENT_SESSION_ERROR_HANDLING, str5 != null ? C18O.A0c(str5) : null, null);
                    c33641cN2.A0O = false;
                    C33641cN.A00(activity, c33641cN2);
                }
            }, 2132018816);
            c37893Hzj.A0C(false);
            C273418w.A0E(c33641cN.A0L).execute(new Runnable() { // from class: X.3XT
                public static final String __redex_internal_original_name = "AuthenticationHelper$displayLogoutDialogIfNotFinishing$4";

                @Override // java.lang.Runnable
                public final void run() {
                    C33641cN c33641cN2 = this.A00;
                    DialogC37024HhJ dialogC37024HhJA00 = c37893Hzj.A00();
                    try {
                        dialogC37024HhJA00.show();
                    } catch (Throwable unused) {
                    }
                    Set set = C33641cN.A0P;
                    c33641cN2.A06 = dialogC37024HhJA00;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A02(Activity activity, C33641cN c33641cN) throws Throwable {
        int i;
        int i2;
        String dataString;
        if (activity instanceof InterfaceC33671cR) {
            ((InterfaceC16420iF) c33641cN.A0K.A00.get()).Bif("authentication", "authNotRequired");
            return true;
        }
        C02M.A05("AuthenticatedActivityHelper.isAuthenticated.appInitLock", -1263490858);
        try {
            if (((C273618z) c33641cN.A09.A00.get()).A04()) {
                C02M.A00(421219857);
                C02M.A05("AuthenticatedActivityHelper.isAuthenticated.isLoggedIn", -907461596);
                try {
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340387573732192L)) {
                        if (c33641cN.A07 == null || !C24750yX.areEqual(((FbUserSessionImpl) C273418w.A05(c33641cN.A0H)).A00, c33641cN.A07)) {
                            C02M.A00(629066540);
                            C02M.A05("AuthenticatedActivityHelper.isAuthenticated.authNotRequired", -446237923);
                            try {
                                Intent intent = activity.getIntent();
                                if (intent != null && (dataString = intent.getDataString()) != null && dataString.length() != 0) {
                                    Iterator it = A0P.iterator();
                                    while (it.hasNext()) {
                                        if (C24750yX.A0W(AnonymousClass001.A0h(it), 1, dataString)) {
                                            ((InterfaceC16420iF) C273418w.A0D(c33641cN.A0K)).Bif("authentication", "authNotRequiredUri");
                                            i2 = 1027777349;
                                        }
                                    }
                                }
                                C02M.A00(827819855);
                                ((InterfaceC16420iF) C273418w.A0D(c33641cN.A0K)).Bif("authentication", "notAuthed");
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                i = 1027638794;
                                C02M.A00(i);
                                throw th;
                            }
                        }
                        C273418w.A0G(c33641cN.A0M);
                        ((InterfaceC16420iF) C273418w.A0D(c33641cN.A0K)).Bif("authentication", "isLoggedIn");
                        i2 = -1088616445;
                    } else if (c33641cN.A07 != null && ((C4BJ) c33641cN.A0B.A00.get()).BYw() && C24750yX.areEqual(((FbUserSessionImpl) ((C19p) c33641cN.A0H.A00.get()).A02()).A00, c33641cN.A07)) {
                        c33641cN.A0M.A00.get();
                        ((InterfaceC16420iF) c33641cN.A0K.A00.get()).Bif("authentication", "isLoggedIn");
                        i2 = 62200606;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = -221708533;
                }
            } else {
                ((InterfaceC16420iF) C273418w.A0D(c33641cN.A0K)).Bif("authentication", "appInitLockIsInitialized");
                i2 = 1168119435;
            }
            C02M.A00(i2);
            return true;
        } catch (Throwable th3) {
            th = th3;
            i = 954331221;
        }
    }
}
