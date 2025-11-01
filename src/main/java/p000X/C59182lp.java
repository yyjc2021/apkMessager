package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.PersistentSSLCacheSettings;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.2lp */
/* loaded from: classes2.dex */
public final class C59182lp implements InterfaceC876346d {
    public PersistentSSLCacheSettings A00;

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        String str;
        String str2;
        C24750yX.A0G(file, 1);
        PersistentSSLCacheSettings persistentSSLCacheSettings = this.A00;
        if (persistentSSLCacheSettings == null || (str2 = persistentSSLCacheSettings.filename) == null) {
            str = "DNS cache path not configured";
        } else {
            File fileA0G = AnonymousClass001.A0G(str2);
            if (fileA0G.exists()) {
                FileInputStream fileInputStream = new FileInputStream(fileA0G);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = fileInputStream.read(bArr);
                                if (i <= 0) {
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                    return LVP.A00;
                                }
                                fileOutputStream.write(bArr, 0, i);
                            }
                        } catch (Throwable th) {
                            fileInputStream.close();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        fileOutputStream.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            } else {
                str = "DNS cache file does not exist";
            }
        }
        return new LVO(str);
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "liger_dns_cache.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        C1BN.A09();
        return !C18N.A1X(C1CO.A08(), 36310581233713787L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "LigerCacheLog";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
