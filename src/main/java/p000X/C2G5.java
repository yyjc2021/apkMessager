package p000X;

import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.2G5 */
/* loaded from: classes2.dex */
public final class C2G5 implements InterfaceC88704Bn {
    public final int A00;
    public final C1GB A01;
    public final C41681s6 A02;
    public final C29G A03;
    public final C466223j A04;
    public final C466623n A05;
    public final C2JM A06;
    public final C20H A07;
    public final Set A08;
    public final AtomicReference A09;
    public final boolean A0A;

    public C2G5(C1GB c1gb, C41681s6 c41681s6, C29G c29g, C466223j c466223j, C466623n c466623n, C2JM c2jm, C20H c20h, Set set, int i, boolean z) {
        C24750yX.A0G(c466223j, 4);
        this.A03 = c29g;
        this.A02 = c41681s6;
        this.A01 = c1gb;
        this.A04 = c466223j;
        this.A07 = c20h;
        this.A0A = z;
        this.A00 = i;
        this.A06 = c2jm;
        this.A05 = c466623n;
        this.A08 = set;
        this.A09 = new AtomicReference(c466223j);
    }

    @Override // p000X.InterfaceC88704Bn
    public boolean BZo() {
        return this.A0A;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2G5) {
                C2G5 c2g5 = (C2G5) obj;
                if (!C24750yX.areEqual(this.A03, c2g5.A03) || !C24750yX.areEqual(this.A02, c2g5.A02) || !C24750yX.areEqual(this.A01, c2g5.A01) || !C24750yX.areEqual(this.A04, c2g5.A04) || !C24750yX.areEqual(this.A07, c2g5.A07) || this.A0A != c2g5.A0A || this.A00 != c2g5.A00 || !C24750yX.areEqual(this.A06, c2g5.A06) || !C24750yX.areEqual(this.A05, c2g5.A05) || !C24750yX.areEqual(this.A08, c2g5.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (((AbstractC56782gY.A01(AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A02, AnonymousClass001.A00(this.A03) * 31)))), this.A0A) + this.A00) * 31) + AnonymousClass001.A00(this.A06)) * 31;
        C466623n c466623n = this.A05;
        return C18N.A07(this.A08, (iA01 + (c466623n != null ? c466623n.hashCode() : 0)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ResolveResult(node=");
        sbA0k.append(this.A03);
        sbA0k.append(", context=");
        sbA0k.append(this.A02);
        sbA0k.append(", component=");
        sbA0k.append(this.A01);
        sbA0k.append(", cache=");
        sbA0k.append(this.A04);
        sbA0k.append(", treeState=");
        sbA0k.append(this.A07);
        sbA0k.append(", isPartialResult=");
        sbA0k.append(this.A0A);
        sbA0k.append(", version=");
        sbA0k.append(this.A00);
        sbA0k.append(", outputs=");
        sbA0k.append(this.A06);
        sbA0k.append(", contextForResuming=");
        sbA0k.append(this.A05);
        sbA0k.append(", updatedStates=");
        return AnonymousClass001.A0a(this.A08, sbA0k);
    }
}
