package p000X;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.BlockPage;
import com.facebook.messaging.integrity.frx.model.EvidencePage;
import com.facebook.messaging.integrity.frx.model.EvidenceSearchPage;
import com.facebook.messaging.integrity.frx.model.FeedbackPage;
import com.facebook.messaging.integrity.frx.model.GroupMembersPage;
import com.facebook.messaging.integrity.frx.model.MarketplaceFeedbackPage;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Glf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35165Glf implements HR0 {
    public C41681s6 A00;
    public C34445GSt A01;
    public GD5 A02;
    public GQK A03;
    public GSA A04;
    public C32827Fcu A05;
    public C34121G7x A06;
    public FeedbackReportFragment A07;
    public MigColorScheme A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    private final C31916Evi A00(String str, boolean z) {
        C34121G7x c34121G7x = this.A06;
        boolean z2 = this.A0A;
        MigColorScheme migColorScheme = this.A08;
        C18O.A1M(c34121G7x, 2, migColorScheme);
        C31916Evi c31916Evi = new C31916Evi();
        c31916Evi.A02 = str;
        c31916Evi.A00 = c34121G7x;
        c31916Evi.A03 = z2;
        c31916Evi.A01 = migColorScheme;
        c31916Evi.A04 = !z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31916Evi;
    }

    @Override // p000X.HR0
    public /* bridge */ /* synthetic */ Object DKU(FbUserSession fbUserSession, AdditionalActionsPage additionalActionsPage) {
        this.A00.A0P(additionalActionsPage.A00());
        C31916Evi c31916EviA00 = A00("", false);
        MigColorScheme migColorScheme = this.A08;
        FeedbackReportFragment feedbackReportFragment = this.A07;
        C34445GSt c34445GSt = this.A01;
        C24750yX.A0G(c34445GSt, 4);
        AbstractC93754aD.A1M(migColorScheme, feedbackReportFragment);
        C31980Ewk c31980Ewk = new C31980Ewk();
        c31980Ewk.A00 = fbUserSession;
        c31980Ewk.A01 = c31916EviA00;
        c31980Ewk.A03 = additionalActionsPage;
        c31980Ewk.A02 = c34445GSt;
        c31980Ewk.A05 = migColorScheme;
        c31980Ewk.A04 = feedbackReportFragment;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31980Ewk;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03b7  */
    @Override // p000X.HR0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object DKV(FbUserSession fbUserSession, BlockPage blockPage) throws Resources.NotFoundException {
        EnumC34141dR enumC34141dR;
        C2JK c2jk;
        Object objA0W;
        ImmutableList immutableListBuild;
        Object objA0W2;
        CharSequence[] charSequenceArr;
        CharSequence charSequenceA00;
        boolean z;
        int i;
        Object[] objArr;
        String strA11;
        C41681s6 c41681s6 = this.A00;
        C273318u.A05(C41681s6.A00(c41681s6), 100067);
        String strA0P = blockPage.A02;
        if (strA0P == null) {
            strA0P = c41681s6.A0P(blockPage.A00());
        }
        User user = blockPage.A00;
        C2N6.A07(user, "otherUser");
        boolean z2 = blockPage.A07;
        boolean z3 = blockPage.A06;
        boolean z4 = blockPage.A05;
        String str = blockPage.A03;
        C2N6.A07(str, "blockeeName");
        boolean z5 = blockPage.A09;
        C2N6.A07(str, "blockeeName");
        C2N6.A07(user, "otherUser");
        GD5 gd5 = this.A02;
        MigColorScheme migColorScheme = this.A08;
        C24750yX.A0J(gd5, migColorScheme);
        if (z5) {
            C33969Fz5 c33969Fz5 = (C33969Fz5) AbstractC272018e.A05(100066);
            if (!z2) {
                boolean z6 = z3;
                C24750yX.A0C(str);
                C0M4 c0m4 = c33969Fz5.A00.A00;
                Resources resources = (Resources) c0m4.get();
                if (z6) {
                    strA11 = AbstractC165617oR.A0t(resources, str, ECG.A0x((Resources) c0m4.get()), 2132026192);
                    C24750yX.A0C(strA11);
                } else {
                    strA11 = AbstractC22359AkK.A11(resources, ECG.A0x((Resources) c0m4.get()), 2132026187);
                }
                C5DG c5dgA00 = AbstractC113435Tt.A00(strA11);
                if (c5dgA00 == null) {
                    throw AnonymousClass001.A0O();
                }
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                c1083656wA0c.A00 = 0L;
                c1083656wA0c.A03(c5dgA00);
                c1083656wA0c.A01();
                C109875De c109875DeA00 = AbstractC22743Aqr.A00(AbstractC22359AkK.A11(AbstractC93744aC.A06(c33969Fz5.A00), str, z6 ? 2132026191 : 2132026186));
                if (c109875DeA00 == null) {
                    throw AnonymousClass001.A0O();
                }
                c1083656wA0c.A02 = c109875DeA00;
                c1083656wA0c.A05(migColorScheme);
                C0M4 c0m42 = c33969Fz5.A00.A00;
                boolean z7 = !z6;
                AbstractC22355AkG.A1S(c1083656wA0c, z7 ? DAC.A02(EnumC34141dR.A2P, C2JK.SIZE_32, new Gw3(gd5, 16), migColorScheme, AbstractC22359AkK.A11((Resources) c0m42.get(), ECG.A0x((Resources) c0m42.get()), 2132026187)) : DAC.A04(EnumC34141dR.A2P, C2JK.SIZE_32, migColorScheme));
                c1083656wA0c.A04 = Gv5.A03(gd5, MinidumpReader.MODULE_FULL_SIZE);
                EnumC45451zD enumC45451zD = EnumC45451zD.A07;
                int iA00 = enumC45451zD.A00();
                int iA002 = enumC45451zD.A00();
                C5E2 c5e2 = new C5E2();
                c5e2.A01 = 0;
                c5e2.A03 = iA00;
                c5e2.A02 = 0;
                c5e2.A00 = iA002;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1083656wA0c.A02(c5e2);
                c1083656wA0c.A0C = z7;
                immutableListBuild = ImmutableList.m411of((Object) AbstractC22353AkE.A0W(c1083656wA0c));
            }
        } else {
            GII gii = (GII) AbstractC272018e.A05(100065);
            ImmutableList.Builder builder = ImmutableList.builder();
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            if (!z2) {
                boolean z8 = z3;
                C24750yX.A0C(str);
                if (z8) {
                    C273418w.A0G(gii.A00);
                    boolean zA00 = C182508iO.A00(fbUserSession);
                    HT1 ht1 = (HT1) C273418w.A0D(gii.A01);
                    String string = zA00 ? ht1.getString(2132019302) : AbstractC93744aC.A0l(ht1, ECG.A0x((HT1) C273418w.A0D(gii.A01)), 2132019305);
                    C24750yX.A0C(string);
                    C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
                    ECG.A1N(c1083656wA0c2, string);
                    C5DG c5dgA002 = AbstractC113435Tt.A00(string);
                    if (c5dgA002 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c1083656wA0c2.A03(c5dgA002);
                    c1083656wA0c2.A01();
                    C109875De c109875DeA002 = AbstractC22743Aqr.A00(AbstractC93744aC.A0k((HT1) C273418w.A0D(gii.A01), 2132019300));
                    if (c109875DeA002 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c1083656wA0c2.A02 = c109875DeA002;
                    c1083656wA0c2.A05(migColorScheme);
                    enumC34141dR = EnumC34141dR.A2P;
                    c2jk = C2JK.SIZE_32;
                    AbstractC22355AkG.A1S(c1083656wA0c2, DAC.A04(enumC34141dR, c2jk, migColorScheme));
                    c1083656wA0c2.A0C = false;
                    objA0W = AbstractC22353AkE.A0W(c1083656wA0c2);
                } else {
                    String strA00 = GII.A00(fbUserSession, gii);
                    DAl dAlA0e = ECK.A0e(strA00);
                    C5DQ c5dq = new C5DQ();
                    c5dq.A00 = strA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    dAlA0e.A01 = c5dq;
                    dAlA0e.A07 = migColorScheme;
                    enumC34141dR = EnumC34141dR.A2P;
                    c2jk = C2JK.SIZE_32;
                    dAlA0e.A05 = DAC.A02(enumC34141dR, c2jk, new Gw3(gd5, 15), migColorScheme, GII.A00(fbUserSession, gii));
                    ECK.A1U(C57A.A09, Gv5.A03(gd5, 106), dAlA0e, builderA0x);
                    C24750yX.A0C(user);
                    C273418w.A0G(gii.A00);
                    if (!C182508iO.A00(fbUserSession)) {
                        String strA0t = AbstractC165617oR.A0t((HT1) C273418w.A0D(gii.A01), str, ECG.A0w((HT1) C273418w.A0D(gii.A01)), 2132019273);
                        C24750yX.A0C(strA0t);
                        charSequenceArr = new CharSequence[]{strA0t, AbstractC22359AkK.A11((HT1) C273418w.A0D(gii.A01), str, 2132019274), AbstractC22359AkK.A11((HT1) C273418w.A0D(gii.A01), str, 2132019275)};
                    } else if (user.A0C()) {
                        String str2 = user.A1S;
                        if (str2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        String str3 = user.A0a.displayName;
                        if (str3 == null || str3.length() == 0) {
                            z = false;
                            String strA0k = AbstractC93744aC.A0k((HT1) C273418w.A0D(gii.A01), 2132022450);
                            HT1 ht12 = (HT1) C273418w.A0D(gii.A01);
                            if (z) {
                                i = 2132019252;
                                objArr = new Object[]{strA0k, str2};
                            } else {
                                i = 2132019251;
                                objArr = new Object[]{strA0k, str3, str2};
                            }
                            charSequenceA00 = ECF.A1E(ht12, objArr, i);
                            int i2 = D9Y.A00;
                            LightColorScheme.A00();
                            objA0W = D9Y.A02(migColorScheme, charSequenceA00, AbstractC22353AkE.A00(), i2, 0);
                        } else {
                            z = true;
                            if (str2.equals(str3)) {
                            }
                            String strA0k2 = AbstractC93744aC.A0k((HT1) C273418w.A0D(gii.A01), 2132022450);
                            HT1 ht122 = (HT1) C273418w.A0D(gii.A01);
                            if (z) {
                            }
                            charSequenceA00 = ECF.A1E(ht122, objArr, i);
                            int i22 = D9Y.A00;
                            LightColorScheme.A00();
                            objA0W = D9Y.A02(migColorScheme, charSequenceA00, AbstractC22353AkE.A00(), i22, 0);
                        }
                    } else {
                        boolean z9 = user.A2E;
                        String strA0k3 = AbstractC93744aC.A0k((HT1) C273418w.A0D(gii.A01), 2132022450);
                        String strA0k4 = AbstractC93744aC.A0k((HT1) C273418w.A0D(gii.A01), 2132019250);
                        HT1 ht13 = (HT1) C273418w.A0D(gii.A01);
                        if (z9) {
                            String strA0t2 = AbstractC165617oR.A0t(ht13, strA0k3, str, 2132019245);
                            C24750yX.A0C(strA0t2);
                            charSequenceArr = new CharSequence[]{strA0t2, strA0k4};
                        } else {
                            String strA0t3 = AbstractC165617oR.A0t(ht13, strA0k3, str, 2132019246);
                            C24750yX.A0C(strA0t3);
                            String strA0t4 = AbstractC165617oR.A0t((HT1) C273418w.A0D(gii.A01), strA0k3, str, 2132019248);
                            C24750yX.A0C(strA0t4);
                            charSequenceArr = new CharSequence[]{strA0t3, strA0t4, strA0k4};
                        }
                    }
                    charSequenceA00 = AbstractC33429FpU.A00(charSequenceArr);
                    int i222 = D9Y.A00;
                    LightColorScheme.A00();
                    objA0W = D9Y.A02(migColorScheme, charSequenceA00, AbstractC22353AkE.A00(), i222, 0);
                }
                builder.addAll(AbstractC22358AkJ.A0r(builderA0x, objA0W));
                if (z4) {
                    ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                    HT1 ht14 = (HT1) C273418w.A0D(gii.A01);
                    if (z3) {
                        String strA1E = ECF.A1E(ht14, new Object[]{str, ECG.A0x((HT1) C273418w.A0D(gii.A01)), ECG.A0w((HT1) C273418w.A0D(gii.A01))}, 2132026190);
                        C1083656w c1083656wA0c3 = AbstractC22352AkD.A0c();
                        ECG.A1N(c1083656wA0c3, strA1E);
                        C5DG c5dgA003 = AbstractC113435Tt.A00(strA1E);
                        if (c5dgA003 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c1083656wA0c3.A03(c5dgA003);
                        c1083656wA0c3.A01();
                        C109875De c109875DeA003 = AbstractC22743Aqr.A00(ECF.A1E((HT1) C273418w.A0D(gii.A01), new Object[]{str, ECG.A0x((HT1) C273418w.A0D(gii.A01)), ECG.A0w((HT1) C273418w.A0D(gii.A01))}, 2132026189));
                        if (c109875DeA003 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c1083656wA0c3.A02 = c109875DeA003;
                        c1083656wA0c3.A05(migColorScheme);
                        AbstractC22355AkG.A1S(c1083656wA0c3, DAC.A04(enumC34141dR, c2jk, migColorScheme));
                        c1083656wA0c3.A0C = false;
                        objA0W2 = AbstractC22353AkE.A0W(c1083656wA0c3);
                    } else {
                        String strA112 = AbstractC22359AkK.A11(ht14, ((HT1) C273418w.A0D(gii.A01)).getString(2132022450), 2132019267);
                        DAl dAlA0e2 = ECK.A0e(strA112);
                        C5DQ c5dq2 = new C5DQ();
                        c5dq2.A00 = strA112;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        dAlA0e2.A01 = c5dq2;
                        dAlA0e2.A07 = migColorScheme;
                        dAlA0e2.A05 = DAC.A02(enumC34141dR, c2jk, new Gw3(gd5, 14), migColorScheme, AbstractC22359AkK.A11((HT1) C273418w.A0D(gii.A01), ((HT1) C273418w.A0D(gii.A01)).getString(2132022450), 2132019267));
                        ECK.A1U(C57A.A09, Gv5.A03(gd5, 105), dAlA0e2, builderA0x2);
                        String strA0t5 = AbstractC165617oR.A0t((HT1) C273418w.A0D(gii.A01), str, ((HT1) C273418w.A0D(gii.A01)).getString(2132022450), 2132019265);
                        C24750yX.A0C(strA0t5);
                        String strA0t6 = AbstractC165617oR.A0t((HT1) C273418w.A0D(gii.A01), str, ((HT1) C273418w.A0D(gii.A01)).getString(2132026101), 2132018569);
                        C24750yX.A0C(strA0t6);
                        String strA0t7 = AbstractC165617oR.A0t((HT1) C273418w.A0D(gii.A01), str, ((HT1) C273418w.A0D(gii.A01)).getString(2132026101), 2132031516);
                        C24750yX.A0C(strA0t7);
                        if (z2) {
                            strA0t6 = strA0t7;
                        }
                        SpannableStringBuilder spannableStringBuilderA00 = AbstractC33429FpU.A00(strA0t5, strA0t6);
                        int i3 = D9Y.A00;
                        LightColorScheme.A00();
                        objA0W2 = D9Y.A02(migColorScheme, spannableStringBuilderA00, AbstractC22353AkE.A00(), i3, 0);
                    }
                    builder.addAll(AbstractC22358AkJ.A0r(builderA0x2, objA0W2));
                }
                String strA0k5 = AbstractC93744aC.A0k((HT1) C273418w.A0D(gii.A01), 2132023200);
                DAl dAlA0e3 = ECK.A0e(strA0k5);
                dAlA0e3.A08(strA0k5);
                dAlA0e3.A07 = migColorScheme;
                ECK.A1U(C57A.A09, Gv5.A03(gd5, 107), dAlA0e3, builder);
                immutableListBuild = builder.build();
            }
        }
        C24750yX.A0C(immutableListBuild);
        G4F g4f = new G4F();
        g4f.A01 = immutableListBuild;
        boolean z10 = this.A0A;
        C32968FgF c32968FgF = new C32968FgF();
        c32968FgF.A01 = z10;
        C2N6.A07(strA0P, "pageTitle");
        c32968FgF.A00 = strA0P;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        g4f.A00 = c32968FgF;
        C34212GCs c34212GCs = new C34212GCs(g4f);
        GwU gwUA00 = GwU.A00(this, 17);
        C31940Ew6 c31940Ew6 = new C31940Ew6();
        c31940Ew6.A00 = fbUserSession;
        c31940Ew6.A01 = c34212GCs;
        c31940Ew6.A05 = true;
        c31940Ew6.A06 = false;
        c31940Ew6.A04 = gwUA00;
        c31940Ew6.A02 = null;
        c31940Ew6.A03 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31940Ew6;
    }

    @Override // p000X.HR0
    public /* bridge */ /* synthetic */ Object DKW(FbUserSession fbUserSession, EvidencePage evidencePage) {
        C41681s6 c41681s6 = this.A00;
        ExG exG = new ExG();
        C31801Etc c31801Etc = new C31801Etc(exG, c41681s6, 0, 0);
        c31801Etc.A03 = new String[]{"colorScheme", "componentHandler", "fbUserSession", "page", "titleBar"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c31801Etc.A02 = bitSetA1D;
        c31801Etc.A01 = exG;
        c31801Etc.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        exG.A00 = fbUserSession;
        bitSetA1D.set(2);
        c31801Etc.A01.A01 = A00(this.A09 ? "" : c41681s6.A0P(evidencePage.A00()), false).makeShallowCopy();
        BitSet bitSet = c31801Etc.A02;
        bitSet.set(4);
        GQK gqk = this.A03;
        ExG exG2 = c31801Etc.A01;
        exG2.A02 = gqk;
        bitSet.set(1);
        exG2.A03 = evidencePage;
        bitSet.set(3);
        exG2.A04 = this.A08;
        bitSet.set(0);
        AbstractC88894Cm.A04(bitSet, c31801Etc.A03);
        c31801Etc.A0D();
        return c31801Etc.A01;
    }

    @Override // p000X.HR0
    public /* bridge */ /* synthetic */ Object DKX(FbUserSession fbUserSession, FeedbackPage feedbackPage) {
        String strA0P = feedbackPage.A03;
        if (strA0P == null) {
            strA0P = this.A00.A0P(feedbackPage.A00());
        }
        C41681s6 c41681s6 = this.A00;
        C32049Ey9 c32049Ey9 = new C32049Ey9();
        C31802Etd c31802Etd = new C31802Etd(c32049Ey9, c41681s6, 0, 0);
        c31802Etd.A03 = new String[]{"colorScheme", "fbUserSession", "page", "titleBar", "titleBarWithShadow"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c31802Etd.A02 = bitSetA1D;
        c31802Etd.A01 = c32049Ey9;
        c31802Etd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32049Ey9.A00 = fbUserSession;
        bitSetA1D.set(1);
        C31916Evi c31916EviA00 = A00(strA0P, false);
        c31802Etd.A01.A01 = c31916EviA00.makeShallowCopy();
        c31802Etd.A02.set(3);
        C31916Evi c31916EviA002 = A00(strA0P, true);
        c31802Etd.A01.A02 = c31916EviA002.makeShallowCopy();
        BitSet bitSet = c31802Etd.A02;
        bitSet.set(4);
        C32049Ey9 c32049Ey92 = c31802Etd.A01;
        c32049Ey92.A04 = feedbackPage;
        bitSet.set(2);
        c32049Ey92.A03 = this.A04;
        c32049Ey92.A05 = this.A08;
        bitSet.set(0);
        AbstractC88894Cm.A04(bitSet, c31802Etd.A03);
        c31802Etd.A0D();
        return c31802Etd.A01;
    }

    @Override // p000X.HR0
    public /* bridge */ /* synthetic */ Object DKY(FbUserSession fbUserSession, GroupMembersPage groupMembersPage) {
        C31916Evi c31916EviA00 = A00(this.A00.A0P(this.A0B ? 2132034327 : groupMembersPage.A00()), false);
        MigColorScheme migColorScheme = this.A08;
        C33792Fvn c33792Fvn = new C33792Fvn(this);
        C24750yX.A0G(migColorScheme, 5);
        C31917Evj c31917Evj = new C31917Evj();
        c31917Evj.A00 = fbUserSession;
        c31917Evj.A01 = c31916EviA00;
        c31917Evj.A02 = groupMembersPage;
        c31917Evj.A03 = c33792Fvn;
        c31917Evj.A04 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31917Evj;
    }

    @Override // p000X.HR0
    public /* bridge */ /* synthetic */ Object DKZ(FbUserSession fbUserSession, MarketplaceFeedbackPage marketplaceFeedbackPage) {
        String strA0P = marketplaceFeedbackPage.A03;
        if (strA0P == null) {
            strA0P = this.A00.A0P(marketplaceFeedbackPage.A00());
        }
        C41681s6 c41681s6 = this.A00;
        C32050EyA c32050EyA = new C32050EyA();
        C31803Ete c31803Ete = new C31803Ete(c32050EyA, c41681s6, 0, 0);
        c31803Ete.A03 = new String[]{"colorScheme", "fbUserSession", "page", "titleBar", "titleBarWithShadow"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c31803Ete.A02 = bitSetA1D;
        c31803Ete.A01 = c32050EyA;
        c31803Ete.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32050EyA.A00 = fbUserSession;
        bitSetA1D.set(1);
        C31916Evi c31916EviA00 = A00(strA0P, false);
        c31803Ete.A01.A01 = c31916EviA00.makeShallowCopy();
        c31803Ete.A02.set(3);
        C31916Evi c31916EviA002 = A00(strA0P, true);
        c31803Ete.A01.A02 = c31916EviA002.makeShallowCopy();
        BitSet bitSet = c31803Ete.A02;
        bitSet.set(4);
        C32050EyA c32050EyA2 = c31803Ete.A01;
        c32050EyA2.A04 = marketplaceFeedbackPage;
        bitSet.set(2);
        c32050EyA2.A03 = this.A04;
        c32050EyA2.A05 = this.A08;
        bitSet.set(0);
        AbstractC88894Cm.A04(bitSet, c31803Ete.A03);
        c31803Ete.A0D();
        return c31803Ete.A01;
    }

    @Override // p000X.HR0
    public /* bridge */ /* synthetic */ Object DLA(EvidenceSearchPage evidenceSearchPage) {
        return null;
    }
}
