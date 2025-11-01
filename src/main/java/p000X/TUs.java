package p000X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class TUs {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C11000Sk A04;
    public TH6 A05;
    public C56397S4r A06;
    public ArrayList A07;
    public boolean A08;
    public int A09;
    public int A0A;

    private final void A00() {
        int i = this.A0A;
        if (i > 0) {
            C56399S4t c56399S4t = this.A06.A00;
            c56399S4t.A03(C56395S4p.A00);
            A03(c56399S4t, i);
            this.A0A = 0;
        }
        ArrayList arrayList = this.A07;
        if (!arrayList.isEmpty()) {
            C56397S4r c56397S4r = this.A06;
            int size = arrayList.size();
            Object[] objArr = new Object[size];
            for (int i2 = 0; i2 < size; i2++) {
                objArr[i2] = arrayList.get(i2);
            }
            if (size != 0) {
                C56399S4t c56399S4t2 = c56397S4r.A00;
                c56399S4t2.A03(S4Q.A00);
                AbstractC57377SmH.A00(c56399S4t2, objArr, 0);
            }
            arrayList.clear();
        }
    }

    private final void A01() {
        A05(false);
        THU thu = this.A04.A0G;
        if (thu.A03 > 0) {
            int i = thu.A04;
            TH6 th6 = this.A05;
            int i2 = th6.A00 - 1;
            if ((i2 >= 0 ? th6.A01[i2] : -2) != i) {
                if (!this.A08) {
                    A05(false);
                    this.A06.A00.A03(S4W.A00);
                    this.A08 = true;
                }
                if (i > 0) {
                    C57296Skj c57296SkjA0F = thu.A0F(i);
                    th6.A04(i);
                    A05(false);
                    C56399S4t c56399S4t = this.A06.A00;
                    c56399S4t.A03(S4V.A00);
                    AbstractC57377SmH.A00(c56399S4t, c57296SkjA0F, 0);
                    this.A08 = true;
                }
            }
        }
    }

    private final void A02() {
        int i = this.A09;
        if (i > 0) {
            int i2 = this.A02;
            if (i2 >= 0) {
                A00();
                C56399S4t c56399S4t = this.A06.A00;
                c56399S4t.A03(C56386S4f.A00);
                int i3 = c56399S4t.A00 - c56399S4t.A04[c56399S4t.A02 - 1].A00;
                int[] iArr = c56399S4t.A03;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.A02 = -1;
            } else {
                int i4 = this.A01;
                int i5 = this.A00;
                A00();
                C56399S4t c56399S4t2 = this.A06.A00;
                c56399S4t2.A03(C56382S4b.A00);
                int i6 = c56399S4t2.A00 - c56399S4t2.A04[c56399S4t2.A02 - 1].A00;
                int[] iArr2 = c56399S4t2.A03;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.A00 = -1;
                this.A01 = -1;
            }
            this.A09 = 0;
        }
    }

    public static void A03(C56399S4t c56399S4t, int i) {
        c56399S4t.A03[c56399S4t.A00 - c56399S4t.A04[c56399S4t.A02 - 1].A00] = i;
    }

    public static final void A04(C56399S4t c56399S4t, Object obj, Object obj2) {
        int i = c56399S4t.A01 - c56399S4t.A04[c56399S4t.A02 - 1].A01;
        Object[] objArr = c56399S4t.A05;
        objArr[i] = obj;
        objArr[i + 1] = obj2;
    }

    private final void A05(boolean z) {
        THU thu = this.A04.A0G;
        int i = z ? thu.A04 : thu.A01;
        int i2 = i - this.A03;
        if (i2 < 0) {
            AbstractC11020Sm.A0H("Tried to seek backward");
            throw C0RU.createAndThrow();
        }
        if (i2 > 0) {
            C56399S4t c56399S4t = this.A06.A00;
            c56399S4t.A03(S4N.A00);
            A03(c56399S4t, i2);
            this.A03 = i;
        }
    }

    public final C56397S4r A06() {
        return this.A06;
    }

    public final void A07() {
        A05(false);
        this.A06.A00.A03(S4P.A00);
    }

    public final void A08() {
        int i = this.A04.A0G.A04;
        TH6 th6 = this.A05;
        int i2 = th6.A00 - 1;
        int i3 = i2 >= 0 ? th6.A01[i2] : -1;
        if (i3 > i) {
            AbstractC11020Sm.A0H("Missed recording an endGroup");
            throw C0RU.createAndThrow();
        }
        if (i3 == i) {
            A05(false);
            th6.A02();
            this.A06.A00.A03(S4S.A00);
        }
    }

    public final void A09() {
        A02();
    }

    public final void A0A() {
        if (this.A08) {
            A05(false);
            A05(false);
            this.A06.A00.A03(S4S.A00);
            this.A08 = false;
        }
    }

    public final void A0B() {
        A00();
        if (this.A05.A00 == 0) {
            return;
        }
        AbstractC11020Sm.A0H("Missed recording an endGroup()");
        throw C0RU.createAndThrow();
    }

    public final void A0C() {
        A02();
        ArrayList arrayList = this.A07;
        if (!arrayList.isEmpty()) {
            arrayList.remove(ECF.A06(arrayList));
        } else {
            this.A0A++;
        }
    }

    public final void A0D() {
        A00();
        if (this.A08) {
            this.A06.A00.A03(S4i.A00);
            A0A();
        }
    }

    public final void A0E() {
        A01();
        this.A06.A00.A03(C56385S4e.A00);
        int i = this.A03;
        THU thu = this.A04.A0G;
        this.A03 = i + thu.A09[(thu.A01 * 5) + 3];
    }

    public final void A0F() {
        this.A08 = false;
        this.A05.A00 = 0;
        this.A03 = 0;
        this.A0A = 0;
        this.A07.clear();
        this.A02 = -1;
        this.A00 = -1;
        this.A01 = -1;
        this.A09 = 0;
    }

    public final void A0G(int i) {
        A01();
        C56399S4t c56399S4t = this.A06.A00;
        c56399S4t.A03(C56381S4a.A00);
        A03(c56399S4t, i);
    }

    public final void A0H(int i) {
        this.A03 += i - this.A04.A0G.A01;
    }

    public final void A0I(int i) {
        A01();
        C56399S4t c56399S4t = this.A06.A00;
        c56399S4t.A03(C56390S4k.A00);
        A03(c56399S4t, i);
    }

    public final void A0J(int i, int i2) {
        if (i2 > 0) {
            if (i < 0) {
                AbstractC11020Sm.A0H(AbstractC10760Rg.A0V("Invalid remove index ", i));
                throw C0RU.createAndThrow();
            }
            if (this.A02 == i) {
                this.A09 += i2;
                return;
            }
            A02();
            this.A02 = i;
            this.A09 = i2;
        }
    }

    public final void A0K(int i, int i2, int i3) {
        if (i3 > 0) {
            int i4 = this.A09;
            if (i4 > 0 && this.A00 == i - i4 && this.A01 == i2 - i4) {
                this.A09 = i4 + i3;
                return;
            }
            A02();
            this.A00 = i;
            this.A01 = i2;
            this.A09 = i3;
        }
    }

    public final void A0L(C57296Skj c57296Skj, TsZ tsZ) {
        A00();
        A01();
        A02();
        C56399S4t c56399S4t = this.A06.A00;
        c56399S4t.A03(S4Y.A00);
        A04(c56399S4t, c57296Skj, tsZ);
    }

    public final void A0M(C57296Skj c57296Skj, TsZ tsZ, C56398S4s c56398S4s) {
        A00();
        A01();
        A02();
        C56399S4t c56399S4t = this.A06.A00;
        c56399S4t.A03(S4Z.A00);
        int i = c56399S4t.A01 - c56399S4t.A04[c56399S4t.A02 - 1].A01;
        Object[] objArr = c56399S4t.A05;
        objArr[i] = c57296Skj;
        objArr[i + 1] = tsZ;
        objArr[i + 2] = c56398S4s;
    }

    public final void A0N(C57296Skj c57296Skj, Object obj) {
        C56399S4t c56399S4t = this.A06.A00;
        c56399S4t.A03(S4O.A00);
        A04(c56399S4t, c57296Skj, obj);
    }

    public final void A0O(C57296Skj c57296Skj, Object obj, int i) {
        C56399S4t c56399S4t = this.A06.A00;
        c56399S4t.A03(C56391S4l.A00);
        A04(c56399S4t, obj, c57296Skj);
        c56399S4t.A03[c56399S4t.A00 - c56399S4t.A04[c56399S4t.A02 - 1].A00] = i;
    }

    public final void A0P(U96 u96, Function1 function1) {
        C56399S4t c56399S4t = this.A06.A00;
        c56399S4t.A03(S4R.A00);
        A04(c56399S4t, function1, u96);
    }

    public final void A0Q(C58610TZj c58610TZj) {
        C56399S4t.A00(S4U.A00, this.A06.A00, c58610TZj);
    }

    public final void A0R(C58610TZj c58610TZj) {
        C56399S4t.A00(C56389S4j.A00, this.A06.A00, c58610TZj);
    }

    public final void A0S(TEg tEg) {
        C56399S4t.A00(C56384S4d.A00, this.A06.A00, tEg);
    }

    public final void A0T(C56397S4r c56397S4r) {
        this.A06 = c56397S4r;
    }

    public final void A0U(Object obj) {
        A02();
        this.A07.add(obj);
    }

    public final void A0V(Object obj) {
        A05(false);
        C56399S4t c56399S4t = this.A06.A00;
        c56399S4t.A03(C56392S4m.A00);
        AbstractC57377SmH.A00(c56399S4t, obj, 0);
    }

    public final void A0W(Object obj) {
        A00();
        C56397S4r c56397S4r = this.A06;
        if (obj instanceof U95) {
            c56397S4r.A00.A03(C56396S4q.A00);
        }
    }

    public final void A0X(Object obj, int i) {
        A05(true);
        C56399S4t c56399S4t = this.A06.A00;
        C56399S4t.A00(C56394S4o.A00, c56399S4t, obj);
        A03(c56399S4t, i);
    }

    public final void A0Y(Object obj, Function2 function2) {
        A00();
        C56399S4t c56399S4t = this.A06.A00;
        c56399S4t.A03(C56393S4n.A00);
        C24750yX.A0K(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        C07260Aa.A04(function2, 2);
        A04(c56399S4t, obj, function2);
    }

    public final void A0Z(Function0 function0) {
        C56399S4t.A00(C56388S4h.A00, this.A06.A00, function0);
    }

    public final boolean A0a() {
        return this.A04.A0G.A04 - this.A03 < 0;
    }
}
