package p000X;

import java.io.File;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.URL;

/* renamed from: X.1nE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39281nE implements Serializable {
    public static final C39281nE A01;
    public static final C39281nE A02;
    public static final long serialVersionUID = 1;
    public final transient Object A00;
    public final boolean _isContentTextual;
    public final int _length;
    public final int _maxRawContentLength;
    public final int _offset;

    static {
        C38571le c38571le = C38571le.A00;
        A02 = new C39281nE(c38571le, null, -1, -1, false);
        A01 = new C39281nE(c38571le, null, -1, -1, false);
    }

    public C39281nE(C38571le c38571le, Object obj, int i, int i2, boolean z) {
        this._isContentTextual = z;
        this.A00 = obj;
        this._offset = i;
        this._length = i2;
        this._maxRawContentLength = c38571le._maxRawContentLength;
    }

    public static void A00(int[] iArr, int i) {
        int i2 = iArr[0];
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 >= i) {
            i2 = i;
        }
        iArr[0] = i2;
        int i3 = iArr[1];
        int i4 = i - i2;
        if (i3 < 0 || i3 > i4) {
            iArr[1] = i4;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && (obj instanceof C39281nE)) {
                C39281nE c39281nE = (C39281nE) obj;
                if (this._offset == c39281nE._offset && this._length == c39281nE._length) {
                    Object obj2 = c39281nE.A00;
                    Object obj3 = this.A00;
                    if (obj3 == null) {
                        if (obj2 == null) {
                        }
                    } else if (obj2 != null) {
                        if ((obj3 instanceof File) || (obj3 instanceof URL) || (obj3 instanceof URI)) {
                            return obj3.equals(obj2);
                        }
                        if (obj3 == obj2) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public Object readResolve() {
        return A02;
    }
}
