package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.unseencount.SecurityAlertsUnseenCountProvider;
import com.facebook.messaging.metab.plugins.unseencount.MeTabSettingUnseenCountProvider;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.5t9 */
/* loaded from: classes4.dex */
public final class C124255t9 {
    public final C124265tA A00;

    public C124255t9(C124265tA c124265tA) {
        this.A00 = c124265tA;
    }

    public static C124255t9 A00(Context context, FbUserSession fbUserSession, InterfaceC162487io interfaceC162487io) {
        return new C124255t9((C124265tA) C1Y5.A00("com_facebook_messaging_settings_plugins_interfaces_mesettings_unseencount_MeSettingsUnseenCountProviderSpec", "All", new Object[]{context, interfaceC162487io, fbUserSession}));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0053 A[Catch: Exception -> 0x00c2, all -> 0x00c4, TRY_LEAVE, TryCatch #1 {Exception -> 0x00c2, blocks: (B:53:0x002c, B:55:0x003d, B:58:0x0053, B:67:0x0076, B:68:0x0092, B:70:0x0098, B:71:0x00ac), top: B:87:0x001b, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A01(String str) {
        int iA0F;
        long j;
        C124275tB c124275tB = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c124275tB.A04;
        c1ye.A05("messaging.settings.mesettings.unseencount.MeSettingsUnseenCountProviderSpec", "getDrawerUnseenCount");
        try {
            try {
                try {
                    if (str.equals("settings/privacy/security_alerts") && C124275tB.A00(c124275tB)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.advancedcrypto.core.privacysettings.unseencount.SecurityAlertsUnseenCountProvider", "getDrawerUnseenCount");
                        SecurityAlertsUnseenCountProvider securityAlertsUnseenCountProvider = c124275tB.A00;
                        C0M4 c0m4 = securityAlertsUnseenCountProvider.A05.A00;
                        c0m4.get();
                        if (C34821em.A01(securityAlertsUnseenCountProvider.A03)) {
                            c0m4.get();
                            iA0F = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323646524313974L) ? 0 : securityAlertsUnseenCountProvider.A00;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    } else {
                        if (!str.equals("settings") || !C124275tB.A01(c124275tB)) {
                            c1ye.A00();
                            return 0;
                        }
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.metab.unseencount.MeTabSettingUnseenCountProvider", "getDrawerUnseenCount");
                        MeTabSettingUnseenCountProvider meTabSettingUnseenCountProvider = c124275tB.A01;
                        List listA1H = AbstractC16250gj.A1H("settings/privacy", "settings/privacy/security_alerts");
                        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA1H, 10));
                        Iterator it = listA1H.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(meTabSettingUnseenCountProvider.A02.A01((String) it.next())));
                        }
                        iA0F = AbstractC12100Xa.A0F(arrayList);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return iA0F;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    public int A02(String str) {
        int iA0F;
        long j;
        C124275tB c124275tB = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c124275tB.A04;
        c1ye.A05("messaging.settings.mesettings.unseencount.MeSettingsUnseenCountProviderSpec", "getUnseenCount");
        try {
            try {
                try {
                    if (str.equals("settings/privacy/security_alerts") && C124275tB.A00(c124275tB)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.advancedcrypto.core.privacysettings.unseencount.SecurityAlertsUnseenCountProvider", "getUnseenCount");
                        iA0F = c124275tB.A00.A00;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("settings") || !C124275tB.A01(c124275tB)) {
                            c1ye.A00();
                            return 0;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.metab.unseencount.MeTabSettingUnseenCountProvider", "getUnseenCount");
                        MeTabSettingUnseenCountProvider meTabSettingUnseenCountProvider = c124275tB.A01;
                        List listA1H = AbstractC16250gj.A1H("settings/privacy", "settings/privacy/security_alerts");
                        ArrayList arrayListA1R = AnonymousClass177.A1R(listA1H);
                        Iterator it = listA1H.iterator();
                        while (it.hasNext()) {
                            AnonymousClass001.A1J(arrayListA1R, meTabSettingUnseenCountProvider.A02.A02(AnonymousClass001.A0h(it)));
                        }
                        iA0F = AbstractC12100Xa.A0F(arrayListA1R);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return iA0F;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A03(String str) {
        C124275tB c124275tB = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c124275tB.A04;
        c1ye.A05("messaging.settings.mesettings.unseencount.MeSettingsUnseenCountProviderSpec", "subscribe");
        try {
            try {
                try {
                    if (!str.equals("settings/privacy/security_alerts") || !C124275tB.A00(c124275tB)) {
                        if (str.equals("settings") && C124275tB.A01(c124275tB)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.metab.unseencount.MeTabSettingUnseenCountProvider", "subscribe");
                            MeTabSettingUnseenCountProvider meTabSettingUnseenCountProvider = c124275tB.A01;
                            Iterator it = AbstractC16250gj.A1H("settings/privacy", "settings/privacy/security_alerts").iterator();
                            while (it.hasNext()) {
                                meTabSettingUnseenCountProvider.A02.A03((String) it.next());
                            }
                        }
                    }
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.advancedcrypto.core.privacysettings.unseencount.SecurityAlertsUnseenCountProvider", "subscribe");
                    SecurityAlertsUnseenCountProvider securityAlertsUnseenCountProvider = c124275tB.A00;
                    C124315tH c124315tH = new C124315tH(securityAlertsUnseenCountProvider);
                    C124325tI c124325tI = (C124325tI) securityAlertsUnseenCountProvider.A04.A00.get();
                    FbUserSession fbUserSession = securityAlertsUnseenCountProvider.A03;
                    c124325tI.A01(fbUserSession, c124315tH);
                    ((C23K) AbstractC29061Hl.A06(fbUserSession, 66145)).A00(securityAlertsUnseenCountProvider.A09);
                    MutableLiveData mutableLiveData = (MutableLiveData) ((C119785km) securityAlertsUnseenCountProvider.A06.A00.get()).A05.getValue();
                    if (mutableLiveData == null) {
                        C24750yX.A0K(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Int>");
                        throw C0RU.createAndThrow();
                    }
                    mutableLiveData.observeForever(securityAlertsUnseenCountProvider.A02);
                    securityAlertsUnseenCountProvider.A00 = SecurityAlertsUnseenCountProvider.A00(securityAlertsUnseenCountProvider);
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A04(String str) {
        C124275tB c124275tB = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c124275tB.A04;
        c1ye.A05("messaging.settings.mesettings.unseencount.MeSettingsUnseenCountProviderSpec", "unsubscribe");
        try {
            try {
                try {
                    if (!str.equals("settings/privacy/security_alerts") || !C124275tB.A00(c124275tB)) {
                        if (str.equals("settings") && C124275tB.A01(c124275tB)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.metab.unseencount.MeTabSettingUnseenCountProvider", "unsubscribe");
                            MeTabSettingUnseenCountProvider meTabSettingUnseenCountProvider = c124275tB.A01;
                            Iterator it = AbstractC16250gj.A1H("settings/privacy", "settings/privacy/security_alerts").iterator();
                            while (it.hasNext()) {
                                meTabSettingUnseenCountProvider.A02.A04((String) it.next());
                            }
                        }
                    }
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.advancedcrypto.core.privacysettings.unseencount.SecurityAlertsUnseenCountProvider", "unsubscribe");
                    SecurityAlertsUnseenCountProvider securityAlertsUnseenCountProvider = c124275tB.A00;
                    C124315tH c124315tH = new C124315tH(securityAlertsUnseenCountProvider);
                    C124325tI c124325tI = (C124325tI) securityAlertsUnseenCountProvider.A04.A00.get();
                    FbUserSession fbUserSession = securityAlertsUnseenCountProvider.A03;
                    c124325tI.A01(fbUserSession, c124315tH);
                    ((C23K) AbstractC29061Hl.A06(fbUserSession, 66145)).A01(securityAlertsUnseenCountProvider.A09);
                    MutableLiveData mutableLiveData = (MutableLiveData) ((C119785km) securityAlertsUnseenCountProvider.A06.A00.get()).A05.getValue();
                    if (mutableLiveData == null) {
                        C24750yX.A0K(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Int>");
                        throw C0RU.createAndThrow();
                    }
                    mutableLiveData.removeObserver(securityAlertsUnseenCountProvider.A02);
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }
}
