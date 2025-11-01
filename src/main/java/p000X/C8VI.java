package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableMap;
import org.json.JSONObject;

/* renamed from: X.8VI */
/* loaded from: classes5.dex */
public final class C8VI {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C1Ae A08;

    public C8VI(C1Ae c1Ae) {
        this.A08 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A06 = C273318u.A03(interfaceC76673fl, 69585);
        this.A02 = C273518x.A00(69125);
        this.A03 = C273518x.A00(99675);
        this.A01 = C273318u.A03(interfaceC76673fl, 66026);
        this.A04 = C273318u.A03(interfaceC76673fl, 69081);
        this.A00 = C273518x.A00(67840);
        this.A07 = C273318u.A03(interfaceC76673fl, 69036);
        this.A05 = C273518x.A00(99887);
    }

    public static final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, EnumC28011By enumC28011By, ThreadKey threadKey, C8VI c8vi, User user, ParcelableSecondaryData parcelableSecondaryData, ContextualProfileLoggingData contextualProfileLoggingData, boolean z) throws NumberFormatException {
        C34120G7w c34120G7w;
        String str;
        String str2;
        C0M4 c0m4 = c8vi.A05.A00;
        ((G9P) c0m4.get()).A00("MessengerLaunchContextualProfileHelper", "Start gotoProfile");
        C113065Rv c113065Rv = (C113065Rv) C273418w.A0D(c8vi.A00);
        if (c113065Rv.A00 != 0 && !C24750yX.areEqual(c113065Rv.A01, "click_profile") && !C24750yX.areEqual(c113065Rv.A01, "click_profile_context_menu") && (str2 = contextualProfileLoggingData.A02) != null) {
            boolean zEquals = str2.equals("thread_profile_picture");
            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c113065Rv.A03);
            long j = c113065Rv.A00;
            if (zEquals) {
                userFlowLoggerA0O.flowMarkPoint(j, "click_profile_context_menu");
                c113065Rv.A01 = "click_profile_context_menu";
            } else {
                userFlowLoggerA0O.flowMarkPoint(j, "click_profile");
                c113065Rv.A01 = "click_profile";
            }
        }
        C0M4 c0m42 = c8vi.A01.A00;
        C273418w c273418wA00 = C27791Ba.A00((Context) c0m42.get(), 100121);
        C273418w c273418wA002 = C273518x.A00(66086);
        InterfaceC76673fl interfaceC76673fl = c8vi.A08.A00.A00;
        C273318u.A06(interfaceC76673fl, 67335);
        C2BJ c2bjA00 = C2B3.A00((Context) c0m42.get(), fbUserSession, C2B8.A0O);
        C5TV c5tv = (C5TV) C1C7.A03(interfaceC76673fl, fbUserSession, 49281);
        if (c2bjA00.A0G() && C18N.A1X(AbstractC165617oR.A0Q(c273418wA002), 72343308148090705L)) {
            c2bjA00.A03();
        }
        if (c5tv.A0P() && C18N.A1X(AbstractC165617oR.A0Q(c273418wA002), 72343308147566409L)) {
            c5tv.A05();
        }
        if (enumC28011By == null && threadKey != null && threadKey.A1H()) {
            enumC28011By = EnumC28011By.A0E;
        }
        if (enumC28011By == null) {
            if (user.A0C() && context != null) {
                ((G9P) c0m4.get()).A00("MessengerLaunchContextualProfileHelper", "maybeLaunchInstagramProfile");
                c34120G7w = (C34120G7w) C273418w.A0D(c8vi.A03);
                str = user.A1S;
                if (str == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c34120G7w.A00(context, fbUserSession, str);
                return;
            }
            ((C34410GQa) C273418w.A0D(c273418wA00)).A04(c0x0, fbUserSession, user, contextualProfileLoggingData);
        }
        if (c8vi.A01(context, c0x0, fbUserSession, interfaceC875145m, enumC28011By, threadKey, user, parcelableSecondaryData, contextualProfileLoggingData, z)) {
            return;
        }
        if (user.A0C() && context != null) {
            ((G9P) c0m4.get()).A00("MessengerLaunchContextualProfileHelper", "maybeLaunchInstagramProfile");
            c34120G7w = (C34120G7w) C273418w.A0D(c8vi.A03);
            str = user.A1S;
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c34120G7w.A00(context, fbUserSession, str);
            return;
        }
        ((C34410GQa) C273418w.A0D(c273418wA00)).A04(c0x0, fbUserSession, user, contextualProfileLoggingData);
    }

    private final boolean A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, EnumC28011By enumC28011By, ThreadKey threadKey, User user, ParcelableSecondaryData parcelableSecondaryData, ContextualProfileLoggingData contextualProfileLoggingData, boolean z) throws NumberFormatException {
        ParcelableSecondaryData parcelableSecondaryData2 = parcelableSecondaryData;
        Context context2 = context;
        if (z || user.A0X != C1CR.A05) {
            if (context == null) {
                context2 = (Context) C273418w.A0D(this.A01);
            }
            String str = ((FbUserSessionImpl) fbUserSession).A00;
            if (((C208769vz) C273418w.A0D(this.A02)).A00(context2, fbUserSession, enumC28011By, user)) {
                C34225GDi c34225GDi = (C34225GDi) AbstractC93744aC.A0c((Context) C273418w.A0D(this.A01), 1, 100129);
                c34225GDi.A03(user.A17, "profile_in_messenger_entry_click");
                c34225GDi.A02 = contextualProfileLoggingData.A02;
                c34225GDi.A03 = contextualProfileLoggingData.A03;
                ImmutableMap immutableMap = contextualProfileLoggingData.A01;
                if (immutableMap != null) {
                    c34225GDi.A04.putAll(immutableMap);
                }
                c34225GDi.A02("is_using_litho", String.valueOf(contextualProfileLoggingData.A04));
                ThreadKey threadKey2 = contextualProfileLoggingData.A00;
                if (threadKey2 != null) {
                    String strA0y = threadKey2.A0y();
                    C24750yX.A0C(strA0y);
                    c34225GDi.A02("thread_key", strA0y);
                }
                c34225GDi.A01();
                A22 a22 = A22.A01;
                Integer num = C0RG.A00;
                a22.A00(num);
                C0M4 c0m4 = this.A07.A00;
                GSW gsw = (GSW) c0m4.get();
                if (GSW.A02(gsw)) {
                    ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938588054490L);
                }
                if (GLz.A02(gsw.A00) && !GSW.A03(gsw) && GSW.A01(gsw)) {
                    ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36312814616713010L);
                }
                if (GSW.A03((GSW) c0m4.get())) {
                    ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36312814616647473L);
                }
                GQA gqa = (GQA) C273418w.A0D(this.A04);
                long j = Long.parseLong(str);
                String strA01 = a22.A01(num);
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                String[] strArr = {"com.facebook.katana", AnonymousClass000.A00(118)};
                String strA00 = ECE.A00(597);
                GQA.A01(gqa, null, jSONObjectA15, strArr);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(gqa.A01), C18M.A00(1956));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A6X(ECE.A00(175), Long.valueOf(j));
                    c62112rgA0A.A7f("oxygen_impression_id", strA01);
                    c62112rgA0A.A7f("flow_type", "cross_install");
                    c62112rgA0A.A7f("referrer", strA00);
                    c62112rgA0A.A7f("extra", jSONObjectA15.toString());
                    c62112rgA0A.A5N("is_oxygen_operational", Boolean.valueOf(GLz.A02(gqa.A00)));
                    c62112rgA0A.A0E(ECE.A00(552));
                    c62112rgA0A.Beo();
                }
                ((G9P) C273418w.A0D(this.A05)).A00("MessengerLaunchContextualProfileHelper", "ProfileFragmentLauncher#launchProfile");
                InterfaceC22274Aiu interfaceC22274Aiu = (InterfaceC22274Aiu) C273418w.A0D(this.A06);
                if (interfaceC875145m != null) {
                    C21211ACs c21211ACs = (C21211ACs) interfaceC22274Aiu;
                    C24750yX.A0G(context2, 1);
                    ProfileFragmentParams profileFragmentParamsA00 = AbstractC202839jl.A00(enumC28011By, threadKey, user, parcelableSecondaryData2, contextualProfileLoggingData);
                    if (c0x0 != null) {
                        C21211ACs.A00(context2, c0x0, fbUserSession, interfaceC875145m, profileFragmentParamsA00, c21211ACs);
                        return true;
                    }
                    C21211ACs.A00(context2, null, fbUserSession, interfaceC875145m, profileFragmentParamsA00, c21211ACs);
                    return true;
                }
                if (c0x0 == null) {
                    interfaceC22274Aiu.BdO(context2, fbUserSession, threadKey, user, contextualProfileLoggingData);
                    return true;
                }
                if (enumC28011By == null) {
                    C24750yX.A0G(context2, 1);
                    Context context3 = context2;
                    C21211ACs.A00(context3, c0x0, fbUserSession, null, AbstractC202839jl.A00(null, threadKey, user, null, contextualProfileLoggingData), (C21211ACs) interfaceC22274Aiu);
                    return true;
                }
                if (parcelableSecondaryData == null) {
                    parcelableSecondaryData2 = null;
                }
                C24750yX.A0G(context2, 1);
                Context context4 = context2;
                C21211ACs.A00(context4, c0x0, fbUserSession, null, AbstractC202839jl.A00(enumC28011By, threadKey, user, parcelableSecondaryData2, contextualProfileLoggingData), (C21211ACs) interfaceC22274Aiu);
                return true;
            }
        } else if (context != null) {
            ((G9P) C273418w.A0D(this.A05)).A00("MessengerLaunchContextualProfileHelper", "maybeLaunchInstagramProfile");
            C34120G7w c34120G7w = (C34120G7w) C273418w.A0D(this.A03);
            String str2 = user.A1S;
            if (str2 == null) {
                throw AnonymousClass001.A0O();
            }
            c34120G7w.A00(context2, fbUserSession, str2);
            return true;
        }
        return false;
    }

    public void A02(Context context, C0X0 c0x0, FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadKey threadKey, User user, ParcelableSecondaryData parcelableSecondaryData, ContextualProfileLoggingData contextualProfileLoggingData) throws NumberFormatException {
        C24750yX.A0G(fbUserSession, 0);
        A00(context, c0x0, fbUserSession, null, enumC28011By, threadKey, this, user, parcelableSecondaryData, contextualProfileLoggingData, false);
    }

    public void A03(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, User user, ContextualProfileLoggingData contextualProfileLoggingData) {
        C24750yX.A0H(fbUserSession, 0, user);
        C24750yX.A0G(contextualProfileLoggingData, 5);
        A00(context, c0x0, fbUserSession, null, null, threadKey, this, user, null, contextualProfileLoggingData, false);
    }

    public boolean A04(Context context, FbUserSession fbUserSession, ThreadKey threadKey, User user, ContextualProfileLoggingData contextualProfileLoggingData) {
        C24750yX.A0H(fbUserSession, 0, user);
        return A01(context, null, fbUserSession, null, null, threadKey, user, null, contextualProfileLoggingData, false);
    }
}
