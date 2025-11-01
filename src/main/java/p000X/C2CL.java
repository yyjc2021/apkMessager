package p000X;

import android.app.Application;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.nts.TasosInterface;
import com.facebook.traffic.nts.tasos.bwemanager.BWEManagerV2;
import com.facebook.traffic.nts.tasos.bwemanager.FbImageEstimateSnapshot;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* renamed from: X.2CL */
/* loaded from: classes2.dex */
public final class C2CL {
    public Integer A00;
    public final double A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final float A05;
    public final float A06;
    public final int A07;
    public final int A08;
    public final long A09;
    public final long A0A;
    public final long A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final InterfaceC90164Io A0E;
    public final List A0F;
    public final List A0G;
    public final Set A0H;
    public final C0K4 A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final boolean A0e;
    public final boolean A0f;
    public final boolean A0g;
    public final boolean A0h;
    public final boolean A0i;
    public final boolean A0j;
    public final boolean A0k;
    public final boolean A0l;
    public final boolean A0m;
    public final boolean A0n;
    public final boolean A0o;
    public final boolean A0p;
    public final boolean A0q;
    public final boolean A0r;
    public final boolean A0s;
    public final boolean A0t;
    public final boolean A0u;
    public final int A0v;
    public final Application A0w;
    public final C2CN A0x;
    public final C2CM A0y;
    public final Set A0z;
    public final Set A10;
    public final Set A11;
    public final Set A12;
    public final Set A13;
    public final Set A14;
    public final Set A15;
    public final Set A16;
    public final Set A17;
    public final Set A18;
    public final Set A19;
    public final Set A1A;
    public final Set A1B;
    public final Set A1C;
    public final Set A1D;
    public final Set A1E;
    public final Set A1F;
    public final Set A1G;
    public final Set A1H;
    public final Set A1I;
    public final Set A1J;
    public final Set A1K;
    public final Set A1L;
    public final Set A1M;
    public final Set A1N;
    public final boolean A1O;
    public final boolean A1P;
    public final boolean A1Q;
    public final boolean A1R;

