package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5Bm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109435Bm extends C0JW implements InterfaceC165347no {
    public int A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        C24750yX.A0G(interfaceC162277iT, 0);
        return (interfaceC162277iT instanceof C109435Bm) && C24750yX.areEqual(((C109435Bm) interfaceC162277iT).A03, this.A03);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C109435Bm) {
                C109435Bm c109435Bm = (C109435Bm) obj;
                if (!C24750yX.areEqual(this.A03, c109435Bm.A03) || !C24750yX.areEqual(this.A01, c109435Bm.A01) || this.A05 != c109435Bm.A05 || this.A06 != c109435Bm.A06 || this.A00 != c109435Bm.A00 || !C24750yX.areEqual(this.A02, c109435Bm.A02) || !C24750yX.areEqual(this.A04, c109435Bm.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, (((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A03)), this.A05), this.A06) + this.A00) * 31) + C18P.A05(this.A02)) * 31 * 31);
    }
}
