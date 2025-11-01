package com.facebook.privacy.e2ee.backupregister;

import com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider;
import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupContants;
import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException;
import com.facebook.privacy.e2ee.genericimpl.backup.common.VestaServerInitResponse;
import com.facebook.vesta.VestaClient;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC22361AkM;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC56224RyX;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C56852SYu;
import p000X.Sff;

/* loaded from: classes11.dex */
public final class VestaBackupSecretRegisterModule {
    public static final String ALREADY_REGISTERED = "Already Registered";
    public static final Companion Companion = new Companion();
    public static final String REGISTER_ISLAND_ED25519_PUB_KEY_INVALID = "Register Island Public ED25519 Key Is Invalid";
    public static final String REGISTER_ISLAND_PUB_RSA_KEY_INVALID = "Register Island Public RSA Key Is Invalid";
    public static final String VESTA_CLIENT_EXCEPTION_PREFIX = "VestaClientException: ";
    public static final String VESTA_SERVER_REGISTER_FAILURE = "Vesta Server Register Failure";
    public final IVestaServerRegisterProvider vestaServerRegisterProvider;

    public interface Callback {
        void onFailure(BackupException backupException);

        void onSuccess();
    }

    public VestaBackupSecretRegisterModule(IVestaServerRegisterProvider iVestaServerRegisterProvider) {
        C24750yX.A0G(iVestaServerRegisterProvider, 1);
        this.vestaServerRegisterProvider = iVestaServerRegisterProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginAndFinishRegister(final RegisterBackupSecretInput registerBackupSecretInput, final byte[] bArr, final byte[] bArr2, final byte[] bArr3, final Callback callback) {
        try {
            String str = registerBackupSecretInput.pin;
            final Sff sffBeginRegister = VestaClient.beginRegister(str == null ? BackupContants.DEFAULT_PASSWORD : AbstractC44813L6s.A1Z("UTF-8", str));
            IVestaServerRegisterProvider iVestaServerRegisterProvider = this.vestaServerRegisterProvider;
            String str2 = registerBackupSecretInput.productUseCase;
            String str3 = registerBackupSecretInput.clientId;
            byte[] bArr4 = sffBeginRegister.A01;
            C24750yX.A0B(bArr4);
            iVestaServerRegisterProvider.beginRegister(str2, str3, bArr4, new IVestaServerRegisterProvider.BeginRegisterCallback() { // from class: com.facebook.privacy.e2ee.backupregister.VestaBackupSecretRegisterModule.beginAndFinishRegister.1
                @Override // com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider.BeginRegisterCallback
                public void onFailure(Throwable th) {
                    C24750yX.A0G(th, 0);
                    callback.onFailure(new BackupException(BackupException.BackupExceptionType.NETWORK_PROVIDER_ERROR, th));
                }

                @Override // com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider.BeginRegisterCallback
                public void onSuccess(VestaServerBeginRegisterResponse vestaServerBeginRegisterResponse) throws C56852SYu {
                    C24750yX.A0G(vestaServerBeginRegisterResponse, 0);
                    VestaBackupSecretRegisterModule vestaBackupSecretRegisterModule = VestaBackupSecretRegisterModule.this;
                    RegisterBackupSecretInput registerBackupSecretInput2 = registerBackupSecretInput;
                    byte[] bArr5 = sffBeginRegister.A01;
                    C24750yX.A0B(bArr5);
                    byte[] bArr6 = sffBeginRegister.A00;
                    C24750yX.A0B(bArr6);
                    vestaBackupSecretRegisterModule.finishRegister(registerBackupSecretInput2, vestaServerBeginRegisterResponse, bArr5, bArr6, bArr, bArr2, bArr3, callback);
                }
            });
        } catch (C56852SYu e) {
            callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, C56852SYu.A00(e)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0057: INVOKE 
      (r1 I:com.facebook.privacy.e2ee.backupregister.VestaBackupSecretRegisterModule$Callback)
      (r0 I:com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException)
     INTERFACE call: com.facebook.privacy.e2ee.backupregister.VestaBackupSecretRegisterModule.Callback.onFailure(com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException):void A[MD:(com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException):void (m)], block:B:9:0x004d */
    public final void finishRegister(RegisterBackupSecretInput registerBackupSecretInput, VestaServerBeginRegisterResponse vestaServerBeginRegisterResponse, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, final Callback callback) throws C56852SYu {
        Callback callbackOnFailure;
        try {
            byte[] bArrA1a = AbstractC44814L6t.A1a(vestaServerBeginRegisterResponse._opaqueR2);
            byte[] bArrA1a2 = AbstractC44814L6t.A1a(vestaServerBeginRegisterResponse._opaqueR2Sig);
            byte[] bArrA1a3 = AbstractC44814L6t.A1a(vestaServerBeginRegisterResponse._opaqueChallenge);
            byte b = registerBackupSecretInput.maxLoginAttemptOrZero;
            VestaClient vestaClient = VestaClient.$redex_init_class;
            byte[] bArr6 = new byte[4096];
            int iFinishRegisterNative = VestaClient.finishRegisterNative(bArr, bArrA1a, bArrA1a2, bArr4, bArr2, bArr5, bArrA1a3, bArr3, b, bArr6);
            if (iFinishRegisterNative != 0) {
                throw new C56852SYu(iFinishRegisterNative);
            }
            byte[] bArr7 = VestaClient.parseNativeResults(bArr6)[0];
            IVestaServerRegisterProvider iVestaServerRegisterProvider = this.vestaServerRegisterProvider;
            String str = registerBackupSecretInput.productUseCase;
            String str2 = registerBackupSecretInput.clientId;
            C24750yX.A0B(bArr7);
            iVestaServerRegisterProvider.finishRegister(str, str2, bArr7, registerBackupSecretInput.userMetaData, new IVestaServerRegisterProvider.FinishRegisterCallback() { // from class: com.facebook.privacy.e2ee.backupregister.VestaBackupSecretRegisterModule.finishRegister.1
                @Override // com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider.FinishRegisterCallback
                public void onFailure(Throwable th) {
                    C24750yX.A0G(th, 0);
                    callback.onFailure(new BackupException(BackupException.BackupExceptionType.NETWORK_PROVIDER_ERROR, th));
                }

                @Override // com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider.FinishRegisterCallback
                public void onSuccess(VestaServerFinishRegisterResponse vestaServerFinishRegisterResponse) {
                    C24750yX.A0G(vestaServerFinishRegisterResponse, 0);
                    boolean z = vestaServerFinishRegisterResponse.registerSuccess;
                    Callback callback2 = callback;
                    if (z) {
                        callback2.onSuccess();
                    } else {
                        callback2.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_SERVER_ERROR, "Vesta Server Register Failure"));
                    }
                }
            });
        } catch (C56852SYu e) {
            callbackOnFailure.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, C56852SYu.A00(e)));
        }
    }

    private final void registerBackupSecretHelper(final RegisterBackupSecretInput registerBackupSecretInput, final byte[] bArr, final Callback callback, final boolean z) {
        this.vestaServerRegisterProvider.initRegister(registerBackupSecretInput.productUseCase, registerBackupSecretInput.clientId, new IVestaServerRegisterProvider.InitRegisterCallback() { // from class: com.facebook.privacy.e2ee.backupregister.VestaBackupSecretRegisterModule.registerBackupSecretHelper.1
            @Override // com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider.InitRegisterCallback
            public void onFailure(Throwable th) {
                C24750yX.A0G(th, 0);
                callback.onFailure(new BackupException(BackupException.BackupExceptionType.NETWORK_PROVIDER_ERROR, th));
            }

            @Override // com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider.InitRegisterCallback
            public void onSuccess(VestaServerInitResponse vestaServerInitResponse) {
                Callback callback2;
                BackupException backupExceptionA0b;
                C24750yX.A0G(vestaServerInitResponse, 0);
                if (vestaServerInitResponse.isRegistered && !z) {
                    callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ALREADY_REGISTERED, "Already Registered"));
                    return;
                }
                try {
                    if (!VestaClient.validateHsmKey(AbstractC44814L6t.A1a(vestaServerInitResponse._islandRsaPub), AbstractC44814L6t.A1a(vestaServerInitResponse._islandRsaPubSignature))) {
                        callback2 = callback;
                        backupExceptionA0b = AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ISLAND_PUB_RSA_KEY_INVALID, "Register Island Public RSA Key Is Invalid");
                    } else if (!VestaClient.validateHsmKey(vestaServerInitResponse.islandEd25519Pub, vestaServerInitResponse.islandEd25519PubSignature)) {
                        callback2 = callback;
                        backupExceptionA0b = AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ISLAND_PUB_ED25519_KEY_INVALID, "Register Island Public ED25519 Key Is Invalid");
                    } else if (VestaClient.validateHsmKey(AbstractC44814L6t.A1a(vestaServerInitResponse._opaquePub), AbstractC44814L6t.A1a(vestaServerInitResponse._opaquePubSignature))) {
                        this.beginAndFinishRegister(registerBackupSecretInput, AbstractC44814L6t.A1a(vestaServerInitResponse._islandRsaPub), vestaServerInitResponse.islandEd25519Pub, bArr, callback);
                        return;
                    } else {
                        callback2 = callback;
                        backupExceptionA0b = AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ISLAND_OPAQUE_PUB_KEY_INVALID, VestaBackupKeypairRegisterModule.REGISTER_ISLAND_OPAQUE_PUB_KEY_INVALID);
                    }
                    callback2.onFailure(backupExceptionA0b);
                } catch (C56852SYu e) {
                    callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, C56852SYu.A00(e)));
                }
            }
        });
    }

    public final void reRegisterBackupSecret(RegisterBackupSecretInput registerBackupSecretInput, byte[] bArr, Callback callback) {
        registerBackupSecretHelper(registerBackupSecretInput, bArr, callback, AbstractC22361AkM.A1a(registerBackupSecretInput, bArr, callback));
    }

    public final void registerBackupSecret(RegisterBackupSecretInput registerBackupSecretInput, byte[] bArr, Callback callback) {
        C24750yX.A0G(registerBackupSecretInput, 0);
        C18P.A1I(bArr, callback);
        registerBackupSecretHelper(registerBackupSecretInput, bArr, callback, false);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }
}
