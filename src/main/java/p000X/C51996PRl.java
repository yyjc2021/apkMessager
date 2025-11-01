package p000X;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* renamed from: X.PRl */
/* loaded from: classes10.dex */
public final class C51996PRl extends C51997PRm {
    public static final long serialVersionUID = 1;
    public int bytesLength;
    public int bytesOffset;

    private void readObject(ObjectInputStream in) throws InvalidObjectException {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    public Object writeReplace() {
        return new C51997PRm(A04());
    }
}
