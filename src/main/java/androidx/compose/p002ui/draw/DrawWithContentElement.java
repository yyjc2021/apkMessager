package androidx.compose.p002ui.draw;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC58639TaC;

/* loaded from: classes11.dex */
public final class DrawWithContentElement extends AbstractC58639TaC {
    public Function1 A00;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof DrawWithContentElement) && this.A00 == ((DrawWithContentElement) obj).A00);
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return this.A00.hashCode();
    }
}
