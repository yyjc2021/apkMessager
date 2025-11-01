package p000X;

import com.facebook.litho.ComponentTree;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class DVT implements C4FA {
    public ComponentTree A00;
    public Function2 A01;

    @Override // p000X.C4BZ
    /* renamed from: BX5, reason: merged with bridge method [inline-methods] */
    public boolean isEquivalentTo(C4FA c4fa) {
        C24750yX.A0G(c4fa, 0);
        return C2HV.A03(this, c4fa) && AnonymousClass001.A1U(this.A01.invoke(this, c4fa));
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        C24750yX.A0G(c2hh, 0);
        C44301x5 c44301x5 = new C44301x5();
        this.A00.A0Q(c44301x5, AbstractC49512Gc.A03(j), AbstractC49512Gc.A02(j));
        return new C2HS(Math.max(C49502Gb.A03(j), c44301x5.A01), Math.max(C49502Gb.A02(j), c44301x5.A00), null);
    }
}
