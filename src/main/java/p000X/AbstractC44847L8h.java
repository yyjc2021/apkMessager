package p000X;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.push.fbpushtoken.RegisterPushTokenNoUserParams;
import com.facebook.push.fbpushtoken.RegisterPushTokenResult;
import com.facebook.push.fbpushtokencommon.RegisterPushTokenParams;
import com.facebook.push.fbpushtokencommon.ZRParams;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyStoreException;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.L8h, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44847L8h {
    public static boolean A04(FbUserSession fbUserSession, OperationResult operationResult, InterfaceC50466OUd interfaceC50466OUd, EnumC32161Yh enumC32161Yh, C5HH c5hh, String str) {
        int i;
        long jA02 = c5hh.A00(enumC32161Yh).A02();
        RegisterPushTokenResult registerPushTokenResult = (RegisterPushTokenResult) operationResult.A0A();
        if (registerPushTokenResult == null || !registerPushTokenResult.A02) {
            c5hh.A02(fbUserSession, enumC32161Yh, EnumC44852L8n.SERVER_FAILED, str, jA02);
            c5hh.A00(enumC32161Yh).A09();
            return false;
        }
        if (interfaceC50466OUd == null || (i = registerPushTokenResult.A00) == 0) {
            C32171Yi c32171YiA00 = c5hh.A00(enumC32161Yh);
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
            String str2 = fbUserSessionImpl.A04 ? "" : fbUserSessionImpl.A00;
            c32171YiA00.A04();
            C48c c48cA0V = C18P.A0V(c32171YiA00.A01);
            C4G1 c4g1 = c32171YiA00.A02;
            C48c c48cPutBoolean = c48cA0V.putBoolean(c4g1.A03, true);
            c48cPutBoolean.CkB(c4g1.A02, C18P.A0D(c32171YiA00.A00));
            c48cPutBoolean.CkF(c4g1.A0D, str2);
            c48cPutBoolean.commit();
            c5hh.A02(fbUserSession, enumC32161Yh, EnumC44852L8n.SUCCESS, str, jA02);
            if (EnumC32161Yh.FCM.equals(enumC32161Yh)) {
                c5hh.A00(EnumC32161Yh.FBNS).A09();
                c5hh.A00(EnumC32161Yh.FBNS_LITE).A09();
                return true;
            }
        } else {
            c5hh.A02(fbUserSession, enumC32161Yh, EnumC44852L8n.INVALID_TOKEN, str, jA02);
            interfaceC50466OUd.CMK(fbUserSession, i);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(Bundle bundle, FbUserSession fbUserSession, InterfaceC50466OUd interfaceC50466OUd, EnumC32161Yh enumC32161Yh, String str) {
        boolean z;
        boolean z2;
        FbUserSession fbUserSessionA06;
        QuickPerformanceLogger quickPerformanceLogger;
        int i;
        RunnableC44848L8i runnableC44848L8i = (RunnableC44848L8i) this;
        C18O.A12(runnableC44848L8i.A02);
        if (C18P.A1Q(98344)) {
            z = ((C2AO) runnableC44848L8i.A06.get()).A09();
        }
        runnableC44848L8i.A08.get();
        boolean zA01 = C469524r.A01(fbUserSession);
        if ((runnableC44848L8i.A07.get() != C02P.A0Q || zA01) && AbstractC272018e.A05(66266) != null) {
            z2 = ((String) AbstractC272018e.A05(66266)).equals(((FbUserSessionImpl) fbUserSession).A00) ? false : true;
        }
        if (!z) {
            i = z2 ? 69406 : 98345;
            fbUserSessionA06 = fbUserSession;
            boolean z3 = !z2 || z;
            ((C5HH) runnableC44848L8i.A04.get()).A02(fbUserSession, enumC32161Yh, EnumC44852L8n.ATTEMPT, RunnableC44848L8i.__redex_internal_original_name, -1L);
            quickPerformanceLogger = (QuickPerformanceLogger) ((C5JJ) runnableC44848L8i.A01.get()).A01.getValue();
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerPoint(875314571, C44853L8o.A00.A00);
            }
            C1E6.A0C(runnableC44848L8i.A05, new C49938O4x(runnableC44848L8i, interfaceC50466OUd, fbUserSession, enumC32161Yh, str, 0, z3), C1ER.A00(C1EO.A00(bundle, fbUserSessionA06, CallerContext.A0B(RunnableC44848L8i.__redex_internal_original_name), (BlueServiceOperationFactory) runnableC44848L8i.A03.get(), str, 1861362753), true));
        }
        ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A05(i);
        if (viewerContext != null) {
            bundle.putParcelable("overridden_viewer_context", viewerContext);
            fbUserSessionA06 = C18O.A0C().A06(viewerContext);
        } else {
            fbUserSessionA06 = fbUserSession;
        }
        if (z2) {
        }
        ((C5HH) runnableC44848L8i.A04.get()).A02(fbUserSession, enumC32161Yh, EnumC44852L8n.ATTEMPT, RunnableC44848L8i.__redex_internal_original_name, -1L);
        quickPerformanceLogger = (QuickPerformanceLogger) ((C5JJ) runnableC44848L8i.A01.get()).A01.getValue();
        if (quickPerformanceLogger != null) {
        }
        C1E6.A0C(runnableC44848L8i.A05, new C49938O4x(runnableC44848L8i, interfaceC50466OUd, fbUserSession, enumC32161Yh, str, 0, z3), C1ER.A00(C1EO.A00(bundle, fbUserSessionA06, CallerContext.A0B(RunnableC44848L8i.__redex_internal_original_name), (BlueServiceOperationFactory) runnableC44848L8i.A03.get(), str, 1861362753), true));
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x038e, code lost:
    
        r37 = p000X.C3lY.A00(r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0339 A[Catch: all -> 0x03d4, TryCatch #3 {, blocks: (B:20:0x00b2, B:23:0x00c5, B:25:0x00d0, B:27:0x00d4, B:29:0x00d8, B:36:0x00eb, B:38:0x0106, B:40:0x0125, B:41:0x0129, B:42:0x013c, B:53:0x0190, B:55:0x01ac, B:57:0x01c1, B:59:0x01f3, B:73:0x0276, B:75:0x027a, B:76:0x0284, B:81:0x02cd, B:83:0x02d1, B:85:0x02d7, B:86:0x02d9, B:88:0x02df, B:89:0x02e1, B:91:0x02e7, B:92:0x02e9, B:94:0x02fb, B:95:0x02fd, B:99:0x0321, B:101:0x0339, B:102:0x033d, B:103:0x0345, B:105:0x034b, B:107:0x0355, B:109:0x035d, B:112:0x0366, B:114:0x036c, B:115:0x0370, B:117:0x0376, B:119:0x0386, B:121:0x038e, B:128:0x03ab, B:125:0x0398, B:127:0x03a7, B:98:0x030a, B:60:0x0210, B:61:0x0216, B:62:0x0217, B:63:0x0222, B:64:0x0223, B:65:0x022e, B:67:0x0230, B:72:0x0261, B:69:0x0241, B:71:0x0252, B:44:0x0144, B:46:0x014c, B:48:0x0152, B:49:0x0159, B:51:0x0178, B:52:0x017c), top: B:137:0x00b2, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x034b A[Catch: NullPointerException -> 0x0392, all -> 0x03d4, TryCatch #1 {NullPointerException -> 0x0392, blocks: (B:103:0x0345, B:105:0x034b, B:107:0x0355, B:109:0x035d, B:112:0x0366, B:114:0x036c, B:115:0x0370, B:117:0x0376, B:119:0x0386, B:121:0x038e), top: B:135:0x0345 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0398 A[Catch: all -> 0x03d4, TRY_ENTER, TryCatch #3 {, blocks: (B:20:0x00b2, B:23:0x00c5, B:25:0x00d0, B:27:0x00d4, B:29:0x00d8, B:36:0x00eb, B:38:0x0106, B:40:0x0125, B:41:0x0129, B:42:0x013c, B:53:0x0190, B:55:0x01ac, B:57:0x01c1, B:59:0x01f3, B:73:0x0276, B:75:0x027a, B:76:0x0284, B:81:0x02cd, B:83:0x02d1, B:85:0x02d7, B:86:0x02d9, B:88:0x02df, B:89:0x02e1, B:91:0x02e7, B:92:0x02e9, B:94:0x02fb, B:95:0x02fd, B:99:0x0321, B:101:0x0339, B:102:0x033d, B:103:0x0345, B:105:0x034b, B:107:0x0355, B:109:0x035d, B:112:0x0366, B:114:0x036c, B:115:0x0370, B:117:0x0376, B:119:0x0386, B:121:0x038e, B:128:0x03ab, B:125:0x0398, B:127:0x03a7, B:98:0x030a, B:60:0x0210, B:61:0x0216, B:62:0x0217, B:63:0x0222, B:64:0x0223, B:65:0x022e, B:67:0x0230, B:72:0x0261, B:69:0x0241, B:71:0x0252, B:44:0x0144, B:46:0x014c, B:48:0x0152, B:49:0x0159, B:51:0x0178, B:52:0x017c), top: B:137:0x00b2, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x027a A[Catch: all -> 0x03d4, TryCatch #3 {, blocks: (B:20:0x00b2, B:23:0x00c5, B:25:0x00d0, B:27:0x00d4, B:29:0x00d8, B:36:0x00eb, B:38:0x0106, B:40:0x0125, B:41:0x0129, B:42:0x013c, B:53:0x0190, B:55:0x01ac, B:57:0x01c1, B:59:0x01f3, B:73:0x0276, B:75:0x027a, B:76:0x0284, B:81:0x02cd, B:83:0x02d1, B:85:0x02d7, B:86:0x02d9, B:88:0x02df, B:89:0x02e1, B:91:0x02e7, B:92:0x02e9, B:94:0x02fb, B:95:0x02fd, B:99:0x0321, B:101:0x0339, B:102:0x033d, B:103:0x0345, B:105:0x034b, B:107:0x0355, B:109:0x035d, B:112:0x0366, B:114:0x036c, B:115:0x0370, B:117:0x0376, B:119:0x0386, B:121:0x038e, B:128:0x03ab, B:125:0x0398, B:127:0x03a7, B:98:0x030a, B:60:0x0210, B:61:0x0216, B:62:0x0217, B:63:0x0222, B:64:0x0223, B:65:0x022e, B:67:0x0230, B:72:0x0261, B:69:0x0241, B:71:0x0252, B:44:0x0144, B:46:0x014c, B:48:0x0152, B:49:0x0159, B:51:0x0178, B:52:0x017c), top: B:137:0x00b2, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02d1 A[Catch: all -> 0x03d4, TryCatch #3 {, blocks: (B:20:0x00b2, B:23:0x00c5, B:25:0x00d0, B:27:0x00d4, B:29:0x00d8, B:36:0x00eb, B:38:0x0106, B:40:0x0125, B:41:0x0129, B:42:0x013c, B:53:0x0190, B:55:0x01ac, B:57:0x01c1, B:59:0x01f3, B:73:0x0276, B:75:0x027a, B:76:0x0284, B:81:0x02cd, B:83:0x02d1, B:85:0x02d7, B:86:0x02d9, B:88:0x02df, B:89:0x02e1, B:91:0x02e7, B:92:0x02e9, B:94:0x02fb, B:95:0x02fd, B:99:0x0321, B:101:0x0339, B:102:0x033d, B:103:0x0345, B:105:0x034b, B:107:0x0355, B:109:0x035d, B:112:0x0366, B:114:0x036c, B:115:0x0370, B:117:0x0376, B:119:0x0386, B:121:0x038e, B:128:0x03ab, B:125:0x0398, B:127:0x03a7, B:98:0x030a, B:60:0x0210, B:61:0x0216, B:62:0x0217, B:63:0x0222, B:64:0x0223, B:65:0x022e, B:67:0x0230, B:72:0x0261, B:69:0x0241, B:71:0x0252, B:44:0x0144, B:46:0x014c, B:48:0x0152, B:49:0x0159, B:51:0x0178, B:52:0x017c), top: B:137:0x00b2, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x030a A[Catch: all -> 0x03d4, TryCatch #3 {, blocks: (B:20:0x00b2, B:23:0x00c5, B:25:0x00d0, B:27:0x00d4, B:29:0x00d8, B:36:0x00eb, B:38:0x0106, B:40:0x0125, B:41:0x0129, B:42:0x013c, B:53:0x0190, B:55:0x01ac, B:57:0x01c1, B:59:0x01f3, B:73:0x0276, B:75:0x027a, B:76:0x0284, B:81:0x02cd, B:83:0x02d1, B:85:0x02d7, B:86:0x02d9, B:88:0x02df, B:89:0x02e1, B:91:0x02e7, B:92:0x02e9, B:94:0x02fb, B:95:0x02fd, B:99:0x0321, B:101:0x0339, B:102:0x033d, B:103:0x0345, B:105:0x034b, B:107:0x0355, B:109:0x035d, B:112:0x0366, B:114:0x036c, B:115:0x0370, B:117:0x0376, B:119:0x0386, B:121:0x038e, B:128:0x03ab, B:125:0x0398, B:127:0x03a7, B:98:0x030a, B:60:0x0210, B:61:0x0216, B:62:0x0217, B:63:0x0222, B:64:0x0223, B:65:0x022e, B:67:0x0230, B:72:0x0261, B:69:0x0241, B:71:0x0252, B:44:0x0144, B:46:0x014c, B:48:0x0152, B:49:0x0159, B:51:0x0178, B:52:0x017c), top: B:137:0x00b2, inners: #4, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A06(FbUserSession fbUserSession, InterfaceC50466OUd interfaceC50466OUd, EnumC32161Yh enumC32161Yh, C5HH c5hh) {
        long jA02;
        String strEncodeToString;
        String str;
        EnumC32161Yh enumC32161Yh2;
        StringBuilder sbA0k;
        EnumC44852L8n enumC44852L8n;
        C0CW c0cw;
        Object obj;
        String str2;
        String str3;
        C78773lK c78773lK;
        String str4;
        InterfaceC50466OUd interfaceC50466OUd2;
        Bundle bundle;
        NotificationManager notificationManager;
        List<NotificationChannel> notificationChannels;
        L8Z l8z;
        KeyPair keyPair;
        EnumC44852L8n enumC44852L8n2;
        boolean zAsBoolean = ((TriState) C272118f.A01(66152)).asBoolean(false);
        boolean z = ((FbUserSessionImpl) C18O.A0C().A02()).A04;
        if (!z || (c5hh.A03() && zAsBoolean)) {
            C32171Yi c32171YiA00 = c5hh.A00(enumC32161Yh);
            if (!AbstractC29281Ij.A0A(c32171YiA00.A04())) {
                if (z && zAsBoolean) {
                    String strA05 = c32171YiA00.A05();
                    String strA04 = c32171YiA00.A04();
                    C0M4 c0m4 = c5hh.A02;
                    c0m4.get();
                    c0m4.get();
                    String strA0k = AbstractC10760Rg.A0k("256002347743983", "|", AnonymousClass000.A00(8));
                    String strA03 = c32171YiA00.A03();
                    String strA06 = c32171YiA00.A06(fbUserSession);
                    RegisterPushTokenNoUserParams registerPushTokenNoUserParams = new RegisterPushTokenNoUserParams();
                    registerPushTokenNoUserParams.A04 = strA05;
                    registerPushTokenNoUserParams.A03 = strA04;
                    registerPushTokenNoUserParams.A00 = strA0k;
                    registerPushTokenNoUserParams.A01 = strA03;
                    registerPushTokenNoUserParams.A02 = strA06;
                    Bundle bundleA07 = ECG.A07();
                    bundleA07.putParcelable("registerPushTokenNoUserParams", registerPushTokenNoUserParams);
                    str4 = "register_push_no_user";
                    interfaceC50466OUd2 = null;
                    bundle = bundleA07;
                } else {
                    synchronized (c5hh) {
                        String str5 = ((FbUserSessionImpl) fbUserSession).A00;
                        String str6 = (String) AbstractC272018e.A05(66266);
                        String str7 = str6;
                        if (str6 == null) {
                            str7 = str5;
                        }
                        boolean zEquals = TextUtils.equals(str5, str6);
                        boolean z2 = false;
                        if (c5hh.A03() && (enumC32161Yh == EnumC32161Yh.GCM || enumC32161Yh == EnumC32161Yh.FCM || enumC32161Yh == EnumC32161Yh.GCM_V3)) {
                            z2 = true;
                        }
                        String str8 = null;
                        if (z2) {
                            long jA0D = C18P.A0D(c5hh.A00);
                            C5HI c5hi = c5hh.A05;
                            if (TimeUnit.DAYS.convert(jA0D - c5hi.A03(str5), TimeUnit.MILLISECONDS) >= 7) {
                                C0M4 c0m42 = c5hh.A01;
                                c0m42.get();
                                byte[] bArr = new byte[32];
                                AbstractC44811L6q.A1T(bArr);
                                strEncodeToString = Base64.encodeToString(bArr, 0);
                                jA02 = (((((((Mp0) c0m42.get()).A00.A01(str7) != -1 ? r3.A01(str7) : -1) + 1) + 256) % 256) & 255) | (Long.parseLong(str7) << 8);
                                str = "AES_GCM";
                            } else {
                                jA02 = c5hi.A02(str7);
                                if (jA02 == -1 || c5hi.A04(str7, jA02) == null) {
                                    C0M4 c0m43 = c5hh.A01;
                                    c0m43.get();
                                    byte[] bArr2 = new byte[32];
                                    AbstractC44811L6q.A1T(bArr2);
                                    strEncodeToString = Base64.encodeToString(bArr2, 0);
                                    jA02 = (((((((Mp0) c0m43.get()).A00.A01(str7) != -1 ? r3.A01(str7) : -1) + 1) + 256) % 256) & 255) | (Long.parseLong(str7) << 8);
                                    str = "AES_GCM";
                                } else {
                                    strEncodeToString = c5hi.A04(str7, jA02);
                                    str = "AES_GCM";
                                }
                            }
                            c5hi.A05(str5, strEncodeToString, jA02);
                        } else {
                            jA02 = -1;
                            strEncodeToString = null;
                            str = null;
                        }
                        try {
                            try {
                                l8z = new L8Z(new L8Y(C18P.A0H()), null);
                                keyPair = l8z.A01;
                            } catch (InvalidAlgorithmParameterException e) {
                                e = e;
                                C18960nH.A05(C5HH.class, e.toString(), e);
                                enumC32161Yh2 = EnumC32161Yh.FCM;
                                sbA0k = AnonymousClass001.A0k();
                                enumC44852L8n = EnumC44852L8n.HPKE_INVALID_PARAM_EXCEPTION;
                                sbA0k.append(enumC44852L8n);
                                AnonymousClass001.A1H(sbA0k, e);
                                c5hh.A02(fbUserSession, enumC32161Yh2, sbA0k.toString(), "shared", -1L);
                                c0cw = C0CW.A02;
                                obj = c0cw.A00;
                                if (obj == null) {
                                }
                                ZRParams zRParamsA01 = c5hh.A01(enumC32161Yh);
                                long jA0B = C18N.A0B(C1CO.A08(), 36603549544160145L);
                                String strA042 = c32171YiA00.A04();
                                String strA032 = c32171YiA00.A03();
                                String strA062 = c32171YiA00.A06(fbUserSession);
                                int iA00 = BuildConstants.A00();
                                C0M4 c0m44 = c5hh.A03;
                                C44849L8j c44849L8j = (C44849L8j) c0m44.get();
                                C17410kN c17410kN = c44849L8j.A00;
                                if ("true".equals(c17410kN.A00("com.facebook.vi", c17410kN.A00.getPackageName()))) {
                                }
                                c78773lK = c44849L8j.A01;
                                if (c78773lK != null) {
                                }
                                C78773lK c78773lK2 = ((C44849L8j) c0m44.get()).A01;
                                if (c78773lK2 != null) {
                                }
                                String strA052 = c32171YiA00.A05();
                                int iA002 = c32171YiA00.A00();
                                C0M4 c0m45 = c5hh.A04;
                                NotificationManager notificationManager2 = ((C44851L8l) c0m45.get()).A02.A00;
                                if (notificationManager2 != null) {
                                }
                                C44851L8l c44851L8l = (C44851L8l) c0m45.get();
                                int iA003 = -1;
                                try {
                                    notificationManager = c44851L8l.A02.A00;
                                    if (notificationManager != null) {
                                    }
                                } catch (NullPointerException unused) {
                                }
                                A05(bundle, fbUserSession, interfaceC50466OUd2, enumC32161Yh, str4);
                                return true;
                            } catch (KeyStoreException e2) {
                                e = e2;
                                C18960nH.A05(C5HH.class, e.toString(), e);
                                enumC32161Yh2 = EnumC32161Yh.FCM;
                                sbA0k = AnonymousClass001.A0k();
                                enumC44852L8n = EnumC44852L8n.HPKE_KEYSTORE_EXCEPTION;
                                sbA0k.append(enumC44852L8n);
                                AnonymousClass001.A1H(sbA0k, e);
                                c5hh.A02(fbUserSession, enumC32161Yh2, sbA0k.toString(), "shared", -1L);
                                c0cw = C0CW.A02;
                                obj = c0cw.A00;
                                if (obj == null) {
                                }
                                ZRParams zRParamsA012 = c5hh.A01(enumC32161Yh);
                                long jA0B2 = C18N.A0B(C1CO.A08(), 36603549544160145L);
                                String strA0422 = c32171YiA00.A04();
                                String strA0322 = c32171YiA00.A03();
                                String strA0622 = c32171YiA00.A06(fbUserSession);
                                int iA004 = BuildConstants.A00();
                                C0M4 c0m442 = c5hh.A03;
                                C44849L8j c44849L8j2 = (C44849L8j) c0m442.get();
                                C17410kN c17410kN2 = c44849L8j2.A00;
                                if ("true".equals(c17410kN2.A00("com.facebook.vi", c17410kN2.A00.getPackageName()))) {
                                }
                                c78773lK = c44849L8j2.A01;
                                if (c78773lK != null) {
                                }
                                C78773lK c78773lK22 = ((C44849L8j) c0m442.get()).A01;
                                if (c78773lK22 != null) {
                                }
                                String strA0522 = c32171YiA00.A05();
                                int iA0022 = c32171YiA00.A00();
                                C0M4 c0m452 = c5hh.A04;
                                NotificationManager notificationManager22 = ((C44851L8l) c0m452.get()).A02.A00;
                                if (notificationManager22 != null) {
                                }
                                C44851L8l c44851L8l2 = (C44851L8l) c0m452.get();
                                int iA0032 = -1;
                                notificationManager = c44851L8l2.A02.A00;
                                if (notificationManager != null) {
                                }
                                A05(bundle, fbUserSession, interfaceC50466OUd2, enumC32161Yh, str4);
                                return true;
                            }
                        } catch (MLc e3) {
                            e = e3;
                            C18960nH.A05(C5HH.class, e.toString(), e);
                            enumC32161Yh2 = EnumC32161Yh.FCM;
                            sbA0k = AnonymousClass001.A0k();
                            enumC44852L8n = EnumC44852L8n.HPKE_KEYPAIR_NOT_FOUND_EXCEPTION;
                            sbA0k.append(enumC44852L8n);
                            AnonymousClass001.A1H(sbA0k, e);
                            c5hh.A02(fbUserSession, enumC32161Yh2, sbA0k.toString(), "shared", -1L);
                            c0cw = C0CW.A02;
                            obj = c0cw.A00;
                            if (obj == null) {
                            }
                            ZRParams zRParamsA0122 = c5hh.A01(enumC32161Yh);
                            long jA0B22 = C18N.A0B(C1CO.A08(), 36603549544160145L);
                            String strA04222 = c32171YiA00.A04();
                            String strA03222 = c32171YiA00.A03();
                            String strA06222 = c32171YiA00.A06(fbUserSession);
                            int iA0042 = BuildConstants.A00();
                            C0M4 c0m4422 = c5hh.A03;
                            C44849L8j c44849L8j22 = (C44849L8j) c0m4422.get();
                            C17410kN c17410kN22 = c44849L8j22.A00;
                            if ("true".equals(c17410kN22.A00("com.facebook.vi", c17410kN22.A00.getPackageName()))) {
                            }
                            c78773lK = c44849L8j22.A01;
                            if (c78773lK != null) {
                            }
                            C78773lK c78773lK222 = ((C44849L8j) c0m4422.get()).A01;
                            if (c78773lK222 != null) {
                            }
                            String strA05222 = c32171YiA00.A05();
                            int iA00222 = c32171YiA00.A00();
                            C0M4 c0m4522 = c5hh.A04;
                            NotificationManager notificationManager222 = ((C44851L8l) c0m4522.get()).A02.A00;
                            if (notificationManager222 != null) {
                            }
                            C44851L8l c44851L8l22 = (C44851L8l) c0m4522.get();
                            int iA00322 = -1;
                            notificationManager = c44851L8l22.A02.A00;
                            if (notificationManager != null) {
                            }
                            if (zEquals) {
                                RegisterPushTokenParams registerPushTokenParams = new RegisterPushTokenParams(zRParamsA0122, Long.valueOf(jA0B22), strA04222, strA03222, strA06222, strA05222, strEncodeToString, str, str2, str3, str8, iA0042, i, iA00222, iA00322, jMax, jA02, (zEquals && C18N.A1X(C1CO.A03(), 2378182228552188218L)) ? Long.parseLong(str5) : 0L, zAreNotificationsEnabled);
                                Bundle bundleA0G = C18N.A0G();
                                bundleA0G.putParcelable("registerPushTokenParams", registerPushTokenParams);
                                str4 = "register_push";
                                interfaceC50466OUd2 = interfaceC50466OUd;
                                bundle = bundleA0G;
                            }
                            A05(bundle, fbUserSession, interfaceC50466OUd2, enumC32161Yh, str4);
                            return true;
                        }
                        if (!(keyPair.getPublic() instanceof ECPublicKey)) {
                            throw new KeyStoreException(AbstractC93724aA.A00(753));
                        }
                        AbstractC44842L8c.A00(((ECPublicKey) keyPair.getPublic()).getW());
                        if (!(keyPair.getPrivate() instanceof ECPrivateKey)) {
                            throw new KeyStoreException(AbstractC93724aA.A00(752));
                        }
                        String str9 = l8z.A00;
                        String hexString = Long.toHexString((EnumC44844L8e.A02.mValue << 48) + (EnumC44845L8f.DHKEM_P256_SHA256.mValue << 32) + (EnumC44846L8g.A02.mValue << 16) + (EnumC44843L8d.BASE.mValue << 8));
                        if (!(keyPair.getPublic() instanceof ECPublicKey)) {
                            throw AnonymousClass001.A0q("Non-EC keys are not supported for encoding");
                        }
                        c0cw = new C0CW(new C44850L8k(hexString, AbstractC44811L6q.A0l(AbstractC44842L8c.A01(((ECPublicKey) keyPair.getPublic()).getW())), str9));
                        obj = c0cw.A00;
                        if (obj == null) {
                            C44850L8k c44850L8k = (C44850L8k) obj;
                            str8 = c44850L8k.A01;
                            str3 = c44850L8k.A02;
                            str2 = c44850L8k.A00;
                        } else {
                            str2 = null;
                            str3 = null;
                        }
                        ZRParams zRParamsA01222 = c5hh.A01(enumC32161Yh);
                        long jA0B222 = C18N.A0B(C1CO.A08(), 36603549544160145L);
                        String strA042222 = c32171YiA00.A04();
                        String strA032222 = c32171YiA00.A03();
                        String strA062222 = c32171YiA00.A06(fbUserSession);
                        int iA00422 = BuildConstants.A00();
                        C0M4 c0m44222 = c5hh.A03;
                        C44849L8j c44849L8j222 = (C44849L8j) c0m44222.get();
                        C17410kN c17410kN222 = c44849L8j222.A00;
                        int i = "true".equals(c17410kN222.A00("com.facebook.vi", c17410kN222.A00.getPackageName())) ? 2 : 0;
                        c78773lK = c44849L8j222.A01;
                        if (c78773lK != null) {
                            if (c78773lK.A04()) {
                                i |= 16;
                            }
                            if (c78773lK.A06()) {
                                i |= 32;
                            }
                            if (c78773lK.A03()) {
                                i |= 64;
                            }
                            if (((C40321pS) C273418w.A0D(c78773lK.A06)).A00().A02()) {
                                i |= 128;
                            }
                        }
                        C78773lK c78773lK2222 = ((C44849L8j) c0m44222.get()).A01;
                        long jMax = c78773lK2222 != null ? 0L : Math.max(0L, ((C40321pS) C273418w.A0D(c78773lK2222.A06)).A00().A00 * 1000);
                        String strA052222 = c32171YiA00.A05();
                        int iA002222 = c32171YiA00.A00();
                        C0M4 c0m45222 = c5hh.A04;
                        NotificationManager notificationManager2222 = ((C44851L8l) c0m45222.get()).A02.A00;
                        boolean zAreNotificationsEnabled = notificationManager2222 != null ? notificationManager2222.areNotificationsEnabled() : true;
                        C44851L8l c44851L8l222 = (C44851L8l) c0m45222.get();
                        int iA003222 = -1;
                        notificationManager = c44851L8l222.A02.A00;
                        if (notificationManager != null) {
                            C0M4 c0m46 = c44851L8l222.A01;
                            if ((c0m46.get() == C02P.A0D || c0m46.get() == C02P.A0Q || c0m46.get() == C02P.A0j) && (notificationChannels = notificationManager.getNotificationChannels()) != null) {
                                Iterator<NotificationChannel> it = notificationChannels.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    NotificationChannel next = it.next();
                                    String strA01 = C3lY.A01(next.getId());
                                    if (strA01 != null && strA01.equals("messenger_orca_050_messaging")) {
                                        break;
                                    }
                                }
                            }
                        }
                        RegisterPushTokenParams registerPushTokenParams2 = new RegisterPushTokenParams(zRParamsA01222, Long.valueOf(jA0B222), strA042222, strA032222, strA062222, strA052222, strEncodeToString, str, str2, str3, str8, iA00422, i, iA002222, iA003222, jMax, jA02, (zEquals && C18N.A1X(C1CO.A03(), 2378182228552188218L)) ? Long.parseLong(str5) : 0L, zAreNotificationsEnabled);
                    }
                    Bundle bundleA0G2 = C18N.A0G();
                    bundleA0G2.putParcelable("registerPushTokenParams", registerPushTokenParams2);
                    str4 = "register_push";
                    interfaceC50466OUd2 = interfaceC50466OUd;
                    bundle = bundleA0G2;
                }
                A05(bundle, fbUserSession, interfaceC50466OUd2, enumC32161Yh, str4);
                return true;
            }
            C18960nH.A0C(AbstractC44847L8h.class, "Registration id is empty for %s, should not register with facebook", enumC32161Yh.name());
            enumC44852L8n2 = EnumC44852L8n.NO_TOKEN;
        } else {
            enumC44852L8n2 = EnumC44852L8n.AUTH_NO_USER;
        }
        c5hh.A02(fbUserSession, enumC32161Yh, enumC44852L8n2, "shared", -1L);
        return false;
    }

    public boolean A07(FbUserSession fbUserSession, EnumC32161Yh enumC32161Yh, C5HH c5hh, String str, Throwable th) {
        long jA02 = c5hh.A00(enumC32161Yh).A02();
        StringBuilder sbA0o = AnonymousClass001.A0o("FAILED");
        boolean z = th instanceof ServiceException;
        if (z) {
            ServiceException serviceException = (ServiceException) th;
            sbA0o.append('_');
            AnonymousClass001.A1H(sbA0o, serviceException.errorCode);
            ApiErrorResult apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException);
            if (apiErrorResultA0A != null) {
                sbA0o.append('_');
                sbA0o.append(apiErrorResultA0A.A00());
            }
        } else {
            sbA0o.append("_");
            sbA0o.append(AnonymousClass001.A0X(th));
            AbstractC36438HSt.A1W("_", sbA0o, th);
        }
        c5hh.A02(fbUserSession, enumC32161Yh, sbA0o.toString(), str, jA02);
        c5hh.A00(enumC32161Yh).A09();
        EnumC37701k2 enumC37701k2A01 = z ? ((ServiceException) th).errorCode : C3K8.A01(th);
        return enumC37701k2A01 == EnumC37701k2.CONNECTION_FAILURE || enumC37701k2A01 == EnumC37701k2.ORCA_SERVICE_IPC_FAILURE || enumC37701k2A01 == EnumC37701k2.HTTP_500_CLASS;
    }
}
