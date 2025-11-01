package p000X;

import android.text.SpannableString;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.advancedcryptotransport.model.SecurityAlert;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Bpv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25066Bpv extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C26931Clu A02;
    public MigColorScheme A03;
    public String A04;
    public List A05;
    public List A06;
    public boolean A07;

    public static final String A05(InterfaceC881248q interfaceC881248q, Integer num) {
        int i;
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            i = 2132018732;
        } else if (iIntValue == 2) {
            i = 2132018731;
        } else {
            if (iIntValue != 3 && iIntValue != 0) {
                throw C18N.A16();
            }
            i = 2132018733;
        }
        return AbstractC480029j.A08(interfaceC881248q, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.lang.Integer] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws NumberFormatException {
        PeerDevice peerDevice;
        String strA0e;
        StringBuilder sbA0k;
        String strA0e2;
        SpannableString spannableString = (SpannableString) C29691Dwk.A00(c479229a, this, AbstractC22352AkD.A1b(c479229a), 30);
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        C271918d c271918dA00 = C271918d.A00(82127);
        C271918d c271918dA002 = C271918d.A00(82128);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A03;
        DBB dbbA00 = c27464CvYA0k.A00(c41681s6, migColorScheme);
        int i = D9Y.A00;
        int iA03 = AbstractC22355AkG.A03(migColorScheme, 0);
        C29T c29t = C29T.A02;
        C29V c29v = C29V.A0B;
        C24750yX.A0G(spannableString, 0);
        AnonymousClass578 anonymousClass578A00 = D9Y.A00(c29v, c29t, migColorScheme, spannableString, AbstractC22353AkE.A02(), AbstractC22353AkE.A01(), EnumC45451zD.A09.A00(), -1L, true);
        ImmutableList.Builder builder = dbbA00.A03;
        builder.add((Object) anonymousClass578A00);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        DRS.A02(c1083656wA0c, this, 124);
        c1083656wA0c.A05(this.A03);
        C5DG c5dgA00 = AbstractC113435Tt.A00(AbstractC480029j.A08(c479229a, 2132030658));
        if (c5dgA00 == null) {
            throw AnonymousClass001.A0O();
        }
        c1083656wA0c.A03(c5dgA00);
        c1083656wA0c.A01();
        AbstractC22358AkJ.A1N(c1083656wA0c, builder);
        C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
        DRS.A02(c1083656wA0c2, this, 123);
        c1083656wA0c2.A05(this.A03);
        C5DG c5dgA002 = AbstractC113435Tt.A00(AbstractC480029j.A08(c479229a, 2132030669));
        if (c5dgA002 == null) {
            throw AnonymousClass001.A0O();
        }
        c1083656wA0c2.A03(c5dgA002);
        c1083656wA0c2.A01();
        AbstractC22358AkJ.A1N(c1083656wA0c2, builder);
        List<SecurityAlert> list = this.A06;
        if (!list.isEmpty()) {
            dbbA00.A0B();
            dbbA00.A0D(2132030659);
            for (SecurityAlert securityAlert : list) {
                List list2 = this.A05;
                Integer numA01 = securityAlert.A01();
                Integer num = C0RG.A01;
                if (numA01 == num) {
                    String str = securityAlert.A06;
                    if (str == null) {
                        C18960nH.A0F("SecurityAlertsAndLoginsLayout", "Fail to get epoch head for minos device");
                    }
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    if (str == null) {
                        str = "";
                    }
                    C2N6.A07(str, "instanceId");
                    C2N6.A07(num, "deviceEndpointType");
                    HashSet hashSetA0e = AbstractC93764aE.A0e("deviceEndpointType", hashSetA0x, hashSetA0x);
                    Long l = securityAlert.A04;
                    C2N6.A07(l, "registrationTimestampMillis");
                    peerDevice = new PeerDevice(null, null, num, null, 0L, 0L, l, null, str, null, null, "", "", hashSetA0e, false);
                } else {
                    Integer num2 = securityAlert.A02;
                    C24750yX.A0C(num2);
                    int iIntValue = num2.intValue();
                    Iterator it = list2.iterator();
                    while (true) {
                        peerDevice = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        peerDevice = (PeerDevice) it.next();
                        Object objValueOf = peerDevice.A07;
                        if (objValueOf != 0) {
                            try {
                                int i2 = Integer.parseInt(objValueOf);
                                objValueOf = Integer.valueOf(i2);
                                if (objValueOf != 0 && i2 == iIntValue) {
                                    break;
                                }
                            } catch (NumberFormatException e) {
                                C18960nH.A0K("SecurityAlertsAndLoginsLayout", "Failed to parse peer device deviceId: %s", e, objValueOf);
                            }
                        }
                    }
                }
                C27452CvL c27452CvL = (C27452CvL) c271918dA002.get();
                D4I d4i = (D4I) c271918dA00.get();
                boolean zA1S = AnonymousClass001.A1S(peerDevice);
                Integer numA02 = securityAlert.A02();
                MigColorScheme migColorScheme2 = this.A03;
                C5D2 c5d2A00 = c27452CvL.A00(migColorScheme2, numA02, zA1S);
                C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme2);
                c1083656wA0W.A03 = c5d2A00;
                String strA08 = securityAlert.A06;
                if (strA08 == null && securityAlert.A00() == C0RG.A00) {
                    strA0e2 = AbstractC480029j.A08(c479229a, 2132018736);
                } else {
                    if (numA01 == num) {
                        sbA0k = AnonymousClass001.A0k();
                        Integer numA00 = securityAlert.A00();
                        C24750yX.A0C(numA00);
                        sbA0k.append(A05(c479229a, numA00));
                        sbA0k.append(" \u00b7 ");
                        strA0e = AbstractC480029j.A08(c479229a, 2132018730);
                    } else {
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        if (strA08 != null) {
                            sbA0k2.append(" \u00b7 ");
                        } else {
                            sbA0k2.append(" \u00b7 ");
                            strA08 = AbstractC480029j.A08(c479229a, 2132018735);
                        }
                        strA0e = AnonymousClass001.A0e(strA08, sbA0k2);
                        sbA0k = AnonymousClass001.A0k();
                        Integer numA002 = securityAlert.A00();
                        C24750yX.A0C(numA002);
                        sbA0k.append(A05(c479229a, numA002));
                    }
                    strA0e2 = AnonymousClass001.A0e(strA0e, sbA0k);
                }
                c1083656wA0W.A08(strA0e2);
                c1083656wA0W.A01();
                c1083656wA0W.A07(D4I.A00(c41681s6, d4i, securityAlert.A04).toString());
                c1083656wA0W.A0C = zA1S;
                if (zA1S) {
                    c1083656wA0W.A02(new C57A(null, new DRI(5, securityAlert, peerDevice, this, c479229a), null, null, null, "android.widget.Button", 0, false, false));
                }
                AbstractC22358AkJ.A1N(c1083656wA0W, builder);
            }
            if (!this.A07 && this.A00 > list.size()) {
                C27452CvL c27452CvL2 = (C27452CvL) c271918dA002.get();
                C1083656w c1083656wA0c3 = AbstractC22352AkD.A0c();
                MigColorScheme migColorScheme3 = this.A03;
                c1083656wA0c3.A05(migColorScheme3);
                DRS.A02(c1083656wA0c3, this, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                C24750yX.A0G(migColorScheme3, 0);
                c1083656wA0c3.A03 = AbstractC27714D0z.A00(AbstractC165617oR.A0D(c27452CvL2.A00).A04(EnumC34131dQ.A2o), migColorScheme3.BCP());
                C5DG c5dgA003 = AbstractC113435Tt.A00(AbstractC480029j.A08(c479229a, 2132030664));
                if (c5dgA003 == null) {
                    throw AnonymousClass001.A0O();
                }
                c1083656wA0c3.A03(c5dgA003);
                c1083656wA0c3.A01();
                AbstractC22358AkJ.A1N(c1083656wA0c3, builder);
            }
            LightColorScheme.A00();
            builder.add((Object) D9Y.A02(migColorScheme, AbstractC480029j.A08(c479229a, 2132030662), iA03, i, iA03));
        }
        return dbbA00.A0A();
    }
}
