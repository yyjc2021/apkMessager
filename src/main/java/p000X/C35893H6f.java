package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.bugreporter.plugins.threadsettings.clickhandler.ReportBugRowClickHandler;
import com.facebook.messaging.groups.plugins.core.threadsettingsclickhandler.deletethread.ThreadSettingsDeleteThreadClickHandler;
import com.facebook.messaging.groups.plugins.core.threadsettingsclickhandler.proactivemetaairesponse.ThreadSettingsEnableProactiveMetaAIResponseClickHandler;
import com.facebook.messaging.groups.plugins.core.threadsettingsclickhandler.showgroupmembers.ThreadSettingsSeeGroupMembersGroupClickHandler;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsclick.ThreadSettingsLeaveGroupClickHandler;
import com.facebook.messaging.marketplace.plugins.threadsettings.threadsettingsaction.ViewListingThreadSettingsAction;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsclickhandler.blockuser.ThreadSettingsBlockUserClickHandler;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.H6f, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35893H6f implements HOZ {

    /* renamed from: $t */
    public final int f2018$t;
    public final Object A00;

    public C35893H6f(Object obj, int i) {
        this.f2018$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HOZ
    public final void onClick(View view) throws IOException {
        LiveData liveDataAU7;
        int i;
        C273418w c273418wA00;
        ThreadSettingsDeleteThreadClickHandler threadSettingsDeleteThreadClickHandler;
        Observer c34560GbX;
        switch (this.f2018$t) {
            case 0:
                ReportBugRowClickHandler reportBugRowClickHandler = (ReportBugRowClickHandler) this.A00;
                Context contextA00 = AnonymousClass039.A00(reportBugRowClickHandler.A00, Activity.class);
                if (contextA00 == null) {
                    reportBugRowClickHandler.A02.CZX(103);
                    return;
                }
                ThreadKey threadKey = reportBugRowClickHandler.A01;
                InterfaceC30126E9m interfaceC30126E9m = reportBugRowClickHandler.A02;
                C18P.A1I(threadKey, interfaceC30126E9m);
                C32151Ezu c32151Ezu = new C32151Ezu();
                c32151Ezu.A00 = threadKey;
                c32151Ezu.A01 = interfaceC30126E9m;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC33121bL.A0H(contextA00, c32151Ezu);
                return;
            case 1:
                ThreadSettingsDeleteThreadClickHandler threadSettingsDeleteThreadClickHandler2 = (ThreadSettingsDeleteThreadClickHandler) this.A00;
                liveDataAU7 = AbstractC22359AkK.A0Z().AU7(threadSettingsDeleteThreadClickHandler2.A03);
                i = 1;
                threadSettingsDeleteThreadClickHandler = threadSettingsDeleteThreadClickHandler2;
                c273418wA00 = C273518x.A00(68618);
                break;
            case 2:
                ((ThreadSettingsEnableProactiveMetaAIResponseClickHandler) this.A00).A00.Cfy(20);
                return;
            case 3:
                ThreadSettingsSeeGroupMembersGroupClickHandler threadSettingsSeeGroupMembersGroupClickHandler = (ThreadSettingsSeeGroupMembersGroupClickHandler) this.A00;
                ThreadKey threadKey2 = threadSettingsSeeGroupMembersGroupClickHandler.A02;
                if (threadSettingsSeeGroupMembersGroupClickHandler.A03.A0A(threadSettingsSeeGroupMembersGroupClickHandler.A00)) {
                    ((C22583Ao2) C273418w.A0D(threadSettingsSeeGroupMembersGroupClickHandler.A01)).A04(EnumC81693qi.A0y, C2KN.A0X, C2KO.A1E, false);
                }
                liveDataAU7 = AbstractC22359AkK.A0Z().AU7(threadKey2);
                i = 2;
                threadSettingsDeleteThreadClickHandler = threadSettingsSeeGroupMembersGroupClickHandler;
                c273418wA00 = threadKey2;
                break;
            case 4:
                ThreadSettingsLeaveGroupClickHandler threadSettingsLeaveGroupClickHandler = (ThreadSettingsLeaveGroupClickHandler) this.A00;
                liveDataAU7 = ((E9N) C273418w.A0D(threadSettingsLeaveGroupClickHandler.A08)).AU7(threadSettingsLeaveGroupClickHandler.A09);
                c34560GbX = new C34559GbW(liveDataAU7, threadSettingsLeaveGroupClickHandler, 4);
                liveDataAU7.observeForever(c34560GbX);
            case 5:
                ViewListingThreadSettingsAction viewListingThreadSettingsAction = (ViewListingThreadSettingsAction) this.A00;
                Object objA02 = viewListingThreadSettingsAction.A05.A02("marketplace_listing_id", String.class);
                if (objA02 == null) {
                    throw AnonymousClass001.A0O();
                }
                HRZ hrz = viewListingThreadSettingsAction.A04;
                FbUserSession fbUserSession = viewListingThreadSettingsAction.A01;
                hrz.BhK(fbUserSession, FND.A1Z);
                Fg1 fg1 = (Fg1) C273418w.A0D(viewListingThreadSettingsAction.A02);
                C24750yX.A0I(fbUserSession, objA02);
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0Y, objA02, "messenger_thread_details");
                C24750yX.A0C(strLocaleSafe);
                String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("https://facebook.com/marketplace/item/%s/?referralSurface=%s", objA02, "messenger_thread_details");
                C24750yX.A0C(strLocaleSafe2);
                fg1.A01(fbUserSession, strLocaleSafe, strLocaleSafe2);
                return;
            default:
                ThreadSettingsBlockUserClickHandler threadSettingsBlockUserClickHandler = (ThreadSettingsBlockUserClickHandler) this.A00;
                FbUserSession fbUserSession2 = threadSettingsBlockUserClickHandler.A02;
                liveDataAU7 = AbstractC22359AkK.A0Z().AU7(threadSettingsBlockUserClickHandler.A03);
                c34560GbX = new C34560GbX(8, liveDataAU7, fbUserSession2, threadSettingsBlockUserClickHandler);
                liveDataAU7.observeForever(c34560GbX);
        }
        c34560GbX = new C34560GbX(i, c273418wA00, liveDataAU7, threadSettingsDeleteThreadClickHandler);
        liveDataAU7.observeForever(c34560GbX);
    }
}
