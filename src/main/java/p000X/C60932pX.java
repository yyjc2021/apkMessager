package p000X;

/* renamed from: X.2pX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60932pX {
    public final C60942pY A00 = new C60942pY();

    public static void A00(C60932pX c60932pX, Object obj) {
        c60932pX.A00.A07(obj);
    }

    public final void A01(Exception exc) {
        C60942pY c60942pY = this.A00;
        Object obj = c60942pY.A03;
        synchronized (obj) {
            if (c60942pY.A02) {
                return;
            }
            C60942pY.A01(c60942pY);
            c60942pY.A02 = true;
            c60942pY.A00 = exc;
            obj.notifyAll();
            C60942pY.A02(c60942pY);
        }
    }
}
