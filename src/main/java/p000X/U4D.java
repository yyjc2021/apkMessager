package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U4D extends C0RQ implements Function2 {
    public static final U4D A00 = new U4D();

    public U4D() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        return str.length() == 0 ? obj2.toString() : AnonymousClass001.A0Z(obj2, ", ", AnonymousClass001.A0n(str));
    }
}
