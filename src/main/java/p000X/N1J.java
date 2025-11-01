package p000X;

import com.facebook.messenger.securemessage.utils.CryptoProviderHelper;

/* loaded from: classes9.dex */
public final class N1J {
    public final synchronized byte[] A00(String str, String str2, byte[] bArr) {
        byte[] bArrA02;
        C24750yX.A0G(str, 0);
        bArrA02 = C48711NMd.A02(str, str2);
        return bArrA02 != null ? CryptoProviderHelper.createCbcHmacDecryptedDataHandler(bArrA02, bArr) : null;
    }

    public final synchronized void clearThreadsDbCacherKey(String str) {
        C24750yX.A0G(str, 0);
        C48711NMd.A00(str, "threads_db_cacher_key");
    }
}
