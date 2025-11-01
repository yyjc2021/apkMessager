package p000X;

import androidx.compose.p002ui.unit.Constraints;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes11.dex */
public final class TUU {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public C57267Sk0 A06;
    public InterfaceC60095U7p A07;
    public UA9 A08;
    public TNE A09;
    public U6H A0A;
    public InterfaceC60178UCi A0B;
    public EnumC56738STv A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public long A0I = AbstractC57747SuV.A00;
    public long A04 = 0 << 32;
    public long A05 = TVn.A06(0, 0, 0, 0);
    public int A0H = -1;
    public int A0G = -1;

    public TUU(TNE tne, U6H u6h, String str, int i, int i2, int i3, boolean z) {
        this.A0D = str;
        this.A09 = tne;
        this.A0A = u6h;
        this.A02 = i;
        this.A0F = z;
        this.A00 = i2;
        this.A01 = i3;
    }

    public static final C58743Tbu A00(TUU tuu, EnumC56738STv enumC56738STv, long j) {
        UA9 ua9A01 = A01(tuu, enumC56738STv);
        boolean z = tuu.A0F;
        long jA00 = AbstractC57369Sm9.A00(ua9A01.Ay1(), tuu.A02, j, z);
        boolean z2 = tuu.A0F;
        int i = tuu.A02;
        int i2 = tuu.A00;
        int i3 = 1;
        if (z2 || (i != 2 && i != 4 && i != 5)) {
            if (i2 < 1) {
                i2 = 1;
            }
            i3 = i2;
        }
        return new C58743Tbu((C58745Tbw) ua9A01, i3, i, jA00);
    }

    public static final UA9 A01(TUU tuu, EnumC56738STv enumC56738STv) {
        UA9 c58745Tbw = tuu.A08;
        if (c58745Tbw == null || enumC56738STv != tuu.A0C || c58745Tbw.ArB()) {
            tuu.A0C = enumC56738STv;
            String str = tuu.A0D;
            TNE tneA00 = AbstractC57421Smz.A00(tuu.A09, enumC56738STv);
            C17700kr c17700kr = C17700kr.A00;
            InterfaceC60178UCi interfaceC60178UCi = tuu.A0B;
            C24750yX.A0F(interfaceC60178UCi);
            c58745Tbw = new C58745Tbw(tneA00, tuu.A0A, interfaceC60178UCi, str, c17700kr, c17700kr);
        }
        tuu.A08 = c58745Tbw;
        return c58745Tbw;
    }

    public static final void A02(TUU tuu) {
        tuu.A07 = null;
        tuu.A08 = null;
        tuu.A0C = null;
        tuu.A0H = -1;
        tuu.A0G = -1;
        tuu.A05 = TVn.A06(0, 0, 0, 0);
        tuu.A04 = 0 << 32;
        tuu.A0E = false;
    }

    public static void A03(TUU tuu, S65 s65, String str) {
        TNE tne = s65.A05;
        U6H u6h = s65.A06;
        int i = s65.A02;
        boolean z = s65.A09;
        int i2 = s65.A00;
        int i3 = s65.A01;
        tuu.A0D = str;
        tuu.A09 = tne;
        tuu.A0A = u6h;
        tuu.A02 = i;
        tuu.A0F = z;
        tuu.A00 = i2;
        tuu.A01 = i3;
        tuu.A03 = 2 | (tuu.A03 << 2);
        A02(tuu);
    }

    public final int A04(EnumC56738STv enumC56738STv, int i) {
        int i2 = this.A0H;
        int i3 = this.A0G;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jA05 = TVn.A05(0, i, 0, Integer.MAX_VALUE);
        if (this.A01 > 1) {
            TNE tne = this.A09;
            C57267Sk0 c57267Sk0 = this.A06;
            InterfaceC60178UCi interfaceC60178UCi = this.A0B;
            C24750yX.A0F(interfaceC60178UCi);
            C57267Sk0 c57267Sk0A00 = AbstractC57370SmA.A00(c57267Sk0, tne, this.A0A, interfaceC60178UCi, enumC56738STv);
            this.A06 = c57267Sk0A00;
            jA05 = c57267Sk0A00.A00(jA05, this.A01);
        }
        int iA03 = AbstractC56225RyY.A03(A00(this, enumC56738STv, jA05).ArN());
        int iA02 = Constraints.A02(jA05);
        if (iA03 < iA02) {
            iA03 = iA02;
        }
        this.A0H = i;
        this.A0G = iA03;
        return iA03;
    }

    public final void A05(InterfaceC60178UCi interfaceC60178UCi) {
        long jA0Q;
        InterfaceC60178UCi interfaceC60178UCi2 = this.A0B;
        if (interfaceC60178UCi != null) {
            long j = AbstractC57747SuV.A00;
            jA0Q = AbstractC56226RyZ.A0Q(interfaceC60178UCi.AjX(), interfaceC60178UCi.ApI());
        } else {
            jA0Q = AbstractC57747SuV.A00;
        }
        if (interfaceC60178UCi2 == null) {
            this.A0B = interfaceC60178UCi;
            this.A0I = jA0Q;
        } else if (interfaceC60178UCi == null || this.A0I != jA0Q) {
            this.A0B = interfaceC60178UCi;
            this.A0I = jA0Q;
            this.A03 = 1 | (this.A03 << 2);
            A02(this);
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ParagraphLayoutCache(paragraph=");
        sbA0k.append(this.A07 != null ? "<paragraph>" : StrictModeDI.empty);
        sbA0k.append(", lastDensity=");
        long j = this.A0I;
        long j2 = AbstractC57747SuV.A00;
        sbA0k.append((Object) AbstractC10760Rg.A0d("InlineDensity(density=", ", fontScale=", ')', AbstractC36440HSv.A00(j), AbstractC56224RyX.A03(j)));
        sbA0k.append(", history=");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0e(", constraints=$)", sbA0k);
    }
}
