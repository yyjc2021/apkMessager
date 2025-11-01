package p000X;

import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KdQ */
/* loaded from: classes8.dex */
public final class C43323KdQ extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2513$t;
    public int A00;
    public int A01;
    public int A02;
    public Object A03;
    public Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43323KdQ(MEmuDataRepository mEmuDataRepository, C41749Jmu c41749Jmu, List list, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2513$t = 1;
        this.A06 = list;
        this.A07 = mEmuDataRepository;
        this.A05 = c41749Jmu;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        switch (this.f2513$t) {
            case 0:
                int i = this.A00;
                Object obj2 = this.A07;
                int i2 = this.A01;
                C43323KdQ c43323KdQ = new C43323KdQ(this.A03, obj2, this.A05, this.A06, interfaceC09350Kg, i, i2, 0);
                c43323KdQ.A04 = obj;
                return c43323KdQ;
            case 1:
                C43323KdQ c43323KdQ2 = new C43323KdQ((MEmuDataRepository) this.A07, (C41749Jmu) this.A05, (List) this.A06, interfaceC09350Kg);
                c43323KdQ2.A03 = obj;
                return c43323KdQ2;
            default:
                return new C43323KdQ(this.A03, this.A07, this.A05, this.A06, interfaceC09350Kg, this.A00, this.A01, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43323KdQ) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x00b2, code lost:
    
        if ((r1 ^ r19) >= 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x00b9, code lost:
    
        if ((r1 / r7) == r23) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x00bb, code lost:
    
        r1 = p000X.AbstractC066207a.A05(new p000X.C21500rl(-4611686018427387903L, 4611686018427387903L), r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int size;
        int size2;
        Object obj2;
        Object obj3;
        long j;
        long j2;
        long j3;
        C40944JYz c40944JYz;
        Object objA00 = obj;
        switch (this.f2513$t) {
            case 0:
                C0AY c0ay = C0AY.A02;
                int i = this.A02;
                if (i != 0) {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                C4D0 c4d0 = (C4D0) this.A04;
                C066307b c066307b = new C066307b(0, 3);
                int i2 = this.A00;
                MEmuDataRepository mEmuDataRepository = (MEmuDataRepository) this.A07;
                int i3 = this.A01;
                List list = (List) this.A03;
                Object obj4 = this.A06;
                Object obj5 = this.A05;
                ArrayList arrayListA1R = AnonymousClass177.A1R(c066307b);
                Iterator it = c066307b.iterator();
                while (it.hasNext()) {
                    int iA03 = AbstractC22352AkD.A03(it);
                    String str = (String) mEmuDataRepository.A01.get(iA03 % i2);
                    C03G c03gA0x = AbstractC22352AkD.A0x();
                    if (i3 != 0) {
                        String str2 = ((C41749Jmu) list.get(iA03 % i3)).A02;
                        if (str2 == null) {
                            str2 = "";
                        }
                        c03gA0x.element = str2;
                    }
                    arrayListA1R.add(AbstractC22356AkH.A11(new C29050DmC(obj5, obj4, c03gA0x, mEmuDataRepository, str, null, 19), c4d0));
                }
                this.A02 = 1;
                if (AbstractC126935yV.A00(arrayListA1R, this) == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                int i4 = this.A02;
                if (i4 == 0) {
                    C0AX.A01(objA00);
                    InterfaceC89424Fb interfaceC89424Fb = (InterfaceC89424Fb) this.A03;
                    List list2 = (List) this.A06;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj6 : list2) {
                        String str3 = ((C41749Jmu) obj6).A02;
                        if (str3 != null && !AbstractC18130li.A0Q(str3)) {
                            arrayListA0t.add(obj6);
                        }
                    }
                    size = arrayListA0t.size();
                    MEmuDataRepository mEmuDataRepository2 = (MEmuDataRepository) this.A07;
                    size2 = mEmuDataRepository2.A01.size();
                    List listA06 = mEmuDataRepository2.A06();
                    mEmuDataRepository2.A02 = listA06;
                    this.A03 = interfaceC89424Fb;
                    this.A04 = arrayListA0t;
                    this.A00 = size;
                    this.A01 = size2;
                    this.A02 = 1;
                    Object objCuo = interfaceC89424Fb.Cuo(listA06, this);
                    obj3 = arrayListA0t;
                    obj2 = interfaceC89424Fb;
                    if (objCuo == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    size2 = this.A01;
                    size = this.A00;
                    Object obj7 = this.A04;
                    Object obj8 = this.A03;
                    C0AX.A01(objA00);
                    obj3 = obj7;
                    obj2 = obj8;
                }
                C43323KdQ c43323KdQ = new C43323KdQ(obj3, this.A07, obj2, this.A05, null, size2, size, 0);
                this.A03 = null;
                this.A04 = null;
                this.A02 = 2;
                if (AbstractC42831uN.A00(this, c43323KdQ) == c0ay2) {
                    return c0ay2;
                }
                return C0Es.A00;
            default:
                C0AY c0ay3 = C0AY.A02;
                int i5 = this.A02;
                if (i5 == 0) {
                    C0AX.A01(objA00);
                    long jA02 = AbstractC065506r.A02(C06q.A08, this.A00);
                    int i6 = this.A01 - 1;
                    if (!C065606s.A0B(jA02)) {
                        if (i6 != 0) {
                            long j4 = jA02 >> 1;
                            long j5 = i6;
                            long j6 = j5 * j4;
                            if (!((((int) jA02) & 1) == 0)) {
                                break;
                            } else {
                                if (-2147483647L > j4 || j4 >= 2147483648L) {
                                    if (j6 / j5 != j4) {
                                        long j7 = j4 / 1000000;
                                        long j8 = j5 * j7;
                                        j6 = (((j4 - (j7 * 1000000)) * j5) / 1000000) + j8;
                                        if (j8 / j5 == j7) {
                                            break;
                                        }
                                        jA02 = Long.signum(j4) * Integer.signum(i6) > 0 ? C065606s.A01 : C065606s.A02;
                                    } else if (-4611686018426999999L > j6 || j6 >= 4611686018427000000L) {
                                        long jA05 = j6 / 1000000;
                                        j = jA05 << 1;
                                        j2 = 1;
                                        j3 = j + j2;
                                        jA02 = j3;
                                    }
                                }
                                j3 = j6 << 1;
                                jA02 = j3;
                            }
                        } else {
                            jA02 = 0;
                        }
                        this.A02 = 1;
                        if (AbstractC43451vZ.A02(this, jA02) == c0ay3) {
                        }
                    } else {
                        if (i6 == 0) {
                            throw AnonymousClass001.A0L("Multiplying infinite duration by zero yields an undefined result.");
                        }
                        if (i6 <= 0) {
                            j = (-(jA02 >> 1)) << 1;
                            j2 = ((int) jA02) & 1;
                            j3 = j + j2;
                            jA02 = j3;
                        }
                        this.A02 = 1;
                        if (AbstractC43451vZ.A02(this, jA02) == c0ay3) {
                            return c0ay3;
                        }
                    }
                } else {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            Object obj9 = this.A04;
                            C0AX.A01(objA00);
                            return obj9;
                        }
                        C0AX.A01(objA00);
                        JA0 ja0 = (JA0) objA00;
                        ((C40944JYz) this.A03).A00(AbstractC10760Rg.A0V("paid_ping_number_", this.A01));
                        c40944JYz = (C40944JYz) this.A03;
                        int i7 = ja0.A00;
                        String str4 = ja0.A01;
                        synchronized (c40944JYz) {
                            AbstractC22356AkH.A1V(Integer.valueOf(i7), str4, c40944JYz.A02);
                        }
                        if (!C42036JuI.A0C((EnumC680438g) this.A05, ja0)) {
                            return ja0;
                        }
                        InterfaceC89424Fb interfaceC89424Fb2 = (InterfaceC89424Fb) this.A06;
                        this.A04 = ja0;
                        this.A02 = 3;
                        return interfaceC89424Fb2.Cuo(ja0, this) == c0ay3 ? c0ay3 : ja0;
                    }
                    C0AX.A01(objA00);
                }
                ((C40944JYz) this.A03).A01(AbstractC10760Rg.A0V("paid_ping_number_", this.A01));
                C3LP c3lp = ((C42036JuI) this.A07).A01;
                EnumC680438g enumC680438g = (EnumC680438g) this.A05;
                String strA01 = c3lp.A01(enumC680438g);
                C24750yX.A0G(enumC680438g, 0);
                EnumC680438g enumC680438g2 = EnumC680438g.A04;
                C18P.A0K();
                N35 n35 = new N35(strA01, C18N.A08(C1CO.A03(), enumC680438g == enumC680438g2 ? 72624675750414009L : 72624675750282935L), "ZBD-T-paid");
                this.A02 = 2;
                objA00 = N6U.A00(this, n35);
                if (objA00 == c0ay3) {
                    return c0ay3;
                }
                JA0 ja02 = (JA0) objA00;
                ((C40944JYz) this.A03).A00(AbstractC10760Rg.A0V("paid_ping_number_", this.A01));
                c40944JYz = (C40944JYz) this.A03;
                int i72 = ja02.A00;
                String str42 = ja02.A01;
                synchronized (c40944JYz) {
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43323KdQ(Object obj, Object obj2, Object obj3, Object obj4, InterfaceC09350Kg interfaceC09350Kg, int i, int i2, int i3) {
        super(2, interfaceC09350Kg);
        this.f2513$t = i3;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = obj;
        this.A07 = obj2;
        this.A05 = obj3;
        this.A06 = obj4;
    }
}
