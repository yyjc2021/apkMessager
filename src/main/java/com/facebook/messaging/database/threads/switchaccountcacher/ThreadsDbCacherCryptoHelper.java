package com.facebook.messaging.database.threads.switchaccountcacher;

import com.facebook.messenger.securemessage.utils.CryptoProviderHelper;
import p000X.AbstractC44811L6q;
import p000X.C18960nH;
import p000X.C1O7;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C48711NMd;
import p000X.N1J;

/* loaded from: classes9.dex */
public final class ThreadsDbCacherCryptoHelper {
    public final C273418w A00 = C273518x.A00(16576);
    public final C273418w A01 = C273318u.A00(676);
    public static final N1J A03 = new N1J();
    public static final C1O7 A02 = new C1O7("".getBytes(C1O7.A01));

    public final class DEKNotAvailableException extends RuntimeException {
    }

    public final class ThreadsDbCacherKeyNotAvailableException extends RuntimeException {
    }

    public static final synchronized void clearThreadsDbCacherKey(String str) {
        A03.clearThreadsDbCacherKey(str);
    }

    public final synchronized byte[] generateAndSaveNewThreadsDbCacherKey(String str) {
        byte[] bArr;
        byte[] bArr2;
        C24750yX.A0G(str, 0);
        synchronized (ThreadsDbCacherDEKConfigureSetter.A02) {
            try {
                bArr = ThreadsDbCacherDEKConfigureSetter.A01;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bArr.length == 0) {
            throw new DEKNotAvailableException("Cannot get DEK");
        }
        bArr2 = new byte[32];
        AbstractC44811L6q.A1T(bArr2);
        synchronized (A03) {
            try {
                byte[] bArrCreateCbcHmacEncryptedDataHandler = CryptoProviderHelper.createCbcHmacEncryptedDataHandler(bArr2, bArr);
                if (bArrCreateCbcHmacEncryptedDataHandler != null) {
                    C48711NMd.A01(str, "threads_db_cacher_key", bArrCreateCbcHmacEncryptedDataHandler);
                } else {
                    C18960nH.A0O("ThreadsDbCacherCryptoHelper", "Skip writing encrypted data with key %s into sharedPrefs", "threads_db_cacher_key");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArr2;
    }

    public final synchronized byte[] getAndDecryptStoredThreadsDbCacherKey(String str) {
        byte[] bArr;
        byte[] bArrA00;
        C24750yX.A0G(str, 0);
        synchronized (ThreadsDbCacherDEKConfigureSetter.A02) {
            try {
                bArr = ThreadsDbCacherDEKConfigureSetter.A01;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bArr.length == 0) {
            throw new DEKNotAvailableException("Cannot get DEK");
        }
        bArrA00 = A03.A00(str, "threads_db_cacher_key", bArr);
        if (bArrA00 == null || bArrA00.length != 32) {
            throw new ThreadsDbCacherKeyNotAvailableException("Cannot get threads db cacher key");
        }
        return bArrA00;
    }
}