    public C2CL(Application application) {
        ImmutableSet immutableSetBuild;
        C24750yX.A0G(application, 1);
        this.A0w = application;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A0E = interfaceC90164IoA08;
        this.A0D = C273518x.A00(65950);
        this.A0C = C27791Ba.A00(application, 131195);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36318355124467442L);
        this.A0P = zAc4;
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36318355124532979L);
        this.A0O = zAc42;
        this.A0c = mobileConfigUnsafeContext.Ac4(36318355129775898L);
        this.A0b = mobileConfigUnsafeContext.Ac4(36318355133511479L);
        this.A0B = mobileConfigUnsafeContext.AxI(36599830110278810L);
        this.A0Z = mobileConfigUnsafeContext.Ac4(36318355133708089L);
        this.A0g = mobileConfigUnsafeContext.Ac4(36318355132921652L);
        this.A0M = mobileConfigUnsafeContext.Ac4(36318355125188342L);
        this.A01 = mobileConfigUnsafeContext.AkJ(37162780055372332L);
        this.A0X = mobileConfigUnsafeContext.Ac4(36318355125909246L);
        this.A0m = mobileConfigUnsafeContext.Ac4(36318355125384952L);
        this.A0N = mobileConfigUnsafeContext.Ac4(36318355125450489L);
        this.A0h = mobileConfigUnsafeContext.Ac4(36318355125516026L);
        this.A0t = mobileConfigUnsafeContext.Ac4(36318355126040320L);
        this.A0n = mobileConfigUnsafeContext.Ac4(36318355126564610L);
        this.A0l = mobileConfigUnsafeContext.Ac4(36318355126826755L);
        this.A0d = mobileConfigUnsafeContext.Ac4(36318355126892292L);
        this.A0U = mobileConfigUnsafeContext.Ac4(36318355125712635L);
        this.A0S = mobileConfigUnsafeContext.Ac4(36318355125778172L);
        this.A0T = mobileConfigUnsafeContext.Ac4(36318355125843709L);
        this.A0V = mobileConfigUnsafeContext.Ac4(36318355125974783L);
        mobileConfigUnsafeContext.Ac4(36318355129972508L);
        this.A08 = (int) mobileConfigUnsafeContext.AxI(36599830102807698L);
        this.A07 = (int) mobileConfigUnsafeContext.AxI(36599830102873235L);
        this.A0r = mobileConfigUnsafeContext.Ac4(36318355134428990L);
        this.A0s = mobileConfigUnsafeContext.Ac4(36318355134494527L);
        this.A0k = mobileConfigUnsafeContext.Ac4(2342161364340913926L);
        this.A0i = mobileConfigUnsafeContext.Ac4(2342161364341045000L);
        this.A0j = mobileConfigUnsafeContext.Ac4(2342161364340979463L);
        this.A06 = (float) mobileConfigUnsafeContext.AkK(37162780057731629L, 0.5d);
        this.A03 = (float) mobileConfigUnsafeContext.AkK(37162780057797166L, 1.0d);
        this.A04 = (float) mobileConfigUnsafeContext.AkK(37162780057862703L, 1.5d);
        this.A05 = (float) mobileConfigUnsafeContext.AkK(37162780057928240L, 2.0d);
        this.A0Y = mobileConfigUnsafeContext.Ac4(36318355128071949L);
        this.A0e = mobileConfigUnsafeContext.Ac4(36318355128137486L);
        this.A0f = mobileConfigUnsafeContext.Ac4(2342161364342552341L);
        this.A0u = mobileConfigUnsafeContext.Ac4(2342161364342617878L);
        this.A0A = mobileConfigUnsafeContext.AxI(36599830107395221L);
        this.A0J = mobileConfigUnsafeContext.Ac4(36318355134887747L);
        this.A0K = mobileConfigUnsafeContext.Ac4(36318355134953284L);
        this.A02 = (float) mobileConfigUnsafeContext.AkJ(37162780065268273L);
        String strBGD = mobileConfigUnsafeContext.BGD(36881305088427118L);
        C24750yX.A0C(strBGD);
        this.A0H = A01(strBGD);
        Integer num = zAc4 ? zAc42 ? C0RG.A0C : C0RG.A00 : C0RG.A01;
        C24750yX.A0G(num, 0);
        this.A00 = num;
        String strBGD2 = ((MobileConfigUnsafeContext) this.A0E).BGD(36881305078006864L);
        C24750yX.A0C(strBGD2);
        this.A0G = A00(strBGD2);
        String strBGD3 = ((MobileConfigUnsafeContext) this.A0E).BGD(36881305087706221L);
        C24750yX.A0C(strBGD3);
        this.A0F = A00(strBGD3);
        String strBGD4 = mobileConfigUnsafeContext.BGD(36881305080038485L);
        C24750yX.A0C(strBGD4);
        this.A1C = A01(strBGD4);
        String strBGD5 = mobileConfigUnsafeContext.BGD(36881305080104022L);
        C24750yX.A0C(strBGD5);
        this.A1I = A01(strBGD5);
        String strBGD6 = mobileConfigUnsafeContext.BGD(36881305080824919L);
        C24750yX.A0C(strBGD6);
        this.A1F = A01(strBGD6);
        String strBGD7 = mobileConfigUnsafeContext.BGD(36881305080890456L);
        C24750yX.A0C(strBGD7);
        this.A1L = A01(strBGD7);
        String strBGD8 = mobileConfigUnsafeContext.BGD(36881305079645265L);
        C24750yX.A0C(strBGD8);
        this.A10 = A01(strBGD8);
        String strBGD9 = mobileConfigUnsafeContext.BGD(36881305079776339L);
        C24750yX.A0C(strBGD9);
        this.A13 = A01(strBGD9);
        String strBGD10 = mobileConfigUnsafeContext.BGD(36881305079710802L);
        C24750yX.A0C(strBGD10);
        this.A16 = A01(strBGD10);
        String strBGD11 = mobileConfigUnsafeContext.BGD(36881305079841876L);
        C24750yX.A0C(strBGD11);
        this.A19 = A01(strBGD11);
        this.A0R = mobileConfigUnsafeContext.Ac4(36318355127940875L);
        this.A0Q = mobileConfigUnsafeContext.Ac4(36318355127875338L);
        this.A1O = mobileConfigUnsafeContext.Ac4(36318355126499073L);
        this.A1R = mobileConfigUnsafeContext.Ac4(36318355134691137L);
        this.A1Q = mobileConfigUnsafeContext.Ac4(36318355134822210L);
        this.A0o = mobileConfigUnsafeContext.Ac4(36318355127547657L);
        this.A0p = mobileConfigUnsafeContext.Ac4(36318355129841435L);
        this.A0q = mobileConfigUnsafeContext.Ac4(36318355130627870L);
        String strBGD12 = mobileConfigUnsafeContext.BGD(36881305082659930L);
        C24750yX.A0C(strBGD12);
        this.A1D = A01(strBGD12);
        String strBGD13 = mobileConfigUnsafeContext.BGD(36881305082725467L);
        C24750yX.A0C(strBGD13);
        this.A1J = A01(strBGD13);
        String strBGD14 = mobileConfigUnsafeContext.BGD(36881305082791004L);
        C24750yX.A0C(strBGD14);
        this.A1G = A01(strBGD14);
        String strBGD15 = mobileConfigUnsafeContext.BGD(36881305082856541L);
        C24750yX.A0C(strBGD15);
        this.A1M = A01(strBGD15);
        String strBGD16 = mobileConfigUnsafeContext.BGD(36881305082922078L);
        C24750yX.A0C(strBGD16);
        this.A11 = A01(strBGD16);
        String strBGD17 = mobileConfigUnsafeContext.BGD(36881305082987615L);
        C24750yX.A0C(strBGD17);
        this.A14 = A01(strBGD17);
        String strBGD18 = mobileConfigUnsafeContext.BGD(36881305083053152L);
        C24750yX.A0C(strBGD18);
        this.A17 = A01(strBGD18);
        String strBGD19 = mobileConfigUnsafeContext.BGD(36881305083118689L);
        C24750yX.A0C(strBGD19);
        this.A1A = A01(strBGD19);
        String strBGD20 = mobileConfigUnsafeContext.BGD(36881305083708517L);
        C24750yX.A0C(strBGD20);
        this.A1E = A01(strBGD20);
        String strBGD21 = mobileConfigUnsafeContext.BGD(36881305083970665L);
        C24750yX.A0C(strBGD21);
        this.A1K = A01(strBGD21);
        String strBGD22 = mobileConfigUnsafeContext.BGD(36881305083642980L);
        C24750yX.A0C(strBGD22);
        this.A1H = A01(strBGD22);
        String strBGD23 = mobileConfigUnsafeContext.BGD(36881305083905128L);
        C24750yX.A0C(strBGD23);
        this.A1N = A01(strBGD23);
        String strBGD24 = mobileConfigUnsafeContext.BGD(36881305083511906L);
        C24750yX.A0C(strBGD24);
        this.A12 = A01(strBGD24);
        String strBGD25 = mobileConfigUnsafeContext.BGD(36881305083577443L);
        C24750yX.A0C(strBGD25);
        this.A15 = A01(strBGD25);
        String strBGD26 = mobileConfigUnsafeContext.BGD(36881305083774054L);
        C24750yX.A0C(strBGD26);
        this.A18 = A01(strBGD26);
        String strBGD27 = mobileConfigUnsafeContext.BGD(36881305083839591L);
        C24750yX.A0C(strBGD27);
        this.A1B = A01(strBGD27);
        this.A1P = mobileConfigUnsafeContext.Ac4(36318355132790578L);
        this.A0v = (int) mobileConfigUnsafeContext.AxI(36599830109688985L);
        String strBGD28 = mobileConfigUnsafeContext.BGD(36881305086461034L);
        C24750yX.A0C(strBGD28);
        if (strBGD28.length() == 0) {
            immutableSetBuild = RegularImmutableSet.A05;
        } else {
            List listA0w = C18O.A0w(strBGD28, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            C1F6 c1f6 = new C1F6();
            Iterator it = listA0w.iterator();
            while (it.hasNext()) {
                String string = AbstractC18130li.A0A(AnonymousClass001.A0h(it)).toString();
                if (string.length() > 0) {
                    c1f6.A08(Integer.valueOf(Integer.parseInt(string)));
                }
            }
            immutableSetBuild = c1f6.build();
        }
        C24750yX.A0C(immutableSetBuild);
        this.A0z = immutableSetBuild;
        boolean zAc43 = mobileConfigUnsafeContext.Ac4(2342161364344649504L);
        long jAxI = mobileConfigUnsafeContext.AxI(36599830107722903L);
        long jAxI2 = mobileConfigUnsafeContext.AxI(36599830107788440L);
        C2CM c2cm = null;
        if (jAxI >= 0 && jAxI2 >= 0 && (!zAc43 ? jAxI == 0 || jAxI2 == 0 || jAxI2 <= jAxI : jAxI == 0 || jAxI2 == 0 || jAxI2 >= jAxI)) {
            c2cm = new C2CM(jAxI, jAxI2, zAc43);
        }
        this.A0y = c2cm;
        this.A0x = new Object() { // from class: X.2CN
            public C2CN() {
            }
        };
        this.A0I = AnonymousClass016.A00(C0RG.A00, new C2r6(this, 9));
        this.A0L = mobileConfigUnsafeContext.Ac4(36318355133839162L);
        this.A09 = mobileConfigUnsafeContext.AxI(36599830110606491L);
        this.A0a = mobileConfigUnsafeContext.Ac4(36318355134035771L);
        this.A0W = mobileConfigUnsafeContext.Ac4(36318355134232380L);
    }

    public static final ImmutableList A00(String str) {
        List listA0p;
        List listA04 = new C03L("x").A04(str, 0);
        if (listA04.isEmpty()) {
            listA0p = C17700kr.A00;
        } else {
            ListIterator listIterator = listA04.listIterator(listA04.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listA0p = C17700kr.A00;
        }
        String[] strArr = (String[]) listA0p.toArray(new String[0]);
        ImmutableList.Builder builder = ImmutableList.builder();
        for (String str2 : strArr) {
            try {
                builder.add((Object) Integer.valueOf(Integer.parseInt(str2)));
            } catch (NumberFormatException unused) {
                return C18N.A0c();
            }
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public static final ImmutableSet A01(String str) {
        ImmutableSet immutableSetBuild;
        if (str.length() == 0) {
            immutableSetBuild = RegularImmutableSet.A05;
        } else {
            List listA0w = C18O.A0w(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            C1F6 c1f6 = new C1F6();
            Iterator it = listA0w.iterator();
            while (it.hasNext()) {
                String string = AbstractC18130li.A0A(AnonymousClass001.A0h(it)).toString();
                if (string.length() > 0) {
                    c1f6.A08(string);
                }
            }
            immutableSetBuild = c1f6.build();
        }
        C24750yX.A0C(immutableSetBuild);
        return immutableSetBuild;
    }

    public static final Boolean A02(String str, String str2, Set set, Set set2, Set set3, Set set4) {
        Boolean bool = true;
        Object obj = AbstractC12100Xa.A15(set, str) ? bool : null;
        if (bool.equals(obj)) {
            bool = obj;
        } else {
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (AbstractC18130li.A0V(str2, AnonymousClass001.A0h(it), false)) {
                    break;
                }
            }
            bool = obj;
        }
        if (!AbstractC12100Xa.A15(set3, str)) {
            if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                Iterator it2 = set4.iterator();
                while (it2.hasNext()) {
                    if (AbstractC18130li.A0V(str2, AnonymousClass001.A0h(it2), false)) {
                    }
                }
            }
            return bool;
        }
        return false;
    }

    public static final Boolean A03(String str, String str2, Set set, Set set2, Set set3, Set set4) {
        boolean zA15 = AbstractC12100Xa.A15(set, str);
        Boolean boolA0K = AnonymousClass001.A0K();
        Object obj = zA15 ? boolA0K : null;
        if (boolA0K.equals(obj)) {
            boolA0K = obj;
        } else {
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (AbstractC18130li.A0V(str2, AnonymousClass001.A0h(it), false)) {
                    break;
                }
            }
            boolA0K = obj;
        }
        if (!AbstractC12100Xa.A15(set3, str)) {
            if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                Iterator it2 = set4.iterator();
                while (it2.hasNext()) {
                    if (AbstractC18130li.A0V(str2, AnonymousClass001.A0h(it2), false)) {
                    }
                }
            }
            return boolA0K;
        }
        return false;
    }

    private final Set A04(Integer num) {
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? this.A12 : this.A11 : this.A10;
    }

    private final Set A05(Integer num) {
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? this.A15 : this.A14 : this.A13;
    }

    private final Set A06(Integer num) {
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? this.A18 : this.A17 : this.A16;
    }

    private final Set A07(Integer num) {
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? this.A1B : this.A1A : this.A19;
    }

    private final Set A08(Integer num) {
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? this.A1E : this.A1D : this.A1C;
    }

    private final Set A09(Integer num) {
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? this.A1H : this.A1G : this.A1F;
    }

    private final Set A0A(Integer num) {
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? this.A1K : this.A1J : this.A1I;
    }

    private final Set A0B(Integer num) {
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? this.A1N : this.A1M : this.A1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x006f, code lost:
    
        if (r5.longValue() <= r3) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x007e, code lost:
    
        if (r5.longValue() >= r3) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0082, code lost:
    
        return p000X.C0RG.A01;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer A0C() {
        TasosInterface tasosInterface;
        BWEManagerV2 bWEManager;
        FbImageEstimateSnapshot fbImageEstimateSnapshot;
        Long bandwidthEstimate;
        C2CM c2cm = this.A0y;
        if (c2cm != null) {
            long j = this.A0A;
            if (j != 0) {
                if (j == 1) {
                    C86033zW c86033zWB1j = ((InterfaceC76443fK) C273418w.A0D(this.A0D)).B1j();
                    if (c86033zWB1j != null) {
                        bandwidthEstimate = c86033zWB1j.A0J;
                        if (bandwidthEstimate != null) {
                            boolean z = c2cm.A02;
                            long j2 = c2cm.A00;
                            if (z) {
                                if (j2 == 0 || bandwidthEstimate.longValue() < j2) {
                                    long j3 = c2cm.A01;
                                    if (j3 != 0) {
                                    }
                                    return C0RG.A0C;
                                }
                                return C0RG.A0N;
                            }
                            if (j2 == 0 || bandwidthEstimate.longValue() > j2) {
                                long j4 = c2cm.A01;
                                if (j4 != 0) {
                                }
                                return C0RG.A0C;
                            }
                            return C0RG.A0N;
                        }
                    }
                } else if (j == 2 && (tasosInterface = TasosInterface.Companion._instance) != null && (bWEManager = tasosInterface.getBWEManager()) != null && (fbImageEstimateSnapshot = bWEManager.getFbImageEstimateSnapshot()) != null) {
                    bandwidthEstimate = fbImageEstimateSnapshot.getBandwidthEstimate();
                    if (bandwidthEstimate != null) {
                    }
                }
            }
        }
        return C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0052 A[PHI: r1
      0x0052: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v5 java.lang.String) binds: [B:55:0x004f, B:38:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer A0D(AnonymousClass431 anonymousClass431, Object obj) {
        String strA0G;
        ContextChain contextChain;
        CallerContext callerContext;
        boolean z = obj instanceof CallerContext;
        if (!z || (callerContext = (CallerContext) obj) == null) {
            strA0G = null;
            if (!z) {
                contextChain = null;
            }
            if (this.A1P) {
                return null;
            }
            if (!C24750yX.areEqual(strA0G, "StoryTileSpecVitoComponent_preview") && !new C03L("(p:preview_image|p:thumbnail_story_url|pi:STORIES/i:TileSystemHScrollSection/i:TileDelayedRenderComponent/pi:CoverImagePluginVitoComponent)").A07(String.valueOf(contextChain))) {
                return null;
            }
            Set set = this.A0z;
            return Integer.valueOf((set.isEmpty() || set.contains(Integer.valueOf(anonymousClass431.A00))) ? this.A0v : 0);
        }
        strA0G = callerContext.A0G();
        CallerContext callerContext2 = (CallerContext) obj;
        if (callerContext2 != null) {
            contextChain = callerContext2.A01;
        }
        if (this.A1P) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x012e A[Catch: all -> 0x01ab, TryCatch #0 {all -> 0x01ab, blocks: (B:163:0x00da, B:165:0x00de, B:167:0x00e2, B:168:0x00e8, B:170:0x00ec, B:171:0x00f0, B:173:0x00f4, B:175:0x00f8, B:176:0x00fc, B:178:0x0100, B:179:0x0104, B:184:0x0112, B:186:0x0118, B:187:0x011f, B:188:0x0120, B:191:0x0128, B:195:0x0132, B:197:0x0148, B:198:0x014f, B:200:0x0165, B:201:0x016a, B:203:0x0180, B:204:0x0185, B:206:0x019b, B:192:0x012b, B:193:0x012e), top: B:216:0x00da }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0132 A[Catch: all -> 0x01ab, TryCatch #0 {all -> 0x01ab, blocks: (B:163:0x00da, B:165:0x00de, B:167:0x00e2, B:168:0x00e8, B:170:0x00ec, B:171:0x00f0, B:173:0x00f4, B:175:0x00f8, B:176:0x00fc, B:178:0x0100, B:179:0x0104, B:184:0x0112, B:186:0x0118, B:187:0x011f, B:188:0x0120, B:191:0x0128, B:195:0x0132, B:197:0x0148, B:198:0x014f, B:200:0x0165, B:201:0x016a, B:203:0x0180, B:204:0x0185, B:206:0x019b, B:192:0x012b, B:193:0x012e), top: B:216:0x00da }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x016a A[Catch: all -> 0x01ab, TryCatch #0 {all -> 0x01ab, blocks: (B:163:0x00da, B:165:0x00de, B:167:0x00e2, B:168:0x00e8, B:170:0x00ec, B:171:0x00f0, B:173:0x00f4, B:175:0x00f8, B:176:0x00fc, B:178:0x0100, B:179:0x0104, B:184:0x0112, B:186:0x0118, B:187:0x011f, B:188:0x0120, B:191:0x0128, B:195:0x0132, B:197:0x0148, B:198:0x014f, B:200:0x0165, B:201:0x016a, B:203:0x0180, B:204:0x0185, B:206:0x019b, B:192:0x012b, B:193:0x012e), top: B:216:0x00da }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0E(ContextChain contextChain, Integer num, Object obj) {
        int iIntValue;
        boolean zBooleanValue;
        int iIntValue2;
        boolean zBooleanValue2;
        C24750yX.A0G(num, 2);
        String string = "";
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = true;
        if (!C2B6.A00().Bc3()) {
            if (!this.A1O) {
                return true;
            }
            if (obj instanceof String) {
                obj = CallerContext.A05(contextChain, (String) obj);
            }
            if (obj instanceof C140046gx) {
                obj = CallerContext.A05(contextChain, "BloksImageComponent");
            }
            if (obj instanceof CallerContext) {
                CallerContext callerContext = (CallerContext) obj;
                String strA0G = callerContext.A0G();
                ContextChain contextChain2 = callerContext.A01;
                if (contextChain2 == null) {
                    if (contextChain != null) {
                    }
                    iIntValue2 = num.intValue();
                    if (iIntValue2 == 0 ? iIntValue2 != 1 ? this.A0q : this.A0p : this.A0o) {
                        Boolean boolA03 = A03(strA0G, string, A04(num), A06(num), A05(num), A07(num));
                        if (boolA03 == null && (boolA03 = A03(strA0G, string, A08(num), A0A(num), A09(num), A0B(num))) == null) {
                            return false;
                        }
                        return boolA03.booleanValue();
                    }
                    if (A02(strA0G, string, A05(num), A07(num), A04(num), A06(num)) != null) {
                        return !r2.booleanValue();
                    }
                    Boolean boolA02 = A02(strA0G, string, A09(num), A0B(num), A08(num), A0A(num));
                    if (boolA02 == null) {
                        return true;
                    }
                    zBooleanValue2 = boolA02.booleanValue();
                } else {
                    contextChain = contextChain2;
                }
                string = contextChain.toString();
                if (string == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                iIntValue2 = num.intValue();
                if (iIntValue2 == 0 ? iIntValue2 != 1 ? this.A0q : this.A0p : this.A0o) {
                }
            } else {
                if (num == C0RG.A00) {
                    return this.A1R;
                }
                if (num != C0RG.A0C) {
                    return false;
                }
                zBooleanValue2 = this.A1Q;
            }
            return !zBooleanValue2;
        }
        C2B6.A03("isProductEnabled");
        try {
            if (this.A1O) {
                if (obj instanceof String) {
                    obj = CallerContext.A05(contextChain, (String) obj);
                }
                if (obj instanceof C140046gx) {
                    obj = CallerContext.A05(contextChain, "BloksImageComponent");
                }
                if (obj instanceof CallerContext) {
                    CallerContext callerContext2 = (CallerContext) obj;
                    String strA0G2 = callerContext2.A0G();
                    ContextChain contextChain3 = callerContext2.A01;
                    if (contextChain3 == null) {
                        if (contextChain != null) {
                        }
                        iIntValue = num.intValue();
                        if (iIntValue == 0 ? iIntValue != 1 ? this.A0q : this.A0p : this.A0o) {
                            Boolean boolA032 = A03(strA0G2, string, A04(num), A06(num), A05(num), A07(num));
                            if (boolA032 != null) {
                                zBooleanValue4 = boolA032.booleanValue();
                            } else {
                                Boolean boolA033 = A03(strA0G2, string, A08(num), A0A(num), A09(num), A0B(num));
                                if (boolA033 != null) {
                                    zBooleanValue3 = boolA033.booleanValue();
                                }
                            }
                        } else {
                            Boolean boolA022 = A02(strA0G2, string, A05(num), A07(num), A04(num), A06(num));
                            if (boolA022 != null) {
                                zBooleanValue4 = !boolA022.booleanValue();
                            } else {
                                Boolean boolA023 = A02(strA0G2, string, A09(num), A0B(num), A08(num), A0A(num));
                                if (boolA023 != null) {
                                    zBooleanValue = boolA023.booleanValue();
                                    if (!zBooleanValue) {
                                    }
                                }
                                zBooleanValue3 = true;
                            }
                        }
                    } else {
                        contextChain = contextChain3;
                    }
                    string = contextChain.toString();
                    if (string == null) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                    iIntValue = num.intValue();
                    if (iIntValue == 0 ? iIntValue != 1 ? this.A0q : this.A0p : this.A0o) {
                    }
                } else if (num == C0RG.A00) {
                    zBooleanValue3 = this.A1R;
                } else if (num == C0RG.A0C) {
                    zBooleanValue = this.A1Q;
                    if (!zBooleanValue) {
                        zBooleanValue3 = true;
                    }
                }
                return zBooleanValue3;
            }
            return zBooleanValue4;
        } finally {
            C2B6.A02();
        }
    }
}
