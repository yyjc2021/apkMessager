package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C59820TyC;
import p000X.EnumC56735STs;
import p000X.InterfaceC60045U5f;

/* loaded from: classes11.dex */
public final class DraggableElement extends AbstractC58639TaC {
    public static final Function1 A06 = new C59820TyC(23);
    public InterfaceC60045U5f A00;
    public EnumC56735STs A01;
    public Function3 A02;
    public Function3 A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                DraggableElement draggableElement = (DraggableElement) obj;
                if (!C24750yX.areEqual(this.A00, draggableElement.A00) || this.A01 != draggableElement.A01 || this.A04 != draggableElement.A04 || this.A05 != draggableElement.A05 || !C24750yX.areEqual(this.A02, draggableElement.A02) || !C24750yX.areEqual(this.A03, draggableElement.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, C18N.A06(this.A00)), this.A04) * 31, this.A05))) + AbstractC56782gY.A00();
    }
}
