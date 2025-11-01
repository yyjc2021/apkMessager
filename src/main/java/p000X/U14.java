package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final /* synthetic */ class U14 extends C0L1 implements Function2 {
    public static final U14 A00 = new U14();

    public U14() {
        super(2, C09670Ly.class, "max", "max(II)I", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(Math.max(AnonymousClass001.A01(obj), AnonymousClass001.A01(obj2)));
    }
}
