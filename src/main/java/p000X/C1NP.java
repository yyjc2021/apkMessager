package p000X;

import com.facebook.messenger.msys.filemanager.implementations.DeviceEncryptionKeyProviderImpl;

/* renamed from: X.1NP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1NP implements C46C {
    @Override // p000X.C46C
    public void D0U(byte[] bArr) {
        if (bArr == null) {
            C18960nH.A0E("com.facebook.messenger.msys.filemanager.implementations.DeviceEncryptionKeyProviderImpl", "mLoggedInUserDeviceEncryptionKey set with null keys");
        }
        DeviceEncryptionKeyProviderImpl.A00(bArr);
    }

    @Override // p000X.C46C
    public void DHB() {
        DeviceEncryptionKeyProviderImpl.A00(null);
    }
}
