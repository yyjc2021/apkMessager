package p000X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "Use LinkAnnotatation.Url(url) instead", replaceWith = @ReplaceWith(expression = "LinkAnnotation.Url(url)", imports = {}))
/* renamed from: X.Tbq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58739Tbq implements U6F {
    public String A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C58739Tbq) && C24750yX.areEqual(this.A00, ((C58739Tbq) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("UrlAnnotation(url=", this.A00);
    }
}
