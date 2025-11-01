package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;
import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C24750yX;
import p000X.InterfaceC60159UBo;
import p000X.InterfaceC60160UBq;
import p000X.TGG;

/* loaded from: classes11.dex */
public final class CombinedClickableElement extends AbstractC58639TaC {
    public final InterfaceC60159UBo A00;
    public final InterfaceC60160UBq A01;
    public final TGG A02;
    public final Function0 A03;
    public final Function0 A04;
    public final boolean A05;
    public final boolean A06 = true;
    public final boolean A07;

    public CombinedClickableElement(InterfaceC60159UBo interfaceC60159UBo, InterfaceC60160UBq interfaceC60160UBq, TGG tgg, Function0 function0, Function0 function02, boolean z, boolean z2) {
        this.A01 = interfaceC60160UBq;
        this.A00 = interfaceC60159UBo;
        this.A07 = z;
        this.A05 = z2;
        this.A02 = tgg;
        this.A03 = function0;
        this.A04 = function02;
    }

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                CombinedClickableElement combinedClickableElement = (CombinedClickableElement) obj;
                if (!C24750yX.areEqual(this.A01, combinedClickableElement.A01) || !C24750yX.areEqual(this.A00, combinedClickableElement.A00) || this.A07 != combinedClickableElement.A07 || this.A05 != combinedClickableElement.A05 || !C24750yX.areEqual(this.A02, combinedClickableElement.A02) || this.A03 != combinedClickableElement.A03 || this.A04 != combinedClickableElement.A04 || this.A06 != combinedClickableElement.A06) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        int iA03 = AnonymousClass001.A03(this.A01) * 31;
        InterfaceC60159UBo interfaceC60159UBo = this.A00;
        int iA01 = (AbstractC56782gY.A01(AbstractC56782gY.A01((iA03 + (interfaceC60159UBo != null ? interfaceC60159UBo.hashCode() : 0)) * 31, this.A07), this.A05) + C18P.A06(null)) * 31;
        TGG tgg = this.A02;
        return AbstractC93734aB.A00((((AnonymousClass002.A03(this.A03, (iA01 + (tgg != null ? tgg.A00 : 0)) * 31) + C18P.A06(null)) * 31) + AnonymousClass001.A03(this.A04)) * 31 * 31, this.A06);
    }
}
