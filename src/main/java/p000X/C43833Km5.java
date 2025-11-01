package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Km5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43833Km5 extends C0RQ implements Function1 {
    public static final C43833Km5 A00 = new C43833Km5();

    public C43833Km5() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        List list = (List) obj;
        return list != null ? C1E6.A09(C57D.A00(list)) : AbstractC165617oR.A0h(new Throwable("No FX account items found"));
    }
}
