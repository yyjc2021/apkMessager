package com.facebook.privacy.e2ee;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.MHG;

/* loaded from: classes9.dex */
public final class DeviceSymmetricKey {
    public final byte[] _secretKey;
    public final int creationTimeOnDevice;
    public final String skFingerPrint;
    public final MHG version;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeviceSymmetricKey(byte[] bArr, MHG mhg) {
        this(bArr, mhg, (int) AnonymousClass001.A06());
        C18P.A1I(bArr, mhg);
    }

    public final int getCreationTimeOnDevice() {
        return this.creationTimeOnDevice;
    }

    public final byte[] getSecretKey() {
        return AbstractC44814L6t.A1a(this._secretKey);
    }

    public final String getSkFingerPrint() {
        return this.skFingerPrint;
    }

    public final MHG getVersion() {
        return this.version;
    }

    public DeviceSymmetricKey(byte[] bArr, MHG mhg, int i) {
        C18P.A1I(bArr, mhg);
        this.version = mhg;
        this.creationTimeOnDevice = i;
        this._secretKey = AbstractC44814L6t.A1a(bArr);
        this.skFingerPrint = E2EEUtil.computeSkFingerPrint(bArr, mhg, i);
    }

    public /* synthetic */ DeviceSymmetricKey(byte[] bArr, MHG mhg, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, mhg, (i2 & 4) != 0 ? (int) AnonymousClass001.A06() : i);
    }
}
