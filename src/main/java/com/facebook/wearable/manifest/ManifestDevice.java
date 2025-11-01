package com.facebook.wearable.manifest;

import com.facebook.wearable.airshield.security.Hash;
import com.facebook.wearable.airshield.security.PublicKey;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC22363AkO;
import p000X.C24750yX;
import p000X.QTD;

/* loaded from: classes8.dex */
public final class ManifestDevice {
    public final long additionalScopes;
    public final String bleAddress;
    public final String btcMacAddress;
    public final Hash keyTag;
    public final PublicKey publicKey;
    public final byte[] stableId;
    public final byte[] vendorData;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ManifestDevice(PublicKey publicKey, Hash hash, byte[] bArr, String str, String str2, byte[] bArr2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j2 = j;
        byte[] bArr3 = bArr2;
        String str3 = str;
        byte[] bArr4 = bArr;
        Hash hashA00 = hash;
        if ((i & 2) != 0) {
            byte[] bArrRandomKey = new ManifestBuilder().randomKey();
            QTD qtd = Hash.Companion;
            hashA00 = QTD.A00(bArrRandomKey);
        }
        this(publicKey, hashA00, (i & 4) != 0 ? new byte[0] : bArr4, (i & 8) != 0 ? "" : str3, (i & 16) == 0 ? str2 : "", (i & 32) != 0 ? new byte[0] : bArr3, (i & 64) != 0 ? 0L : j2);
    }

    public final long getAdditionalScopes() {
        return this.additionalScopes;
    }

    public final String getBleAddress() {
        return this.bleAddress;
    }

    public final String getBtcMacAddress() {
        return this.btcMacAddress;
    }

    public final Hash getKeyTag() {
        return this.keyTag;
    }

    public final PublicKey getPublicKey() {
        return this.publicKey;
    }

    public final byte[] getStableId() {
        return this.stableId;
    }

    public final byte[] getVendorData() {
        return this.vendorData;
    }

    public ManifestDevice(PublicKey publicKey, Hash hash, byte[] bArr, String str, String str2, byte[] bArr2, long j) {
        C24750yX.A0G(publicKey, 1);
        AbstractC22363AkO.A1V(hash, bArr, str, str2, bArr2);
        this.publicKey = publicKey;
        this.keyTag = hash;
        this.vendorData = bArr;
        this.btcMacAddress = str;
        this.bleAddress = str2;
        this.stableId = bArr2;
        this.additionalScopes = j;
    }
}
