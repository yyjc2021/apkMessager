package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.EwH */
/* loaded from: classes7.dex */
public final class C31951EwH extends C1H4 {
    public View A00;
    public FbUserSession A01;
    public BroadcastFlowMnetItem A02;
    public GsO A03;
    public SendState A04;
    public C35465Gsm A05;
    public HPR A06;
    public InterfaceC36405HRf A07;
    public HR3 A08;
    public C34429GRe A09;
    public MigColorScheme A0A;
    public InterfaceC78183kB A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    /* JADX WARN: Removed duplicated region for block: B:194:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0336  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        boolean z;
        MigColorScheme migColorScheme;
        InterfaceC165347no interfaceC165347noA01;
        ImmutableList immutableListM411of;
        boolean z2;
        ImmutableList immutableList;
        InterfaceC162297iV interfaceC162297iVA00;
        ThreadParticipant threadParticipantA08;
        User userA00;
        String str;
        InterfaceC163557ke interfaceC163557keA00;
        String str2;
        C35449GsT c35449GsT;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C36204HJg.A00);
        String str3 = this.A0C;
        if (C24750yX.areEqual(str3, "suggested_top") && this.A02.A02 == 8) {
            C33931FyK c33931FyK = (C33931FyK) C272118f.A01(99316);
            C273418w.A0C(c33931FyK.A00).markerPoint(276892616, "rendered_top_7_items_in_suggested_section");
            C273418w.A0C(c33931FyK.A00).markerEnd(276892616, (short) 2);
        }
        C271918d c271918dA0J = AbstractC22352AkD.A0J(AbstractC480329m.A00(c479229a), 99800);
        C271918d c271918dA00 = C271918d.A00(99795);
        FbUserSession fbUserSession = this.A01;
        C271918d c271918dA002 = C271918d.A00(99561);
        C27801Bb c27801BbA0U = ECF.A0U(AbstractC480329m.A00(c479229a), 100036);
        C271918d c271918dA003 = C271918d.A00(147999);
        C2NJ c2nj = (C2NJ) AbstractC29061Hl.A06(fbUserSession, 16774);
        GsO gsO = this.A03;
        ThreadSummary threadSummary = gsO.A02;
        C35465Gsm c35465Gsm = this.A05;
        C24750yX.A0F(threadSummary);
        InterfaceC36310HNl interfaceC36310HNl = c35465Gsm.B0k().A09;
        if ((interfaceC36310HNl instanceof C35448GsS) && ((C35448GsS) interfaceC36310HNl).A00.A0A == EnumC143496nE.PAIR_AI_GENERATED && c2nj.A0C(threadSummary).booleanValue()) {
            return new C479929i();
        }
        C53062Yh c53062Yh = new C53062Yh(C18N.A0d(c2nj.A0A(threadSummary)), threadSummary.A1s);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(gsO.A02);
        if (!(c35465Gsm.B0k().A09 instanceof C35449GsT) || (c35449GsT = (C35449GsT) c35465Gsm.B0k().A09) == null) {
            z = false;
        } else {
            SpeakeasyShareSheetModel speakeasyShareSheetModel = c35449GsT.A00;
            c271918dA00.get();
            String str4 = speakeasyShareSheetModel.A0B;
            C24750yX.A0C(str4);
            String str5 = speakeasyShareSheetModel.A0A;
            C24750yX.A0C(str5);
            C24750yX.A0G(str3, 2);
            if (!str3.equals("active_groups") && (str4.equals("create_mode") || (str4.equals("edit_mode") && "rooms_management_invite".equals(str5)))) {
                z = true;
            }
        }
        if (this.A0D) {
            C32891FeB c32891FeB = (C32891FeB) c271918dA0J.get();
            Context contextA00 = AbstractC480329m.A00(c479229a);
            migColorScheme = this.A0A;
            immutableListM411of = c32891FeB.A00(contextA00, this.A00, fbUserSession, threadKeyA0b, threadSummary, c35465Gsm, migColorScheme);
        } else {
            if (C24750yX.areEqual(str3, "active_groups")) {
                GIY giy = (GIY) AbstractC272018e.A05(99935);
                Context contextA002 = AbstractC480329m.A00(c479229a);
                migColorScheme = this.A0A;
                View view = this.A00;
                AbstractC165637oT.A11(0, fbUserSession, migColorScheme, view);
                CxC cxC = (CxC) C273418w.A0D(giy.A01);
                CharSequence text = contextA002.getText(2132019105);
                C24750yX.A0C(text);
                cxC.A03 = text;
                cxC.A01 = migColorScheme;
                cxC.A00 = new GwC(contextA002, view, fbUserSession, threadKeyA0b, giy, c35465Gsm, migColorScheme);
                interfaceC165347noA01 = cxC.A00();
            } else if (z) {
                C36145HGj.A00.get();
                Context contextA003 = AbstractC480329m.A00(c479229a);
                HR3 hr3 = this.A08;
                InterfaceC36405HRf interfaceC36405HRf = this.A07;
                SendState sendState = this.A04;
                if (sendState == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                migColorScheme = this.A0A;
                interfaceC165347noA01 = C34273GFw.A00(contextA003, threadKeyA0b, gsO, null, sendState, interfaceC36405HRf, hr3, migColorScheme, str3);
            } else {
                GJX gjx = (GJX) AbstractC272018e.A05(99802);
                Context contextA004 = AbstractC480329m.A00(c479229a);
                HR3 hr32 = this.A08;
                SendState sendState2 = this.A04;
                if (sendState2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                BroadcastFlowMnetItem broadcastFlowMnetItem = this.A02;
                boolean z3 = this.A0E;
                migColorScheme = this.A0A;
                interfaceC165347noA01 = gjx.A01(contextA004, fbUserSession, null, threadKeyA0b, threadSummary, broadcastFlowMnetItem, sendState2, hr32, c35465Gsm.B0k().A0K, this.A09, migColorScheme, null, str3, z3);
                if (sendState2 == SendState.SENT) {
                    c271918dA003.get();
                }
            }
            immutableListM411of = ImmutableList.m411of((Object) interfaceC165347noA01);
        }
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = threadKeyA0b.A0w();
        c1083656wA0c.A03(new C5DM(c53062Yh));
        boolean z4 = this.A0E;
        GIG gig = (GIG) c271918dA002.get();
        C272118f.A01(66086);
        Object objA01 = C272118f.A01(68201);
        ThreadKey threadKeyA0b2 = AbstractC22352AkD.A0b(threadSummary);
        if (ThreadKey.A0a(threadKeyA0b2)) {
            String str6 = threadSummary.A1j;
            if ((str6 != null && str6.length() != 0) || (str2 = threadSummary.A21) == null || str2.length() == 0) {
                AbstractC272018e.A05(164115);
                interfaceC162297iVA00 = EMC.A01(threadSummary, new EMC(fbUserSession, AbstractC480329m.A00(c479229a)));
            } else {
                interfaceC162297iVA00 = AnonymousClass570.A00(str2);
            }
        } else {
            if (!C24750yX.areEqual(str3, "memories") || !C18N.A1X(C1CO.A0A(fbUserSession), 36323002278956747L)) {
                Long l = threadSummary.A1Z;
                if (threadSummary.A2L || C2P5.A08(threadSummary)) {
                    z2 = true;
                    if (!z4 || (!(l != null || threadKeyA0b2.A15() || threadKeyA0b2.A1E()) || z2)) {
                        immutableList = threadSummary.A1B;
                        if (immutableList.size() <= 2 && c53062Yh.A03 != null) {
                            ImmutableList immutableListA0A = c2nj.A0A(threadSummary);
                            C24750yX.A0C(immutableListA0A);
                            C109895Dg c109895Dg = new C109895Dg();
                            c109895Dg.A00 = immutableListA0A;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            interfaceC162297iVA00 = c109895Dg;
                        } else if (immutableList.size() == 2 || (threadParticipantA08 = c2nj.A08(threadSummary)) == null) {
                            interfaceC162297iVA00 = null;
                        } else {
                            C2NK c2nk = c2nj.A01;
                            UserKey userKey = threadParticipantA08.A05.A0G;
                            if (userKey != null && (userA00 = c2nk.A00.A00(userKey)) != null && userA00.A0C() && (str = userA00.A1S) != null) {
                                interfaceC162297iVA00 = AnonymousClass570.A00(str);
                            }
                        }
                    } else {
                        C273418w.A0G(gig.A01);
                        interfaceC162297iVA00 = EML.A00(GIG.A00(gig), C0RG.A01, true);
                    }
                } else {
                    z2 = false;
                    if (threadKeyA0b2.A1A()) {
                    }
                    if (z4) {
                        immutableList = threadSummary.A1B;
                        if (immutableList.size() <= 2) {
                            if (immutableList.size() == 2) {
                                interfaceC162297iVA00 = null;
                            }
                        }
                    }
                }
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            Integer num = C0RG.A01;
            Resources resourcesA06 = AbstractC93744aC.A06(gig.A00);
            C24750yX.A0G(resourcesA06, 0);
            interfaceC162297iVA00 = EML.A00(AbstractC22358AkJ.A0r(builder, new C152467Be(new AnonymousClass571(AbstractC93744aC.A0k(resourcesA06, 2132025539), null), null, true)), num, true);
        }
        c1083656wA0c.A02 = interfaceC162297iVA00;
        C24750yX.A0F(immutableListM411of);
        c1083656wA0c.A06(immutableListM411of);
        c1083656wA0c.A05(migColorScheme);
        InterfaceC78183kB interfaceC78183kB = this.A0B;
        if (objA01 == null) {
            C272118f.A01(68201);
        }
        boolean zA1N = AnonymousClass001.A1N(ThreadKey.A0a(threadKeyA0b) ? 1 : 0);
        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
        anonymousClass572.A03(interfaceC78183kB);
        anonymousClass572.A01 = interfaceC78183kB.D9G() ? EnumC53302Zg.ROUND_RECT : EnumC53302Zg.CIRCULAR;
        anonymousClass572.A00 = 1;
        anonymousClass572.A02(migColorScheme);
        anonymousClass572.A01 = zA1N ? EnumC53302Zg.ROUND_RECT : EnumC53302Zg.CIRCULAR;
        c1083656wA0c.A03 = anonymousClass572.A00();
        c1083656wA0c.A02(new C5E8(new GvB(fbUserSession, (C3IP) c27801BbA0U.get(), 0)));
        if (interfaceC78183kB.BJY() == EnumC51172Oe.A01) {
            String str7 = c53062Yh.A03;
            if (str7 == null) {
                str7 = "";
            }
            c1083656wA0c.A0A = AbstractC480029j.A09(c479229a, str7, 2132027073);
        }
        SendState sendState3 = this.A04;
        SendState sendState4 = SendState.SENT;
        if (sendState3 == sendState4) {
            c271918dA003.get();
        }
        if (z && sendState3 != sendState4) {
            Gv2.A00(c1083656wA0c, threadKeyA0b, this, 22);
        }
        if (this.A0F && !AbstractC165627oS.A1Y(c2jgA00)) {
            C41681s6 c41681s6 = c479229a.A06;
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22361AkM.A0H(0, true), "updateState:BroadcastFlowUserItemComponent.onUpdateMessageSentOnRender");
            }
            c35465Gsm.Cu0(null, null, threadKeyA0b, threadSummary, null, SendState.SEND, null, str3, false);
        }
        if (((FbSharedPreferences) ECJ.A0d(((C33942FyZ) C272118f.A01(99243)).A00)).Ac7(C18O.A0K(AbstractC33610FsU.A00, "sharing_enable_bcf_debug_overlay"), false)) {
            String id = gsO.getId();
            C51b c51b = gsO.A04;
            DataSourceIdentifier dataSourceIdentifier = gsO.A03;
            if (dataSourceIdentifier == null) {
                dataSourceIdentifier = ClientDataSourceIdentifier.A10;
            }
            InterfaceC36423HSd interfaceC36423HSd = gsO.A05;
            C24750yX.A0C(interfaceC36423HSd);
            interfaceC163557keA00 = new AnonymousClass575(c1083656wA0c.A00(), new C5E6(dataSourceIdentifier, c51b, interfaceC36423HSd, C2B8.A03, null, Double.valueOf(gsO.A00), id, threadSummary.A2L));
        } else {
            interfaceC163557keA00 = c1083656wA0c.A00();
        }
        return AbstractC22359AkK.A0R(c479229a.A06, interfaceC163557keA00);
    }
}
