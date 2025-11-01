package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.channellist.channelcreationprominentmenu.ChannelCreationProminentMenuItemImplementation;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.DQv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28223DQv implements E8E {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C26313CbM A02;
    public final /* synthetic */ ChannelCreationProminentMenuItemImplementation A03;
    public final /* synthetic */ String A04;

    public C28223DQv(FbUserSession fbUserSession, C26313CbM c26313CbM, ChannelCreationProminentMenuItemImplementation channelCreationProminentMenuItemImplementation, String str, long j) {
        this.A02 = c26313CbM;
        this.A01 = fbUserSession;
        this.A03 = channelCreationProminentMenuItemImplementation;
        this.A04 = str;
        this.A00 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0035  */
    @Override // p000X.E8E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean CAQ(View view) throws NumberFormatException {
        boolean z;
        String str;
        String str2;
        C24750yX.A0G(view, 0);
        FbUserSession fbUserSession = this.A01;
        ChannelCreationProminentMenuItemImplementation channelCreationProminentMenuItemImplementation = this.A03;
        Context context = channelCreationProminentMenuItemImplementation.A00;
        InterfaceC875145m interfaceC875145m = channelCreationProminentMenuItemImplementation.A02;
        String str3 = this.A04;
        long j = Long.parseLong(str3);
        long j2 = this.A00;
        AbstractC272018e.A05(82555);
        Long lValueOf = Long.valueOf(j);
        Long lValueOf2 = Long.valueOf(j2);
        if (!AbstractC27817D5s.A00(fbUserSession, lValueOf2)) {
            z = AbstractC27817D5s.A01(fbUserSession, lValueOf2);
        }
        int iIntValue = (AbstractC27817D5s.A02(fbUserSession, lValueOf2, lValueOf) ? C0RG.A00 : z ? C0RG.A0C : C0RG.A01).intValue();
        if (iIntValue == 2) {
            str = "CHAT_SUGGESTION";
            str2 = null;
        } else {
            str = null;
            str2 = "messenger_community_messaging:channel_list_plus_button";
        }
        String strValueOf = String.valueOf(j);
        C27553CxM c27553CxMA00 = D03.A00(context, interfaceC875145m, null, null, "channel_list", null, str2, strValueOf, str, j2);
        if (iIntValue == 2) {
            AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j2), strValueOf, null, null, "create_chat_button", "channel_list", "render_chat_suggestion_bottom_sheet", "messenger", null, null));
            Object objA05 = AbstractC272018e.A05(82809);
            Executor executorA1F = AbstractC93734aB.A1F(16437);
            Object objA052 = AbstractC272018e.A05(16396);
            C34820Gfu c34820GfuA01 = ((GDQ) AbstractC272018e.A07(context, 82473)).A01(context, 2132024796);
            C273418w c273418wA0J = AbstractC22354AkF.A0J();
            c34820GfuA01.ABM();
            SettableFuture settableFutureA0f = C18N.A0f();
            ((C52742Wq) C1C7.A02(null, fbUserSession, 65699)).A01(C22388Ako.A00(settableFutureA0f, 35), AbstractC22357AkI.A0f(c273418wA0J).A00("515711183813503"), j2);
            C1E6.A0E(new C49937O4w(4, context, objA052, fbUserSession, c34820GfuA01, c27553CxMA00, objA05), settableFutureA0f, executorA1F);
            return true;
        }
        if (iIntValue != 0) {
            AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j2), strValueOf, null, null, "create_button", "channel_list", "render_chat_creation_sheet", null, null, null));
            C27553CxM.A00(fbUserSession, c27553CxMA00, false);
            return true;
        }
        EOX eoxA01 = AbstractC22359AkK.A0f().A01(view, AbstractC165627oS.A0o(AbstractC22354AkF.A0U(context)));
        eoxA01.A01 = new C27943DFq(c27553CxMA00, channelCreationProminentMenuItemImplementation, str3, j2);
        K2O k2o = eoxA01.A04;
        C24750yX.A0C(k2o);
        FbUserSession fbUserSession2 = channelCreationProminentMenuItemImplementation.A01;
        if (AbstractC27817D5s.A00(fbUserSession2, lValueOf2)) {
            k2o.add(0, 0, 0, context.getResources().getString(2132025676));
        }
        if (AbstractC27817D5s.A01(fbUserSession2, lValueOf2)) {
            k2o.add(0, 2, 0, 2132025676);
        }
        if (AbstractC27817D5s.A02(fbUserSession2, lValueOf2, C18O.A0c(str3))) {
            k2o.add(0, 1, 0, context.getResources().getString(2132025677));
        }
        eoxA01.A01();
        AbstractC22357AkI.A0S(channelCreationProminentMenuItemImplementation.A03).A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(j2), str3, null, null, "create_button", "channel_list", "creation_menu_rendered", null, null, null));
        return true;
    }
}
