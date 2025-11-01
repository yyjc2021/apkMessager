package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.zero.cms.ZeroCmsUtil;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196909Pj extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A02;

    public C196909Pj() {
        super("DialtoneComponent");
    }

    public static String A05(C200369e7 c200369e7, Message message) {
        C36611i3 c36611i3 = (C36611i3) c200369e7.A01.A00.get();
        ThreadKey threadKey = message.A0V;
        ParticipantInfo participantInfo = message.A0L;
        C24750yX.A0F(participantInfo);
        return c36611i3.A09(participantInfo, threadKey);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        switch (c89744Gn.A01) {
            case -1932591986:
                C21278AFh c21278AFh = ((C9QN) AbstractC165617oR.A0K(c89744Gn.A00.A00)).A00;
                C24750yX.A0G(c21278AFh, 1);
                C18P.A0W().DH1(c21278AFh, AbstractC165637oT.A0h());
                break;
            case -1351902487:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C196909Pj c196909Pj = (C196909Pj) c4aq;
                FbUserSession fbUserSession = c196909Pj.A01;
                C181488gO c181488gO = c196909Pj.A02;
                C0X0 c0x0 = c196909Pj.A00;
                C24750yX.A0G(c41681s6, 0);
                C18Q.A0W(fbUserSession, c181488gO, c0x0);
                C200369e7 c200369e7 = (C200369e7) C1C7.A02(null, fbUserSession, 69555);
                Context contextA00 = C41681s6.A00(c41681s6);
                EnumC36520HWx enumC36520HWx = C2A7.A0d(c181488gO.A03) ? EnumC36520HWx.MESSENGER_LOCATION : c181488gO.A02 != null ? EnumC36520HWx.VIDEO : c181488gO.A04() ? EnumC36520HWx.GIF : EnumC36520HWx.PHOTO;
                C41801sJ c41801sJ = (C41801sJ) C273418w.A0D(c200369e7.A02);
                FbUserSession fbUserSession2 = c200369e7.A00;
                long jAuf = c181488gO.Auf();
                if (!c41801sJ.A0c(enumC36520HWx)) {
                    String strA0Z = c41801sJ.A0Z(enumC36520HWx);
                    K9W k9w = new K9W(contextA00, fbUserSession2, c41801sJ, strA0Z, jAuf);
                    int iHashCode = strA0Z.hashCode();
                    String strA00 = C18M.A00(1225);
                    String strA002 = C18M.A00(1226);
                    String strA003 = C18M.A00(1700);
                    String strA004 = C18M.A00(436);
                    switch (iHashCode) {
                        case -1756538336:
                            if (strA0Z.equals("flex_plus")) {
                                C79Y c79y = (C79Y) c41801sJ.A09.get();
                                C0M4 c0m4 = c41801sJ.A0A;
                                ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) c0m4.get();
                                Resources resources = c41801sJ.A05;
                                c79y.A07(k9w, "flex_plus", zeroCmsUtil.A04(fbUserSession2, "flex_plus_upgrade_title", resources.getString(2132022804)), ((ZeroCmsUtil) c0m4.get()).A04(fbUserSession2, "flex_plus_upgrade_message", resources.getString(2132022803)));
                                break;
                            }
                            break;
                        case 1003638054:
                            if (strA0Z.equals(strA004)) {
                                C79Y c79y2 = (C79Y) c41801sJ.A09.get();
                                C0M4 c0m42 = c41801sJ.A0A;
                                ZeroCmsUtil zeroCmsUtil2 = (ZeroCmsUtil) c0m42.get();
                                Resources resources2 = c41801sJ.A05;
                                c79y2.A07(k9w, strA004, zeroCmsUtil2.A04(fbUserSession2, "messenger_dialtone_standard_activity_interstitial_title", resources2.getString(2132026148)), ((ZeroCmsUtil) c0m42.get()).A04(fbUserSession2, "zero_play_gif_dialog_content", resources2.getString(2132035698)));
                                break;
                            }
                            break;
                        case 1764022917:
                            if (strA0Z.equals(strA003)) {
                                C79Y c79y3 = (C79Y) c41801sJ.A09.get();
                                C0M4 c0m43 = c41801sJ.A0A;
                                ZeroCmsUtil zeroCmsUtil3 = (ZeroCmsUtil) c0m43.get();
                                Resources resources3 = c41801sJ.A05;
                                c79y3.A07(k9w, strA003, zeroCmsUtil3.A04(fbUserSession2, "messenger_dialtone_location_upgrade_title", resources3.getString(2132026141)), ((ZeroCmsUtil) c0m43.get()).A04(fbUserSession2, "messenger_dialtone_location_upgrade_content", resources3.getString(2132026140)));
                                break;
                            }
                            break;
                        case 1968236269:
                            if (strA0Z.equals(strA002)) {
                                C79Y c79y4 = (C79Y) c41801sJ.A09.get();
                                C0M4 c0m44 = c41801sJ.A0A;
                                ZeroCmsUtil zeroCmsUtil4 = (ZeroCmsUtil) c0m44.get();
                                Resources resources4 = c41801sJ.A05;
                                c79y4.A07(k9w, strA002, zeroCmsUtil4.A04(fbUserSession2, "messenger_dialtone_video_upgrade_title", resources4.getString(2132026150)), ((ZeroCmsUtil) c0m44.get()).A04(fbUserSession2, "messenger_dialtone_video_upgrade_content", resources4.getString(2132026149)));
                                break;
                            }
                            break;
                        case 2119925398:
                            if (strA0Z.equals(strA00)) {
                                C79Y c79y5 = (C79Y) c41801sJ.A09.get();
                                C0M4 c0m45 = c41801sJ.A0A;
                                ZeroCmsUtil zeroCmsUtil5 = (ZeroCmsUtil) c0m45.get();
                                Resources resources5 = c41801sJ.A05;
                                c79y5.A07(k9w, strA00, zeroCmsUtil5.A04(fbUserSession2, "messenger_dialtone_photo_upgrade_title", resources5.getString(2132026145)), ((ZeroCmsUtil) c0m45.get()).A04(fbUserSession2, "messenger_dialtone_photo_upgrade_content", resources5.getString(2132026144)));
                                break;
                            }
                            break;
                    }
                    ((C79Y) c41801sJ.A09.get()).A0A(c0x0, null, strA0Z);
                    if (enumC36520HWx != EnumC36520HWx.VIDEO) {
                        z = enumC36520HWx == EnumC36520HWx.VIDEO_PREVIEW;
                    }
                    c41801sJ.A0b(strA0Z, !z);
                    break;
                } else {
                    c41801sJ.A09(C0RG.A0N);
                    break;
                }
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case 1803022739:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                C9QN c9qn = (C9QN) AbstractC165617oR.A0K(c41681s62);
                C181488gO c181488gO2 = ((C196909Pj) c4aq2).A02;
                C8XH c8xh = c9qn.A01;
                C21278AFh c21278AFh2 = c9qn.A00;
                C18Q.A0W(c181488gO2, c8xh, c21278AFh2);
                FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                c8xh.A00 = AbstractC93734aB.A1C(c41681s62);
                c21278AFh2.A02 = c181488gO2;
                fbSharedPreferencesA0W.CmX(c21278AFh2, AbstractC165637oT.A0h());
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String strA05;
        int i;
        int i2;
        String strA052;
        int i3;
        int i4;
        String quantityString;
        C9QN c9qn = (C9QN) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C181488gO c181488gO = this.A02;
        C8XH c8xh = c9qn.A01;
        C21278AFh c21278AFh = c9qn.A00;
        C18Q.A0J(1, fbUserSession, c181488gO, c8xh, c21278AFh);
        C200369e7 c200369e7 = (C200369e7) C1C7.A02(null, fbUserSession, 69555);
        c8xh.A00 = AbstractC93734aB.A1C(c41681s6);
        c21278AFh.A02 = c181488gO;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0I();
        AbstractC165607oQ.A1N(c26uA01, c41681s6, C196909Pj.class, "DialtoneComponent");
        c26uA01.A1l(c41681s6.A0C(C196909Pj.class, "DialtoneComponent"));
        c26uA01.A1f(c41681s6.A09(C196909Pj.class, "DialtoneComponent"));
        C195039Ia c195039IaA05 = C196819Pa.A05(c41681s6);
        c195039IaA05.A00.A03 = fbUserSession;
        c195039IaA05.A02.set(0);
        int i5 = 0;
        Message message = c181488gO.A03;
        if (C2A7.A0d(message)) {
            i5 = C01903.fb_ic_pin_20;
        } else if (c181488gO.A03()) {
            c181488gO.A0R.size();
            i5 = C01903.fb_ic_photo_20;
        } else if (c181488gO.A02 != null) {
            i5 = C01903.fb_ic_camcorder_20;
        }
        C196819Pa c196819Pa = c195039IaA05.A00;
        c196819Pa.A01 = i5;
        C41731sB c41731sB = ((AbstractC88894Cm) c195039IaA05).A02;
        c196819Pa.A00 = c41731sB.A08(R.attr._name_removed__res_0x7f040526, 0);
        c195039IaA05.A00.A02 = c41731sB.A01(AbstractC165607oQ.A02(EnumC45451zD.A09));
        AbstractC165617oR.A1D(c195039IaA05, EnumC45451zD.A03);
        AbstractC165617oR.A1B(c195039IaA05, EnumC45451zD.A04);
        AbstractC93744aC.A1D(c195039IaA05, EnumC45451zD.A06);
        c195039IaA05.A16(C01903.dialtone_description_background);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A2p(R.attr._name_removed__res_0x7f040526);
        C2IH c2ih = C2IH.A06;
        c2imA05.A2j(c2ih.textSizeSp);
        Resources resourcesA0F = C18N.A0F(c41681s6.A0C);
        float fA04 = C0CS.A04(resourcesA0F, c2ih.textSizeSp);
        CharSequence charSequenceBjE = null;
        if (C2A7.A0d(message)) {
            if (c181488gO.A0a) {
                i2 = 2132025790;
            } else {
                strA05 = A05(c200369e7, message);
                if (strA05 == null) {
                    i2 = 2132025789;
                } else {
                    i = 2132025788;
                    quantityString = AbstractC93744aC.A0l(resourcesA0F, strA05, i);
                }
            }
            quantityString = resourcesA0F.getString(i2);
        } else if (c181488gO.A04()) {
            if (c181488gO.A0a) {
                i4 = R.plurals._name_removed__res_0x7f120077;
            } else {
                strA052 = A05(c200369e7, message);
                if (strA052 == null) {
                    i4 = R.plurals._name_removed__res_0x7f120076;
                } else {
                    i3 = R.plurals._name_removed__res_0x7f120075;
                    quantityString = resourcesA0F.getQuantityString(i3, c181488gO.A0R.size(), strA052);
                }
            }
            quantityString = resourcesA0F.getQuantityString(i4, c181488gO.A0R.size());
        } else {
            if (!c181488gO.A03()) {
                if (c181488gO.A02 != null) {
                    if (c181488gO.A0a) {
                        i2 = 2132025793;
                    } else {
                        strA05 = A05(c200369e7, message);
                        if (strA05 == null) {
                            i2 = 2132025792;
                        } else {
                            i = 2132025791;
                            quantityString = AbstractC93744aC.A0l(resourcesA0F, strA05, i);
                        }
                    }
                    quantityString = resourcesA0F.getString(i2);
                }
                c2imA05.A34(charSequenceBjE);
                c195039IaA05.A00.A04 = c2imA05.A2N();
                BitSet bitSet = c195039IaA05.A02;
                bitSet.set(1);
                AbstractC88894Cm.A00(bitSet, c195039IaA05.A03);
                c195039IaA05.A0D();
                C196819Pa c196819Pa2 = c195039IaA05.A00;
                C24750yX.A0C(c196819Pa2);
                c26uA01.A2P(c196819Pa2);
                C2IM c2imA052 = C2IK.A05(c41681s6, 0);
                c2imA052.A0z(10.0f);
                c2imA052.A2r(2132025794);
                c2imA052.A2o(-5099840);
                c2imA052.A2j(C2IH.A04.textSizeSp);
                c2imA052.A2W();
                c2imA052.A2u(1);
                return AbstractC165607oQ.A0X(c26uA01, c2imA052.A2N());
            }
            if (c181488gO.A0a) {
                i4 = R.plurals._name_removed__res_0x7f12007a;
            } else {
                strA052 = A05(c200369e7, message);
                if (strA052 == null) {
                    i4 = R.plurals._name_removed__res_0x7f120079;
                } else {
                    i3 = R.plurals._name_removed__res_0x7f120078;
                    quantityString = resourcesA0F.getQuantityString(i3, c181488gO.A0R.size(), strA052);
                }
            }
            quantityString = resourcesA0F.getQuantityString(i4, c181488gO.A0R.size());
        }
        C24750yX.A0C(quantityString);
        charSequenceBjE = AbstractC165627oS.A0y(c200369e7.A03).BjE(quantityString, fA04);
        c2imA05.A34(charSequenceBjE);
        c195039IaA05.A00.A04 = c2imA05.A2N();
        BitSet bitSet2 = c195039IaA05.A02;
        bitSet2.set(1);
        AbstractC88894Cm.A00(bitSet2, c195039IaA05.A03);
        c195039IaA05.A0D();
        C196819Pa c196819Pa22 = c195039IaA05.A00;
        C24750yX.A0C(c196819Pa22);
        c26uA01.A2P(c196819Pa22);
        C2IM c2imA0522 = C2IK.A05(c41681s6, 0);
        c2imA0522.A0z(10.0f);
        c2imA0522.A2r(2132025794);
        c2imA0522.A2o(-5099840);
        c2imA0522.A2j(C2IH.A04.textSizeSp);
        c2imA0522.A2W();
        c2imA0522.A2u(1);
        return AbstractC165607oQ.A0X(c26uA01, c2imA0522.A2N());
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QN();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C9QN c9qn = (C9QN) abstractC64162vT;
        C181488gO c181488gO = this.A02;
        FbUserSession fbUserSession = this.A01;
        AbstractC93764aE.A0k(0, c41681s6, c181488gO, fbUserSession);
        C8XH c8xh = new C8XH();
        c8xh.A00 = AbstractC93734aB.A1C(c41681s6);
        C21278AFh c21278AFh = new C21278AFh();
        c21278AFh.A00 = fbUserSession;
        c21278AFh.A01 = c8xh;
        c21278AFh.A03 = new APE(c21278AFh);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c21278AFh.A02 = c181488gO;
        c9qn.A01 = c8xh;
        c9qn.A00 = c21278AFh;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
