package p000X;

import androidx.compose.p002ui.Alignment;
import androidx.compose.p002ui.unit.Constraints;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tb8, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58696Tb8 implements InterfaceC60140UAg {
    public Alignment A00;
    public boolean A01;

    public C58696Tb8(Alignment alignment, boolean z) {
        this.A00 = alignment;
        this.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC60140UAg
    public /* synthetic */ int Bix(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        return TSU.A00(interfaceC60176UCg, this, list, i);
    }

    @Override // p000X.InterfaceC60140UAg
    public /* synthetic */ int Bj0(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        return TSU.A01(interfaceC60176UCg, this, list, i);
    }

    @Override // p000X.InterfaceC60140UAg
    public InterfaceC60141UAh Bjs(final UCG ucg, List list, long j) {
        final int iMax;
        final int iMax2;
        Function1 c43231KbI;
        if (list.isEmpty()) {
            return UCG.A00(ucg, new C59820TyC(26), Constraints.A03(j), Constraints.A02(j));
        }
        long j2 = this.A01 ? j : j & (-8589934589L);
        if (list.size() == 1) {
            final UCI uci = (UCI) list.get(0);
            C42121sv c42121sv = AbstractC58569TUj.A00;
            uci.B4Q();
            final TUX tuxBju = uci.Bju(j2);
            iMax = Math.max(Constraints.A03(j), tuxBju.A01);
            iMax2 = Math.max(Constraints.A02(j), tuxBju.A00);
            c43231KbI = new Function1(this) { // from class: X.Tyn
                public final /* synthetic */ C58696Tb8 A02;

                {
                    this.A02 = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    TUX tux = tuxBju;
                    UCI uci2 = uci;
                    UCG ucg2 = ucg;
                    int i = iMax;
                    int i2 = iMax2;
                    C58696Tb8 c58696Tb8 = this.A02;
                    EnumC56738STv enumC56738STvAvp = ucg2.Avp();
                    AbstractC58569TUj.A04(c58696Tb8.A00, uci2, (AbstractC58758TcA) obj, tux, enumC56738STvAvp, i, i2);
                    return C0Es.A00;
                }
            };
        } else {
            TUX[] tuxArr = new TUX[list.size()];
            C0CN c0cn = new C0CN();
            c0cn.element = Constraints.A03(j);
            C0CN c0cn2 = new C0CN();
            c0cn2.element = Constraints.A02(j);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                UCI uci2 = (UCI) list.get(i);
                C42121sv c42121sv2 = AbstractC58569TUj.A00;
                uci2.B4Q();
                TUX tuxBju2 = uci2.Bju(j2);
                tuxArr[i] = tuxBju2;
                c0cn.element = Math.max(c0cn.element, tuxBju2.A01);
                c0cn2.element = Math.max(c0cn2.element, tuxBju2.A00);
            }
            iMax = c0cn.element;
            iMax2 = c0cn2.element;
            c43231KbI = new C43231KbI(0, c0cn, ucg, tuxArr, c0cn2, list, this);
        }
        return UCG.A00(ucg, c43231KbI, iMax, iMax2);
    }

    @Override // p000X.InterfaceC60140UAg
    public /* synthetic */ int BkI(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        return TSU.A02(interfaceC60176UCg, this, list, i);
    }

    @Override // p000X.InterfaceC60140UAg
    public /* synthetic */ int BkL(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        return TSU.A03(interfaceC60176UCg, this, list, i);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58696Tb8) {
                C58696Tb8 c58696Tb8 = (C58696Tb8) obj;
                if (!C24750yX.areEqual(this.A00, c58696Tb8.A00) || this.A01 != c58696Tb8.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A06(this.A00), this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BoxMeasurePolicy(alignment=");
        sbA0k.append(this.A00);
        sbA0k.append(", propagateMinConstraints=");
        return AbstractC36440HSv.A0i(sbA0k, this.A01);
    }
}
