package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.7s4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167277s4 implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final FbUserSession A01;
    public final Integer A02;
    public final Iterable A03;

    public C167277s4(FbUserSession fbUserSession, Integer num, Iterable iterable) {
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(num, 3);
        this.A03 = iterable;
        this.A01 = fbUserSession;
        this.A02 = num;
        this.A00 = EnumC149266xR.A0I;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(final C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C1GB c1gbAfM;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list, 5);
        Iterable<InterfaceC22149AgZ> iterable = this.A03;
        if (AbstractC12100Xa.A0E(iterable) != 0) {
            ArrayList arrayList = new ArrayList();
            for (InterfaceC22149AgZ interfaceC22149AgZ : iterable) {
                FbUserSession fbUserSession = this.A01;
                if (interfaceC22149AgZ.BVM(fbUserSession, interfaceC21908AcS) && (c1gbAfM = interfaceC22149AgZ.AfM(fbUserSession, c1gb, c44101wk, c6ba, interfaceC21908AcS, list, i)) != null) {
                    arrayList.add(c1gbAfM);
                }
            }
            if (!arrayList.isEmpty()) {
                int i2 = 0;
                C26u c26uA01 = C26D.A01(c44101wk, null, 0);
                C28u c28u = C28u.CENTER;
                c26uA01.A2R(c28u);
                int size = arrayList.size() - 1;
                for (Object obj : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    c26uA01.A2P((C1GB) obj);
                    if (i2 < size) {
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                        anonymousClass273A01.A0a(16.0f);
                        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
                    }
                    i2 = i3;
                }
                final InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                boolean zA0A = C6EI.A0A(interfaceC164647mX);
                c26uA01.A1o(c28u);
                c26uA01.A1s(AnonymousClass277.START, zA0A ? 6.0f : 12.0f);
                c26uA01.A1s(AnonymousClass277.END, 12.0f);
                c26uA01.A0Z(0.0f);
                final C26T c26t = c26uA01.A00;
                if (this.A02.intValue() == 0) {
                    return new C1H4(c1gb, c26t, interfaceC164647mX) { // from class: X.9Mx
                        public final C1GB A00;
                        public final C1GB A01;
                        public final InterfaceC164647mX A02;

                        {
                            C18P.A1J(interfaceC164647mX, c26t);
                            this.A02 = interfaceC164647mX;
                            this.A00 = c1gb;
                            this.A01 = c26t;
                        }

                        @Override // p000X.C1H4
                        public C1GB render(C479229a c479229a) {
                            C24750yX.A0G(c479229a, 0);
                            C03R[] c03rArrA1Q = AbstractC165647oU.A1Q();
                            C2H4 c2h4A0V = AbstractC165627oS.A0V(c479229a.A06);
                            C28u c28u2 = C28u.CENTER;
                            boolean z = ((AbstractC187088rA) this.A02).A0F;
                            EnumC49622Gn enumC49622Gn = z ? EnumC49622Gn.FLEX_END : EnumC49622Gn.FLEX_START;
                            C41681s6 c41681s6 = c2h4A0V.A00;
                            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                            c2h4A0V2.A00(this.A01);
                            c2h4A0V2.A00(this.A00);
                            return new C2YA(C2H5.A0g(c41681s6, c2h4A0V2, null, null, c28u2, c28u2, enumC49622Gn, null, z), c03rArrA1Q, null);
                        }
                    };
                }
                final FbUserSession fbUserSession2 = this.A01;
                return new C1H4(fbUserSession2, c1gb, c26t, interfaceC164647mX) { // from class: X.84k
                    public final C1GB A00;
                    public final C1GB A01;
                    public final InterfaceC164647mX A02;
                    public final FbUserSession A03;

                    {
                        C18P.A1J(interfaceC164647mX, c26t);
                        this.A02 = interfaceC164647mX;
                        this.A01 = c1gb;
                        this.A00 = c26t;
                        this.A03 = fbUserSession2;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
                    @Override // p000X.C1H4
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C1GB render(C479229a c479229a) {
                        boolean z;
                        C29X c29x;
                        C24750yX.A0G(c479229a, 0);
                        InterfaceC164647mX interfaceC164647mX2 = this.A02;
                        if (interfaceC164647mX2 instanceof C6BT) {
                            z = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343488536455148L) ? false : true;
                        }
                        C03R[] c03rArr = {new C03R(C2Y9.A00(C53582a8.class), new C53582a8(195771409088126L))};
                        boolean z2 = ((AbstractC187088rA) interfaceC164647mX2).A0F;
                        C28u c28u2 = C28u.CENTER;
                        EnumC49622Gn enumC49622Gn = z2 ? EnumC49622Gn.FLEX_END : EnumC49622Gn.FLEX_START;
                        if (z) {
                            C29Y c29y = C29X.A02;
                            c29x = new C29X(null, new C61672qw(C0RG.A0N, 100.0f, 0));
                        } else {
                            c29x = null;
                        }
                        C41681s6 c41681s6 = c479229a.A06;
                        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
                        c2h4.A00(this.A01);
                        c2h4.A00(this.A00);
                        return new C2YA(C2H5.A0g(c41681s6, c2h4, c29x, null, null, c28u2, enumC49622Gn, null, z2), null, c03rArr);
                    }
                };
            }
        }
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c44101wk, null);
        anonymousClass273A012.A2P(c1gb);
        return anonymousClass273A012.A00;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
