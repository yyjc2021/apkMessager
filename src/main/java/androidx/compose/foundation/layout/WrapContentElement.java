package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function2;
import p000X.AbstractC56782gY;
import p000X.AbstractC57357Slx;
import p000X.AbstractC58639TaC;
import p000X.C18N;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class WrapContentElement extends AbstractC58639TaC {
    public Integer A00;
    public Object A01;
    public Function2 A02;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                WrapContentElement wrapContentElement = (WrapContentElement) obj;
                if (this.A00 != wrapContentElement.A00 || !C24750yX.areEqual(this.A01, wrapContentElement.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return C18N.A07(this.A01, ((AbstractC57357Slx.A00(this.A00) * 31) + AbstractC56782gY.A00()) * 31);
    }
}
