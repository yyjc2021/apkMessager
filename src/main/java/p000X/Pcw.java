package p000X;

import java.io.IOException;

/* loaded from: classes10.dex */
public final class Pcw extends IOException {
    public static final long serialVersionUID = -6947486886997889499L;

    public Pcw() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }
}
