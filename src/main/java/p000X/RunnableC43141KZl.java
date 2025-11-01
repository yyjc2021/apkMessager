package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.KZl */
/* loaded from: classes8.dex */
public final class RunnableC43141KZl implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarComponentSpec$onCreateLayout$$inlined$traceRender$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C41681s6 A03;
    public final /* synthetic */ C40916JXt A04;
    public final /* synthetic */ C03G A05;
    public final /* synthetic */ boolean A06;

    public RunnableC43141KZl(FbUserSession fbUserSession, C41797Jnk c41797Jnk, C41681s6 c41681s6, C40916JXt c40916JXt, C03G c03g, int i, boolean z) {
        this.A02 = c41797Jnk;
        this.A05 = c03g;
        this.A03 = c41681s6;
        this.A04 = c40916JXt;
        this.A00 = i;
        this.A01 = fbUserSession;
        this.A06 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x03f1: IGET (r0 I:X.Jnk) = (r2 I:X.KZl) X.KZl.A02 X.Jnk, block:B:289:0x03f1 */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0115 A[Catch: all -> 0x03f0, TryCatch #0 {all -> 0x03f0, blocks: (B:154:0x0000, B:156:0x0028, B:158:0x0038, B:175:0x006b, B:178:0x0071, B:179:0x0079, B:181:0x007f, B:182:0x009f, B:192:0x00f3, B:194:0x00fe, B:196:0x0104, B:200:0x010e, B:202:0x0112, B:211:0x012b, B:213:0x0131, B:286:0x03e6, B:207:0x011d, B:208:0x0121, B:210:0x0127, B:203:0x0115, B:204:0x0118, B:183:0x00a7, B:184:0x00af, B:186:0x00b5, B:188:0x00bd, B:189:0x00c4, B:190:0x00c5, B:191:0x00ea, B:161:0x003f, B:162:0x0043, B:164:0x0049, B:214:0x0143, B:216:0x0161, B:218:0x0165, B:221:0x0174, B:223:0x0181, B:226:0x0187, B:235:0x01a1, B:246:0x01c2, B:248:0x01ca, B:249:0x01cc, B:251:0x0201, B:253:0x0216, B:254:0x0219, B:255:0x0231, B:256:0x0233, B:274:0x0297, B:259:0x0278, B:261:0x027e, B:244:0x01bb, B:245:0x01be, B:285:0x03a3, B:275:0x02a7, B:277:0x02b9, B:278:0x02c0, B:283:0x0373, B:284:0x03a0, B:282:0x035b), top: B:291:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x011d A[Catch: all -> 0x03f0, TryCatch #0 {all -> 0x03f0, blocks: (B:154:0x0000, B:156:0x0028, B:158:0x0038, B:175:0x006b, B:178:0x0071, B:179:0x0079, B:181:0x007f, B:182:0x009f, B:192:0x00f3, B:194:0x00fe, B:196:0x0104, B:200:0x010e, B:202:0x0112, B:211:0x012b, B:213:0x0131, B:286:0x03e6, B:207:0x011d, B:208:0x0121, B:210:0x0127, B:203:0x0115, B:204:0x0118, B:183:0x00a7, B:184:0x00af, B:186:0x00b5, B:188:0x00bd, B:189:0x00c4, B:190:0x00c5, B:191:0x00ea, B:161:0x003f, B:162:0x0043, B:164:0x0049, B:214:0x0143, B:216:0x0161, B:218:0x0165, B:221:0x0174, B:223:0x0181, B:226:0x0187, B:235:0x01a1, B:246:0x01c2, B:248:0x01ca, B:249:0x01cc, B:251:0x0201, B:253:0x0216, B:254:0x0219, B:255:0x0231, B:256:0x0233, B:274:0x0297, B:259:0x0278, B:261:0x027e, B:244:0x01bb, B:245:0x01be, B:285:0x03a3, B:275:0x02a7, B:277:0x02b9, B:278:0x02c0, B:283:0x0373, B:284:0x03a0, B:282:0x035b), top: B:291:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0127 A[Catch: all -> 0x03f0, LOOP:1: B:208:0x0121->B:210:0x0127, LOOP_END, TryCatch #0 {all -> 0x03f0, blocks: (B:154:0x0000, B:156:0x0028, B:158:0x0038, B:175:0x006b, B:178:0x0071, B:179:0x0079, B:181:0x007f, B:182:0x009f, B:192:0x00f3, B:194:0x00fe, B:196:0x0104, B:200:0x010e, B:202:0x0112, B:211:0x012b, B:213:0x0131, B:286:0x03e6, B:207:0x011d, B:208:0x0121, B:210:0x0127, B:203:0x0115, B:204:0x0118, B:183:0x00a7, B:184:0x00af, B:186:0x00b5, B:188:0x00bd, B:189:0x00c4, B:190:0x00c5, B:191:0x00ea, B:161:0x003f, B:162:0x0043, B:164:0x0049, B:214:0x0143, B:216:0x0161, B:218:0x0165, B:221:0x0174, B:223:0x0181, B:226:0x0187, B:235:0x01a1, B:246:0x01c2, B:248:0x01ca, B:249:0x01cc, B:251:0x0201, B:253:0x0216, B:254:0x0219, B:255:0x0231, B:256:0x0233, B:274:0x0297, B:259:0x0278, B:261:0x027e, B:244:0x01bb, B:245:0x01be, B:285:0x03a3, B:275:0x02a7, B:277:0x02b9, B:278:0x02c0, B:283:0x0373, B:284:0x03a0, B:282:0x035b), top: B:291:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0295  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.KZl] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? r2;
        boolean z;
        boolean z2;
        C40158J2x c40158J2x;
        C26T c26t;
        boolean z3;
        C37933I1d c37933I1d;
        Integer num;
        Iterator<E> it;
        Integer numA00;
        try {
            C41797Jnk c41797Jnk = this.A02;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "FDSSubNavigationBarComponent");
            c41797Jnk.A00();
            C03G c03g = this.A05;
            if (C18N.A1X(C41868Jqo.A00(), 72339167812976899L)) {
                C41681s6 c41681s6 = this.A03;
                C40916JXt c40916JXt = this.A04;
                int i2 = this.A00;
                ImmutableList immutableList = c40916JXt.A00;
                C24750yX.A0C(immutableList);
                boolean z4 = immutableList instanceof Collection;
                int i3 = 0;
                if (!z4 || !immutableList.isEmpty()) {
                    Iterator<E> it2 = immutableList.iterator();
                    while (it2.hasNext()) {
                        Integer numA002 = ((C40952JZh) it2.next()).A00();
                        C24750yX.A0C(numA002);
                        int iIntValue = numA002.intValue();
                        if (iIntValue == 2 || iIntValue == 5 || iIntValue == 7 || iIntValue == 9) {
                            z3 = true;
                            break;
                        }
                    }
                }
                z3 = false;
                if (c40916JXt.A01 || z3) {
                    ArrayList arrayListA1S = AnonymousClass177.A1S(immutableList);
                    Iterator<E> it3 = immutableList.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        C40952JZh c40952JZh = (C40952JZh) next;
                        C24750yX.A0F(c40952JZh);
                        String str = c40952JZh.A03;
                        C24750yX.A0C(str);
                        C22563Ani c22563Ani = new C22563Ani(i3, 3, c40952JZh, c41681s6);
                        String str2 = c40952JZh.A02;
                        C38283IEs c38283IEs = new C38283IEs();
                        c38283IEs.A01 = str;
                        c38283IEs.A02 = c22563Ani;
                        c38283IEs.A00 = str2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA1S.add(c38283IEs);
                        i3 = i4;
                    }
                    C37933I1d c37933I1d2 = new C37933I1d();
                    c37933I1d2.A01 = arrayListA1S;
                    c37933I1d2.A00 = i2;
                    c37933I1d = c37933I1d2;
                } else {
                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableList);
                    Iterator<E> it4 = immutableList.iterator();
                    while (it4.hasNext()) {
                        C40952JZh c40952JZh2 = (C40952JZh) it4.next();
                        C24750yX.A0F(c40952JZh2);
                        String str3 = c40952JZh2.A03;
                        C24750yX.A0C(str3);
                        arrayListA1S2.add(new C23956BSt(str3, c40952JZh2.A02, new HV6(c40952JZh2, 19)));
                    }
                    C37932I1c c37932I1c = new C37932I1c();
                    c37932I1c.A00 = arrayListA1S2;
                    c37933I1d = c37932I1c;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C40952JZh c40952JZh3 = (C40952JZh) AbstractC12100Xa.A0V(immutableList);
                if (c40952JZh3 == null || (numA00 = c40952JZh3.A00()) == null) {
                    num = C0RG.A00;
                    if (z4 || !immutableList.isEmpty()) {
                        it = immutableList.iterator();
                        while (it.hasNext()) {
                            it.next();
                        }
                    }
                    C24750yX.A0G(num, 2);
                    C38569IQk c38569IQk = new C38569IQk();
                    c38569IQk.A00 = c37933I1d;
                    c38569IQk.A01 = num;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c26t = c38569IQk;
                } else {
                    int iIntValue2 = numA00.intValue();
                    if (iIntValue2 == 5) {
                        num = C0RG.A01;
                        if (z4) {
                            it = immutableList.iterator();
                            while (it.hasNext()) {
                            }
                            C24750yX.A0G(num, 2);
                            C38569IQk c38569IQk2 = new C38569IQk();
                            c38569IQk2.A00 = c37933I1d;
                            c38569IQk2.A01 = num;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c26t = c38569IQk2;
                        }
                    } else {
                        if (iIntValue2 != 7) {
                            switch (iIntValue2) {
                                case 4:
                                case 10:
                                    break;
                                case 5:
                                case 7:
                                case 8:
                                case 9:
                                default:
                                    num = C0RG.A00;
                                    break;
                                case 6:
                                case 11:
                                    break;
                            }
                            if (z4) {
                            }
                        }
                        num = C0RG.A0C;
                        if (z4) {
                        }
                    }
                }
            } else {
                C40916JXt c40916JXt2 = this.A04;
                ImmutableList immutableList2 = c40916JXt2.A00;
                C24750yX.A0C(immutableList2);
                int iNextInt = C38697IVm.A07.nextInt();
                boolean zA1X = C18N.A1X(C1CO.A03(), 72341839269732104L);
                if (this.A06 || c40916JXt2.A02) {
                    C41681s6 c41681s62 = this.A03;
                    float fA01 = AbstractC41930Jrv.A01(EnumC40031Iyv.A1W, c41681s62);
                    float fA012 = AbstractC41930Jrv.A01(EnumC40031Iyv.A1d, c41681s62);
                    HV6 hv6 = c40916JXt2.A01 ? new HV6(c41681s62, 20) : null;
                    C26u c26uA00 = C26D.A00(c41681s62);
                    AbstractC36440HSv.A14(c26uA00, c41681s62);
                    c26uA00.A11(fA012);
                    C2Sd c2SdA05 = C2SV.A05(c41681s62);
                    C2SV c2sv = c2SdA05.A01;
                    c2sv.A0b = false;
                    c2sv.A0c = false;
                    C41731sB c41731sB = ((AbstractC88894Cm) c2SdA05).A02;
                    c2sv.A01 = c41731sB.A05(C01882._name_removed__res_0x7f19000d);
                    AbstractC22352AkD.A1I(c41681s62);
                    IXN ixn = new IXN();
                    ixn.A01 = immutableList2;
                    ixn.A00 = this.A00;
                    ixn.A02 = hv6;
                    c2SdA05.A2W(ixn);
                    c2SdA05.A2X(null);
                    C2SW c2sw = new C2SW();
                    c2sw.A01 = 0;
                    c2sw.A08 = false;
                    c2sw.A02 = Integer.MIN_VALUE;
                    c2SdA05.A2Y(c2sw.ACS());
                    Context context = c41681s62.A0C;
                    float fA09 = AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f190015);
                    C24750yX.A0C(Resources.getSystem());
                    c2SdA05.A0a(AbstractC81593qX.A05(r0, fA09));
                    c2sv.A06 = c41731sB.A01(fA01);
                    c2sv.A02 = c41731sB.A01(fA01);
                    c2sv.A0W = false;
                    c2SdA05.A2a(true);
                    c26uA00.A2P(c2SdA05.A2N());
                    c26uA00.A2V();
                    c26uA00.A1l(c41681s62.A0G(C38697IVm.class, "FDSSubNavigationBarComponent", new Object[]{Integer.valueOf(iNextInt)}, 2056175642));
                    if (zA1X) {
                        float fA092 = AbstractC36437HSs.A09(context, 2132344832);
                        C24750yX.A0C(Resources.getSystem());
                        c26uA00.A0y(AbstractC81593qX.A05(r0, fA092));
                        float fA093 = AbstractC36437HSs.A09(context, 2132344837);
                        C24750yX.A0C(Resources.getSystem());
                        c26uA00.A0x(AbstractC81593qX.A05(r0, fA093));
                    } else {
                        float fA094 = AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f190027);
                        C24750yX.A0C(Resources.getSystem());
                        c26uA00.A0a(AbstractC81593qX.A05(r0, fA094));
                    }
                    c26t = c26uA00.A00;
                } else {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    int size = immutableList2.size();
                    int i5 = 0;
                    int i6 = 0;
                    while (i5 < size) {
                        C40952JZh c40952JZh4 = (C40952JZh) immutableList2.get(i5);
                        EnumC39919Ix2 enumC39919Ix2 = EnumC39919Ix2.A04;
                        if (c40916JXt2.A01) {
                            z = i5 == this.A00;
                        }
                        Integer numA003 = c40952JZh4.A00();
                        C24750yX.A0C(numA003);
                        int iIntValue3 = numA003.intValue();
                        if (iIntValue3 == 2 || iIntValue3 == 5 || iIntValue3 == 7 || iIntValue3 == 9 || z) {
                            z2 = true;
                            enumC39919Ix2 = EnumC39919Ix2.A03;
                        } else {
                            z2 = false;
                            Integer numA004 = c40952JZh4.A00();
                            C24750yX.A0C(numA004);
                            int iIntValue4 = numA004.intValue();
                            if (iIntValue4 == 3 || iIntValue4 == 8 || iIntValue4 == 4 || iIntValue4 == 6) {
                                enumC39919Ix2 = EnumC39919Ix2.A02;
                            } else if (c40952JZh4.A00() == C0RG.A01) {
                                enumC39919Ix2 = EnumC39919Ix2.A05;
                            }
                        }
                        EnumC39947IxU enumC39947IxUA05 = C38685IVa.A05(c40952JZh4);
                        C41681s6 c41681s63 = this.A03;
                        I0Z i0z = new I0Z(c41681s63);
                        ((AbstractC37920I0q) i0z).A00 = enumC39919Ix2;
                        ((AbstractC37920I0q) i0z).A01 = EnumC39913Iww.A02;
                        Integer numValueOf = Integer.valueOf(i6);
                        Integer numValueOf2 = Integer.valueOf(iNextInt);
                        ((AbstractC37920I0q) i0z).A03 = c41681s63.A0G(C38697IVm.class, "FDSSubNavigationBarComponent", new Object[]{c40952JZh4, numValueOf, numValueOf2}, -2018042908);
                        ((AbstractC37920I0q) i0z).A04 = c40952JZh4.A03;
                        JWP jwpA00 = JCT.A00(c41681s63, null);
                        if (jwpA00 != null) {
                            i0z.A00 = C0RG.A00;
                            C41681s6 c41681s64 = ((AbstractC37931I1b) i0z).A04;
                            C24750yX.A0G(c41681s64, 0);
                            I1R i1r = new I1R(c41681s64);
                            ((I13) i1r).A01 = jwpA00;
                            if (((I13) i1r).A03 == null) {
                                i1r.A0r();
                            }
                            i1r.A0q();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            i1r.A0t(EnumC40079Izt.SIZE_16);
                            c40158J2x = new C40158J2x();
                            c40158J2x.A01 = i1r;
                            c40158J2x.A00 = 6;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            if (i0z.A00 == C0RG.A00) {
                                c40158J2x = null;
                                i0z.A00 = null;
                            }
                            i0z.A0k(c40952JZh4.A02);
                            AbstractC37931I1b.A02(i0z).A1l(c41681s63.A0G(C38697IVm.class, "FDSSubNavigationBarComponent", new Object[]{c40952JZh4, Integer.valueOf(i6), numValueOf2}, -2140388826));
                            AbstractC37931I1b.A02(i0z).A1k(c41681s63.A0G(C38697IVm.class, "FDSSubNavigationBarComponent", new Object[]{c40952JZh4, Integer.valueOf(i6), numValueOf2}, 1455277189));
                            ((AbstractC37920I0q) i0z).A00 = enumC39919Ix2;
                            ((AbstractC37931I1b) i0z).A01 = c40952JZh4.A04;
                            i0z.A0l(c40952JZh4.A01);
                            int iA03 = AbstractC22359AkK.A03(enumC39947IxUA05);
                            i0z.A0m((iA03 != 3 || iA03 == 4 || iA03 == 5 || iA03 == 6 || iA03 == 7 || iA03 == 8) ? "android.widget.TabWidget" : "android.widget.Button");
                            ((AbstractC37920I0q) i0z).A05 = z2;
                            arrayListA0t.add(i0z);
                            i6++;
                            i5++;
                        }
                        ((AbstractC37920I0q) i0z).A02 = c40158J2x;
                        i0z.A0k(c40952JZh4.A02);
                        AbstractC37931I1b.A02(i0z).A1l(c41681s63.A0G(C38697IVm.class, "FDSSubNavigationBarComponent", new Object[]{c40952JZh4, Integer.valueOf(i6), numValueOf2}, -2140388826));
                        AbstractC37931I1b.A02(i0z).A1k(c41681s63.A0G(C38697IVm.class, "FDSSubNavigationBarComponent", new Object[]{c40952JZh4, Integer.valueOf(i6), numValueOf2}, 1455277189));
                        ((AbstractC37920I0q) i0z).A00 = enumC39919Ix2;
                        ((AbstractC37931I1b) i0z).A01 = c40952JZh4.A04;
                        i0z.A0l(c40952JZh4.A01);
                        int iA032 = AbstractC22359AkK.A03(enumC39947IxUA05);
                        i0z.A0m((iA032 != 3 || iA032 == 4 || iA032 == 5 || iA032 == 6 || iA032 == 7 || iA032 == 8) ? "android.widget.TabWidget" : "android.widget.Button");
                        ((AbstractC37920I0q) i0z).A05 = z2;
                        arrayListA0t.add(i0z);
                        i6++;
                        i5++;
                    }
                    C41681s6 c41681s65 = this.A03;
                    C26u c26uA002 = C26D.A00(c41681s65);
                    AbstractC36440HSv.A14(c26uA002, c41681s65);
                    C37915I0i c37915I0i = new C37915I0i(c41681s65);
                    c37915I0i.A01 = C0RG.A01;
                    c37915I0i.A00 = ImmutableList.copyOf((Collection) arrayListA0t);
                    Integer num2 = C0RG.A00;
                    C24750yX.A0G(num2, 0);
                    c37915I0i.A01 = num2;
                    AbstractC42040JuP.A0B(C38697IVm.A05, c37915I0i, c26uA002);
                    c26uA002.A2V();
                    c26uA002.A1l(c41681s65.A0G(C38697IVm.class, "FDSSubNavigationBarComponent", new Object[]{Integer.valueOf(iNextInt)}, 2056175642));
                    c26uA002.A1S(C38697IVm.A06);
                    c26t = c26uA002.A00;
                }
            }
            c03g.element = c26t;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(r2.A02);
            throw th;
        }
    }
}
