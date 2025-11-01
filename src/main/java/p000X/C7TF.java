package p000X;

/* renamed from: X.7TF, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7TF {
    public float A00(Object obj) {
        C62E c62e = ((C62F) this).A00;
        return c62e instanceof C62N ? ((Number) ((C62N) c62e).A00.A00).floatValue() : c62e.A00;
    }

    public void A01(Object obj, float f) {
        C62E c62e = ((C62F) this).A00;
        if (c62e instanceof C62N) {
            ((C62N) c62e).A00.A00(Float.valueOf(f));
        } else {
            c62e.A00 = f;
        }
    }
}
