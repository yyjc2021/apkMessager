package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.2TO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2TO implements C4FA {
    public final Function0 A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final C4A9 A05;

    public C2TO(C4A9 c4a9, Function0 function0, int i, int i2, int i3, int i4) {
        C24750yX.A0G(c4a9, 1);
        this.A05 = c4a9;
        this.A03 = i;
        this.A02 = i2;
        this.A04 = i3;
        this.A01 = i4;
        this.A00 = function0;
    }

    @Override // p000X.C4FA
    /* renamed from: BX5 */
    public boolean isEquivalentTo(C4FA c4fa) {
        C24750yX.A0G(c4fa, 1);
        return C2HV.A03(this, c4fa);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        C24750yX.A0G(c2hh, 0);
        C44301x5 c44301x5 = new C44301x5();
        C4A9 c4a9 = this.A05;
        c4a9.Bjr((c4a9.BWB() || c4a9.BZ4()) ? new C49332Fj(new C61792r9(this, 9)) : null, c44301x5, C2TR.A00(AbstractC49512Gc.A03(j), this.A03 + this.A02), C2TR.A00(AbstractC49512Gc.A02(j), this.A04 + this.A01));
        return new C2HS(Math.max(C49502Gb.A03(j), c44301x5.A01), Math.max(C49502Gb.A02(j), c44301x5.A00), null);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        C24750yX.A0G(obj, 1);
        return C2HV.A03(this, obj);
    }
}
