package p000X;

/* renamed from: X.3oB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC80363oB {
    public static final EnumC275419y A00(int i) {
        EnumC275419y enumC275419y = null;
        EnumC275419y enumC275419y2 = null;
        for (EnumC275419y enumC275419y3 : EnumC275419y.values()) {
            if (enumC275419y3.androidThreadPriority >= i && (enumC275419y == null || enumC275419y.androidThreadPriority > enumC275419y3.androidThreadPriority)) {
                enumC275419y = enumC275419y3;
            }
            if (enumC275419y2 == null || enumC275419y3.androidThreadPriority > enumC275419y2.androidThreadPriority) {
                enumC275419y2 = enumC275419y3;
            }
        }
        if (enumC275419y != null) {
            return enumC275419y;
        }
        if (enumC275419y2 != null) {
            return enumC275419y2;
        }
        throw AnonymousClass001.A0O();
    }
}
