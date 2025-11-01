package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kko, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43766Kko extends C0RQ implements C08Z {
    public static final C43766Kko A00 = new C43766Kko();

    public C43766Kko() {
        super(13);
    }

    @Override // p000X.C08Z
    public /* bridge */ /* synthetic */ Object BUd(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13) {
        EnumC39786Iut enumC39786Iut = (EnumC39786Iut) obj;
        EnumC39786Iut enumC39786Iut2 = (EnumC39786Iut) obj2;
        boolean zA1U = AnonymousClass001.A1U(obj6);
        boolean zA1U2 = AnonymousClass001.A1U(obj7);
        boolean zA1U3 = AnonymousClass001.A1U(obj8);
        List list = (List) obj9;
        List list2 = (List) obj10;
        List list3 = (List) obj11;
        List list4 = (List) obj12;
        boolean zA1U4 = AnonymousClass001.A1U(obj13);
        C24750yX.A0I(enumC39786Iut, enumC39786Iut2);
        AbstractC165637oT.A1O(list, list2);
        AbstractC165617oR.A1V(list3, 10, list4);
        C38282IEr c38282IEr = new C38282IEr();
        c38282IEr.A03 = enumC39786Iut;
        c38282IEr.A04 = enumC39786Iut2;
        c38282IEr.A00 = (BTQ) obj3;
        c38282IEr.A01 = (BTQ) obj4;
        c38282IEr.A02 = (BTQ) obj5;
        c38282IEr.A09 = zA1U;
        c38282IEr.A0A = zA1U2;
        c38282IEr.A0B = zA1U3;
        c38282IEr.A07 = list;
        c38282IEr.A08 = list2;
        c38282IEr.A05 = list3;
        c38282IEr.A06 = list4;
        c38282IEr.A0C = zA1U4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38282IEr;
    }
}
