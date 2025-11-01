package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IPy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38557IPy extends C1H4 {
    public final AnonymousClass473 A00;
    public final InterfaceC44493Kxa A01;
    public final InterfaceC44640Kzz A02;
    public final AbstractC189058vW A03;
    public final C41780JnQ A04;
    public final C40977Ja7 A05;
    public final boolean A06;

    @NeverInline
    public C38557IPy(AnonymousClass473 anonymousClass473, InterfaceC44493Kxa interfaceC44493Kxa, InterfaceC44640Kzz interfaceC44640Kzz, AbstractC189058vW abstractC189058vW, C41780JnQ c41780JnQ, C40977Ja7 c40977Ja7, boolean z) {
        AbstractC93764aE.A0k(1, c40977Ja7, c41780JnQ, anonymousClass473);
        this.A05 = c40977Ja7;
        this.A01 = interfaceC44493Kxa;
        this.A04 = c41780JnQ;
        this.A00 = anonymousClass473;
        this.A03 = abstractC189058vW;
        this.A02 = interfaceC44640Kzz;
        this.A06 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0210  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        Iterator it;
        Iterator it2;
        C24750yX.A0G(c479229a, 0);
        AnonymousClass473 anonymousClass473 = this.A00;
        C41691Jls c41691Jls = (C41691Jls) C2J4.A00(c479229a, C43751KkZ.A00(c479229a, this, 28), new Object[]{anonymousClass473, this.A01, this.A03, this.A02, null});
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C36646Hav.A00(this, c479229a, 26));
        C40977Ja7 c40977Ja7 = this.A05;
        C2JI.A00(c479229a, new C43749KkX(this, 7), new Object[]{c40977Ja7.A00});
        boolean z2 = this.A06;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(null, num, 0.0f, 1), C0RG.A1G, function1A01, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List list = c40977Ja7.A03;
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC42038JuL.A06(c2h4A0V, EnumC40030Iyu.A11)), 0, AbstractC42038JuL.A06(c2h4A0V, EnumC40030Iyu.A12)), num, 0.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Iterator it3 = list.iterator();
        int i = 0;
        while (true) {
            if (!it3.hasNext()) {
                i = -1;
                break;
            }
            if (C41901JrM.A00(it3) instanceof C42860KOi) {
                break;
            }
            i++;
        }
        Iterator it4 = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it4.hasNext()) {
                AbstractC22354AkF.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
                if (z2) {
                    List list2 = c40977Ja7.A02;
                    if (list2 == null || ((list2 instanceof Collection) && list2.isEmpty())) {
                        z = list instanceof Collection;
                        if (z || !list.isEmpty()) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (C41901JrM.A00(it) instanceof C42866KOo) {
                                    break;
                                }
                            }
                            if (list2 != null && (!(list2 instanceof Collection) || !list2.isEmpty())) {
                                Iterator it5 = list2.iterator();
                                while (it5.hasNext()) {
                                    if (C41901JrM.A00(it5) instanceof C159947ed) {
                                        break;
                                    }
                                }
                                if (!z) {
                                    it2 = list.iterator();
                                    while (it2.hasNext()) {
                                    }
                                    if (!z) {
                                    }
                                }
                            } else if (!z || !list.isEmpty()) {
                                it2 = list.iterator();
                                while (it2.hasNext()) {
                                    if (C41901JrM.A00(it2) instanceof KOT) {
                                        break;
                                    }
                                }
                                if (!z) {
                                    if (!list.isEmpty()) {
                                        Iterator it6 = list.iterator();
                                        while (it6.hasNext() && !(C41901JrM.A00(it6) instanceof C159957ee)) {
                                        }
                                    }
                                }
                            }
                        } else if (list2 != null) {
                            if (!z) {
                            }
                        }
                    } else {
                        Iterator it7 = list2.iterator();
                        while (it7.hasNext()) {
                            if (C41901JrM.A00(it7) instanceof C42866KOo) {
                                break;
                            }
                        }
                        z = list instanceof Collection;
                        if (z) {
                            it = list.iterator();
                            while (it.hasNext()) {
                            }
                            if (list2 != null) {
                            }
                        }
                    }
                }
                List list3 = c40977Ja7.A02;
                if (list3 != null) {
                    int iA05 = AnonymousClass001.A05(list);
                    Iterator it8 = list3.iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it8.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        if (C41901JrM.A00(it8) instanceof C42860KOi) {
                            break;
                        }
                        i3++;
                    }
                    int i4 = 0;
                    for (Object obj : list3) {
                        int i5 = i4 + 1;
                        if (i4 >= 0) {
                            c2h4A0V.A00(c41691Jls.A01(C41681s6.A00(c41681s62), ((C41901JrM) obj).A00, null, iA05 + i4, AnonymousClass001.A1P(i4, AbstractC22353AkE.A05(list3, 1)), AnonymousClass001.A1P(i4, i3), z2));
                            i4 = i5;
                        }
                    }
                }
                return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
            }
            Object next = it4.next();
            int i6 = i2 + 1;
            if (i2 < 0) {
                break;
            }
            C41901JrM c41901JrM = (C41901JrM) next;
            AnonymousClass271 anonymousClass271A0J = null;
            if (C18N.A1X(C1CO.A0B(anonymousClass473, 0), 36325351626266919L)) {
                String str = C18N.A1X(C1CO.A0B(anonymousClass473, 0), 36325351626070308L) ? "[T]" : null;
                if (str == null) {
                    str = "";
                }
                String strA0k = AbstractC10760Rg.A0k("[UR]", str, C18N.A1X(C1CO.A0B(anonymousClass473, 0), 36325351626135845L) ? "[M]" : "");
                C2GD c2gd = C2GD.ABSOLUTE;
                Integer num2 = C0RG.A0Y;
                C29X c29xA012 = C61692qy.A01(null, num2, c2gd, 1);
                long jA0B = AbstractC165627oS.A0B();
                C29X c29xA0Q = AbstractC165637oT.A0Q(AbstractC120875mq.A00(C61682qx.A00(C61682qx.A00(c29xA012, C0RG.A0N, 1, jA0B), num2, 1, jA0B), 0.5f), C0RG.A00, AbstractC42038JuL.A03(c2h4A0V2, EnumC40033Iyx.A3J, null), 2);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                anonymousClass271A0J = AbstractC165617oR.A0J(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0i, C39687ItF.A00, strA0k, null, null, null, 0, 0, false), c41681s63, AbstractC165627oS.A0V(c41681s63), c29xA0Q);
            }
            c2h4A0V2.A00(anonymousClass271A0J);
            c2h4A0V2.A00(c41691Jls.A01(AbstractC22353AkE.A09(c2h4A0V2), c41901JrM.A00, null, i2, AnonymousClass001.A1P(i2, AbstractC22353AkE.A05(list, 1)), AnonymousClass001.A1P(i2, i), z2));
            i2 = i6;
        }
        AbstractC16250gj.A1L();
        throw C0RU.createAndThrow();
    }
}
