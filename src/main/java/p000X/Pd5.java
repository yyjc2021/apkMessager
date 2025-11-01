package p000X;

import java.io.IOException;

/* loaded from: classes10.dex */
public final class Pd5 extends IOException {
    public Pd5(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }

    public Pd5(String str, Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.valueOf(str)), th);
    }

    public Pd5() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }
}
