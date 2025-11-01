package androidx.compose.foundation.layout;

import androidx.compose.p002ui.Alignment;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.C18N;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class BoxChildDataElement extends AbstractC58639TaC {
    public Alignment A00;
    public Function1 A01;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            BoxChildDataElement boxChildDataElement = obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null;
            if (boxChildDataElement == null || !C24750yX.areEqual(this.A00, boxChildDataElement.A00)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return C18N.A06(this.A00) + AbstractC56782gY.A00();
    }
}
