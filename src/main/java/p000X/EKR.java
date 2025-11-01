package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.forked.viewer.model.AudienceControlData;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class EKR extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EJK A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public IFC A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C30281EGj A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C30317EHx A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EKQ A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27501CwE A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC143056mU A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EH0 A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36408HRi A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33194FlV A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EKN A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33195FlW A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0E;

    public EKR() {
        super("StoryViewerStickerComponent");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x032a A[RETURN] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        String str;
        float f;
        String str2;
        C58462jc c58462jcA0K;
        MontageUser montageUser;
        G5G g5g;
        C31824Etz c31824Etz;
        C26u c26u;
        String strA0x;
        String str3;
        FbUserSession fbUserSession = this.A00;
        C30281EGj c30281EGj = this.A03;
        EH0 eh0 = this.A08;
        InterfaceC36408HRi interfaceC36408HRi = this.A09;
        String str4 = this.A0D;
        String str5 = this.A0E;
        EJK ejk = this.A01;
        C27501CwE c27501CwE = this.A06;
        EKN ekn = this.A0B;
        C33194FlV c33194FlV = this.A0A;
        C33195FlW c33195FlW = this.A0C;
        C30317EHx c30317EHx = this.A04;
        EKQ ekq = this.A05;
        IFC ifc = this.A02;
        EnumC143056mU enumC143056mU = this.A07;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, c30281EGj, eh0, interfaceC36408HRi);
        C24750yX.A0G(str5, 6);
        AbstractC22362AkN.A1U(ejk, c27501CwE, ekn);
        AbstractC93764aE.A15(c33194FlV, c33195FlW, c30317EHx);
        AbstractC165617oR.A1X(ekq, 13, enumC143056mU);
        C271918d c271918dA00 = C271918d.A00(101151);
        String typeName = ejk.getTypeName();
        if (typeName != null && interfaceC36408HRi.AyG() != null) {
            switch (typeName.hashCode()) {
                case -2135965385:
                    f = 100.0f;
                    str2 = "StoryOverlayFundraiserSticker";
                    if (!typeName.equals(str2)) {
                        return null;
                    }
                    C31829Eu4 c31829Eu4A05 = C32059EyJ.A05(c41681s6);
                    C32059EyJ c32059EyJ = c31829Eu4A05.A01;
                    c32059EyJ.A00 = fbUserSession;
                    BitSet bitSet = c31829Eu4A05.A02;
                    bitSet.set(3);
                    c32059EyJ.A02 = c30281EGj;
                    bitSet.set(7);
                    c32059EyJ.A06 = interfaceC36408HRi;
                    bitSet.set(2);
                    c32059EyJ.A0A = str5;
                    bitSet.set(10);
                    c32059EyJ.A07 = ekn;
                    bitSet.set(9);
                    c32059EyJ.A04 = c27501CwE;
                    bitSet.set(0);
                    c32059EyJ.A01 = ejk;
                    bitSet.set(6);
                    c32059EyJ.A03 = c30317EHx;
                    bitSet.set(8);
                    c32059EyJ.A09 = typeName;
                    bitSet.set(5);
                    c31829Eu4A05.A0q(f);
                    c31829Eu4A05.A0b(f);
                    c31829Eu4A05.A0R();
                    C32059EyJ c32059EyJ2 = c31829Eu4A05.A01;
                    c32059EyJ2.A08 = c33195FlW;
                    BitSet bitSet2 = c31829Eu4A05.A02;
                    bitSet2.set(1);
                    c32059EyJ2.A05 = enumC143056mU;
                    bitSet2.set(4);
                    ECH.A1L(c31829Eu4A05, bitSet2, c31829Eu4A05.A03);
                    return c31829Eu4A05.A01;
                case -2032097609:
                    f = 100.0f;
                    str2 = "StoryOverlayResharedFbShortsSticker";
                    if (!typeName.equals(str2)) {
                    }
                    C31829Eu4 c31829Eu4A052 = C32059EyJ.A05(c41681s6);
                    C32059EyJ c32059EyJ3 = c31829Eu4A052.A01;
                    c32059EyJ3.A00 = fbUserSession;
                    BitSet bitSet3 = c31829Eu4A052.A02;
                    bitSet3.set(3);
                    c32059EyJ3.A02 = c30281EGj;
                    bitSet3.set(7);
                    c32059EyJ3.A06 = interfaceC36408HRi;
                    bitSet3.set(2);
                    c32059EyJ3.A0A = str5;
                    bitSet3.set(10);
                    c32059EyJ3.A07 = ekn;
                    bitSet3.set(9);
                    c32059EyJ3.A04 = c27501CwE;
                    bitSet3.set(0);
                    c32059EyJ3.A01 = ejk;
                    bitSet3.set(6);
                    c32059EyJ3.A03 = c30317EHx;
                    bitSet3.set(8);
                    c32059EyJ3.A09 = typeName;
                    bitSet3.set(5);
                    c31829Eu4A052.A0q(f);
                    c31829Eu4A052.A0b(f);
                    c31829Eu4A052.A0R();
                    C32059EyJ c32059EyJ22 = c31829Eu4A052.A01;
                    c32059EyJ22.A08 = c33195FlW;
                    BitSet bitSet22 = c31829Eu4A052.A02;
                    bitSet22.set(1);
                    c32059EyJ22.A05 = enumC143056mU;
                    bitSet22.set(4);
                    ECH.A1L(c31829Eu4A052, bitSet22, c31829Eu4A052.A03);
                    return c31829Eu4A052.A01;
                case -1826123678:
                    if (typeName.equals("StoryOverlaySliderPollSticker")) {
                        IHN ihnA06 = C38690IVf.A06(c41681s6);
                        C38690IVf c38690IVf = ihnA06.A01;
                        c38690IVf.A01 = fbUserSession;
                        BitSet bitSet4 = ihnA06.A02;
                        bitSet4.set(4);
                        c38690IVf.A03 = interfaceC36408HRi;
                        bitSet4.set(2);
                        c38690IVf.A02 = eh0;
                        bitSet4.set(0);
                        c38690IVf.A05 = ekn;
                        bitSet4.set(3);
                        c38690IVf.A04 = c33194FlV;
                        bitSet4.set(5);
                        ihnA06.A01.A00 = eh0.A04.A03() ? 0 : 1;
                        ihnA06.A02.set(1);
                        ihnA06.A0q(100.0f);
                        ihnA06.A0b(100.0f);
                        ihnA06.A0R();
                        AbstractC165617oR.A1K(ihnA06, ihnA06.A02, ihnA06.A03);
                        return ihnA06.A01;
                    }
                    break;
                case -1638551477:
                    if (typeName.equals("StoryOverlayBloksSticker")) {
                        C29Y c29y = C29X.A02;
                        return new C30377EKj(fbUserSession, ejk, ifc, C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), c30317EHx, c27501CwE, interfaceC36408HRi);
                    }
                    break;
                case -1187750771:
                    f = 100.0f;
                    str2 = "StoryOverlayLocationSticker";
                    if (!typeName.equals(str2)) {
                    }
                    C31829Eu4 c31829Eu4A0522 = C32059EyJ.A05(c41681s6);
                    C32059EyJ c32059EyJ32 = c31829Eu4A0522.A01;
                    c32059EyJ32.A00 = fbUserSession;
                    BitSet bitSet32 = c31829Eu4A0522.A02;
                    bitSet32.set(3);
                    c32059EyJ32.A02 = c30281EGj;
                    bitSet32.set(7);
                    c32059EyJ32.A06 = interfaceC36408HRi;
                    bitSet32.set(2);
                    c32059EyJ32.A0A = str5;
                    bitSet32.set(10);
                    c32059EyJ32.A07 = ekn;
                    bitSet32.set(9);
                    c32059EyJ32.A04 = c27501CwE;
                    bitSet32.set(0);
                    c32059EyJ32.A01 = ejk;
                    bitSet32.set(6);
                    c32059EyJ32.A03 = c30317EHx;
                    bitSet32.set(8);
                    c32059EyJ32.A09 = typeName;
                    bitSet32.set(5);
                    c31829Eu4A0522.A0q(f);
                    c31829Eu4A0522.A0b(f);
                    c31829Eu4A0522.A0R();
                    C32059EyJ c32059EyJ222 = c31829Eu4A0522.A01;
                    c32059EyJ222.A08 = c33195FlW;
                    BitSet bitSet222 = c31829Eu4A0522.A02;
                    bitSet222.set(1);
                    c32059EyJ222.A05 = enumC143056mU;
                    bitSet222.set(4);
                    ECH.A1L(c31829Eu4A0522, bitSet222, c31829Eu4A0522.A03);
                    return c31829Eu4A0522.A01;
                case -1072345149:
                    if (typeName.equals("StoryOverlayPollSticker") && (strA0x = ejk.A0x()) != null) {
                        int iHashCode = strA0x.hashCode();
                        if (iHashCode != -405921061) {
                            if (iHashCode != 405882748) {
                                str3 = iHashCode == 1320101439 ? "TWO_OPTION_COMBINED_V2" : "IG_TWO_OPTION_COMBINED";
                            } else if (strA0x.equals("TWO_OPTION_COMBINED")) {
                                if (!"TWO_OPTION_COMBINED_V2".equals(strA0x)) {
                                    C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                                    c26uA01.A0q(100.0f);
                                    c26uA01.A0b(100.0f);
                                    c26uA01.A2F(false);
                                    c26uA01.A0R();
                                    C31822Etx c31822EtxA05 = C32056EyG.A05(c41681s6);
                                    C32056EyG c32056EyG = c31822EtxA05.A01;
                                    c32056EyG.A00 = fbUserSession;
                                    BitSet bitSet5 = c31822EtxA05.A02;
                                    bitSet5.set(2);
                                    c31822EtxA05.A0b(100.0f);
                                    c31822EtxA05.A0q(100.0f);
                                    c32056EyG.A04 = eh0;
                                    bitSet5.set(0);
                                    c32056EyG.A05 = interfaceC36408HRi;
                                    bitSet5.set(6);
                                    c32056EyG.A02 = ifc;
                                    bitSet5.set(4);
                                    c32056EyG.A07 = ekn;
                                    bitSet5.set(9);
                                    c32056EyG.A01 = ejk;
                                    bitSet5.set(7);
                                    c32056EyG.A06 = ekn;
                                    bitSet5.set(5);
                                    c32056EyG.A03 = c30317EHx;
                                    bitSet5.set(8);
                                    c32056EyG.A08 = c33195FlW;
                                    bitSet5.set(1);
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    c32056EyG.A09 = str4;
                                    bitSet5.set(3);
                                    c26u = c26uA01;
                                    c31824Etz = c31822EtxA05;
                                    c26u.A2O(c31824Etz);
                                    return c26u.A00;
                                }
                            }
                        }
                        if (!strA0x.equals(str3)) {
                            return null;
                        }
                        if (!"TWO_OPTION_COMBINED_V2".equals(strA0x)) {
                        }
                    }
                    break;
                case -739844779:
                    if (typeName.equals("StoryOverlayChannelSticker")) {
                        return new C31962EwS(fbUserSession, ejk, (EKY) AbstractC165607oQ.A13(c41681s6.A0C, 101161), c27501CwE, interfaceC36408HRi);
                    }
                    break;
                case -491147773:
                    f = 100.0f;
                    str2 = "XFBStoryOverlayCommunitySticker";
                    if (!typeName.equals(str2)) {
                    }
                    C31829Eu4 c31829Eu4A05222 = C32059EyJ.A05(c41681s6);
                    C32059EyJ c32059EyJ322 = c31829Eu4A05222.A01;
                    c32059EyJ322.A00 = fbUserSession;
                    BitSet bitSet322 = c31829Eu4A05222.A02;
                    bitSet322.set(3);
                    c32059EyJ322.A02 = c30281EGj;
                    bitSet322.set(7);
                    c32059EyJ322.A06 = interfaceC36408HRi;
                    bitSet322.set(2);
                    c32059EyJ322.A0A = str5;
                    bitSet322.set(10);
                    c32059EyJ322.A07 = ekn;
                    bitSet322.set(9);
                    c32059EyJ322.A04 = c27501CwE;
                    bitSet322.set(0);
                    c32059EyJ322.A01 = ejk;
                    bitSet322.set(6);
                    c32059EyJ322.A03 = c30317EHx;
                    bitSet322.set(8);
                    c32059EyJ322.A09 = typeName;
                    bitSet322.set(5);
                    c31829Eu4A05222.A0q(f);
                    c31829Eu4A05222.A0b(f);
                    c31829Eu4A05222.A0R();
                    C32059EyJ c32059EyJ2222 = c31829Eu4A05222.A01;
                    c32059EyJ2222.A08 = c33195FlW;
                    BitSet bitSet2222 = c31829Eu4A05222.A02;
                    bitSet2222.set(1);
                    c32059EyJ2222.A05 = enumC143056mU;
                    bitSet2222.set(4);
                    ECH.A1L(c31829Eu4A05222, bitSet2222, c31829Eu4A05222.A03);
                    return c31829Eu4A05222.A01;
                case -16510898:
                    if (typeName.equals("StoryOverlayReplySticker")) {
                        C31821Etw c31821EtwA05 = C32042Ey2.A05(c41681s6);
                        C32042Ey2 c32042Ey2 = c31821EtwA05.A01;
                        c32042Ey2.A04 = interfaceC36408HRi;
                        BitSet bitSet6 = c31821EtwA05.A02;
                        bitSet6.set(3);
                        c31821EtwA05.A0q(100.0f);
                        c32042Ey2.A05 = str5;
                        bitSet6.set(5);
                        c32042Ey2.A00 = fbUserSession;
                        bitSet6.set(1);
                        if (eh0.A00 == null) {
                            C48332Ba c48332Ba = (C48332Ba) C1C7.A04(eh0.A02, 65744);
                            MontageBucket montageBucket = eh0.A04;
                            User userA00 = c48332Ba.A00(montageBucket.A02);
                            if (userA00 != null) {
                                g5g = new G5G();
                                String str6 = userA00.A17;
                                g5g.A01 = str6;
                                ECF.A1W(str6);
                                Name name = userA00.A0a;
                                g5g.A04 = name.displayName;
                                g5g.A06 = name.firstName;
                                g5g.A05 = userA00.A1W;
                                g5g.A07 = userA00.A1h;
                            } else {
                                ImmutableList immutableList = montageBucket.A03;
                                if (immutableList != null && !immutableList.isEmpty() && (montageUser = ECF.A0s(immutableList, 0).A08) != null) {
                                    g5g = new G5G();
                                    String str7 = montageUser.A01.f3830id;
                                    g5g.A01 = str7;
                                    ECF.A1W(str7);
                                    g5g.A04 = montageUser.A02;
                                }
                            }
                            eh0.A00 = new AudienceControlData(g5g);
                        }
                        AudienceControlData audienceControlData = eh0.A00;
                        C32042Ey2 c32042Ey22 = c31821EtwA05.A01;
                        c32042Ey22.A02 = audienceControlData;
                        BitSet bitSet7 = c31821EtwA05.A02;
                        bitSet7.set(2);
                        c32042Ey22.A03 = c27501CwE;
                        bitSet7.set(0);
                        c32042Ey22.A01 = ejk;
                        bitSet7.set(4);
                        c31821EtwA05.A0b(100.0f);
                        c31821EtwA05.A0R();
                        AbstractC165617oR.A1K(c31821EtwA05, c31821EtwA05.A02, c31821EtwA05.A03);
                        return c31821EtwA05.A01;
                    }
                    break;
                case 80271846:
                    if (typeName.equals("StoryOverlayEventInfoBar")) {
                        C31825Eu0 c31825Eu0A05 = C32031Exr.A05(c41681s6);
                        C32031Exr c32031Exr = c31825Eu0A05.A01;
                        c32031Exr.A00 = fbUserSession;
                        BitSet bitSet8 = c31825Eu0A05.A02;
                        bitSet8.set(2);
                        c32031Exr.A02 = interfaceC36408HRi;
                        bitSet8.set(3);
                        c32031Exr.A01 = ejk;
                        bitSet8.set(1);
                        c32031Exr.A03 = ekn;
                        bitSet8.set(0);
                        c31825Eu0A05.A0R();
                        AbstractC88894Cm.A02(c31825Eu0A05.A02, c31825Eu0A05.A03);
                        c31825Eu0A05.A0D();
                        return c31825Eu0A05.A01;
                    }
                    break;
                case 135638235:
                    if (typeName.equals("StoryOverlayExternalSong")) {
                        C273418w.A06(((C33820FwH) c271918dA00.get()).A00).DBI("MISSING_STORY_VIEWER_COMPONENT", "Component does not exist in this app");
                        return null;
                    }
                    break;
                case 464250483:
                    f = 100.0f;
                    str2 = "StoryOverlayResharedPost";
                    if (!typeName.equals(str2)) {
                    }
                    C31829Eu4 c31829Eu4A052222 = C32059EyJ.A05(c41681s6);
                    C32059EyJ c32059EyJ3222 = c31829Eu4A052222.A01;
                    c32059EyJ3222.A00 = fbUserSession;
                    BitSet bitSet3222 = c31829Eu4A052222.A02;
                    bitSet3222.set(3);
                    c32059EyJ3222.A02 = c30281EGj;
                    bitSet3222.set(7);
                    c32059EyJ3222.A06 = interfaceC36408HRi;
                    bitSet3222.set(2);
                    c32059EyJ3222.A0A = str5;
                    bitSet3222.set(10);
                    c32059EyJ3222.A07 = ekn;
                    bitSet3222.set(9);
                    c32059EyJ3222.A04 = c27501CwE;
                    bitSet3222.set(0);
                    c32059EyJ3222.A01 = ejk;
                    bitSet3222.set(6);
                    c32059EyJ3222.A03 = c30317EHx;
                    bitSet3222.set(8);
                    c32059EyJ3222.A09 = typeName;
                    bitSet3222.set(5);
                    c31829Eu4A052222.A0q(f);
                    c31829Eu4A052222.A0b(f);
                    c31829Eu4A052222.A0R();
                    C32059EyJ c32059EyJ22222 = c31829Eu4A052222.A01;
                    c32059EyJ22222.A08 = c33195FlW;
                    BitSet bitSet22222 = c31829Eu4A052222.A02;
                    bitSet22222.set(1);
                    c32059EyJ22222.A05 = enumC143056mU;
                    bitSet22222.set(4);
                    ECH.A1L(c31829Eu4A052222, bitSet22222, c31829Eu4A052222.A03);
                    return c31829Eu4A052222.A01;
                case 612587614:
                    f = 100.0f;
                    str2 = "StoryOverlayTagSticker";
                    if (!typeName.equals(str2)) {
                    }
                    C31829Eu4 c31829Eu4A0522222 = C32059EyJ.A05(c41681s6);
                    C32059EyJ c32059EyJ32222 = c31829Eu4A0522222.A01;
                    c32059EyJ32222.A00 = fbUserSession;
                    BitSet bitSet32222 = c31829Eu4A0522222.A02;
                    bitSet32222.set(3);
                    c32059EyJ32222.A02 = c30281EGj;
                    bitSet32222.set(7);
                    c32059EyJ32222.A06 = interfaceC36408HRi;
                    bitSet32222.set(2);
                    c32059EyJ32222.A0A = str5;
                    bitSet32222.set(10);
                    c32059EyJ32222.A07 = ekn;
                    bitSet32222.set(9);
                    c32059EyJ32222.A04 = c27501CwE;
                    bitSet32222.set(0);
                    c32059EyJ32222.A01 = ejk;
                    bitSet32222.set(6);
                    c32059EyJ32222.A03 = c30317EHx;
                    bitSet32222.set(8);
                    c32059EyJ32222.A09 = typeName;
                    bitSet32222.set(5);
                    c31829Eu4A0522222.A0q(f);
                    c31829Eu4A0522222.A0b(f);
                    c31829Eu4A0522222.A0R();
                    C32059EyJ c32059EyJ222222 = c31829Eu4A0522222.A01;
                    c32059EyJ222222.A08 = c33195FlW;
                    BitSet bitSet222222 = c31829Eu4A0522222.A02;
                    bitSet222222.set(1);
                    c32059EyJ222222.A05 = enumC143056mU;
                    bitSet222222.set(4);
                    ECH.A1L(c31829Eu4A0522222, bitSet222222, c31829Eu4A0522222.A03);
                    return c31829Eu4A0522222.A01;
                case 677509763:
                    if (typeName.equals("StoryOverlayAddYoursSticker")) {
                        EKY eky = (EKY) AbstractC165607oQ.A13(c41681s6.A0C, 101161);
                        EIM eimAyG = interfaceC36408HRi.AyG();
                        if (eimAyG != null && (c58462jcA0K = C18N.A0K(ejk, 1900313591, 1291861580)) != null) {
                            return new C25020BpB(fbUserSession, (C25686C4b) C273418w.A0D(ekq.A00), c27501CwE, enumC143056mU, interfaceC36408HRi, JES.A00(ejk, eky.A03(fbUserSession, c58462jcA0K, new IFC(eimAyG.A02, eimAyG.A01, 0), ifc, 0), interfaceC36408HRi, false));
                        }
                    }
                    break;
                case 814842842:
                    f = 100.0f;
                    str2 = "StoryOverlayDynamicBrandSticker";
                    if (!typeName.equals(str2)) {
                    }
                    C31829Eu4 c31829Eu4A05222222 = C32059EyJ.A05(c41681s6);
                    C32059EyJ c32059EyJ322222 = c31829Eu4A05222222.A01;
                    c32059EyJ322222.A00 = fbUserSession;
                    BitSet bitSet322222 = c31829Eu4A05222222.A02;
                    bitSet322222.set(3);
                    c32059EyJ322222.A02 = c30281EGj;
                    bitSet322222.set(7);
                    c32059EyJ322222.A06 = interfaceC36408HRi;
                    bitSet322222.set(2);
                    c32059EyJ322222.A0A = str5;
                    bitSet322222.set(10);
                    c32059EyJ322222.A07 = ekn;
                    bitSet322222.set(9);
                    c32059EyJ322222.A04 = c27501CwE;
                    bitSet322222.set(0);
                    c32059EyJ322222.A01 = ejk;
                    bitSet322222.set(6);
                    c32059EyJ322222.A03 = c30317EHx;
                    bitSet322222.set(8);
                    c32059EyJ322222.A09 = typeName;
                    bitSet322222.set(5);
                    c31829Eu4A05222222.A0q(f);
                    c31829Eu4A05222222.A0b(f);
                    c31829Eu4A05222222.A0R();
                    C32059EyJ c32059EyJ2222222 = c31829Eu4A05222222.A01;
                    c32059EyJ2222222.A08 = c33195FlW;
                    BitSet bitSet2222222 = c31829Eu4A05222222.A02;
                    bitSet2222222.set(1);
                    c32059EyJ2222222.A05 = enumC143056mU;
                    bitSet2222222.set(4);
                    ECH.A1L(c31829Eu4A05222222, bitSet2222222, c31829Eu4A05222222.A03);
                    return c31829Eu4A05222222.A01;
                case 873215897:
                    if (typeName.equals("StoryOverlayReactionSticker")) {
                        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                        c26uA012.A0q(100.0f);
                        c26uA012.A0b(100.0f);
                        c26uA012.A2F(false);
                        c26uA012.A0R();
                        C31824Etz c31824EtzA05 = C32058EyI.A05(c41681s6);
                        C32058EyI c32058EyI = c31824EtzA05.A01;
                        c32058EyI.A00 = fbUserSession;
                        BitSet bitSet9 = c31824EtzA05.A02;
                        bitSet9.set(3);
                        c31824EtzA05.A2F(false);
                        c32058EyI.A03 = interfaceC36408HRi;
                        bitSet9.set(5);
                        c32058EyI.A02 = eh0;
                        bitSet9.set(0);
                        c32058EyI.A01 = ejk;
                        bitSet9.set(6);
                        c32058EyI.A05 = ekn;
                        bitSet9.set(2);
                        c32058EyI.A04 = c33194FlV;
                        bitSet9.set(4);
                        c32058EyI.A06 = c33195FlW;
                        bitSet9.set(1);
                        c26u = c26uA012;
                        c31824Etz = c31824EtzA05;
                        c26u.A2O(c31824Etz);
                        return c26u.A00;
                    }
                    break;
                case 1502358707:
                    if (typeName.equals("StoryOverlayMusicSticker")) {
                        return new C31963EwT(fbUserSession, ejk, ifc, c27501CwE, interfaceC36408HRi);
                    }
                    break;
                case 1936822056:
                    str = "StoryOverlayLinkSticker";
                    if (typeName.equals(str)) {
                        f = 100.0f;
                        C31829Eu4 c31829Eu4A052222222 = C32059EyJ.A05(c41681s6);
                        C32059EyJ c32059EyJ3222222 = c31829Eu4A052222222.A01;
                        c32059EyJ3222222.A00 = fbUserSession;
                        BitSet bitSet3222222 = c31829Eu4A052222222.A02;
                        bitSet3222222.set(3);
                        c32059EyJ3222222.A02 = c30281EGj;
                        bitSet3222222.set(7);
                        c32059EyJ3222222.A06 = interfaceC36408HRi;
                        bitSet3222222.set(2);
                        c32059EyJ3222222.A0A = str5;
                        bitSet3222222.set(10);
                        c32059EyJ3222222.A07 = ekn;
                        bitSet3222222.set(9);
                        c32059EyJ3222222.A04 = c27501CwE;
                        bitSet3222222.set(0);
                        c32059EyJ3222222.A01 = ejk;
                        bitSet3222222.set(6);
                        c32059EyJ3222222.A03 = c30317EHx;
                        bitSet3222222.set(8);
                        c32059EyJ3222222.A09 = typeName;
                        bitSet3222222.set(5);
                        c31829Eu4A052222222.A0q(f);
                        c31829Eu4A052222222.A0b(f);
                        c31829Eu4A052222222.A0R();
                        C32059EyJ c32059EyJ22222222 = c31829Eu4A052222222.A01;
                        c32059EyJ22222222.A08 = c33195FlW;
                        BitSet bitSet22222222 = c31829Eu4A052222222.A02;
                        bitSet22222222.set(1);
                        c32059EyJ22222222.A05 = enumC143056mU;
                        bitSet22222222.set(4);
                        ECH.A1L(c31829Eu4A052222222, bitSet22222222, c31829Eu4A052222222.A03);
                        return c31829Eu4A052222222.A01;
                    }
                    break;
                case 2034282950:
                    str = "StoryOverlayResharedContent";
                    if (typeName.equals(str)) {
                    }
                    break;
            }
        }
        return null;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A08, this.A0C, this.A0B, this.A00, this.A04, this.A0D, this.A0A, this.A07, this.A05, this.A02, this.A09, this.A01, this.A03, this.A0E};
    }
}
