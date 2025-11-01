package com.facebook.privacy.e2ee;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C24750yX;
import p000X.MHF;
import p000X.MHG;

/* loaded from: classes9.dex */
public final class EncryptedBlob {
    public static final Companion Companion = new Companion();
    public static final int ENCRYPTED_BLOB_VERSION_LENGTH = 4;
    public static final int ENCRYPTED_DATA_SIZE_LENGTH = 4;
    public static final int ENCRYPTED_DEK_LENGTH_VERSION1 = 104;
    public static final int PK_FINGER_PRINT_LENGTH = 64;
    public static final int encryptedBlobVersion = 1;
    public final byte[] _encryptedData;
    public final byte[] _encryptedDek;
    public final MHF pkeVersion;
    public final String receiverPKFingerPrint;
    public final MHG skeVersion;

    public EncryptedBlob(byte[] bArr, MHG mhg, byte[] bArr2, MHF mhf, String str) {
        AbstractC93764aE.A0k(1, bArr, bArr2, mhf);
        this.skeVersion = mhg;
        this.pkeVersion = mhf;
        this.receiverPKFingerPrint = str;
        this._encryptedDek = AbstractC44814L6t.A1a(bArr2);
        this._encryptedData = AbstractC44814L6t.A1a(bArr);
    }

    public static final EncryptedBlob readEncryptedBlob(InputStream inputStream) {
        return Companion.readEncryptedBlob(inputStream);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                EncryptedBlob encryptedBlob = (EncryptedBlob) obj;
                if (this.skeVersion != encryptedBlob.skeVersion || this.pkeVersion != encryptedBlob.pkeVersion || !Arrays.equals(this._encryptedData, encryptedBlob._encryptedData) || !Arrays.equals(this._encryptedDek, encryptedBlob._encryptedDek) || !C24750yX.areEqual(this.receiverPKFingerPrint, encryptedBlob.receiverPKFingerPrint)) {
                }
            }
            return false;
        }
        return true;
    }

    public final byte[] getEncryptedData() {
        return AbstractC44814L6t.A1a(this._encryptedData);
    }

    public final byte[] getEncryptedDek() {
        return AbstractC44814L6t.A1a(this._encryptedDek);
    }

    public final MHF getPkeVersion() {
        return this.pkeVersion;
    }

    public final String getReceiverPKFingerPrint() {
        return this.receiverPKFingerPrint;
    }

    public final MHG getSkeVersion() {
        return this.skeVersion;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.pkeVersion, AnonymousClass001.A03(this.skeVersion) * 31);
        String str = this.receiverPKFingerPrint;
        return ((((iA03 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this._encryptedData)) * 31) + Arrays.hashCode(this._encryptedDek);
    }

    public final void writeEncryptedBlob(OutputStream outputStream) throws IOException {
        C24750yX.A0G(outputStream, 0);
        outputStream.write(E2EEUtil.convertIntToByteArray(1));
        MHG mhg = this.skeVersion;
        C24750yX.A0F(mhg);
        outputStream.write(E2EEUtil.convertIntToByteArray(mhg.value));
        outputStream.write(E2EEUtil.convertIntToByteArray(this.pkeVersion.value));
        String str = this.receiverPKFingerPrint;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        outputStream.write(AbstractC44813L6s.A1Z("UTF-8", str));
        outputStream.write(AbstractC44814L6t.A1a(this._encryptedDek));
        outputStream.write(E2EEUtil.convertIntToByteArray(AbstractC44814L6t.A1a(this._encryptedData).length));
        outputStream.write(AbstractC44814L6t.A1a(this._encryptedData));
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        private final void validateDataAvailability(int i, int i2, String str) throws ClassNotFoundException {
            if (i != i2) {
                throw new ClassNotFoundException(AbstractC10760Rg.A0r(str, ". ExpectedLength: ", ", readLength: ", i, i2));
            }
        }

        public final EncryptedBlob readEncryptedBlob(InputStream inputStream) throws IOException, ClassNotFoundException {
            C24750yX.A0G(inputStream, 0);
            byte[] bArr = new byte[4];
            int i = inputStream.read(bArr, 0, 4);
            if (i == -1) {
                return null;
            }
            validateDataAvailability(4, i, "Unable to read EncryptedBlob version");
            ByteBuffer.wrap(bArr).getInt();
            byte[] bArr2 = new byte[4];
            validateDataAvailability(4, inputStream.read(bArr2, 0, 4), "Unable to read SKEVersion");
            MHG mhg = ByteBuffer.wrap(bArr2).getInt() == 1 ? MHG.A03 : MHG.A02;
            if (mhg == MHG.A02) {
                throw new ClassNotFoundException("SKEVersion is INVALID");
            }
            byte[] bArr3 = new byte[4];
            validateDataAvailability(4, inputStream.read(bArr3, 0, 4), "Unable to read PKEVersion");
            MHF mhf = ByteBuffer.wrap(bArr3).getInt() == 1 ? MHF.A03 : MHF.A02;
            if (mhf == MHF.A02) {
                throw new ClassNotFoundException("PKEVersion is INVALID");
            }
            byte[] bArr4 = new byte[64];
            int i2 = inputStream.read(bArr4, 0, 64);
            String strA0v = AbstractC44810L6p.A0v(bArr4);
            validateDataAvailability(64, i2, "Unable to read finger print");
            byte[] bArr5 = new byte[EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1];
            validateDataAvailability(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, inputStream.read(bArr5, 0, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), "Unable to read encrypted dek");
            byte[] bArr6 = new byte[4];
            validateDataAvailability(4, inputStream.read(bArr6, 0, 4), "Unable to read encrypted data length value");
            int i3 = ByteBuffer.wrap(bArr6).getInt();
            byte[] bArr7 = new byte[i3];
            validateDataAvailability(i3, inputStream.read(bArr7, 0, i3), "Unable to read encrypted data");
            return new EncryptedBlob(bArr7, mhg, bArr5, mhf, strA0v);
        }

        public Companion() {
        }
    }
}
