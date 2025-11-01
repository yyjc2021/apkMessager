package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.threadview.surfaceoptions.model.UpButtonConfig;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6r8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145706r8 implements InterfaceC163847l9 {
    public static final C273418w A0R = C273518x.A00(65574);
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final View.OnClickListener A03;
    public final C0X0 A04;
    public final FbUserSession A05;
    public final C145766rE A06;
    public final C273418w A07;
    public final ThreadKey A08;
    public final C145676r5 A09;
    public final C145666r4 A0A;
    public final EA0 A0B;
    public final String A0C;
    public final Function1 A0D;
    public final C51442Pk A0E;
    public final C64N A0F;
    public final UpButtonConfig A0G;
    public final InterfaceC36401HRb A0H;
    public final InterfaceC36401HRb A0I;
    public final InterfaceC78183kB A0J;
    public final C4H5 A0K;
    public final String A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;

    public C145706r8(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, C51442Pk c51442Pk, C64N c64n, C145676r5 c145676r5, C145666r4 c145666r4, UpButtonConfig upButtonConfig, InterfaceC36401HRb interfaceC36401HRb, InterfaceC36401HRb interfaceC36401HRb2, InterfaceC78183kB interfaceC78183kB, C4H5 c4h5, EA0 ea0, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(c145666r4, 4);
        C24750yX.A0G(c145676r5, 5);
        C24750yX.A0G(c64n, 6);
        C24750yX.A0G(c51442Pk, 7);
        C24750yX.A0G(upButtonConfig, 11);
        C24750yX.A0G(c4h5, 20);
        this.A0J = interfaceC78183kB;
        this.A0I = interfaceC36401HRb;
        this.A0B = ea0;
        this.A0A = c145666r4;
        this.A09 = c145676r5;
        this.A0F = c64n;
        this.A0E = c51442Pk;
        this.A04 = c0x0;
        this.A05 = fbUserSession;
        this.A08 = threadKey;
        this.A0G = upButtonConfig;
        this.A0N = z;
        this.A0P = z2;
        this.A0O = z3;
        this.A0Q = z4;
        this.A0M = z5;
        this.A0L = str;
        this.A0C = str2;
        this.A0H = interfaceC36401HRb2;
        this.A0K = c4h5;
        this.A03 = ea0 != null ? new C8r4(this, 21) : null;
        this.A0D = new C186618qK(this, 7);
        this.A07 = C273518x.A00(67762);
        this.A06 = new C145766rE(EnumC145746rC.A02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:274:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r24v0, types: [X.8Wg] */
    @Override // p000X.InterfaceC163847l9
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Cpl(C41681s6 c41681s6, final C145826rK c145826rK) throws Resources.NotFoundException, NumberFormatException {
        MontageBucketInfo montageBucketInfoA02;
        boolean z;
        IRh iRh;
        C7JQ c7jq;
        EnumC177648We enumC177648We;
        CharSequence charSequence;
        CharSequence charSequence2;
        ?? A01;
        int i;
        View.OnClickListener a89;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C145726rA c145726rA;
        boolean z6;
        C145726rA c145726rA2;
        boolean z7;
        C145726rA c145726rA3;
        boolean z8;
        C145726rA c145726rA4;
        boolean z9;
        C5W0 c5w0;
        Capabilities capabilities;
        String str;
        String strA01;
        String str2;
        String str3;
        C145726rA c145726rA5;
        Long l;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c145826rK, 1);
        String str4 = this.A0L;
        FbUserSession fbUserSession = this.A05;
        if (C24750yX.areEqual(str4, EnumC28021Bz.A2R.toString())) {
            C272118f.A01(67919);
            if (!C18N.A1X(C1CO.A08(), 36323766785626752L)) {
                return new C24916BnV(fbUserSession, this.A0I, Integer.valueOf(c145826rK.A00));
            }
        }
        InterfaceC22000Adx interfaceC22000Adx = new InterfaceC22000Adx() { // from class: X.6rL
            @Override // p000X.InterfaceC22000Adx
            public final void CFq(long j) {
                C145706r8 c145706r8 = this.A00;
                C145666r4 c145666r4 = c145706r8.A0A;
                FbUserSession fbUserSession2 = c145706r8.A05;
                C34365GKb c34365GKbA02 = c145666r4.A02(fbUserSession2, EnumC143056mU.A0T);
                c34365GKbA02.A0K = C24750yX.A07(String.valueOf(j));
                c34365GKbA02.A05 = c145706r8.A08;
                c34365GKbA02.A02(c145706r8.A04);
                C145826rK c145826rK2 = c145826rK;
                C145676r5 c145676r5 = c145706r8.A09;
                String str5 = c145826rK2.A07;
                if (str5 == null) {
                    str5 = "";
                }
                c145676r5.A00(fbUserSession2, str5);
            }
        };
        String str5 = c145826rK.A07;
        if (str5 == null || str5.length() == 0) {
            montageBucketInfoA02 = null;
        } else {
            Long.parseLong(str5);
            montageBucketInfoA02 = this.A0E.A02(str5);
        }
        ThreadKey threadKey = this.A08;
        C0M4 c0m4 = this.A07.A00;
        C34781ei c34781ei = (C34781ei) c0m4.get();
        long jA0w = threadKey.A0w();
        if (c34781ei.A1T(String.valueOf(jA0w))) {
            C272118f.A01(67782);
            z = C40501pk.A04(fbUserSession);
        }
        boolean z10 = threadKey.A13() && ((((C34781ei) c0m4.get()).A0o() && c145826rK.A09) || z);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66203);
        HeterogeneousMap heterogeneousMapA01 = c145826rK.A01();
        AnonymousClass289 anonymousClass289 = C145726rA.A07;
        C145726rA c145726rA6 = (C145726rA) heterogeneousMapA01.A00(anonymousClass289);
        if (z && c145726rA6 != null && c145726rA6.A05) {
            CQB cqb = c145726rA6.A00;
            if (cqb == null) {
                cqb = C25866CHm.A00;
            }
            iRh = new IRh(cqb);
        } else {
            iRh = null;
        }
        C25275Btc c177668Wg = null;
        c177668Wg = null;
        c177668Wg = null;
        c177668Wg = null;
        if (z && ((c145726rA5 = (C145726rA) heterogeneousMapA01.A00(anonymousClass289)) == null || !c145726rA5.A05)) {
            C145726rA c145726rA7 = (C145726rA) heterogeneousMapA01.A00(anonymousClass289);
            if (c145726rA7 != null && (l = c145726rA7.A01) != null) {
                c177668Wg = new C25275Btc(migColorScheme.BCT(), EnumC40022Iym.A0O.A00(c41681s6), l.longValue());
            }
        } else if (threadKey.A17() && (c7jq = (C7JQ) heterogeneousMapA01.A00(C7JQ.A02)) != null) {
            C145756rD c145756rD = (C145756rD) heterogeneousMapA01.A00(C145756rD.A01);
            if (c145756rD == null || (enumC177648We = c145756rD.A00) == null) {
                enumC177648We = EnumC177648We.A02;
            }
            C145776rF c145776rF = (C145776rF) heterogeneousMapA01.A00(C145776rF.A01);
            String str6 = c7jq.A01;
            if (str6 == null) {
                str6 = "";
            }
            c177668Wg = new C177668Wg(fbUserSession, enumC177648We, migColorScheme, null, c145776rF != null ? Integer.valueOf(c145776rF.A00) : null, c7jq.A00, str6, this.A0D, jA0w);
        }
        boolean zA1P = threadKey.A1P();
        if (zA1P) {
            C135256Vv c135256Vv = (C135256Vv) AbstractC272018e.A05(69316);
            if (!this.A02) {
                c135256Vv.A04("messenger_thread_title_bar");
                this.A02 = true;
            }
            AnonymousClass289 anonymousClass2892 = C7JR.A06;
            String strA012 = A01((C7JR) heterogeneousMapA01.A00(anonymousClass2892));
            if (strA012 == null || strA012.length() == 0) {
                C7JR c7jr = (C7JR) heterogeneousMapA01.A00(anonymousClass2892);
                if (c7jr != null) {
                    String str7 = c7jr.A04;
                    String str8 = c7jr.A05;
                    if (str7 != null && str8 != null && C18N.A1X(C1CO.A08(), 36319136814545929L) && str8 != null && str8.length() != 0 && !this.A00) {
                        int iHashCode = str8.hashCode();
                        if (iHashCode == -568275868) {
                            if (str8.equals("ACTIVE_SELLER_AND_BUYER")) {
                                str3 = "trust_signal_active_buyer_and_seller";
                                c135256Vv.A04(str3);
                            }
                            this.A00 = true;
                        } else if (iHashCode != 409959128) {
                            if (iHashCode == 690750234 && str8.equals("ACTIVE_BUYER")) {
                                str3 = "trust_signal_active_buyer";
                                c135256Vv.A04(str3);
                            }
                            this.A00 = true;
                        } else {
                            if (str8.equals("ACTIVE_SELLER")) {
                                str3 = "trust_signal_active_seller";
                                c135256Vv.A04(str3);
                            }
                            this.A00 = true;
                        }
                    }
                }
            } else if (!this.A01) {
                c135256Vv.A04("user_ratings");
                this.A01 = true;
            }
        }
        C145866rO c145866rO = new C145866rO(c41681s6, new C145846rM());
        C145846rM c145846rM = c145866rO.A01;
        c145846rM.A04 = fbUserSession;
        BitSet bitSet = c145866rO.A02;
        bitSet.set(2);
        C5TQ c5tq = (C5TQ) heterogeneousMapA01.A00(C5TQ.A01);
        if (c5tq == null || (str2 = c5tq.A00) == null) {
            charSequence = c145826rK.A04;
            charSequence2 = charSequence;
        } else {
            C145766rE c145766rE = this.A06;
            charSequence2 = c145826rK.A04;
            charSequence = (SpannableStringBuilder) c145766rE.A00(AnonymousClass001.A0Z(charSequence2, "thread_name_key_", AnonymousClass001.A0k()), new C22410AlA(str2, c145826rK, 29), new Object[]{str2});
        }
        c145846rM.A0N = charSequence;
        c145846rM.A0F = this.A0I;
        bitSet.set(15);
        c145846rM.A0B = this.A0G;
        bitSet.set(14);
        c145846rM.A0G = c145826rK.A02;
        bitSet.set(10);
        c145846rM.A0c = charSequence2 != null;
        c145846rM.A01 = c145826rK.A01;
        bitSet.set(12);
        c145846rM.A00 = c145826rK.A00;
        c145846rM.A0D = migColorScheme;
        bitSet.set(1);
        c145846rM.A0K = this.A0B;
        bitSet.set(13);
        c145846rM.A0C = interfaceC22000Adx;
        c145846rM.A0A = montageBucketInfoA02;
        Capabilities capabilitiesA00 = c145826rK.A00();
        c145846rM.A0H = capabilitiesA00;
        bitSet.set(0);
        if (this.A0P) {
            A01 = 0;
        } else if (zA1P) {
            C7JR c7jr2 = (C7JR) heterogeneousMapA01.A00(C7JR.A06);
            Resources resources = (Resources) A0R.A00.get();
            C24750yX.A0G(resources, 2);
            A01 = A01(c7jr2);
            if (A01 == 0 || A01.length() == 0) {
                if (c7jr2 != null) {
                    A01 = c7jr2.A04;
                    String str9 = c7jr2.A05;
                    if (A01 == 0 || str9 == null || !C18N.A1X(C1CO.A08(), 36319136814545929L) || A01.length() == 0) {
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                        A01 = 0;
                        A01 = 0;
                        A01 = 0;
                        A01 = 0;
                        if (mobileConfigUnsafeContext.Ac4(36319136810613733L) && c7jr2 != null) {
                            Integer num = c7jr2.A02;
                            Double d = c7jr2.A00;
                            if (num != null && mobileConfigUnsafeContext.Ac4(36319136810679270L)) {
                                int iAxI = (int) mobileConfigUnsafeContext.AxI(36600611787576817L);
                                int iIntValue = num.intValue();
                                if (iIntValue != iAxI) {
                                    i = iIntValue == ((int) mobileConfigUnsafeContext.AxI(36600611787642354L)) ? 2132025299 : 2132025300;
                                }
                                A01 = resources.getString(i);
                            } else if (d != null) {
                                C0DK c0dk = new C0DK(C18N.A0F(context));
                                c0dk.A02(2132025298);
                                c0dk.A07("[[response-rate]]", String.valueOf(C09670Ly.A00(d.doubleValue() * 100.0d)));
                                A01 = c0dk.A00().toString();
                            }
                        }
                    }
                }
            }
        } else {
            A01 = c145826rK.A05;
        }
        c145846rM.A0M = A01;
        c145846rM.A05 = (!zA1P || (strA01 = A01((C7JR) heterogeneousMapA01.A00(C7JR.A06))) == null || strA01.length() == 0) ? null : EnumC34131dQ.A73;
        int[] iArr = {3, 1, 2};
        int i2 = 0;
        do {
            int i3 = iArr[i2];
            if (i3 == 1) {
                C145906rS c145906rS = (C145906rS) heterogeneousMapA01.A00(C145906rS.A02);
                if (c145906rS != null && !c145906rS.A01) {
                    String str10 = this.A0C;
                    C0X0 c0x0 = this.A04;
                    View.OnClickListener onClickListener = this.A03;
                    if (i3 == 1) {
                    }
                }
                i2++;
            } else if (i3 == 2) {
                if (capabilitiesA00.A00(223)) {
                    String str102 = this.A0C;
                    C0X0 c0x02 = this.A04;
                    View.OnClickListener onClickListener2 = this.A03;
                    if (i3 == 1) {
                    }
                }
                i2++;
            } else {
                if (i3 != 3) {
                    throw C18O.A0T(C18M.A00(299), AnonymousClass001.A1Z(i3));
                }
                if (threadKey.A17() && heterogeneousMapA01.A00(C7JQ.A02) != null) {
                    C145756rD c145756rD2 = (C145756rD) heterogeneousMapA01.A00(C145756rD.A01);
                    if ((c145756rD2 != null ? c145756rD2.A00 : null) != EnumC177648We.A04) {
                        String str1022 = this.A0C;
                        C0X0 c0x022 = this.A04;
                        View.OnClickListener onClickListener22 = this.A03;
                        if (i3 == 1) {
                            a89 = new A89(c0x022, threadKey, str1022, 1);
                        } else if (i3 != 2) {
                            a89 = new A7s(0, onClickListener22, fbUserSession, threadKey);
                        } else {
                            C7JP c7jp = (C7JP) heterogeneousMapA01.A00(C7JP.A01);
                            if (c7jp == null || (str = c7jp.A00) == null) {
                                str = "";
                            }
                            a89 = new A89(c0x022, threadKey, str, 2);
                        }
                    }
                }
                i2++;
            }
            c145846rM.A02 = a89;
            if (this.A0O) {
                z2 = c145826rK.A0B ? false : true;
            }
            c145846rM.A0S = z2;
            c145846rM.A0P = str5;
            bitSet.set(6);
            c145846rM.A0Q = c145826rK.A08;
            bitSet.set(7);
            c145846rM.A09 = threadKey;
            bitSet.set(9);
            ImmutableList immutableList = c145826rK.A03;
            c145846rM.A0L = immutableList;
            bitSet.set(5);
            c145846rM.A0J = heterogeneousMapA01;
            bitSet.set(4);
            c145846rM.A0Z = this.A0N;
            if (this.A0Q) {
                z3 = z10 ? false : true;
            }
            c145846rM.A0b = z3;
            if (this.A0M) {
                z4 = z;
            }
            c145846rM.A0Y = z4;
            bitSet.set(8);
            C24750yX.A0C(immutableList);
            z5 = false;
            if (heterogeneousMapA01.A00(C145906rS.A02) == null && immutableList.size() == 1 && (c5w0 = (C5W0) AbstractC12100Xa.A0V(immutableList)) != null && (capabilities = c5w0.A04) != null && capabilities.A00(23)) {
                z5 = true;
            }
            c145846rM.A0d = z5;
            C24750yX.A0C(capabilitiesA00);
            c145846rM.A0a = C5TP.A01(capabilitiesA00);
            c145846rM.A0W = c145826rK.A0A;
            c145846rM.A03 = this.A04;
            bitSet.set(3);
            c145846rM.A0R = str4;
            bitSet.set(11);
            c145726rA = (C145726rA) heterogeneousMapA01.A00(anonymousClass289);
            if (c145726rA == null) {
                z6 = c145726rA.A04;
            }
            c145846rM.A0X = z6;
            c145726rA2 = (C145726rA) heterogeneousMapA01.A00(anonymousClass289);
            if (c145726rA2 == null) {
                z7 = c145726rA2.A03;
            }
            c145846rM.A0V = z7;
            c145726rA3 = (C145726rA) heterogeneousMapA01.A00(anonymousClass289);
            if (c145726rA3 == null) {
                z8 = c145726rA3.A02;
            }
            c145846rM.A0U = z8;
            c145846rM.A07 = iRh != null ? null : iRh.makeShallowCopy();
            c145846rM.A06 = c177668Wg != null ? null : c177668Wg.makeShallowCopy();
            c145846rM.A0E = this.A0H;
            c145846rM.A0O = c145826rK.A06;
            c145846rM.A0T = z;
            c145726rA4 = (C145726rA) heterogeneousMapA01.A00(anonymousClass289);
            if (c145726rA4 == null) {
                z9 = c145726rA4.A06;
            }
            c145846rM.A0e = z9;
            C145736rB c145736rB = (C145736rB) heterogeneousMapA01.A00(C145736rB.A01);
            c145846rM.A08 = c145736rB == null ? c145736rB.A00 : null;
            c145846rM.A0I = this.A0K;
            AbstractC88894Cm.A05(bitSet, c145866rO.A03, 16);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                return c145846rM;
            }
            c145866rO.A0D();
            return c145846rM;
        } while (i2 < 3);
        a89 = !capabilitiesA00.A00(23) ? null : this.A03;
        c145846rM.A02 = a89;
        if (this.A0O) {
        }
        c145846rM.A0S = z2;
        c145846rM.A0P = str5;
        bitSet.set(6);
        c145846rM.A0Q = c145826rK.A08;
        bitSet.set(7);
        c145846rM.A09 = threadKey;
        bitSet.set(9);
        ImmutableList immutableList2 = c145826rK.A03;
        c145846rM.A0L = immutableList2;
        bitSet.set(5);
        c145846rM.A0J = heterogeneousMapA01;
        bitSet.set(4);
        c145846rM.A0Z = this.A0N;
        if (this.A0Q) {
        }
        c145846rM.A0b = z3;
        if (this.A0M) {
        }
        c145846rM.A0Y = z4;
        bitSet.set(8);
        C24750yX.A0C(immutableList2);
        z5 = false;
        if (heterogeneousMapA01.A00(C145906rS.A02) == null) {
            z5 = true;
        }
        c145846rM.A0d = z5;
        C24750yX.A0C(capabilitiesA00);
        c145846rM.A0a = C5TP.A01(capabilitiesA00);
        c145846rM.A0W = c145826rK.A0A;
        c145846rM.A03 = this.A04;
        bitSet.set(3);
        c145846rM.A0R = str4;
        bitSet.set(11);
        c145726rA = (C145726rA) heterogeneousMapA01.A00(anonymousClass289);
        if (c145726rA == null) {
        }
        c145846rM.A0X = z6;
        c145726rA2 = (C145726rA) heterogeneousMapA01.A00(anonymousClass289);
        if (c145726rA2 == null) {
        }
        c145846rM.A0V = z7;
        c145726rA3 = (C145726rA) heterogeneousMapA01.A00(anonymousClass289);
        if (c145726rA3 == null) {
        }
        c145846rM.A0U = z8;
        c145846rM.A07 = iRh != null ? null : iRh.makeShallowCopy();
        c145846rM.A06 = c177668Wg != null ? null : c177668Wg.makeShallowCopy();
        c145846rM.A0E = this.A0H;
        c145846rM.A0O = c145826rK.A06;
        c145846rM.A0T = z;
        c145726rA4 = (C145726rA) heterogeneousMapA01.A00(anonymousClass289);
        if (c145726rA4 == null) {
        }
        c145846rM.A0e = z9;
        C145736rB c145736rB2 = (C145736rB) heterogeneousMapA01.A00(C145736rB.A01);
        c145846rM.A08 = c145736rB2 == null ? c145736rB2.A00 : null;
        c145846rM.A0I = this.A0K;
        AbstractC88894Cm.A05(bitSet, c145866rO.A03, 16);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
        }
    }

    public static final String A01(C7JR c7jr) {
        if (c7jr != null) {
            Double d = c7jr.A01;
            Integer num = c7jr.A03;
            if (d != null && num != null && C18N.A1X(C1CO.A08(), 36319136810810343L)) {
                return AbstractC93744aC.A0v("%.1f (%d)", Arrays.copyOf(new Object[]{d, num}, 2));
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC163847l9
    public C1GB Cq0(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        HashSet hashSet = new HashSet();
        return Cpl(c41681s6, new C145826rK(this.A0J, null, null, ImmutableList.m410of(), null, null, null, null, null, hashSet, 0, 0, 0, 0L, 0L, false, false, false));
    }
}
