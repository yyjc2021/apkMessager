package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final /* synthetic */ class U13 extends C0L1 implements Function2 {
    public static final U13 A00 = new U13();

    public U13() {
        super(2, C09670Ly.class, "min", "min(II)I", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(Math.min(AnonymousClass001.A01(obj), AnonymousClass001.A01(obj2)));
    }
}
