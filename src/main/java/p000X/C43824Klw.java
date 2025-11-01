package p000X;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Klw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43824Klw extends C0RQ implements Function1 {
    public static final C43824Klw A00 = new C43824Klw();

    public C43824Klw() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C7n7 c7n7 = (C7n7) obj;
        C24750yX.A0G(c7n7, 0);
        if (!(c7n7 instanceof C37127Hiy)) {
            return "";
        }
        AbstractC40272J7r abstractC40272J7r = ((C37127Hiy) c7n7).A0L.A05;
        if (abstractC40272J7r == null) {
            return "unset";
        }
        int iA01 = abstractC40272J7r.A01();
        return C18N.A0x(Locale.US, "%dx%d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(iA01), abstractC40272J7r.A00()), 2));
    }
}
