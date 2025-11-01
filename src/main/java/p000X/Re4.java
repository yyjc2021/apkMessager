package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final /* synthetic */ class Re4 extends C0L1 implements Function1 {
    public static final Re4 A00 = new Re4();

    public Re4() {
        super(1, C0CQ.class, "toFloat", "toFloat(Ljava/lang/String;)F", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return Float.valueOf(Float.parseFloat(AbstractC22356AkH.A0v(obj)));
    }
}
