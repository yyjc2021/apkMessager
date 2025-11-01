package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8BQ */
/* loaded from: classes5.dex */
public final class C8BQ extends AbstractC191508zu {
    public final String A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8BQ(String str) {
        super(false, AbstractC10760Rg.A0Z("Aborted: ", str));
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    @NeverInline
    public static void A00(String str, Function1 function1) {
        function1.invoke(new C4M8(new C8BQ(str)));
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C8BQ) && C24750yX.areEqual(this.A00, ((C8BQ) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("Aborted(reason=", this.A00);
    }
}
