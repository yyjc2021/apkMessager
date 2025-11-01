package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5DA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5DA extends AbstractC22658ApK {
    public int A00;
    public long A01;
    public long A02;
    public EnumC41021qm A03;
    public C42271tO A04;
    public MigColorScheme A05;

    @Override // p000X.AbstractC22658ApK
    public boolean A00(AbstractC22658ApK abstractC22658ApK) {
        if (!(abstractC22658ApK instanceof C5DA)) {
            return false;
        }
        C5DA c5da = (C5DA) abstractC22658ApK;
        return C24750yX.areEqual(this.A04, c5da.A04) && C24750yX.areEqual(this.A05, c5da.A05) && this.A01 == c5da.A01 && this.A02 == c5da.A02 && this.A03 == c5da.A03 && this.A00 == c5da.A00;
    }
}
