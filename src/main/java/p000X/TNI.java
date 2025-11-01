package p000X;

import androidx.compose.p002ui.unit.Constraints;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;

/* loaded from: classes11.dex */
public final class TNI {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public C57267Sk0 A07;
    public C59557TsM A08;
    public C58744Tbv A09;
    public TNS A0A;
    public TNE A0B;
    public U6H A0C;
    public InterfaceC60178UCi A0D;
    public List A0E;
    public boolean A0F;
    public EnumC56738STv A0G;

    public static final TMJ A00(TNI tni, EnumC56738STv enumC56738STv, long j) {
        C58744Tbv c58744TbvA01 = A01(tni, enumC56738STv);
        boolean z = tni.A0F;
        long jA00 = AbstractC57369Sm9.A00(c58744TbvA01.Ay1(), tni.A04, j, z);
        boolean z2 = tni.A0F;
        int i = tni.A04;
        int i2 = tni.A02;
        int i3 = 1;
        if (z2 || (i != 2 && i != 4 && i != 5)) {
            if (i2 < 1) {
                i2 = 1;
            }
            i3 = i2;
        }
        return new TMJ(c58744TbvA01, i3, i, jA00);
    }

    public static final C58744Tbv A01(TNI tni, EnumC56738STv enumC56738STv) {
        C58744Tbv c58744Tbv = tni.A09;
        if (c58744Tbv == null || enumC56738STv != tni.A0G || c58744Tbv.ArB()) {
            tni.A0G = enumC56738STv;
            C59557TsM c59557TsM = tni.A08;
            TNE tneA00 = AbstractC57421Smz.A00(tni.A0B, enumC56738STv);
            InterfaceC60178UCi interfaceC60178UCi = tni.A0D;
            C24750yX.A0F(interfaceC60178UCi);
            U6H u6h = tni.A0C;
            List list = tni.A0E;
            if (list == null) {
                list = C17700kr.A00;
            }
            c58744Tbv = new C58744Tbv(c59557TsM, tneA00, u6h, interfaceC60178UCi, list);
        }
        tni.A09 = c58744Tbv;
        return c58744Tbv;
    }

    public final int A02(EnumC56738STv enumC56738STv, int i) {
        int i2 = this.A01;
        int i3 = this.A00;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jA05 = TVn.A05(0, i, 0, Integer.MAX_VALUE);
        if (this.A03 > 1) {
            C57267Sk0 c57267Sk0 = this.A07;
            TNE tne = this.A0B;
            InterfaceC60178UCi interfaceC60178UCi = this.A0D;
            C24750yX.A0F(interfaceC60178UCi);
            C57267Sk0 c57267Sk0A00 = AbstractC57370SmA.A00(c57267Sk0, tne, this.A0C, interfaceC60178UCi, enumC56738STv);
            this.A07 = c57267Sk0A00;
            jA05 = c57267Sk0A00.A00(jA05, this.A03);
        }
        int iA03 = AbstractC56225RyY.A03(A00(this, enumC56738STv, jA05).A00);
        int iA02 = Constraints.A02(jA05);
        if (iA03 < iA02) {
            iA03 = iA02;
        }
        this.A01 = i;
        this.A00 = iA03;
        return iA03;
    }

    public final void A03(C59557TsM c59557TsM, TNE tne, U6H u6h, List list, int i, int i2, int i3, boolean z) {
        this.A08 = c59557TsM;
        boolean zA00 = tne.A00(this.A0B);
        this.A0B = tne;
        if (!zA00) {
            this.A05 <<= 2;
            this.A09 = null;
            this.A0A = null;
            this.A00 = -1;
            this.A01 = -1;
        }
        this.A0C = u6h;
        this.A04 = i;
        this.A0F = z;
        this.A02 = i2;
        this.A03 = i3;
        this.A0E = list;
        this.A05 = 2 | (this.A05 << 2);
        this.A09 = null;
        this.A0A = null;
        this.A00 = -1;
        this.A01 = -1;
    }

    public final void A04(InterfaceC60178UCi interfaceC60178UCi) {
        long jA0Q;
        InterfaceC60178UCi interfaceC60178UCi2 = this.A0D;
        if (interfaceC60178UCi != null) {
            long j = AbstractC57747SuV.A00;
            jA0Q = AbstractC56226RyZ.A0Q(interfaceC60178UCi.AjX(), interfaceC60178UCi.ApI());
        } else {
            jA0Q = AbstractC57747SuV.A00;
        }
        if (interfaceC60178UCi2 == null) {
            this.A0D = interfaceC60178UCi;
            this.A06 = jA0Q;
        } else if (interfaceC60178UCi == null || this.A06 != jA0Q) {
            this.A0D = interfaceC60178UCi;
            this.A06 = jA0Q;
            this.A05 = 1 | (this.A05 << 2);
            this.A09 = null;
            this.A0A = null;
            this.A00 = -1;
            this.A01 = -1;
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MultiParagraphLayoutCache(textLayoutResult=");
        TNS tns = this.A0A;
        Object constraints = StrictModeDI.empty;
        sbA0k.append(tns != null ? "<TextLayoutResult>" : StrictModeDI.empty);
        sbA0k.append(", lastDensity=");
        long j = this.A06;
        long j2 = AbstractC57747SuV.A00;
        sbA0k.append((Object) AbstractC10760Rg.A0d("InlineDensity(density=", ", fontScale=", ')', AbstractC36440HSv.A00(j), AbstractC56224RyX.A03(j)));
        sbA0k.append(", history=");
        sbA0k.append(this.A05);
        sbA0k.append(", constraints=");
        TNS tns2 = this.A0A;
        if (tns2 != null) {
            constraints = new Constraints(tns2.A04.A02);
        }
        sbA0k.append(constraints);
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
