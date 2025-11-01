package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Exq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32030Exq extends AbstractC63432tz {
    public static final MigColorScheme A0J = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public BroadcastFlowMnetItem A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GsP A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC32454FKw A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public SendState A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35465Gsm A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public HPR A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36405HRf A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HR3 A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34429GRe A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    public C32030Exq() {
        super("BroadcastFlowUserItemComponent");
        this.A0B = A0J;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0372  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        boolean z;
        ImmutableList immutableListM411of;
        boolean z2;
        InterfaceC162297iV interfaceC162297iVA0C;
        InterfaceC163557ke interfaceC163557keA00;
        C35449GsT c35449GsT;
        C32082Eyg c32082Eyg = (C32082Eyg) AbstractC165617oR.A0K(c41681s6);
        HR3 hr3 = this.A09;
        InterfaceC36405HRf interfaceC36405HRf = this.A08;
        C35465Gsm c35465Gsm = this.A06;
        GsP gsP = this.A03;
        SendState sendState = this.A05;
        String str = this.A0D;
        BroadcastFlowMnetItem broadcastFlowMnetItem = this.A02;
        InterfaceC78183kB interfaceC78183kB = this.A0C;
        View view = this.A00;
        C34429GRe c34429GRe = this.A0A;
        MigColorScheme migColorScheme = this.A0B;
        EnumC32454FKw enumC32454FKw = this.A04;
        boolean z3 = this.A0H;
        boolean z4 = this.A0F;
        boolean z5 = this.A0I;
        FbUserSession fbUserSession = this.A01;
        boolean z6 = c32082Eyg.A00;
        C18Q.A0J(1, hr3, interfaceC36405HRf, c35465Gsm, gsP);
        AbstractC22360AkL.A1P(str, broadcastFlowMnetItem);
        C18O.A1Q(interfaceC78183kB, 8, view);
        AbstractC165617oR.A1V(c34429GRe, 10, migColorScheme);
        C24750yX.A0G(fbUserSession, 19);
        C271818c c271818cA00 = C271818c.A00(99316);
        if (str.equals("suggested_top") && broadcastFlowMnetItem.A02 == 8) {
            C273418w.A0C(((C33931FyK) c271818cA00.get()).A00).markerPoint(276892616, "rendered_top_7_items_in_suggested_section");
            C273418w.A0C(((C33931FyK) c271818cA00.get()).A00).markerEnd(276892616, (short) 2);
        }
        Context contextA00 = C41681s6.A00(c41681s6);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA00, 99800);
        C271918d c271918dA00 = C271918d.A00(99795);
        C271918d c271918dA002 = C271918d.A00(99803);
        C27801Bb c27801BbA0U = ECF.A0U(contextA00, 100036);
        C271918d c271918dA003 = C271918d.A00(147999);
        AbstractC272018e.A05(67750);
        User user = gsP.A06;
        C24750yX.A0F(user);
        C24750yX.A0G(user, 0);
        InterfaceC162287iU interfaceC162287iUA00 = AbstractC1083856y.A00(AbstractC22353AkE.A0z(user));
        if (interfaceC162287iUA00 == null) {
            return AbstractC474926y.A00(c41681s6).A00;
        }
        ThreadKey threadKey = gsP.A02;
        C24750yX.A0C(threadKey);
        if (!(c35465Gsm.B0k().A09 instanceof C35449GsT) || (c35449GsT = (C35449GsT) c35465Gsm.B0k().A09) == null) {
            z = false;
        } else {
            SpeakeasyShareSheetModel speakeasyShareSheetModel = c35449GsT.A00;
            c271918dA00.get();
            String str2 = speakeasyShareSheetModel.A0B;
            C24750yX.A0C(str2);
            String str3 = speakeasyShareSheetModel.A0A;
            C24750yX.A0C(str3);
            if (!str.equals("active_groups") && (str2.equals("create_mode") || (str2.equals("edit_mode") && "rooms_management_invite".equals(str3)))) {
                z = true;
            }
        }
        if (sendState == SendState.NONE) {
            immutableListM411of = ImmutableList.m410of();
        } else if (z4) {
            immutableListM411of = ((C32891FeB) c271918dA0J.get()).A00(contextA00, view, fbUserSession, threadKey, null, c35465Gsm, migColorScheme);
        } else if (z) {
            C36146HGk.A00.get();
            if (sendState == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            immutableListM411of = ImmutableList.m411of((Object) C34273GFw.A00(contextA00, threadKey, null, gsP, sendState, interfaceC36405HRf, hr3, migColorScheme, str));
        } else {
            GJX gjx = (GJX) AbstractC272018e.A05(99802);
            if (sendState == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            InterfaceC165347no interfaceC165347noA01 = gjx.A01(contextA00, fbUserSession, user.A0X, threadKey, null, broadcastFlowMnetItem, sendState, hr3, c35465Gsm.B0k().A0K, c34429GRe, migColorScheme, user, str, z3);
            if (sendState == SendState.SENT) {
                c271918dA003.get();
            }
            immutableListM411of = ImmutableList.m411of((Object) interfaceC165347noA01);
        }
        if (user.A0C()) {
            z2 = user.A25 ? false : true;
        }
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        ECG.A1N(c1083656wA0c, gsP.A06.A17);
        C24750yX.A0G(interfaceC162287iUA00, 3);
        if (user.A2G) {
            Resources resources = (Resources) C272118f.A01(65574);
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(contextA00);
            float f = resources.getDisplayMetrics().density;
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c45761zkA0O.A0A(EnumC34131dQ.A0x, migColorSchemeA0Y.BMz())});
            layerDrawable.setLayerInset(0, 0, C09670Ly.A01(1.0f * f), 0, C09670Ly.A01((-1.0f) * f));
            interfaceC162287iUA00 = new C5DU(layerDrawable, interfaceC162287iUA00, ((Resources) C272118f.A01(65574)).getString(2132034506), 20.0f, 20.0f, EnumC45451zD.A09.A00());
        }
        c1083656wA0c.A03(interfaceC162287iUA00);
        C24750yX.A0F(immutableListM411of);
        c1083656wA0c.A06(immutableListM411of);
        c1083656wA0c.A05(migColorScheme);
        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
        anonymousClass572.A03(interfaceC78183kB);
        anonymousClass572.A02(migColorScheme);
        c1083656wA0c.A03 = anonymousClass572.A00();
        c1083656wA0c.A0C = !z2;
        C3IP c3ip = (C3IP) c27801BbA0U.get();
        C24750yX.A0G(c3ip, 1);
        c1083656wA0c.A02(new C5E8(new GvB(fbUserSession, c3ip, 1)));
        String str4 = gsP.A08;
        if (str4 != null && str4.length() != 0) {
            c1083656wA0c.A07(str4);
        } else if ((enumC32454FKw == null || enumC32454FKw == EnumC32454FKw.NULL_STATE) && user.A0C()) {
            str4 = user.A1S;
            c1083656wA0c.A07(str4);
        } else {
            C33938FyS c33938FyS = (C33938FyS) c271918dA002.get();
            if (enumC32454FKw == null || !(enumC32454FKw == EnumC32454FKw.SEARCH_LOADING || enumC32454FKw == EnumC32454FKw.SEARCH_LOADED)) {
                interfaceC162297iVA0C = null;
            } else {
                C273418w.A0G(c33938FyS.A00);
                interfaceC162297iVA0C = new EMC(fbUserSession, contextA00).A0C(FN5.A04, user, C0RG.A00, false, false);
            }
            c1083656wA0c.A02 = interfaceC162297iVA0C;
        }
        SendState sendState2 = SendState.SENT;
        if (sendState == sendState2) {
            c271918dA003.get();
        }
        if (z && sendState != sendState2) {
            c1083656wA0c.A04 = new C35590Gur(threadKey, gsP, sendState, interfaceC36405HRf, hr3, str);
        }
        if (z5 && !z6) {
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22361AkM.A0H(0, true), "updateState:BroadcastFlowUserItemComponent.onUpdateMessageSentOnRender");
            }
            c35465Gsm.Cu0(null, null, threadKey, null, null, SendState.SEND, user, str, false);
        }
        if (((FbSharedPreferences) ECJ.A0d(((C33942FyZ) C272118f.A01(99243)).A00)).Ac7(C18O.A0K(AbstractC33610FsU.A00, "sharing_enable_bcf_debug_overlay"), false)) {
            String str5 = gsP.A06.A17;
            C51b c51b = gsP.A04;
            DataSourceIdentifier dataSourceIdentifier = gsP.A03;
            if (dataSourceIdentifier == null) {
                dataSourceIdentifier = ClientDataSourceIdentifier.A10;
            }
            InterfaceC36423HSd interfaceC36423HSd = gsP.A05;
            C24750yX.A0C(interfaceC36423HSd);
            C2B8 c2b8 = C2B8.A03;
            Double dValueOf = Double.valueOf(gsP.A00);
            Capabilities capabilities = gsP.A06.A0r;
            interfaceC163557keA00 = new AnonymousClass575(c1083656wA0c.A00(), new C5E6(dataSourceIdentifier, c51b, interfaceC36423HSd, c2b8, Boolean.valueOf(capabilities.A00(83)), dValueOf, str5, capabilities.A00(76)));
        } else {
            interfaceC163557keA00 = c1083656wA0c.A00();
        }
        return AbstractC22359AkK.A0R(c41681s6, interfaceC163557keA00);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32082Eyg();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A06, this.A0B, this.A01, this.A0A, Boolean.valueOf(this.A0F), Boolean.valueOf(this.A0G), Boolean.valueOf(this.A0H), this.A02, this.A08, this.A04, this.A0D, this.A05, this.A09, Boolean.valueOf(this.A0I), this.A0E, this.A0C, this.A03, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
