package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Tay, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58686Tay implements InterfaceC60176UCg, UCG {
    public S81 A00;

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A00.AjX();
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A00.ApI();
    }

    @Override // p000X.InterfaceC60176UCg
    public EnumC56738STv Avp() {
        return this.A00.A0K.A0I;
    }

    @Override // p000X.InterfaceC60176UCg
    public boolean BZ2() {
        return false;
    }

    @Override // p000X.UCG
    public InterfaceC60141UAh BdY(Map map, Function1 function1, int i, int i2) {
        return this.A00.BdY(map, function1, i, i2);
    }

    @Override // p000X.UCG
    public InterfaceC60141UAh BdZ(Map map, Function1 function1, Function1 function12, int i, int i2) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new C58708TbK(i, i2, 0, this, map, function1, function12);
        }
        AbstractC58463THh.A00(i, i2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60178UCi
    public int Csv(float f) {
        return AbstractC58547TNg.A01(this.A00, f);
    }

    @Override // p000X.UAA
    public float DF4(long j) {
        return AbstractC58469THq.A00(this.A00, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DF5(float f) {
        return f / this.A00.AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public float DF9(long j) {
        return AbstractC58547TNg.A00(this.A00, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DFA(float f) {
        return f * this.A00.AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public long DFD(long j) {
        return AbstractC58547TNg.A02(this.A00, j);
    }

    @Override // p000X.UAA
    public long DFE(float f) {
        return AbstractC58469THq.A01(this.A00, f);
    }

    @Override // p000X.InterfaceC60178UCi
    public long DFF(float f) {
        return InterfaceC60178UCi.A00(this.A00, f);
    }
}
