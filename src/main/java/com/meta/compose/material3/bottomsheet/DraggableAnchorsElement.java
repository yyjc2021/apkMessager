package com.meta.compose.material3.bottomsheet;

import kotlin.jvm.functions.Function2;
import p000X.AbstractC58639TaC;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EnumC56735STs;

/* loaded from: classes11.dex */
public final class DraggableAnchorsElement extends AbstractC58639TaC {
    public EnumC56735STs A00;
    public AnchoredDraggableState A01;
    public Function2 A02;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DraggableAnchorsElement) {
                DraggableAnchorsElement draggableAnchorsElement = (DraggableAnchorsElement) obj;
                if (!C24750yX.areEqual(this.A01, draggableAnchorsElement.A01) || this.A02 != draggableAnchorsElement.A02 || this.A00 != draggableAnchorsElement.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A02, C18N.A06(this.A01)));
    }
}
