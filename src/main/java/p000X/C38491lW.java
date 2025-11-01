package p000X;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* renamed from: X.1lW */
/* loaded from: classes2.dex */
public final class C38491lW implements AnonymousClass447, Serializable {
    public static final C38501lX A01 = C38501lX.A00;
    public static final long serialVersionUID = 1;
    public transient String A00;
    public volatile char[] _quotedChars;
    public volatile byte[] _quotedUTF8Ref;
    public volatile byte[] _unquotedUTF8Ref;
    public final String _value;

    public C38491lW(String str) {
        if (str == null) {
            throw AnonymousClass001.A0R("Null String illegal for SerializedString");
        }
        this._value = str;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        this.A00 = objectInputStream.readUTF();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeUTF(this._value);
    }

    @Override // p000X.AnonymousClass447
    public int A8l(byte[] bArr, int i) {
        byte[] bArrA02 = this._quotedUTF8Ref;
        if (bArrA02 == null) {
            bArrA02 = A01.A02(this._value);
            this._quotedUTF8Ref = bArrA02;
        }
        int length = bArrA02.length;
        if (i + length > bArr.length) {
            return -1;
        }
        System.arraycopy(bArrA02, 0, bArr, i, length);
        return length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return this._value.equals(((C38491lW) obj)._value);
    }

    public final int hashCode() {
        return this._value.hashCode();
    }

    public Object readResolve() {
        return new C38491lW(this.A00);
    }

    public final String toString() {
        return this._value;
    }
}
