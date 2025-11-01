package p000X;

/* renamed from: X.3CS, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3CS {
    public int A00(AbstractC89284Ej state) {
        int i;
        synchronized (state) {
            C3CS c3cs = AbstractC89284Ej.A00;
            i = state.remaining - 1;
            state.remaining = i;
        }
        return i;
    }
}
