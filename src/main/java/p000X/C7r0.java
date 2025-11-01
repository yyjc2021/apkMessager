package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.7r0, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C7r0 {
    public static final void A00(C140626hx c140626hx, final boolean z) {
        final AnonymousClass713 anonymousClass713 = (AnonymousClass713) AbstractC272018e.A05(68602);
        final C166897r1 c166897r1 = new C166897r1();
        final FbUserSession fbUserSessionAo4 = c140626hx.Ao4();
        ThreadKey threadKeyBIw = c140626hx.BIw();
        final InterfaceC22047Aej interfaceC22047Aej = (InterfaceC22047Aej) ((threadKeyBIw.A18() || threadKeyBIw.A17()) ? new C21382AKi(c140626hx.AZ5()) : C273318u.A05(c140626hx.AZ5(), 67094));
        final boolean zA1F = threadKeyBIw.A1F();
        final InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
        final C1509370m c1509370m = new C1509370m(2132344848);
        final C165847oo c165847oo = C165847oo.A00;
        InterfaceC165467o1 interfaceC165467o1 = new InterfaceC165467o1(fbUserSessionAo4, c1509370m, c165847oo, c166897r1, interfaceC22047Aej, anonymousClass713, interfaceC22348Ak9Af7, zA1F, z) { // from class: X.7r3
            public final FbUserSession A00;
            public final InterfaceC22037AeZ A01;
            public final InterfaceC22037AeZ A02;
            public final InterfaceC22037AeZ A03;
            public final InterfaceC21901AcL A04;
            public final InterfaceC44631Kzp A05;
            public final InterfaceC22133AgJ A06;
            public final InterfaceC22047Aej A07;
            public final AnonymousClass713 A08;
            public final InterfaceC22290AjA A09;
            public final boolean A0A;
            public final boolean A0B;

            {
                C1509370m c1509370m2 = new C1509370m(C01882._name_removed__res_0x7f190120);
                C1509370m c1509370m3 = new C1509370m(2132344832);
                C24750yX.A0G(fbUserSessionAo4, 1);
                C24750yX.A0G(interfaceC22047Aej, 3);
                C24750yX.A0G(anonymousClass713, 4);
                C24750yX.A0G(interfaceC22348Ak9Af7, 8);
                this.A00 = fbUserSessionAo4;
                this.A06 = c166897r1;
                this.A07 = interfaceC22047Aej;
                this.A08 = anonymousClass713;
                this.A0B = zA1F;
                this.A0A = z;
                this.A09 = interfaceC22348Ak9Af7;
                this.A01 = c1509370m;
                this.A02 = c1509370m2;
                this.A03 = c1509370m3;
                this.A04 = EnumC149266xR.A11;
                this.A05 = c165847oo;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
            @Override // p000X.InterfaceC165467o1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
                C26u c26uA01;
                C81O c81o;
                boolean z2;
                C24750yX.A0G(c44101wk, 0);
                C24750yX.A0G(c1gb, 2);
                C24750yX.A0G(interfaceC21908AcS, 3);
                if (!this.A05.BZY(interfaceC21908AcS, i)) {
                    return c1gb;
                }
                C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
                InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
                this.A08.A03(interfaceC164647mX);
                boolean z3 = true;
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                boolean z4 = abstractC187088rA.A0F;
                if ((z4 || !this.A0B) && !C6E4.A00(interfaceC164647mX) && this.A06.BWl(interfaceC164647mX)) {
                    if (!c131016Ek.A01.A04) {
                        C186258ph c186258ph = (C186258ph) interfaceC164647mX.B09(C131026El.A00);
                        String str = abstractC187088rA.A0A;
                        int iHashCode = str != null ? str.hashCode() : 0;
                        C2ZY c2zy = abstractC187088rA.A04;
                        if (c2zy == C2ZY.A04) {
                            AbstractC142176kw.A01(this.A00, Integer.valueOf(iHashCode));
                        }
                        int iOrdinal = c2zy.ordinal();
                        if (iOrdinal != 1) {
                            if (iOrdinal == 2 || iOrdinal == 3) {
                                if (c186258ph != null) {
                                    z2 = c186258ph.A01;
                                    if (!z2) {
                                    }
                                }
                                z3 = false;
                            }
                            c81o = null;
                            c26uA01 = C26D.A01(c44101wk, null, 0);
                            c26uA01.A2R(!z4 ? C28u.FLEX_END : C28u.STRETCH);
                            c26uA01.A2P(c1gb);
                        } else {
                            if (c186258ph != null) {
                                z2 = c186258ph.A00;
                                if (!z2) {
                                }
                            }
                            z3 = false;
                        }
                    }
                    c26uA01 = C26D.A01(c44101wk, null, 0);
                    c26uA01.A2R(z4 ? C28u.FLEX_END : C28u.STRETCH);
                    c26uA01.A2P(c1gb);
                    if (z3) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("send_state_text_decorator_key");
                        sb.append(abstractC187088rA.A08);
                        C2ZY c2zy2 = abstractC187088rA.A04;
                        sb.append(c2zy2);
                        String string = sb.toString();
                        boolean z5 = this.A0A;
                        long j = abstractC187088rA.A02;
                        InterfaceC22047Aej interfaceC22047Aej2 = this.A07;
                        Context context = c44101wk.A0C;
                        Resources resources = context.getResources();
                        C24750yX.A0C(resources);
                        c81o = new C81O(c2zy2, interfaceC22047Aej2.Ajm(resources, interfaceC164647mX, this.A0B), this.A09.BHM(context), this.A01.Cs9(resources), this.A02.Cs9(resources), this.A03.Cs9(resources), j, z4, z5);
                        AbstractC138016dJ.A01(c81o, string);
                    } else {
                        c81o = null;
                    }
                } else {
                    c81o = null;
                    c26uA01 = C26D.A01(c44101wk, null, 0);
                    c26uA01.A2R(!z4 ? C28u.FLEX_END : C28u.STRETCH);
                    c26uA01.A2P(c1gb);
                }
                c26uA01.A2P(c81o);
                return c26uA01.A00;
            }

            @Override // p000X.InterfaceC163077jr
            public /* bridge */ /* synthetic */ Object AoT() {
                return this.A04;
            }
        };
        c140626hx.A09(new C186578qG(interfaceC165467o1, 25));
        c140626hx.A0A(new C186578qG(interfaceC165467o1, 26));
    }
}
