package p000X;

import com.google.common.base.Preconditions;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import redex.C$StoreFenceHelper;

/* renamed from: X.1JA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1JA extends L7E implements Serializable {
    public final int bytes;
    public final MessageDigest prototype;
    public final boolean supportsClone;
    public final String toString;

    public C1JA(String algorithmName, String toString) throws NoSuchAlgorithmException, CloneNotSupportedException {
        boolean z;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(algorithmName);
            this.prototype = messageDigest;
            this.bytes = messageDigest.getDigestLength();
            this.toString = toString;
            try {
                messageDigest.clone();
                z = true;
            } catch (CloneNotSupportedException unused) {
                z = false;
            }
            this.supportsClone = z;
        } catch (NoSuchAlgorithmException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // p000X.L7E
    public L78 A00() throws NoSuchAlgorithmException {
        if (this.supportsClone) {
            try {
                return new C1JC((MessageDigest) this.prototype.clone(), this.bytes);
            } catch (CloneNotSupportedException unused) {
            }
        }
        try {
            return new C1JC(MessageDigest.getInstance(this.prototype.getAlgorithm()), this.bytes);
        } catch (NoSuchAlgorithmException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    public String toString() {
        return this.toString;
    }

    public Object writeReplace() {
        String algorithm = this.prototype.getAlgorithm();
        int i = this.bytes;
        String str = this.toString;
        C72663Vq c72663Vq = new C72663Vq();
        c72663Vq.algorithmName = algorithm;
        c72663Vq.bytes = i;
        c72663Vq.toString = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c72663Vq;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1JA(String algorithmName, int bytes, String toString) throws NoSuchAlgorithmException, CloneNotSupportedException {
        boolean z;
        boolean z2;
        Preconditions.checkNotNull(toString);
        this.toString = toString;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(algorithmName);
            this.prototype = messageDigest;
            int digestLength = messageDigest.getDigestLength();
            if (bytes >= 4) {
                z = bytes <= digestLength;
            }
            Preconditions.checkArgument(z, "bytes (%s) must be >= 4 and < %s", bytes, digestLength);
            this.bytes = bytes;
            try {
                messageDigest.clone();
                z2 = true;
            } catch (CloneNotSupportedException unused) {
                z2 = false;
            }
            this.supportsClone = z2;
        } catch (NoSuchAlgorithmException e) {
            throw AnonymousClass001.A0J(e);
        }
    }
}
