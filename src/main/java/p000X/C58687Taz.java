package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Taz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58687Taz implements InterfaceC60176UCg, UCG {
    public final EnumC56738STv A00;
    public final /* synthetic */ InterfaceC60176UCg A01;

    public C58687Taz(InterfaceC60176UCg interfaceC60176UCg, EnumC56738STv enumC56738STv) {
        this.A01 = interfaceC60176UCg;
        this.A00 = enumC56738STv;
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A01.AjX();
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A01.ApI();
    }

    @Override // p000X.InterfaceC60176UCg
    public EnumC56738STv Avp() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60176UCg
    public boolean BZ2() {
        return this.A01.BZ2();
    }

    @Override // p000X.UCG
    public /* synthetic */ InterfaceC60141UAh BdY(Map map, Function1 function1, int i, int i2) {
        return BdZ(map, null, function1, i, i2);
    }

    @Override // p000X.UCG
    public InterfaceC60141UAh BdZ(Map map, Function1 function1, Function1 function12, int i, int i2) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new C58705TbH(map, function1, i, i2);
        }
        AbstractC58463THh.A00(i, i2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60178UCi
    public int Csv(float f) {
        return this.A01.Csv(f);
    }

    @Override // p000X.UAA
    public float DF4(long j) {
        return this.A01.DF4(j);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DF5(float f) {
        return this.A01.DF5(f);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DF9(long j) {
        return this.A01.DF9(j);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DFA(float f) {
        return this.A01.DFA(f);
    }

    @Override // p000X.InterfaceC60178UCi
    public long DFD(long j) {
        return this.A01.DFD(j);
    }

    @Override // p000X.UAA
    public long DFE(float f) {
        return this.A01.DFE(f);
    }

    @Override // p000X.InterfaceC60178UCi
    public long DFF(float f) {
        return this.A01.DFF(f);
    }
}
