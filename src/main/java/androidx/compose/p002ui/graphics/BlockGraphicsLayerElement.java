package androidx.compose.p002ui.graphics;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC58639TaC;

/* loaded from: classes11.dex */
public final class BlockGraphicsLayerElement extends AbstractC58639TaC {
    public Function1 A00;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BlockGraphicsLayerElement) && this.A00 == ((BlockGraphicsLayerElement) obj).A00);
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return this.A00.hashCode();
    }
}
