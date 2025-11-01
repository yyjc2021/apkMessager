package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.messaging.model.attribution.AttributionVisibility;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.payment.PaymentRequestData;
import com.facebook.messaging.model.payment.PaymentTransactionData;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.share.ShareMedia;
import com.facebook.user.model.Name;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.ImmutableList;
import java.io.InvalidObjectException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.GAi */
/* loaded from: classes7.dex */
public final class C34167GAi {
    public InterfaceC76673fl A00;
    public C70453Lb A01;
    public C184138lP A02;
    public InterfaceC12750aj A03;

    public static ContentAppAttribution A00(C58462jc c58462jc) {
        GBV gbv = new GBV();
        gbv.A06 = c58462jc.A0l();
        gbv.A04 = c58462jc.A0t(-1832280869);
        String strA0v = c58462jc.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessageAttributionType", 115027706);
        gbv.A02 = strA0v != null ? FNC.A01(strA0v) : FNC.UNRECOGNIZED;
        gbv.A09 = c58462jc.A0t(-737588055);
        gbv.A01 = new AttributionVisibility(false, false, false, false, false);
        gbv.A00 = AbstractC121895oX.A00((C121885oW) c58462jc.A0L(-966137264, C121885oW.class, 423528630));
        return new ContentAppAttribution(gbv);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0148 A[Catch: Exception -> 0x0423, TryCatch #0 {Exception -> 0x0423, blocks: (B:142:0x0044, B:144:0x004a, B:146:0x005a, B:147:0x00bf, B:149:0x00cf, B:150:0x0135, B:152:0x013b, B:154:0x0141, B:155:0x0145, B:189:0x0298, B:191:0x029e, B:229:0x035f, B:231:0x0388, B:232:0x038c, B:234:0x0392, B:235:0x0396, B:238:0x039e, B:240:0x03a4, B:242:0x03aa, B:244:0x03b9, B:245:0x03c2, B:247:0x03c8, B:248:0x03cc, B:250:0x040a, B:252:0x0416, B:254:0x041b, B:255:0x041f, B:249:0x03e5, B:156:0x0148, B:158:0x0156, B:160:0x0162, B:162:0x016e, B:164:0x017a, B:166:0x0180, B:168:0x0186, B:170:0x01a2, B:171:0x01a4, B:173:0x0216, B:175:0x021c, B:177:0x023c, B:179:0x0242, B:180:0x0256, B:181:0x0275, B:183:0x0285, B:192:0x02a6, B:193:0x02c4, B:195:0x02ca, B:198:0x02d4, B:206:0x0307, B:208:0x030d, B:209:0x030f, B:223:0x0344, B:202:0x02dd, B:204:0x02f7, B:205:0x02fd, B:210:0x031d, B:212:0x0321, B:214:0x0327, B:216:0x0337, B:226:0x034d, B:228:0x0359), top: B:260:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x029e A[Catch: Exception -> 0x0423, TryCatch #0 {Exception -> 0x0423, blocks: (B:142:0x0044, B:144:0x004a, B:146:0x005a, B:147:0x00bf, B:149:0x00cf, B:150:0x0135, B:152:0x013b, B:154:0x0141, B:155:0x0145, B:189:0x0298, B:191:0x029e, B:229:0x035f, B:231:0x0388, B:232:0x038c, B:234:0x0392, B:235:0x0396, B:238:0x039e, B:240:0x03a4, B:242:0x03aa, B:244:0x03b9, B:245:0x03c2, B:247:0x03c8, B:248:0x03cc, B:250:0x040a, B:252:0x0416, B:254:0x041b, B:255:0x041f, B:249:0x03e5, B:156:0x0148, B:158:0x0156, B:160:0x0162, B:162:0x016e, B:164:0x017a, B:166:0x0180, B:168:0x0186, B:170:0x01a2, B:171:0x01a4, B:173:0x0216, B:175:0x021c, B:177:0x023c, B:179:0x0242, B:180:0x0256, B:181:0x0275, B:183:0x0285, B:192:0x02a6, B:193:0x02c4, B:195:0x02ca, B:198:0x02d4, B:206:0x0307, B:208:0x030d, B:209:0x030f, B:223:0x0344, B:202:0x02dd, B:204:0x02f7, B:205:0x02fd, B:210:0x031d, B:212:0x0321, B:214:0x0327, B:216:0x0337, B:226:0x034d, B:228:0x0359), top: B:260:0x0044 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(FbUserSession fbUserSession, InterfaceC22304AjR interfaceC22304AjR, C5QF c5qf) {
        C58462jc c58462jcA0K;
        C58462jc c58462jcA0K2;
        C58462jc c58462jcA0K3;
        C58462jc c58462jcA0K4;
        C64Z c64z;
        String strA0m;
        String strA0n;
        ShareMedia.Type type;
        String typeName;
        String str;
        if (interfaceC22304AjR != 0) {
            C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
            if (c118265hNBG0 == null) {
                C18N.A0I(this.A01.A00).softReport("xma_handling_failed", AbstractC10760Rg.A0Z("Failed to handle XMA with id: ", ((HT4) interfaceC22304AjR).A0m()), new InvalidObjectException("XMA doesn't contain a story attachment."));
                return;
            }
            c5qf.A02(C6GM.A01(interfaceC22304AjR));
            HT4 ht4 = (HT4) interfaceC22304AjR;
            c5qf.A2D = !ht4.getBooleanValue(105921034);
            try {
                I8V i8vBHs = c118265hNBG0.BHs();
                if (i8vBHs != null) {
                    if (AbstractC44809L6o.A00(93).equals(i8vBHs.getTypeName())) {
                        String strA0t = i8vBHs.A0t(1612888564);
                        C58462jc c58462jcA0K5 = C18N.A0K(i8vBHs, -905962955, -1753023504);
                        C58462jc c58462jcA0K6 = C18N.A0K(i8vBHs, -808719889, -556025377);
                        C45909LmF c45909LmF = (C45909LmF) i8vBHs.A0L(-1413853096, C45909LmF.class, -1710392982);
                        this.A01.A04("Incomplete P2P data.", c58462jcA0K5, c58462jcA0K6, c45909LmF);
                        c5qf.A0P = new PaymentTransactionData(strA0t, c45909LmF.A0t(575402001), Integer.parseInt(c45909LmF.A0t(1776758148)), Long.parseLong(c58462jcA0K5.A0t(32190309)), Long.parseLong(c58462jcA0K6.A0t(-1620014468)));
                        return;
                    }
                    if (AbstractC44809L6o.A00(34).equals(i8vBHs.getTypeName())) {
                        String strA0m2 = i8vBHs.A0m();
                        C70453Lb c70453Lb = this.A01;
                        C58462jc c58462jcA0K7 = C18N.A0K(i8vBHs, 693933948, 684260477);
                        C58462jc c58462jcA0K8 = C18N.A0K(i8vBHs, 693933935, 684260477);
                        C45909LmF c45909LmF2 = (C45909LmF) i8vBHs.A0L(-1413853096, C45909LmF.class, -1710392982);
                        c70453Lb.A04("Incomplete P2P data.", c58462jcA0K7, c58462jcA0K8, c45909LmF2);
                        long j = Long.parseLong(c58462jcA0K7.A0m());
                        long j2 = Long.parseLong(c58462jcA0K8.A0m());
                        int i = Integer.parseInt(c45909LmF2.A0t(1776758148));
                        String strA0t2 = c45909LmF2.A0t(575402001);
                        PaymentRequestData paymentRequestData = new PaymentRequestData();
                        paymentRequestData.A04 = strA0m2;
                        paymentRequestData.A02 = j;
                        paymentRequestData.A01 = j2;
                        paymentRequestData.A00 = i;
                        paymentRequestData.A03 = strA0t2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5qf.A0O = paymentRequestData;
                        return;
                    }
                    if (i8vBHs.getTypeName() != null && (typeName = i8vBHs.getTypeName()) != null) {
                        switch (typeName.hashCode()) {
                            case -1649510526:
                                str = "MessengerRetailReceipt";
                                if (typeName.equals(str)) {
                                    c5qf.A07 = JDS.A00(i8vBHs);
                                    break;
                                }
                                break;
                            case -1039777287:
                                str = "MessengerRetailCancellation";
                                if (typeName.equals(str)) {
                                }
                                break;
                            case 558867059:
                                str = "MessengerRetailShipmentTrackingEvent";
                                if (typeName.equals(str)) {
                                }
                                break;
                            case 697177488:
                                str = "MessengerRetailShipment";
                                if (typeName.equals(str)) {
                                }
                                break;
                            case 1851543484:
                                str = "AgentItemSuggestion";
                                if (typeName.equals(str)) {
                                }
                                break;
                        }
                        return;
                    }
                    C58462jc c58462jcA0K9 = C18N.A0K(ht4, -348689706, -629983131);
                    if (c58462jcA0K9 != null && (c58462jcA0K2 = C18N.A0K(c58462jcA0K9, 1890353972, -117048997)) != null && (c58462jcA0K3 = C18N.A0K(c58462jcA0K2, 94043496, -847324123)) != null && (c58462jcA0K4 = C18N.A0K(c58462jcA0K3, 266399994, 632275635)) != null && c58462jcA0K4.A0m() != null && c58462jcA0K4.A0l() != null) {
                        C58462jc c58462jcA0K10 = C18N.A0K(C18N.A0K(ht4, -348689706, -629983131), 1890353972, -117048997);
                        ParticipantInfo participantInfo = AbstractC93734aB.A0g(c5qf).A0L;
                        if (participantInfo != null) {
                            c5qf.A0K = participantInfo;
                        }
                        C58462jc c58462jcA0K11 = C18N.A0K(C18N.A0K(c58462jcA0K10, 94043496, -847324123), 266399994, 632275635);
                        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
                        UserKey userKey = new UserKey(enumC27841Bf, c58462jcA0K11.A0m());
                        C1CR c1crA0F = ECH.A0F(c58462jcA0K11);
                        C6GM c6gmA04 = null;
                        C2MA c2ma = C2MA.NOT_BLOCKED;
                        C1CS c1cs = C1CS.A05;
                        String strA0l = c58462jcA0K11.A0l();
                        c5qf.A0L = new ParticipantInfo(c1crA0F, c2ma, userKey, null, c1cs, strA0l, null, null, null, null, null, null, null, null, 0, 0, 0, -1L, 0L, 0L, 0L, 0L, false, false, false, false);
                        C48332Ba c48332Ba = (C48332Ba) this.A03.get();
                        boolean z = false;
                        if (c48332Ba != null && c48332Ba.A00(userKey) == null) {
                            C1CP c1cpA0g = AbstractC22352AkD.A0g();
                            c1cpA0g.A01(enumC27841Bf, userKey.f3830id);
                            c1cpA0g.A0S = new Name(strA0l);
                            c1cpA0g.A00(c1crA0F);
                            c1cpA0g.A2C = true;
                            C58462jc c58462jc = (C58462jc) c58462jcA0K11.A0P(C58462jc.class, -40597669);
                            if (c58462jc != null && (strA0n = c58462jc.A0n()) != null) {
                                c1cpA0g.A0h = new PicSquare(ImmutableList.m411of((Object) new PicSquareUrlWithSize(AbstractC165607oQ.A05(c58462jc), strA0n)));
                            }
                            List listAsList = Arrays.asList(ECF.A11(c1cpA0g));
                            c48332Ba.A03(listAsList);
                            ((C101024nf) C1C7.A03(this.A00, fbUserSession, 49395)).A01(listAsList);
                        }
                        C118265hN c118265hN = (C118265hN) c58462jcA0K10.A0L(-1606223187, C118265hN.class, 1548097390);
                        if (c118265hN == null) {
                            c5qf.A02(null);
                            return;
                        }
                        ECH.A1O(c5qf, this.A02.A01(new C184128lO(interfaceC22304AjR, strA0l, null, 0L)));
                        C4GG it = c118265hN.BGY().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (it.next() == C6GL.A1I) {
                                    z = true;
                                }
                            }
                        }
                        C138736ef c138736efAyI = c118265hN.AyI();
                        if (!z || c138736efAyI == null || (strA0m = c138736efAyI.A0m()) == null) {
                            C64Z c64zA00 = C6GM.A00();
                            ECF.A1O(c64zA00, ht4.A0m());
                            c64zA00.A0A("is_forwardable", ht4.getBooleanValue(105921034));
                            c64zA00.setTree("story_attachment", (Tree) (c118265hN.isValidGraphServicesJNIModel() ? (C118265hN) c118265hN.reinterpret(C118265hN.class, 1548097390) : ((c118265hN instanceof Tree) && c118265hN.isValidGraphServicesJNIModel() && (c64z = (C64Z) C58482jf.A00().newTreeBuilder("StoryAttachment", C64Z.class, 1548097390, c118265hN)) != null) ? c64z.A03() : null));
                            c6gmA04 = c64zA00.A04();
                        } else {
                            c5qf.A1w = strA0m;
                        }
                        c5qf.A02(c6gmA04);
                        C58462jc c58462jcA0K12 = C18N.A0K(c118265hN, 1787871172, -1473848428);
                        if (c58462jcA0K12 != null) {
                            c5qf.A0A = A00(c58462jcA0K12);
                            return;
                        }
                        return;
                    }
                    if (i8vBHs != null && (c58462jcA0K = C18N.A0K(i8vBHs, 1787871172, -1473848428)) != null) {
                        c5qf.A0A = A00(c58462jcA0K);
                    }
                }
                List listEmptyList = Collections.emptyList();
                C24750yX.A0C(listEmptyList);
                List listEmptyList2 = Collections.emptyList();
                C24750yX.A0C(listEmptyList2);
                String strA0q = c118265hNBG0.A0q();
                C138726ee c138726ee = (C138726ee) c118265hNBG0.A0L(-896505829, C138726ee.class, -389312696);
                String strA0k = c138726ee != null ? c138726ee.A0k() : null;
                C183048jR c183048jRA0x = c118265hNBG0.A0x();
                String strA0k2 = c183048jRA0x != null ? c183048jRA0x.A0k() : null;
                String strA0o = c118265hNBG0.A0o();
                String str2 = strA0o != null ? strA0o : null;
                C138736ef c138736efAyI2 = c118265hNBG0.AyI();
                if (c138736efAyI2 != null && c138736efAyI2.getTypeName() != null) {
                    String str3 = null;
                    String strA0t3 = null;
                    if (c138736efAyI2.getTypeName().equals("Video")) {
                        type = ShareMedia.Type.A05;
                        strA0t3 = c138736efAyI2.A0t(752641086);
                    } else if (c138736efAyI2.getTypeName().equals("Photo")) {
                        type = ShareMedia.Type.A03;
                    } else if (strA0o != null) {
                        type = ShareMedia.Type.A02;
                        str3 = strA0o;
                    } else {
                        type = ShareMedia.Type.A04;
                    }
                    C119085j7 c119085j7A0x = c138736efAyI2.A0x();
                    String strA15 = c119085j7A0x != null ? AbstractC165607oQ.A15(c119085j7A0x) : null;
                    ShareMedia shareMedia = new ShareMedia();
                    shareMedia.A01 = str3;
                    shareMedia.A00 = type;
                    shareMedia.A03 = strA15;
                    shareMedia.A02 = strA0t3;
                    shareMedia.A04 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    listEmptyList = ImmutableList.m411of((Object) shareMedia);
                    C24750yX.A0G(listEmptyList, 0);
                }
                c5qf.A0I(ImmutableList.m411of((Object) new Share(null, null, null, null, null, strA0k, null, null, strA0k2, null, str2, strA0q, null, null, null, null, null, null, listEmptyList, listEmptyList2)));
            } catch (Exception e) {
                C18N.A0I(this.A01.A00).softReport("xma_handling_failed", AbstractC10760Rg.A0Z("Failed to handle XMA with id: ", ht4.A0m()), e);
            }
        }
    }
}
