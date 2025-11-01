package p000X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TbN, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58711TbN implements UCG, UCF {
    public final /* synthetic */ C58602TZa A00;
    public final /* synthetic */ C58718TbV A01;

    public C58711TbN(C58602TZa c58602TZa) {
        this.A00 = c58602TZa;
        this.A01 = c58602TZa.A0B;
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A01.A00;
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A01.A01;
    }

    @Override // p000X.InterfaceC60176UCg
    public EnumC56738STv Avp() {
        return this.A01.A02;
    }

    @Override // p000X.InterfaceC60176UCg
    public boolean BZ2() {
        return this.A01.BZ2();
    }

    @Override // p000X.UCG
    public InterfaceC60141UAh BdY(Map map, Function1 function1, int i, int i2) {
        return this.A01.BdY(map, function1, i, i2);
    }

    @Override // p000X.UCG
    public InterfaceC60141UAh BdZ(Map map, Function1 function1, Function1 function12, int i, int i2) {
        return this.A01.BdZ(map, function1, function12, i, i2);
    }

    @Override // p000X.InterfaceC60178UCi
    public int Csv(float f) {
        return AbstractC58547TNg.A01(this.A01, f);
    }

    @Override // p000X.UCF
    public List DDk(Object obj, Function2 function2) {
        C57182SiC c57182SiC;
        C58602TZa c58602TZa = this.A00;
        C58734Tbl c58734Tbl = (C58734Tbl) c58602TZa.A07.A04(obj);
        if (c58734Tbl != null && c58602TZa.A0E.A0Z.A00.A07().indexOf(c58734Tbl) < c58602TZa.A01) {
            return c58734Tbl.A0Y.A06.A0Y();
        }
        C59779TxW c59779TxW = c58602TZa.A09;
        int i = c59779TxW.A00;
        int i2 = c58602TZa.A00;
        if (i < i2) {
            throw AnonymousClass001.A0L("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        if (i == i2) {
            c59779TxW.A0E(obj);
        } else {
            c59779TxW.A01[i2] = obj;
        }
        c58602TZa.A00++;
        C42121sv c42121sv = c58602TZa.A06;
        if (c42121sv.A05(obj)) {
            C58734Tbl c58734Tbl2 = (C58734Tbl) c42121sv.A04(obj);
            if (c58734Tbl2 != null && (c57182SiC = (C57182SiC) c58602TZa.A05.A04(c58734Tbl2)) != null && c57182SiC.A05) {
                C58602TZa.A03(c58602TZa, c58734Tbl2, obj, function2);
            }
        } else {
            c58602TZa.A04.A0E(obj, c58602TZa.A05(obj, function2));
            C58734Tbl c58734Tbl3 = c58602TZa.A0E;
            if (c58734Tbl3.A0Y.A07 == C0RG.A0C) {
                c58734Tbl3.A0c(true);
            } else {
                C58734Tbl.A0B(c58734Tbl3, true, true, true);
            }
        }
        C58734Tbl c58734Tbl4 = (C58734Tbl) c42121sv.A04(obj);
        if (c58734Tbl4 == null) {
            return C17700kr.A00;
        }
        List listA0Y = c58734Tbl4.A0Y.A06.A0Y();
        int size = listA0Y.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((C56445S6u) listA0Y.get(i3)).A0C.A0A = true;
        }
        return listA0Y;
    }

    @Override // p000X.UAA
    public float DF4(long j) {
        return AbstractC58469THq.A00(this.A01, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DF5(float f) {
        return f / this.A01.A00;
    }

    @Override // p000X.InterfaceC60178UCi
    public float DF9(long j) {
        return AbstractC58547TNg.A00(this.A01, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DFA(float f) {
        return f * this.A01.A00;
    }

    @Override // p000X.InterfaceC60178UCi
    public long DFD(long j) {
        return AbstractC58547TNg.A02(this.A01, j);
    }

    @Override // p000X.UAA
    public long DFE(float f) {
        return AbstractC58469THq.A01(this.A01, f);
    }

    @Override // p000X.InterfaceC60178UCi
    public long DFF(float f) {
        return InterfaceC60178UCi.A00(this.A01, f);
    }
}
