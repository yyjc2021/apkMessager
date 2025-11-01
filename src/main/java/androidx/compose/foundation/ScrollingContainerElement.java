package androidx.compose.foundation;

import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EnumC56735STs;
import p000X.InterfaceC60047U5h;
import p000X.InterfaceC60138UAd;
import p000X.InterfaceC60160UBq;
import p000X.U7J;

/* loaded from: classes11.dex */
public final class ScrollingContainerElement extends AbstractC58639TaC {
    public U7J A00;
    public InterfaceC60047U5h A01;
    public EnumC56735STs A02;
    public InterfaceC60138UAd A03;
    public InterfaceC60160UBq A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                ScrollingContainerElement scrollingContainerElement = (ScrollingContainerElement) obj;
                if (!C24750yX.areEqual(this.A03, scrollingContainerElement.A03) || this.A02 != scrollingContainerElement.A02 || this.A05 != scrollingContainerElement.A05 || this.A06 != scrollingContainerElement.A06 || !C24750yX.areEqual(this.A01, scrollingContainerElement.A01) || !C24750yX.areEqual(this.A04, scrollingContainerElement.A04) || this.A07 != scrollingContainerElement.A07 || !C24750yX.areEqual(this.A00, scrollingContainerElement.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        int iA01 = AbstractC56782gY.A01((((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, C18N.A06(this.A03)), this.A05), this.A06) + AnonymousClass001.A03(this.A01)) * 31) + AnonymousClass001.A03(this.A04)) * 31 * 31, this.A07);
        U7J u7j = this.A00;
        return iA01 + (u7j != null ? u7j.hashCode() : 0);
    }
}
