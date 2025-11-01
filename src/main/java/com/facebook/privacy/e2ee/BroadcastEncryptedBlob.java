package com.facebook.privacy.e2ee;

import com.facebook.privacy.e2ee.EncryptedDEK;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.C18N;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.MHG;

/* loaded from: classes9.dex */
public class BroadcastEncryptedBlob {
    public final List _encryptedDEKs;
    public final byte[] encryptedData;
    public final MHG skeVersion;

    public BroadcastEncryptedBlob(MHG mhg, byte[] bArr, List list) {
        C18Q.A0W(mhg, bArr, list);
        this.skeVersion = mhg;
        this.encryptedData = bArr;
        this._encryptedDEKs = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        BroadcastEncryptedBlob broadcastEncryptedBlob = (BroadcastEncryptedBlob) obj;
        if (this.skeVersion == broadcastEncryptedBlob.skeVersion && Arrays.equals(this.encryptedData, broadcastEncryptedBlob.encryptedData)) {
            return C24750yX.areEqual(AbstractC12100Xa.A0s(this._encryptedDEKs, new EncryptedDEK.EncryptedDEKComparator()), AbstractC12100Xa.A0s(broadcastEncryptedBlob._encryptedDEKs, new EncryptedDEK.EncryptedDEKComparator()));
        }
        return false;
    }

    public final List getEncryptedDEKs() {
        List listUnmodifiableList = Collections.unmodifiableList(this._encryptedDEKs);
        C24750yX.A0C(listUnmodifiableList);
        return listUnmodifiableList;
    }

    public final byte[] getEncryptedData() {
        return this.encryptedData;
    }

    public final MHG getSKEVersion() {
        return this.skeVersion;
    }

    public final MHG getSkeVersion() {
        return this.skeVersion;
    }

    public int hashCode() {
        return C18N.A07(this._encryptedDEKs, (C18N.A06(this.skeVersion) + Arrays.hashCode(this.encryptedData)) * 31);
    }
}
