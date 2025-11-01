package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KoX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43980KoX extends C0RQ implements Function1 {
    public static final C43980KoX A00 = new C43980KoX();

    public C43980KoX() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        List list = (List) obj;
        return list != null ? C1E6.A09(C57D.A00(list)) : AbstractC165617oR.A0h(new Throwable("No FX account items found"));
    }
}
