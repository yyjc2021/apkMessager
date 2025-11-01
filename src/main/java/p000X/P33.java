package p000X;

import android.graphics.RectF;
import android.util.SparseArray;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P33 extends R6M implements InterfaceC55822RqI, InterfaceC55803Rpx {
    public static final RectF A0A = AbstractC50864Ofz.A0R();
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public boolean A04;
    public final SparseArray A05;
    public final C53754QaM A06;
    public final R6P A07;
    public final ArrayList A08;
    public final boolean A09;

    public P33(QYK qyk, boolean z) {
        super.A00 = qyk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = z;
        this.A06 = new C53754QaM(z);
        this.A05 = AbstractC36435HSq.A0f();
        this.A08 = AnonymousClass001.A0t();
        QYK qyk2 = super.A00;
        R6P r6p = new R6P();
        r6p.A00 = qyk2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = r6p;
    }

    public static void A00(Comparable comparable, Comparable comparable2, Comparable comparable3) {
        if (comparable.compareTo(comparable2) < 0) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Expected a value larger than min (");
            sbA0k.append(comparable2);
            throw C18P.A0d(comparable, ") but got ", sbA0k);
        }
        if (comparable.compareTo(comparable3) <= 0) {
            return;
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Expected a value smaller than max (");
        sbA0k2.append(comparable3);
        throw C18P.A0d(comparable, ") but got ", sbA0k2);
    }

    public void A05(RectF rectF, RectF rectF2, int i) {
        C53754QaM c53754QaM = new C53754QaM(this.A09);
        c53754QaM.A03.set(rectF);
        c53754QaM.A04.set(rectF2);
        c53754QaM.A01();
        if (c53754QaM.A07) {
            synchronized (c53754QaM.A06) {
                c53754QaM.A01 = null;
            }
        } else {
            c53754QaM.A01 = null;
        }
        c53754QaM.A02 = false;
        this.A05.put(i, c53754QaM);
        AnonymousClass001.A1J(this.A08, i);
    }

    public void A06(RectF rectF, RectF rectF2, Integer num, Integer num2, float f, float f2, float f3, float f4, int i, boolean z) {
        C53754QaM c53754QaM = this.A06;
        c53754QaM.A03.set(rectF);
        c53754QaM.A04.set(rectF2);
        if (AbstractC165607oQ.A01(f3, 1.0f) >= 1.0E-5d || Math.abs(f) >= 1.0E-5d || Math.abs(f2) >= 1.0E-5d || Math.abs(f4) >= 1.0E-5d) {
            c53754QaM.A02(f, f2, f3, f4);
        } else {
            c53754QaM.A01();
        }
        c53754QaM.A02 = z;
        this.A05.put(i, c53754QaM);
        AnonymousClass001.A1J(this.A08, i);
        if (num == null || num2 == null) {
            return;
        }
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        this.A04 = true;
        this.A02 = iIntValue;
        this.A03 = iIntValue2;
    }

    @Override // p000X.InterfaceC55803Rpx
    public boolean BYi() {
        return true;
    }

    @Override // p000X.InterfaceC55822RqI
    public void CjM(InterfaceC55820RqG interfaceC55820RqG) {
        AbstractC203509kv abstractC203509kv = AbstractC203509kv.$redex_init_class;
        int iOrdinal = interfaceC55820RqG.BLR().ordinal();
        if (iOrdinal == 41) {
            RAQ raq = (RAQ) interfaceC55820RqG;
            int i = raq.A00;
            int i2 = raq.A01;
            this.A02 = new int[]{i, i2}[0];
            this.A03 = i2;
            this.A04 = true;
            return;
        }
        if (iOrdinal == 42) {
            C52603PqA c52603PqA = ((RAP) interfaceC55820RqG).A00;
            C53754QaM c53754QaM = (C53754QaM) this.A05.get(0);
            if (c53754QaM != null) {
                c53754QaM.A02(c52603PqA.A00, c52603PqA.A03, c52603PqA.A02, c52603PqA.A01);
            }
        }
    }

    @Override // p000X.InterfaceC55822RqI
    public void CjN(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        CjM(interfaceC55820RqG);
        if (interfaceC55821RqH != null) {
            interfaceC55821RqH.CPH(interfaceC55820RqG);
        }
    }

    @Override // p000X.InterfaceC55803Rpx
    public boolean Cl8(int i) {
        return C18O.A1Z(this.A08, i);
    }

    public P33() {
        this(new QYK(), false);
    }
}
