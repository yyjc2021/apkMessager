package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.CHv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25875CHv extends JV2 {
    public final Object A00;

    public C25875CHv(Object obj) {
        this.A00 = obj;
    }

    @NeverInline
    public static void A00(CQG cqg, Function1 function1) {
        function1.invoke(new C25875CHv(new C27762D2x(CI0.A00, cqg)));
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25875CHv) && C24750yX.areEqual(this.A00, ((C25875CHv) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success(value=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
