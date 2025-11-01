package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class Ko9 extends C0RQ implements Function1 {
    public static final Ko9 A00 = new Ko9();

    public Ko9() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C41767JnC c41767JnC = ((C42864KOm) AbstractC22358AkJ.A0v(obj)).A01;
        String str = c41767JnC.A03;
        return Integer.valueOf(str != null ? str.hashCode() : c41767JnC.hashCode());
    }
}
