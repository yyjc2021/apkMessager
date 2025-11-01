package p000X;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.powerups.plugins.fire.bubble.FirePowerUpTextBubble;
import com.facebook.messaging.powerupsavatar.plugins.common.textbubble.AvatarPowerUpTextBubble;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.systrace.Systrace;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8aE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178468aE extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C178458aD A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C178418a9 A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C169397vs A06;

    @Comparable(type = 6)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "child")
    public List A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C178468aE() {
        super("TextBubbleComponent");
        this.A07 = Collections.emptyList();
    }

    public static C178478aF A05(C41681s6 c41681s6) {
        return new C178478aF(c41681s6, new C178468aE());
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1933296085) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C27632Cyy c27632Cyy = (C27632Cyy) obj;
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        C0U5 c0u5 = c27632Cyy.A01;
        View view = c27632Cyy.A00;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
        C178458aD c178458aD = ((C178468aE) c4aq).A04;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, c178458aD, c0u5, view, accessibilityNodeInfoCompat);
        c0u5.A0Z(view, accessibilityNodeInfoCompat);
        C0QJ c0qj = C0QJ.A04;
        AbstractC165627oS.A1D(accessibilityNodeInfoCompat, c41681s6.A0C.getString(c178458aD.A09 ? 2132017775 : 2132017778));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0208 A[Catch: all -> 0x0251, LOOP:1: B:102:0x01fe->B:104:0x0208, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0251, blocks: (B:70:0x012d, B:72:0x013c, B:84:0x01b1, B:81:0x01a7, B:118:0x024a, B:119:0x0250, B:85:0x01b4, B:87:0x01ba, B:90:0x01cf, B:91:0x01d2, B:93:0x01d8, B:101:0x01fb, B:102:0x01fe, B:104:0x0208, B:106:0x021b, B:108:0x0221, B:110:0x0234, B:115:0x023e, B:116:0x0242, B:73:0x0144, B:77:0x01a0, B:76:0x0160, B:79:0x01a5, B:88:0x01c2, B:94:0x01e0, B:96:0x01eb, B:98:0x01f8, B:109:0x0229, B:113:0x023c), top: B:185:0x012d, inners: #2, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0221 A[Catch: all -> 0x0251, TRY_LEAVE, TryCatch #0 {all -> 0x0251, blocks: (B:70:0x012d, B:72:0x013c, B:84:0x01b1, B:81:0x01a7, B:118:0x024a, B:119:0x0250, B:85:0x01b4, B:87:0x01ba, B:90:0x01cf, B:91:0x01d2, B:93:0x01d8, B:101:0x01fb, B:102:0x01fe, B:104:0x0208, B:106:0x021b, B:108:0x0221, B:110:0x0234, B:115:0x023e, B:116:0x0242, B:73:0x0144, B:77:0x01a0, B:76:0x0160, B:79:0x01a5, B:88:0x01c2, B:94:0x01e0, B:96:0x01eb, B:98:0x01f8, B:109:0x0229, B:113:0x023c), top: B:185:0x012d, inners: #2, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02ed A[LOOP:2: B:149:0x02e7->B:151:0x02ed, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0336 A[LOOP:3: B:159:0x0330->B:161:0x0336, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0124 A[PHI: r23
      0x0124: PHI (r23v2 boolean) = (r23v0 boolean), (r23v3 boolean) binds: [B:52:0x00db, B:50:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ba A[Catch: all -> 0x0251, TRY_LEAVE, TryCatch #0 {all -> 0x0251, blocks: (B:70:0x012d, B:72:0x013c, B:84:0x01b1, B:81:0x01a7, B:118:0x024a, B:119:0x0250, B:85:0x01b4, B:87:0x01ba, B:90:0x01cf, B:91:0x01d2, B:93:0x01d8, B:101:0x01fb, B:102:0x01fe, B:104:0x0208, B:106:0x021b, B:108:0x0221, B:110:0x0234, B:115:0x023e, B:116:0x0242, B:73:0x0144, B:77:0x01a0, B:76:0x0160, B:79:0x01a5, B:88:0x01c2, B:94:0x01e0, B:96:0x01eb, B:98:0x01f8, B:109:0x0229, B:113:0x023c), top: B:185:0x012d, inners: #2, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d8 A[Catch: all -> 0x0251, TRY_LEAVE, TryCatch #0 {all -> 0x0251, blocks: (B:70:0x012d, B:72:0x013c, B:84:0x01b1, B:81:0x01a7, B:118:0x024a, B:119:0x0250, B:85:0x01b4, B:87:0x01ba, B:90:0x01cf, B:91:0x01d2, B:93:0x01d8, B:101:0x01fb, B:102:0x01fe, B:104:0x0208, B:106:0x021b, B:108:0x0221, B:110:0x0234, B:115:0x023e, B:116:0x0242, B:73:0x0144, B:77:0x01a0, B:76:0x0160, B:79:0x01a5, B:88:0x01c2, B:94:0x01e0, B:96:0x01eb, B:98:0x01f8, B:109:0x0229, B:113:0x023c), top: B:185:0x012d, inners: #2, #3, #6 }] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        EnumC179498c9 enumC179498c9;
        boolean z6;
        C17700kr c17700kr;
        int iA00;
        boolean z7;
        int iBCk;
        int iAlpha;
        C179548cE c179548cE;
        boolean z8;
        Iterator it;
        Iterator it2;
        C1GB c1gbA2N;
        int iA002;
        boolean z9;
        long j;
        boolean zA0F;
        int i;
        C196959Po c196959Po;
        FbUserSession fbUserSession = this.A01;
        C178458aD c178458aD = this.A04;
        InterfaceC187048r6 interfaceC187048r6 = this.A03;
        List list = this.A07;
        boolean z10 = this.A09;
        C1GB c1gb = this.A02;
        boolean z11 = this.A08;
        int i2 = this.A00;
        C169397vs c169397vs = this.A06;
        C178418a9 c178418a9 = this.A05;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c178458aD, 2);
        C24750yX.A0G(interfaceC187048r6, 3);
        C24750yX.A0G(list, 4);
        AbstractC272018e.A05(65848);
        C135306Wa c135306Wa = (C135306Wa) AbstractC272018e.A05(68314);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        C27801Bb c27801Bb = new C27801Bb(context, 67528);
        C179488c8 c179488c8 = (C179488c8) C28231Dh.A01(context, 68316);
        boolean z12 = c178458aD.A0I;
        if (z12) {
            z = z11 ? false : true;
        }
        if ((i2 != 0 || !c178458aD.A0D || c178458aD.A0A) && !c178458aD.A0J && !c178458aD.A0F && !z) {
            z2 = c178458aD.A06 ? false : true;
        }
        boolean z13 = c178458aD.A0J;
        if (z13 || c178458aD.A0F || z || c169397vs != null || (c178458aD.A05 && !c178458aD.A0B)) {
            z3 = true;
        } else {
            z3 = false;
            if (c178458aD.A06) {
            }
        }
        if (!z11) {
            z4 = c178458aD.A0B;
        }
        int i3 = (z2 && z11 && z12) ? c135306Wa.A00(interfaceC187048r6).A09 : 255;
        int i4 = (z2 && z11 && z12) ? c135306Wa.A00(interfaceC187048r6).A08 : -1;
        ComponentsSystrace.A01("createBubbleComponent");
        if (c1gb != null) {
            z5 = true;
            if (z10) {
                z5 = false;
                enumC179498c9 = z10 ? EnumC179498c9.A02 : EnumC179498c9.A03;
            }
        }
        boolean z14 = c178458aD.A03;
        Integer num = c178458aD.A02;
        boolean zA00 = C8ZE.A00(num);
        boolean zA01 = C8ZE.A01(num);
        if (!z14 || c178458aD.A0G) {
            z6 = zA00;
        }
        C1290065y c1290065yA01 = c179488c8.A01(AbstractC179508cA.A00(zA01, z6), enumC179498c9, c178458aD.A0B);
        C1290065y c1290065y = z5 ? new C1290065y() : c1290065yA01;
        if (c178418a9 != null) {
            C178408a8 c178408a8 = c178418a9.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178408a8.A0A;
            c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getExtraBubbleLayer");
            try {
                ?? arrayList = new ArrayList(C178408a8.A00(c178408a8));
                if (C178408a8.A02(c178408a8)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.powerups.celebration.bubble.CelebrationTextBubble", "getExtraBubbleLayer");
                    try {
                        try {
                            C181488gO c181488gO = c178408a8.A0B;
                            AbstractC90674Kz abstractC90674Kz = c178408a8.A08;
                            Context context2 = c178408a8.A06;
                            C24750yX.A0G(c181488gO, 3);
                            C18O.A1N(abstractC90674Kz, 4, context2);
                            C272118f.A01(68077);
                            String strA00 = C8aP.A00(c181488gO);
                            if (strA00 == null) {
                                c196959Po = null;
                            } else {
                                C136226a4 c136226a4 = (C136226a4) abstractC90674Kz.A00(68573);
                                int iMax = Math.max(Math.max(c1290065yA01.A02, c1290065yA01.A03), Math.max(c1290065yA01.A00, c1290065yA01.A01));
                                C186948qs c186948qsA05 = C196959Po.A05(c41681s6);
                                C196959Po c196959Po2 = c186948qsA05.A01;
                                c196959Po2.A02 = strA00;
                                BitSet bitSet = c186948qsA05.A02;
                                bitSet.set(2);
                                c196959Po2.A01 = c136226a4;
                                bitSet.set(0);
                                c196959Po2.A00 = iMax;
                                C186948qs.A06(c186948qsA05, bitSet, 1);
                                c196959Po = c186948qsA05.A01;
                            }
                            arrayList.add(c196959Po);
                            C18P.A18(c1ye);
                            try {
                                if (C178408a8.A03(c178408a8)) {
                                    i = 2;
                                } else {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.powerups.fire.bubble.FirePowerUpTextBubble", "getExtraBubbleLayer");
                                    try {
                                        i = 2;
                                        arrayList.add(FirePowerUpTextBubble.A00(c1290065yA01, c178408a8.A0B));
                                        C18P.A18(c1ye);
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                if (C178408a8.A05(c178408a8)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.powerupsavatar.common.textbubble.AvatarPowerUpTextBubble", "getExtraBubbleLayer");
                                    do {
                                        arrayList.add(null);
                                        i++;
                                    } while (i < 4);
                                    arrayList.add(AvatarPowerUpTextBubble.A00(c178408a8.A07, c1290065yA01, c178408a8.A0B));
                                    C18P.A18(c1ye);
                                }
                                while (arrayList.size() < C178408a8.A00(c178408a8)) {
                                    arrayList.add(null);
                                }
                                c1ye.A00();
                                atomicInteger.getAndIncrement();
                                c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getBubbleMinWidthPx");
                                if (C178408a8.A05(c178408a8)) {
                                    c1ye.A00();
                                    c17700kr = arrayList;
                                } else {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.powerupsavatar.common.textbubble.AvatarPowerUpTextBubble", "getBubbleMinWidthPx");
                                    try {
                                        try {
                                            Context context3 = c178408a8.A06;
                                            C24750yX.A0G(context3, 0);
                                            iA00 = C0CS.A00(context3, 96.0f);
                                            C18P.A18(c1ye);
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                }
                            } finally {
                                th = th;
                                if (!zA0F) {
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        } catch (Exception e3) {
                            throw e3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                } else {
                    if (C178408a8.A03(c178408a8)) {
                    }
                    if (C178408a8.A05(c178408a8)) {
                    }
                    while (arrayList.size() < C178408a8.A00(c178408a8)) {
                    }
                    c1ye.A00();
                    atomicInteger.getAndIncrement();
                    c1ye.A05("messaging.threadview.message.bubble.TextBubbleComponentInterfaceSpec", "getBubbleMinWidthPx");
                    if (C178408a8.A05(c178408a8)) {
                    }
                }
                z7 = c178458aD.A05;
                MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
                if (z7) {
                    iBCk = migColorSchemeB0P.BCk();
                    iAlpha = Color.alpha(iBCk);
                } else {
                    iBCk = migColorSchemeB0P.BHB();
                    iAlpha = MapboxConstants.ANIMATION_DURATION_SHORT;
                }
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                if (z2) {
                    c179548cE = null;
                } else {
                    c179548cE = new C179548cE(c41681s6, new C179538cD());
                    C179538cD c179538cD = c179548cE.A01;
                    c179538cD.A02 = i3;
                    c179538cD.A00 = i4;
                    if (i2 != 0) {
                        iA002 = i2;
                    } else {
                        iA002 = AbstractC179568cG.A00(interfaceC187048r6, z4 ? C0RG.A00 : C0RG.A01, AbstractC179558cF.A00(z12, z11, z13, c178458aD.A07, c178458aD.A0F, c178458aD.A06));
                    }
                    c179548cE.A2P(iA002);
                    if (i2 == 0) {
                        boolean z15 = c178458aD.A0E;
                        if (!interfaceC187048r6.BRR() || z15) {
                            z9 = false;
                            c179538cD.A06 = z9;
                            c179548cE.A2Q(c1290065y);
                            c179548cE.A25(C2GD.ABSOLUTE);
                            c179548cE.A22(AnonymousClass277.ALL, 0);
                        } else {
                            z9 = true;
                            if (!z4) {
                            }
                            c179538cD.A06 = z9;
                            c179548cE.A2Q(c1290065y);
                            c179548cE.A25(C2GD.ABSOLUTE);
                            c179548cE.A22(AnonymousClass277.ALL, 0);
                        }
                    }
                }
                c26uA01.A2O(c179548cE);
                if (c178458aD.A0C) {
                    z8 = z7;
                }
                c26uA01.A2P(C179488c8.A00(c41681s6, c1290065yA01, iBCk, iAlpha, z8));
                c26uA01.A1G(C01882._name_removed__res_0x7f190015);
                c26uA01.A1H((int) Math.max(context.getResources().getDimension(C01882._name_removed__res_0x7f190015), iA00));
                c26uA01.A2S(EnumC49622Gn.SPACE_AROUND);
                ComponentsSystrace.A00();
                it = c17700kr.iterator();
                while (it.hasNext()) {
                    c26uA01.A2P((C1GB) it.next());
                }
                it2 = list.iterator();
                while (it2.hasNext()) {
                    c26uA01.A2P((C1GB) it2.next());
                }
                if (c1gb instanceof C179578cH) {
                    int iAw9 = c135306Wa.A02(interfaceC187048r6).Aw9();
                    C51542Pz c51542PzA05 = C51532Py.A05(c41681s6);
                    c51542PzA05.A2R(0);
                    c51542PzA05.A2Q(iAw9);
                    c51542PzA05.A2P(0.5f);
                    c26uA01.A2P(c51542PzA05.A2N());
                }
                c26uA01.A2P(c1gb);
                if (C101734oz.A00(fbUserSession)) {
                    c26uA01.A1h(c41681s6.A0E(C178468aE.class, "TextBubbleComponent", -1933296085));
                }
                if (z5) {
                    if (z3) {
                        C96K c96k = new C96K(c41681s6, new C96L());
                        c96k.A2R(C96U.A00((C96J) c27801Bb.get(), c178458aD, enumC179498c9));
                        c96k.A25(C2GD.ABSOLUTE);
                        c96k.A22(AnonymousClass277.ALL, 0);
                        if (c169397vs != null) {
                            c96k.A2Q(c169397vs.A00);
                            c96k.A2P(c169397vs.A01);
                        } else {
                            c96k.A2Q(c135306Wa.A02(interfaceC187048r6).Aw9());
                            c96k.A01.A01 = ((AbstractC88894Cm) c96k).A02.A05(C01882._name_removed__res_0x7f19002f);
                            c96k.A02.set(2);
                        }
                        c26uA01.A2P(c96k.A2N());
                    }
                    c1gbA2N = c26uA01.A00;
                } else {
                    C65w c65wA05 = C1289865v.A05(c41681s6);
                    c65wA05.A2Q(fbUserSession);
                    C1289865v c1289865v = c65wA05.A01;
                    c1289865v.A04 = c26uA01.A2N();
                    c65wA05.A02.set(0);
                    c1289865v.A00 = c135306Wa.A02(interfaceC187048r6).Aw9();
                    c1289865v.A05 = c1290065yA01;
                    c1289865v.A06 = z3 ? C96U.A00((C96J) c27801Bb.get(), c178458aD, enumC179498c9) : null;
                    c65wA05.A2P(interfaceC187048r6.BJE());
                    if (c169397vs != null) {
                        c1289865v.A01 = c169397vs.A01;
                        c1289865v.A00 = c169397vs.A00;
                    }
                    c1gbA2N = c65wA05.A2N();
                }
                C24750yX.A0C(c1gbA2N);
                return c1gbA2N;
            } finally {
                c1ye.A00();
            }
        }
        c17700kr = C17700kr.A00;
        iA00 = 0;
        C17700kr c17700kr2 = c17700kr;
        z7 = c178458aD.A05;
        MigColorScheme migColorSchemeB0P2 = interfaceC187048r6.B0P();
        if (z7) {
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        if (z2) {
        }
        c26uA012.A2O(c179548cE);
        if (c178458aD.A0C) {
        }
        c26uA012.A2P(C179488c8.A00(c41681s6, c1290065yA01, iBCk, iAlpha, z8));
        c26uA012.A1G(C01882._name_removed__res_0x7f190015);
        c26uA012.A1H((int) Math.max(context.getResources().getDimension(C01882._name_removed__res_0x7f190015), iA00));
        c26uA012.A2S(EnumC49622Gn.SPACE_AROUND);
        ComponentsSystrace.A00();
        it = c17700kr2.iterator();
        while (it.hasNext()) {
        }
        it2 = list.iterator();
        while (it2.hasNext()) {
        }
        if (c1gb instanceof C179578cH) {
        }
        c26uA012.A2P(c1gb);
        if (C101734oz.A00(fbUserSession)) {
        }
        if (z5) {
        }
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A07, this.A06, Boolean.valueOf(this.A08), this.A01, C18N.A0g(), Integer.valueOf(this.A00), Boolean.valueOf(this.A09), this.A04, this.A05, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C178468aE c178468aE = (C178468aE) super.makeShallowCopy();
        C1GB c1gb = c178468aE.A02;
        c178468aE.A02 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c178468aE;
    }
}
