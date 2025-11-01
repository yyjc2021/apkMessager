package p000X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TbL */
/* loaded from: classes11.dex */
public final class C58709TbL implements InterfaceC60141UAh, InterfaceC60054U5o {
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final long A08;
    public final EnumC56735STs A09;
    public final TZO A0A;
    public final InterfaceC60141UAh A0B;
    public final InterfaceC60178UCi A0C;
    public final List A0D;
    public final C4D0 A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    public C58709TbL(EnumC56735STs enumC56735STs, TZO tzo, InterfaceC60141UAh interfaceC60141UAh, InterfaceC60178UCi interfaceC60178UCi, List list, C4D0 c4d0, float f, float f2, int i, int i2, int i3, int i4, int i5, int i6, long j, boolean z, boolean z2, boolean z3) {
        this.A0A = tzo;
        this.A03 = i;
        this.A0F = z;
        this.A00 = f;
        this.A0B = interfaceC60141UAh;
        this.A01 = f2;
        this.A0H = z2;
        this.A0E = c4d0;
        this.A0C = interfaceC60178UCi;
        this.A08 = j;
        this.A0D = list;
        this.A07 = i2;
        this.A06 = i3;
        this.A05 = i4;
        this.A0G = z3;
        this.A09 = enumC56735STs;
        this.A02 = i5;
        this.A04 = i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C58709TbL A00(int i, boolean z) {
        TZO tzo;
        int i2;
        int i3;
        boolean z2;
        boolean z3 = this.A0H;
        if (z3) {
            return null;
        }
        List list = this.A0D;
        if (list.isEmpty() || (tzo = this.A0A) == null) {
            return null;
        }
        int i4 = tzo.A03;
        int i5 = this.A03 - i;
        if (i5 < 0 || i5 >= i4) {
            return null;
        }
        TZO tzo2 = (TZO) AbstractC12100Xa.A0U(list);
        TZO tzo3 = (TZO) AbstractC12100Xa.A0W(list);
        if (tzo2.A0H || tzo3.A0H) {
            return null;
        }
        if (i < 0) {
            int i6 = tzo2.A04 + tzo2.A03;
            i2 = this.A07;
            int i7 = tzo3.A04 + tzo3.A03;
            i3 = this.A06;
            if (AbstractC50863Ofy.A07(i7, i3, i6 - i2) <= (-i)) {
                return null;
            }
        } else {
            i2 = this.A07;
            int i8 = i2 - tzo2.A04;
            i3 = this.A06;
            if (AbstractC50863Ofy.A07(i3, tzo3.A04, i8) <= i) {
                return null;
            }
        }
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            TZO tzo4 = (TZO) list.get(i9);
            if (!tzo4.A0H) {
                tzo4.A04 += i;
                int[] iArr = tzo4.A0J;
                int length = iArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = i10 & 1;
                    if (tzo4.A0G) {
                        if (i11 != 0) {
                            iArr[i10] = iArr[i10] + i;
                        }
                    } else if (i11 == 0) {
                    }
                }
                if (z) {
                    int size2 = tzo4.A0F.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        tzo4.A09.A02.A04(tzo4.A0E);
                    }
                }
            }
        }
        if (!this.A0F) {
            z2 = i > 0;
        }
        InterfaceC60141UAh interfaceC60141UAh = this.A0B;
        float f = this.A01;
        return new C58709TbL(this.A09, tzo, interfaceC60141UAh, this.A0C, list, this.A0E, i, f, i5, i2, i3, this.A05, this.A02, this.A04, this.A08, z2, z3, this.A0G);
    }

    @Override // p000X.InterfaceC60141UAh
    public Map AYY() {
        return this.A0B.AYY();
    }

    @Override // p000X.InterfaceC60141UAh
    public Function1 BBU() {
        return this.A0B.BBU();
    }

    @Override // p000X.InterfaceC60141UAh
    public void ChG() {
        this.A0B.ChG();
    }

    @Override // p000X.InterfaceC60141UAh
    public int getHeight() {
        return this.A0B.getHeight();
    }

    @Override // p000X.InterfaceC60141UAh
    public int getWidth() {
        return this.A0B.getWidth();
    }
}
