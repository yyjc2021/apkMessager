package p000X;

/* renamed from: X.3En, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC69143En {
    public static void A00(boolean condition, String methodName, int a, int b) {
        if (condition) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("overflow: ");
        sbA0k.append(methodName);
        sbA0k.append("(");
        sbA0k.append(a);
        AnonymousClass001.A1G(sbA0k);
        sbA0k.append(b);
        throw new ArithmeticException(AnonymousClass001.A0e(")", sbA0k));
    }
}
