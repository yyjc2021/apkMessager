package p000X;

import androidx.compose.p002ui.unit.Constraints;
import androidx.compose.runtime.snapshots.Snapshot;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S62 extends AbstractC58722TbZ implements UCY, InterfaceC50573Oao {
    public C58593TYq A00;
    public boolean A01;

    @Override // p000X.InterfaceC50573Oao
    public void A9D(InterfaceC60094U7o interfaceC60094U7o) {
        interfaceC60094U7o.Cvk(T9h.A0K, true);
        C59819TyB c59819TyBA00 = C59819TyB.A00(this, 6);
        C59819TyB c59819TyBA002 = C59819TyB.A00(this, 7);
        C57251Sjg c57251Sjg = new C57251Sjg();
        c57251Sjg.A01 = c59819TyBA00;
        c57251Sjg.A00 = c59819TyBA002;
        c57251Sjg.A02 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC60094U7o.Cvk(this.A01 ? T9h.A0c : T9h.A0B, c57251Sjg);
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDp() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDv() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BYF() {
        return true;
    }

    @Override // p000X.UCY
    public int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        if (!this.A01) {
            i = Integer.MAX_VALUE;
        }
        return interfaceC60139UAf.Biw(i);
    }

    @Override // p000X.UCY
    public int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        if (this.A01) {
            i = Integer.MAX_VALUE;
        }
        return interfaceC60139UAf.Biz(i);
    }

    @Override // p000X.UCY
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        int iA00;
        int iA01;
        boolean z = this.A01;
        AbstractC57349Slp.A00(z ? EnumC56735STs.A03 : EnumC56735STs.A02, j);
        if (z) {
            iA00 = Integer.MAX_VALUE;
            iA01 = Constraints.A01(j);
        } else {
            iA00 = Constraints.A00(j);
            iA01 = Integer.MAX_VALUE;
        }
        int iA03 = Constraints.A03(j);
        int iA02 = Constraints.A02(j);
        if (iA01 < iA03 || iA00 < iA02 || iA03 < 0 || iA02 < 0) {
            throw AnonymousClass001.A0L("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        TUX tuxBju = uci.Bju(TVn.A06(iA03, iA01, iA02, iA00));
        int i = tuxBju.A01;
        int iA012 = Constraints.A01(j);
        if (i > iA012) {
            i = iA012;
        }
        int i2 = tuxBju.A00;
        int iA002 = Constraints.A00(j);
        if (i2 > iA002) {
            i2 = iA002;
        }
        int i3 = i2 - i2;
        int i4 = i - i;
        if (!this.A01) {
            i3 = i4;
        }
        C58593TYq c58593TYq = this.A00;
        c58593TYq.A01.D0D(i3);
        Snapshot snapshotA02 = TUt.A02();
        Function1 function1A07 = snapshotA02 != null ? snapshotA02.A07() : null;
        Snapshot snapshotA03 = TUt.A03(snapshotA02);
        try {
            InterfaceC60167UBx interfaceC60167UBx = c58593TYq.A03;
            if (interfaceC60167UBx.Atu() > i3) {
                interfaceC60167UBx.D0D(i3);
            }
            TUt.A06(snapshotA02, snapshotA03, function1A07);
            C58593TYq c58593TYq2 = this.A00;
            int i5 = i;
            if (this.A01) {
                i5 = i2;
            }
            c58593TYq2.A04.D0D(i5);
            return UCG.A00(ucg, new C59823TyF(i3, 0, tuxBju, this), i, i2);
        } catch (Throwable th) {
            TUt.A06(snapshotA02, snapshotA03, function1A07);
            throw th;
        }
    }

    @Override // p000X.UCY
    public int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        if (!this.A01) {
            i = Integer.MAX_VALUE;
        }
        return interfaceC60139UAf.BkH(i);
    }

    @Override // p000X.UCY
    public int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        if (this.A01) {
            i = Integer.MAX_VALUE;
        }
        return interfaceC60139UAf.BkK(i);
    }
}
