package p000X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function2;

@Deprecated(message = "Dsl is redundant and will be removed in Arrow 2.x.x in favor of the DSL.\nIn case you think this method should stay, please provide feedback and your use-case on https://github.com/arrow-kt/arrow/issues", replaceWith = @ReplaceWith(expression = "resource { dsl() }", imports = {"arrow.fx.coroutines.resource"}))
/* renamed from: X.AzH */
/* loaded from: classes6.dex */
public final class C23223AzH extends AbstractC27424Cur {
    public Function2 A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C23223AzH) && C24750yX.areEqual(this.A00, ((C23223AzH) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Dsl(dsl=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
