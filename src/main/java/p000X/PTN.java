package p000X;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* loaded from: classes10.dex */
public final class PTN extends C51193OmM {
    public static final long serialVersionUID = 1;
    public int bytesLength;
    public int bytesOffset;

    private void readObject(ObjectInputStream in) throws InvalidObjectException {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    public Object writeReplace() {
        return new C51193OmM(A05());
    }
}
