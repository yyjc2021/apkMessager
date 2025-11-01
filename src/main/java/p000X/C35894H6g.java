package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.threadsettings.datausagerow.clickhandler.ThreadSettingsAiBotDataUsageClickHandler;
import com.facebook.messaging.aibot.plugins.core.threadsettings.disclaimerrow.clickhandler.ThreadSettingsAiBotDisclaimerClickHandler;
import com.facebook.messaging.aibot.plugins.core.threadsettings.metaaiapprow.clickhandler.ThreadSettingsMetaAiAppClickHandler;
import com.facebook.messaging.aibot.plugins.core.threadsettings.metaaiglassesrow.clickhandler.ThreadSettingsMetaAiGlassesClickHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsclickhandler.groupkeys.ThreadSettingsGroupKeysClickHandler;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.threadsettingsclickhandler.ThreadSettingsFeedbackAndReportingClickHandler;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsclickhandler.blockgroupmember.ThreadSettingsBlockGroupMemberClickHandler;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;

/* renamed from: X.H6g */
/* loaded from: classes7.dex */
public final class C35894H6g implements HOZ {

    /* renamed from: $t */
    public final int f2019$t;
    public final Object A00;
    public final Object A01;

    public C35894H6g(Object obj, Object obj2, int i) {
        this.f2019$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HOZ
    public final void onClick(View view) throws PackageManager.NameNotFoundException {
        LiveData liveDataAU8;
        int i;
        ThreadSettingsGroupKeysClickHandler threadSettingsGroupKeysClickHandler;
        Object obj;
        switch (this.f2019$t) {
            case 0:
                ThreadSettingsAiBotDataUsageClickHandler threadSettingsAiBotDataUsageClickHandler = (ThreadSettingsAiBotDataUsageClickHandler) this.A01;
                C187228rQ c187228rQ = threadSettingsAiBotDataUsageClickHandler.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                Context context = threadSettingsAiBotDataUsageClickHandler.A00;
                Uri uriA0G = AbstractC93734aB.A0G(C18M.A00(201));
                EnumC93794aH enumC93794aH = MessengerInAppBrowserLaunchParam.A0H.A03;
                C24750yX.A0B(enumC93794aH);
                c187228rQ.A04(context, uriA0G, fbUserSession, enumC93794aH);
                return;
            case 1:
                ThreadSettingsAiBotDisclaimerClickHandler threadSettingsAiBotDisclaimerClickHandler = (ThreadSettingsAiBotDisclaimerClickHandler) this.A01;
                C187228rQ c187228rQ2 = (C187228rQ) C273418w.A0D(threadSettingsAiBotDisclaimerClickHandler.A02);
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                Context context2 = threadSettingsAiBotDisclaimerClickHandler.A00;
                Uri uriA0G2 = AbstractC93734aB.A0G(C18O.A0l(C273418w.A09(threadSettingsAiBotDisclaimerClickHandler.A01), C18M.A00(1393), 36884002329527806L));
                EnumC93794aH enumC93794aH2 = MessengerInAppBrowserLaunchParam.A0H.A03;
                C24750yX.A0B(enumC93794aH2);
                c187228rQ2.A04(context2, uriA0G2, fbUserSession2, enumC93794aH2);
                return;
            case 2:
                Context context3 = ((ThreadSettingsMetaAiAppClickHandler) this.A01).A00;
                Integer num = C0RG.A00;
                AbstractC93754aD.A1K(context3, num);
                new ViewOnClickListenerC48799NbC(0, context3, num, GQ1.A00(context3)).onClick(null);
                return;
            case 3:
                ThreadSettingsMetaAiGlassesClickHandler threadSettingsMetaAiGlassesClickHandler = (ThreadSettingsMetaAiGlassesClickHandler) this.A01;
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                InterfaceC12540aG interfaceC12540aG = JJP.A00;
                C24750yX.A0C(interfaceC12540aG);
                String strA00 = C18M.A00(459);
                C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(interfaceC12540aG, C18M.A00(615)), 223);
                if (C0JZ.A00(c56332fOA0I)) {
                    c56332fOA0I.A0C(TraceFieldType.AdhocEventName, "messenger_meta_ai_info_page_click");
                    c56332fOA0I.A0C("event_type", strA00);
                    c56332fOA0I.Beo();
                }
                AbstractC22359AkK.A0d().A0L(threadSettingsMetaAiGlassesClickHandler.A00, AbstractC93734aB.A0F(C18O.A0k(C1CO.A08(), 36889392501491542L)), fbUserSession3, EnumC93794aH.A13);
                return;
            case 4:
                ThreadSettingsGroupKeysClickHandler threadSettingsGroupKeysClickHandler2 = (ThreadSettingsGroupKeysClickHandler) this.A01;
                ThreadKey threadKey = threadSettingsGroupKeysClickHandler2.A00;
                FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                liveDataAU8 = AbstractC22359AkK.A0Z().AU8(fbUserSession4, threadKey);
                i = 3;
                obj = fbUserSession4;
                threadSettingsGroupKeysClickHandler = threadSettingsGroupKeysClickHandler2;
                break;
            case 5:
                E9N e9nA0Z = AbstractC22359AkK.A0Z();
                ThreadSettingsFeedbackAndReportingClickHandler threadSettingsFeedbackAndReportingClickHandler = (ThreadSettingsFeedbackAndReportingClickHandler) this.A01;
                liveDataAU8 = e9nA0Z.AU7(threadSettingsFeedbackAndReportingClickHandler.A02);
                i = 5;
                obj = this.A00;
                threadSettingsGroupKeysClickHandler = threadSettingsFeedbackAndReportingClickHandler;
                break;
            default:
                ThreadSettingsBlockGroupMemberClickHandler threadSettingsBlockGroupMemberClickHandler = (ThreadSettingsBlockGroupMemberClickHandler) this.A01;
                Object obj2 = this.A00;
                liveDataAU8 = AbstractC22359AkK.A0Z().AU7(threadSettingsBlockGroupMemberClickHandler.A03);
                i = 7;
                obj = obj2;
                threadSettingsGroupKeysClickHandler = threadSettingsBlockGroupMemberClickHandler;
                break;
        }
        liveDataAU8.observeForever(new C34560GbX(i, liveDataAU8, obj, threadSettingsGroupKeysClickHandler));
    }
}
