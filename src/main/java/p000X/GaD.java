package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.AdapterView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.communitymessaging.communitylistmanagement.dialogs.UnmuteAndUnhideCommunityDialogFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.unmutecommunitybutton.UnmuteCommunityButtonImplementation;
import com.facebook.messaging.cutover.plugins.threadsettings.masterbuild.cutovertool.ThreadLevelCutoverToolRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.advancedcrypto.plugins.viewpinnedmessages.threadsettings.ThreadSettingsPinnedMessagesRow;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsaction.MuteUnmuteAction;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.mute.ThreadSettingsMuteRow;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.facebook.messaging.search.messages.bottomsheet.SyncingChatHistoryBottomsheetFragment;
import com.facebook.messaging.stella.intents.optinflow.OptInFlowSecondFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class GaD implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1783$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public GaD(int i, Object obj, Object obj2, Object obj3) {
        this.f1783$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        String str;
        String str2;
        C21j c21j;
        switch (this.f1783$t) {
            case 0:
                iA05 = C0DX.A05(-2141736335);
                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bloks.bmc.cxf.catalog.home");
                n3iA0D.A02("page_id", AbstractC93734aB.A15((ThreadKey) this.A02));
                C46106LqV c46106LqVA00 = n3iA0D.A00();
                C183598kV.A01((C183598kV) AbstractC165617oR.A0o(this.A00), HJI.A00);
                c44827L7jA06.A0B((Context) this.A01, c46106LqVA00);
                i = 1753066075;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(265355685);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = (Context) this.A00;
                long j = ((ThreadKey) this.A02).A02;
                C271918d c271918dA00 = C271918d.A00(98361);
                C3JO c3jo = (C3JO) C272118f.A01(100050);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("https://");
                sbA0k.append(c3jo.A00());
                sbA0k.append('/');
                sbA0k.append(j);
                sbA0k.append('/');
                String strA0e = AnonymousClass001.A0e("reviews", sbA0k);
                Uri uriA01 = C0C4.A01(new AnonymousClass154(), StringFormatUtil.formatStrLocaleSafe(C33651cP.A0D, Uri.encode(strA0e)));
                Uri uriA012 = C0C4.A01(new AnonymousClass154(), strA0e);
                if (uriA01 != null) {
                    C1E6.A0E(new H8A(2), ((C45611zV) c271918dA00.get()).A0C(context, uriA01, uriA012, fbUserSession, C0RG.A0F), AbstractC93734aB.A1F(16422));
                }
                i = 1813668586;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(-1204550095);
                C35028GjL c35028GjL = (C35028GjL) this.A00;
                GQH gqh = (GQH) c35028GjL.A08.get();
                String str3 = c35028GjL.A0C.A08;
                C62112rg c62112rgA0A = C18O.A0A(GQH.A00(gqh), "mn_story_ads_settings_menu_click");
                if (c62112rgA0A.isSampled()) {
                    ECF.A1N(c62112rgA0A, str3);
                    c62112rgA0A.Beo();
                }
                if (C18N.A1X(C1CO.A09((C0M4) this.A02), 36311831070380073L)) {
                    MigColorScheme migColorSchemeA0V = ECH.A0V(view.getContext());
                    C42605KDz c42605KDz = new C42605KDz(c35028GjL, 0);
                    C32799FcA c32799FcAA00 = AbstractC26520Cet.A00(c35028GjL.A03);
                    C24750yX.A0G(migColorSchemeA0V, 0);
                    c32799FcAA00.A04 = migColorSchemeA0V;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Context context2 = c35028GjL.A01;
                    arrayListA0t.add(new C35513Gtc(EnumC34131dQ.A2J, context2.getString(2132027110), "", 29));
                    arrayListA0t.add(new C35513Gtc(EnumC34131dQ.A1h, context2.getString(2132027111), "", 30));
                    arrayListA0t.add(new C35513Gtc(EnumC34131dQ.A4U, context2.getString(2132027112), "", 31));
                    arrayListA0t.add(new C35513Gtc(EnumC34131dQ.A66, context2.getString(2132027109), "", 32));
                    ImmutableList immutableListA02 = C1C4.A02(ImmutableList.builder(), arrayListA0t);
                    C24750yX.A0G(immutableListA02, 0);
                    c32799FcAA00.A05 = immutableListA02;
                    c32799FcAA00.A03 = c42605KDz;
                    c32799FcAA00.A00 = new GUU(c35028GjL, 1);
                    D5Q d5q = new D5Q(c32799FcAA00);
                    c35028GjL.A0E = d5q;
                    d5q.A03();
                } else {
                    EOX eox = new EOX(c35028GjL.A01, view);
                    eox.A02().inflate(R.menu._name_removed__res_0x7f0f000d, eox.A04);
                    ((JY9) eox).A00 = new C34531Gb3(c35028GjL, 1);
                    eox.A01 = new C34532Gb4(c35028GjL, 0);
                    eox.A01();
                }
                C34107G5o c34107G5o = c35028GjL.A0B;
                c34107G5o.A04 = true;
                C34107G5o.A00(c34107G5o);
                i = 617254344;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(-1667248106);
                Community community = (Community) this.A00;
                if (community.A0a) {
                    C0X0 c0x0 = ((UnmuteCommunityButtonImplementation) this.A02).A01;
                    long jA0B = AbstractC22357AkI.A0B(community);
                    Bundle bundleA0C = AbstractC22356AkH.A0C(c0x0, 0);
                    bundleA0C.putLong(AbstractC22351AkC.A00(36), jA0B);
                    UnmuteAndUnhideCommunityDialogFragment unmuteAndUnhideCommunityDialogFragment = new UnmuteAndUnhideCommunityDialogFragment();
                    unmuteAndUnhideCommunityDialogFragment.setArguments(bundleA0C);
                    unmuteAndUnhideCommunityDialogFragment.A0x(c0x0, "UnmuteAndUnhideCommunityDialogFragment");
                } else {
                    GDW gdw = (GDW) AbstractC165617oR.A0o(this.A01);
                    UnmuteCommunityButtonImplementation unmuteCommunityButtonImplementation = (UnmuteCommunityButtonImplementation) this.A02;
                    gdw.A01(unmuteCommunityButtonImplementation.A00, unmuteCommunityButtonImplementation.A02, AbstractC22357AkI.A0B(community));
                }
                i = -1648141736;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(1376920810);
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                ThreadSummary threadSummary = (ThreadSummary) this.A02;
                Context context3 = (Context) this.A00;
                AbstractC272018e.A05(100020);
                EnumC28011By enumC28011By = threadSummary.A0c;
                ThreadKey threadKey = threadSummary.A0g;
                String string = threadKey != null ? AbstractC165617oR.A0j(threadKey).toString() : null;
                String strA0y = AbstractC22353AkE.A0y(threadSummary);
                String strA0g = C18O.A0g(threadSummary.A0i);
                C273418w c273418wA00 = C273318u.A00(100019);
                C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(context3);
                c23061AwOA0b.A0M(2132029350);
                c23061AwOA0b.A05(2132029349);
                c23061AwOA0b.A04();
                c23061AwOA0b.A0D(new GTh(context3, fbUserSession2, c273418wA00, enumC28011By, strA0y, strA0g, string), 2132031638);
                c23061AwOA0b.A07(DialogInterfaceOnClickListenerC34468GTx.A00);
                c23061AwOA0b.A03();
                i = -1358209343;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(492405312);
                C32398FFm c32398FFm = (C32398FFm) this.A00;
                Preconditions.checkNotNull(c32398FFm.A09);
                View view2 = (View) this.A02;
                ViewParent parent = view2.getParent();
                Preconditions.checkNotNull(parent);
                AdapterView adapterView = (AdapterView) parent;
                adapterView.performItemClick(view2, adapterView.getPositionForView(view2), view2.getId());
                EYC eyc = c32398FFm.A09;
                if (!((AbstractC34804Gfb) eyc).A02) {
                    eyc.A00 = false;
                }
                C32398FFm.A01((FbUserSession) this.A01, c32398FFm);
                i = -456216561;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(1243912736);
                Object obj = this.A01;
                InterfaceC30126E9m interfaceC30126E9m = (InterfaceC30126E9m) this.A00;
                if (obj != null) {
                    interfaceC30126E9m.CZX(101);
                }
                i = -1869990521;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(-1924112320);
                ThreadLevelCutoverToolRow threadLevelCutoverToolRow = (ThreadLevelCutoverToolRow) this.A02;
                long jA0x = threadLevelCutoverToolRow.A02.A0x();
                C112695Px c112695Px = (C112695Px) AbstractC165617oR.A0o(this.A01);
                FbUserSession fbUserSession3 = threadLevelCutoverToolRow.A01;
                C24750yX.A0G(fbUserSession3, 1);
                F7f f7f = c112695Px.A00;
                if (f7f == null || c112695Px.A01 == null) {
                    C4GJ c4gj = (C4GJ) AbstractC93754aD.A0m(c112695Px.A03, fbUserSession3, 16585);
                    c112695Px.A01 = c4gj;
                    MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                    if (c4gj == null) {
                        str = "alternateMailboxProvider";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    f7f = new F7f(c4gj);
                    c112695Px.A00 = f7f;
                }
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7f.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, C35681Gye.A00(f7f, mailboxFutureImplA04, 15, jA0x), false);
                ((C201479hG) AbstractC165617oR.A0o(this.A00)).A00();
                i = 1081531250;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(595240790);
                Context context4 = (Context) this.A00;
                ThreadKey threadKey2 = (ThreadKey) this.A02;
                AbstractC272018e.A05(83051);
                Uri uriA0A = AbstractC22356AkH.A0A(new Uri.Builder().scheme("fb-messenger-secure").authority(AbstractC22351AkC.A00(485)).appendQueryParameter(AbstractC76793hO.A00(686), AbstractC22353AkE.A0x(threadKey2)), AbstractC76793hO.A00(427), AbstractC76793hO.A00(502));
                C24750yX.A0C(uriA0A);
                AbstractC22359AkK.A16(context4, AbstractC93734aB.A0D(uriA0A));
                i = -248955555;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(192499054);
                C34120G7w c34120G7w = (C34120G7w) AbstractC165617oR.A0o(this.A01);
                Context contextA0B = AbstractC93734aB.A0B(view);
                String str4 = ((User) this.A02).A1S;
                if (str4 == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A0B(-1574410977, iA05);
                    throw illegalStateExceptionA0O;
                }
                c34120G7w.A00(contextA0B, (FbUserSession) this.A00, str4);
                i = -2058413513;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(506040137);
                i = 528480230;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(1101336124);
                long j2 = ThreadSettingsPinnedMessagesRow.A00;
                C24750yX.A0F(view);
                ((InterfaceC30127E9n) this.A00).Cfy(1025);
                i = 1360380029;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(844565346);
                ((GKH) this.A02).A01((View) this.A01, (User) this.A00);
                i = 306271883;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(-2140179564);
                MuteUnmuteAction muteUnmuteAction = (MuteUnmuteAction) this.A02;
                HRZ hrz = muteUnmuteAction.A09;
                FbUserSession fbUserSession4 = muteUnmuteAction.A02;
                hrz.BhK(fbUserSession4, FND.A1n);
                C4HN c4hn = (C4HN) C273418w.A0D(muteUnmuteAction.A06);
                ThreadKey threadKey3 = muteUnmuteAction.A07;
                String strA10 = ECH.A10(null, this.A00);
                String strA102 = ECH.A10(null, this.A01);
                FL9 fl9 = FL9.A07;
                ThreadSummary threadSummary2 = muteUnmuteAction.A08;
                c4hn.DGi(fbUserSession4, threadSummary2 != null ? threadSummary2.A0c : null, threadKey3, fl9, strA10, strA102);
                i = 1759323780;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(546713323);
                MuteUnmuteAction muteUnmuteAction2 = (MuteUnmuteAction) this.A02;
                HRZ hrz2 = muteUnmuteAction2.A09;
                FbUserSession fbUserSession5 = muteUnmuteAction2.A02;
                hrz2.BhK(fbUserSession5, FND.A1k);
                ThreadSummary threadSummary3 = muteUnmuteAction2.A08;
                if (C2TH.A07(threadSummary3)) {
                    C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(((C118315hS) C272118f.A01(68126)).A00), "messenger_discoverable_broadcast_chats_client_events");
                    if (c62112rgA0A2.isSampled()) {
                        c62112rgA0A2.A0H("action_name");
                        C62112rg.A07(c62112rgA0A2, TraceFieldType.AdhocEventName, 14);
                        c62112rgA0A2.A5q(CO7.A0U, "surface_name");
                        c62112rgA0A2.A0I("parent_surface_name");
                        C62112rg.A07(c62112rgA0A2, "source_name", 13);
                        c62112rgA0A2.Beo();
                    }
                }
                C273418w.A0G(muteUnmuteAction2.A05);
                GFR.A00(view.getContext(), muteUnmuteAction2.A01, fbUserSession5, muteUnmuteAction2.A07, threadSummary3).A01((Long) this.A00, (Long) this.A01);
                i = -1976413534;
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(1728363964);
                ThreadSettingsMuteRow threadSettingsMuteRow = (ThreadSettingsMuteRow) this.A02;
                C4HN c4hn2 = (C4HN) C273418w.A0D(threadSettingsMuteRow.A05);
                FbUserSession fbUserSession6 = threadSettingsMuteRow.A02;
                ThreadKey threadKey4 = threadSettingsMuteRow.A06;
                String strA103 = ECH.A10(null, this.A00);
                String strA104 = ECH.A10(null, this.A01);
                FL9 fl92 = FL9.A07;
                ThreadSummary threadSummary4 = threadSettingsMuteRow.A07;
                c4hn2.DGi(fbUserSession6, threadSummary4 != null ? threadSummary4.A0c : null, threadKey4, fl92, strA103, strA104);
                i = 1546287222;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(-2028333133);
                ThreadSettingsMuteRow threadSettingsMuteRow2 = (ThreadSettingsMuteRow) this.A02;
                C273418w.A0G(threadSettingsMuteRow2.A04);
                GFR.A00(threadSettingsMuteRow2.A00, threadSettingsMuteRow2.A01, threadSettingsMuteRow2.A02, threadSettingsMuteRow2.A06, threadSettingsMuteRow2.A07).A01((Long) this.A00, (Long) this.A01);
                i = -71224746;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(221216178);
                C32798Fc6 c32798Fc6 = (C32798Fc6) this.A02;
                C273418w.A0G(c32798Fc6.A02);
                FbUserSession fbUserSession7 = c32798Fc6.A00;
                ThreadKey threadKey5 = (ThreadKey) this.A01;
                long j3 = threadKey5.A04;
                C24750yX.A0G(fbUserSession7, 0);
                C22369AkV.A02(CO7.A0Z, Long.valueOf(j3), 245, 124, 2);
                Bundle bundleA00 = ((C32843FdA) C273418w.A0D(c32798Fc6.A05)).A00(threadKey5, C18N.A0a(((FbUserSessionImpl) fbUserSession7).A00), "remove_member");
                LL8 ll8 = (LL8) this.A00;
                ll8.A00 = new C30625EYk(threadKey5, c32798Fc6, 3);
                ll8.A1R(bundleA00, fbUserSession7, "remove_member");
                i = -1102582863;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(-401952627);
                LobbyRootView lobbyRootView = (LobbyRootView) this.A02;
                C31774Et9 c31774Et9 = (C31774Et9) this.A00;
                boolean zBYq = c31774Et9.BYq();
                F3D f3d = (F3D) this.A01;
                C2AA.A02(ECW.A01(new C22667ApT(22, f3d, lobbyRootView, c31774Et9), 31), LobbyRootView.A02(f3d, lobbyRootView, zBYq), C273418w.A0E(lobbyRootView.A0P));
                i = -2077698641;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(-290268416);
                LobbyRootView lobbyRootView2 = (LobbyRootView) this.A02;
                boolean zBYq2 = ((C31775EtA) this.A00).A03.BYq();
                F3C f3c = (F3C) this.A01;
                C2AA.A02(ECW.A01(new C29707Dx0(47, f3c, lobbyRootView2), 32), LobbyRootView.A02(f3c, lobbyRootView2, zBYq2), C273418w.A0E(lobbyRootView2.A0P));
                i = -395209719;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                GE7 ge7 = (GE7) this.A00;
                Object obj2 = this.A01;
                Object obj3 = this.A02;
                if (obj2 != C0RG.A01) {
                    new SyncingChatHistoryBottomsheetFragment().A0x(ge7.A0C.A00.getParentFragmentManager(), "SyncingChatHistoryBottomsheetFragment");
                    return;
                }
                Integer num = C0RG.A00;
                ge7.A03.get();
                FbUserSession fbUserSession8 = ge7.A02;
                Context context5 = ge7.A00;
                C24750yX.A0G(fbUserSession8, 0);
                if (obj3 == num) {
                    C24750yX.A0G(context5, 1);
                    str2 = "fb-messenger-secure://encrypted_backup/restore?source=SEARCH_IN_THREAD_SEARCH_BANNER";
                } else {
                    C24750yX.A0G(context5, 1);
                    str2 = "fb-messenger-secure://encrypted_backup/restore?source=SEARCH_UNIVERSAL_SEARCH_SEE_MORE_BANNER";
                }
                D0U.A00(context5, str2);
                return;
            case 21:
                iA05 = C0DX.A05(-827377816);
                C140926iV c140926iV = (C140926iV) AbstractC165617oR.A0o(this.A01);
                FbUserSession fbUserSession9 = ((OptInFlowSecondFragment) this.A02).A00;
                if (fbUserSession9 != null) {
                    c140926iV.A0L((Context) this.A00, AbstractC93734aB.A0G("https://about.meta.com/reality-labs/ray-ban-stories/privacy/"), fbUserSession9, EnumC93794aH.A1R);
                    i = -1381350186;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 22:
                iA05 = C0DX.A05(693422304);
                C140926iV c140926iV2 = (C140926iV) AbstractC165617oR.A0o(this.A01);
                FbUserSession fbUserSession10 = ((OptInFlowSecondFragment) this.A02).A00;
                if (fbUserSession10 != null) {
                    c140926iV2.A0L((Context) this.A00, AbstractC93734aB.A0G("https://www.meta.com/help/936436200789260/"), fbUserSession10, EnumC93794aH.A1R);
                    i = -878178779;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 23:
                iA05 = C0DX.A05(-978507139);
                C140926iV c140926iV3 = (C140926iV) AbstractC165617oR.A0o(this.A01);
                FbUserSession fbUserSession11 = ((OptInFlowSecondFragment) this.A02).A00;
                if (fbUserSession11 != null) {
                    c140926iV3.A0L((Context) this.A00, AbstractC93734aB.A0G("https://www.meta.com/help/936436200789260/"), fbUserSession11, EnumC93794aH.A1R);
                    i = 2128626391;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 24:
                iA05 = C0DX.A05(-1802979847);
                C34396GPh c34396GPh = (C34396GPh) this.A02;
                G4o g4o = c34396GPh.A00;
                if (g4o == null) {
                    str = "safetyInterventionInteractionLogger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("dismissed", "true");
                G4o.A00(g4o, mapA0w, C36189HIl.A00);
                Long l = ((ThreadSummary) this.A01).A1Y;
                if (l != null) {
                    C208389uw c208389uw = (C208389uw) C273418w.A0D(c34396GPh.A03);
                    FbUserSession fbUserSession12 = (FbUserSession) this.A00;
                    long jLongValue = l.longValue();
                    AbstractC272018e.A05(68547);
                    C182778iv c182778iv = new C182778iv(fbUserSession12);
                    C51012Nm c51012NmA00 = c208389uw.A00(fbUserSession12, jLongValue);
                    if (c51012NmA00 != null && (c21j = c51012NmA00.A04) != null) {
                        C0K4 c0k4 = c182778iv.A01;
                        C06F c06fAQD = ((InterfaceC056402f) c0k4.getValue()).AQD();
                        String strA00 = AbstractC204179mc.A00(c21j.toString(), String.valueOf(jLongValue));
                        c06fAQD.A09(strA00, ((InterfaceC056402f) c0k4.getValue()).getLong(strA00, 0L) + 1);
                        c06fAQD.A0D();
                    }
                }
                i = 1213513234;
                C0DX.A0B(i, iA05);
                return;
            case 25:
                iA05 = C0DX.A05(1540628824);
                GDP gdp = (GDP) AbstractC165617oR.A0o(this.A00);
                if (C18P.A1Q(98344)) {
                    long j4 = gdp.A00;
                    if (j4 != 0) {
                        gdp.A01.flowMarkPoint(j4, "ban_click");
                    }
                }
                C34150G9l c34150G9l = (C34150G9l) this.A01;
                GTD gtd = c34150G9l.A00;
                Context context6 = gtd.A00;
                User user = c34150G9l.A01;
                BlockUserPersistingState blockUserPersistingState = gtd.A0N;
                if (blockUserPersistingState == null) {
                    str = "state";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                ((C34666GdK) C273418w.A0D(gtd.A07)).A00(context6, gtd.A02, blockUserPersistingState.A01, null, user);
                i = -1113472212;
                C0DX.A0B(i, iA05);
                return;
            case 26:
                iA05 = C0DX.A05(2107466695);
                ENf eNf = (ENf) this.A02;
                C65712yJ c65712yJ = (C65712yJ) C273418w.A0D(eNf.A01);
                c65712yJ.A00 = true;
                c65712yJ.A03("enter_reachability_settings", null);
                AbstractC272018e.A05(69540);
                C210059z8.A00((Context) this.A00, C9ZN.UPSELL);
                C273418w.A0G(eNf.A00);
                C34433GRo.A00(3);
                i = 236026758;
                C0DX.A0B(i, iA05);
                return;
            default:
                return;
        }
    }
}
