package com.encryptedbackups.dasmconfigcreator;

import com.facebook.msys.mcs.DasmConfigCreator;
import com.facebook.simplejni.NativeHolder;
import com.google.common.base.Preconditions;
import com.mcftypeholder.McfTypeHolder;
import p000X.C18M;
import p000X.C20050pB;
import p000X.C56697SSg;

/* loaded from: classes11.dex */
public class EncryptedBackupsDasmConfigCreator extends DasmConfigCreator {
    public static EncryptedBackupsDasmConfigCreator sInstance;

    static {
        C20050pB.loadLibrary("EncryptedBackupsDasmConfigCreator-jni");
    }

    private native McfTypeHolder createDasmConfigMcfTypeHolder();

    public static EncryptedBackupsDasmConfigCreator getInstance() {
        EncryptedBackupsDasmConfigCreator encryptedBackupsDasmConfigCreator = sInstance;
        if (encryptedBackupsDasmConfigCreator != null) {
            return encryptedBackupsDasmConfigCreator;
        }
        EncryptedBackupsDasmConfigCreator encryptedBackupsDasmConfigCreator2 = new EncryptedBackupsDasmConfigCreator();
        sInstance = encryptedBackupsDasmConfigCreator2;
        return encryptedBackupsDasmConfigCreator2;
    }

    @Override // com.facebook.msys.mcs.DasmConfigCreator
    public C56697SSg createDasmConfig() {
        McfTypeHolder mcfTypeHolderCreateDasmConfigMcfTypeHolder = createDasmConfigMcfTypeHolder();
        McfTypeHolder mcfTypeHolder = McfTypeHolder.$redex_init_class;
        C56697SSg c56697SSg = mcfTypeHolderCreateDasmConfigMcfTypeHolder.eligibleToConvertToTargetClass(C18M.A00(785)) ? new C56697SSg(30166406, mcfTypeHolderCreateDasmConfigMcfTypeHolder) : null;
        Preconditions.checkNotNull(c56697SSg);
        return c56697SSg;
    }

    @Override // com.facebook.msys.mcs.DasmConfigCreator
    public native NativeHolder initNativeHolder();
}
