package com.facebook.privacy.e2ee.backupregister;

import com.facebook.privacy.aptcrypto.PublicKeyEncryption;
import com.facebook.privacy.e2ee.DevicePKEKeypair;
import com.facebook.privacy.e2ee.E2eeLoggingConstants;
import com.facebook.privacy.e2ee.E2eeQplLogger;
import com.facebook.privacy.e2ee.PublicKeyType;
import com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider;
import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupContants;
import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException;
import com.facebook.privacy.e2ee.genericimpl.backup.common.VestaServerInitResponse;
import com.facebook.vesta.VestaClient;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC22361AkM;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC56224RyX;
import p000X.AbstractC93734aB;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C46848MSs;
import p000X.C56852SYu;
import p000X.MLX;
import p000X.Sff;

/* loaded from: classes11.dex */
public class VestaBackupKeypairRegisterModule {
    public static final String ALREADY_REGISTERED = "Already Registered";
    public static final Companion Companion = new Companion();
    public static final String REGISTER_ISLAND_ED25519_PUB_KEY_INVALID = "Register Island Public ED25519 Key Is Invalid";
    public static final String REGISTER_ISLAND_OPAQUE_PUB_KEY_INVALID = "Register Island Public OPAQUE Key Is Invalid";
    public static final String REGISTER_ISLAND_PUB_RSA_KEY_INVALID = "Register Island Public RSA Key Is Invalid";
    public static final String VESTA_CLIENT_EXCEPTION_PREFIX = "VestaClientException: ";
    public static final String VESTA_SERVER_REGISTER_FAILURE = "Vesta Server Register Failure";
    public final E2eeQplLogger e2eeQplLogger;
    public final AtomicInteger loggingId;
    public final IVestaServerRegisterProvider vestaServerRegisterProvider;

    public interface Callback {
        void onFailure(BackupException backupException, DevicePKEKeypair devicePKEKeypair);

        void onSuccess(DevicePKEKeypair devicePKEKeypair);
    }

    public VestaBackupKeypairRegisterModule(IVestaServerRegisterProvider iVestaServerRegisterProvider, E2eeQplLogger e2eeQplLogger) {
        C18P.A1I(iVestaServerRegisterProvider, e2eeQplLogger);
        this.vestaServerRegisterProvider = iVestaServerRegisterProvider;
        this.e2eeQplLogger = e2eeQplLogger;
        this.loggingId = AbstractC36437HSs.A16();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginAndFinishRegister(final RegisterBackupKeypairInput registerBackupKeypairInput, final byte[] bArr, final byte[] bArr2, final DevicePKEKeypair devicePKEKeypair, final Callback callback, final int i) {
        try {
            String str = registerBackupKeypairInput.pin;
            final Sff sffBeginRegister = VestaClient.beginRegister(str == null ? BackupContants.DEFAULT_PASSWORD : AbstractC44813L6s.A1Z("UTF-8", str));
            this.e2eeQplLogger.markerPoint(836646278, i, E2eeLoggingConstants.BEGIN_REGISTER_VESTA_CLIENT);
            IVestaServerRegisterProvider iVestaServerRegisterProvider = this.vestaServerRegisterProvider;
            String str2 = registerBackupKeypairInput.productUseCase;
            String str3 = registerBackupKeypairInput.clientId;
            byte[] bArr3 = sffBeginRegister.A01;
            C24750yX.A0B(bArr3);
            iVestaServerRegisterProvider.beginRegister(str2, str3, bArr3, new IVestaServerRegisterProvider.BeginRegisterCallback() { // from class: com.facebook.privacy.e2ee.backupregister.VestaBackupKeypairRegisterModule.beginAndFinishRegister.1
                @Override // com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider.BeginRegisterCallback
                public void onFailure(Throwable th) {
                    C24750yX.A0G(th, 0);
                    VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerAnnotateFailure(836646278, i, th, null);
                    VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerEnd(836646278, i, (short) 3);
                    callback.onFailure(new BackupException(BackupException.BackupExceptionType.NETWORK_PROVIDER_ERROR, th), devicePKEKeypair);
                }

                @Override // com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider.BeginRegisterCallback
                public void onSuccess(VestaServerBeginRegisterResponse vestaServerBeginRegisterResponse) throws C56852SYu {
                    C24750yX.A0G(vestaServerBeginRegisterResponse, 0);
                    VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerPoint(836646278, i, E2eeLoggingConstants.BEGIN_REGISTER_NETWORK_CALL);
                    VestaBackupKeypairRegisterModule vestaBackupKeypairRegisterModule = VestaBackupKeypairRegisterModule.this;
                    RegisterBackupKeypairInput registerBackupKeypairInput2 = registerBackupKeypairInput;
                    byte[] bArr4 = sffBeginRegister.A01;
                    C24750yX.A0B(bArr4);
                    byte[] bArr5 = sffBeginRegister.A00;
                    C24750yX.A0B(bArr5);
                    vestaBackupKeypairRegisterModule.finishRegister(registerBackupKeypairInput2, vestaServerBeginRegisterResponse, bArr4, bArr5, bArr, bArr2, devicePKEKeypair, callback, i);
                }
            });
        } catch (C56852SYu e) {
            String strA00 = C56852SYu.A00(e);
            this.e2eeQplLogger.markerAnnotateFailure(836646278, i, null, strA00);
            this.e2eeQplLogger.markerEnd(836646278, i, (short) 3);
            callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, strA00), devicePKEKeypair);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0069: INVOKE 
      (r5v0 ?? I:com.facebook.privacy.e2ee.E2eeQplLogger)
      (r0v0 ?? I:int)
      (r1 I:int)
      (r4 I:java.lang.Throwable)
      (r6 I:java.lang.String)
     VIRTUAL call: com.facebook.privacy.e2ee.E2eeQplLogger.markerAnnotateFailure(int, int, java.lang.Throwable, java.lang.String):void A[MD:(int, int, java.lang.Throwable, java.lang.String):void (m)], block:B:10:0x0062 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0078: INVOKE 
      (r2 I:com.facebook.privacy.e2ee.backupregister.VestaBackupKeypairRegisterModule$Callback)
      (r0 I:com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException)
      (r3 I:com.facebook.privacy.e2ee.DevicePKEKeypair)
     INTERFACE call: com.facebook.privacy.e2ee.backupregister.VestaBackupKeypairRegisterModule.Callback.onFailure(com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException, com.facebook.privacy.e2ee.DevicePKEKeypair):void A[MD:(com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException, com.facebook.privacy.e2ee.DevicePKEKeypair):void (m)], block:B:10:0x0062 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0078: INVOKE 
      (r2v0 ?? I:com.facebook.privacy.e2ee.backupregister.VestaBackupKeypairRegisterModule$Callback)
      (r0v2 ?? I:com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException)
      (r3 I:com.facebook.privacy.e2ee.DevicePKEKeypair)
     INTERFACE call: com.facebook.privacy.e2ee.backupregister.VestaBackupKeypairRegisterModule.Callback.onFailure(com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException, com.facebook.privacy.e2ee.DevicePKEKeypair):void A[MD:(com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException, com.facebook.privacy.e2ee.DevicePKEKeypair):void (m)], block:B:10:0x0062 */
    public final void finishRegister(RegisterBackupKeypairInput registerBackupKeypairInput, VestaServerBeginRegisterResponse vestaServerBeginRegisterResponse, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, final DevicePKEKeypair devicePKEKeypair, final Callback callback, final int i) throws C56852SYu {
        int iMarkerAnnotateFailure;
        Callback callbackOnFailure;
        DevicePKEKeypair devicePKEKeypairOnFailure;
        try {
            byte[] bArrA1a = AbstractC44814L6t.A1a(vestaServerBeginRegisterResponse._opaqueR2);
            byte[] bArrA1a2 = AbstractC44814L6t.A1a(vestaServerBeginRegisterResponse._opaqueR2Sig);
            byte[] bArrSerializeDevicePKEKeypair = devicePKEKeypair.serializeDevicePKEKeypair();
            byte[] bArrA1a3 = AbstractC44814L6t.A1a(vestaServerBeginRegisterResponse._opaqueChallenge);
            byte b = registerBackupKeypairInput.maxLoginAttemptOrZero;
            VestaClient vestaClient = VestaClient.$redex_init_class;
            byte[] bArr5 = new byte[4096];
            int iFinishRegisterNative = VestaClient.finishRegisterNative(bArr, bArrA1a, bArrA1a2, bArr4, bArr2, bArrSerializeDevicePKEKeypair, bArrA1a3, bArr3, b, bArr5);
            if (iFinishRegisterNative != 0) {
                throw new C56852SYu(iFinishRegisterNative);
            }
            byte[] bArr6 = VestaClient.parseNativeResults(bArr5)[0];
            this.e2eeQplLogger.markerPoint(836646278, i, E2eeLoggingConstants.FINISH_REGISTER_VESTA_CLIENT);
            IVestaServerRegisterProvider iVestaServerRegisterProvider = this.vestaServerRegisterProvider;
            String str = registerBackupKeypairInput.productUseCase;
            String str2 = registerBackupKeypairInput.clientId;
            C24750yX.A0B(bArr6);
            iVestaServerRegisterProvider.finishRegister(str, str2, bArr6, registerBackupKeypairInput.userMetaData, new IVestaServerRegisterProvider.FinishRegisterCallback() { // from class: com.facebook.privacy.e2ee.backupregister.VestaBackupKeypairRegisterModule.finishRegister.1
                @Override // com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider.FinishRegisterCallback
                public void onFailure(Throwable th) {
                    C24750yX.A0G(th, 0);
                    VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerAnnotateFailure(836646278, i, th, null);
                    VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerEnd(836646278, i, (short) 3);
                    callback.onFailure(new BackupException(BackupException.BackupExceptionType.NETWORK_PROVIDER_ERROR, th), devicePKEKeypair);
                }

                @Override // com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider.FinishRegisterCallback
                public void onSuccess(VestaServerFinishRegisterResponse vestaServerFinishRegisterResponse) {
                    C24750yX.A0G(vestaServerFinishRegisterResponse, 0);
                    VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerPoint(836646278, i, E2eeLoggingConstants.FINISH_REGISTER_NETWORK_CALL);
                    boolean z = vestaServerFinishRegisterResponse.registerSuccess;
                    E2eeQplLogger e2eeQplLogger = VestaBackupKeypairRegisterModule.this.e2eeQplLogger;
                    int i2 = i;
                    if (z) {
                        e2eeQplLogger.markerEnd(836646278, i2, (short) 2);
                        callback.onSuccess(devicePKEKeypair);
                    } else {
                        e2eeQplLogger.markerAnnotateFailure(836646278, i2, null, "VESTA_SERVER_ERROR");
                        VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerEnd(836646278, i, (short) 3);
                        callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_SERVER_ERROR, "Vesta Server Register Failure"), devicePKEKeypair);
                    }
                }
            });
        } catch (C56852SYu e) {
            String strA00 = C56852SYu.A00(e);
            this.e2eeQplLogger.markerAnnotateFailure(836646278, iMarkerAnnotateFailure, null, strA00);
            this.e2eeQplLogger.markerEnd(836646278, iMarkerAnnotateFailure, (short) 3);
            callbackOnFailure.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, strA00), devicePKEKeypairOnFailure);
        }
    }

    private final void registerBackupKeypairHelper(final RegisterBackupKeypairInput registerBackupKeypairInput, final DevicePKEKeypair devicePKEKeypair, final Callback callback, final boolean z, final int i) {
        this.vestaServerRegisterProvider.initRegister(registerBackupKeypairInput.productUseCase, registerBackupKeypairInput.clientId, new IVestaServerRegisterProvider.InitRegisterCallback() { // from class: com.facebook.privacy.e2ee.backupregister.VestaBackupKeypairRegisterModule.registerBackupKeypairHelper.1
            @Override // com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider.InitRegisterCallback
            public void onFailure(Throwable th) {
                C24750yX.A0G(th, 0);
                VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerAnnotateFailure(836646278, i, th, null);
                VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerEnd(836646278, i, (short) 3);
                callback.onFailure(new BackupException(BackupException.BackupExceptionType.NETWORK_PROVIDER_ERROR, th), devicePKEKeypair);
            }

            @Override // com.facebook.privacy.e2ee.backupregister.IVestaServerRegisterProvider.InitRegisterCallback
            public void onSuccess(VestaServerInitResponse vestaServerInitResponse) {
                C24750yX.A0G(vestaServerInitResponse, 0);
                VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerPoint(836646278, i, E2eeLoggingConstants.INIT_REGISTER_NETWORK_CALL);
                if (vestaServerInitResponse.isRegistered && !z) {
                    VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerAnnotateFailure(836646278, i, null, "ALREADY_REGISTERED");
                    VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerEnd(836646278, i, (short) 3376);
                    callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ALREADY_REGISTERED, "Already Registered"), null);
                    return;
                }
                try {
                    if (!VestaClient.validateHsmKey(AbstractC44814L6t.A1a(vestaServerInitResponse._islandRsaPub), AbstractC44814L6t.A1a(vestaServerInitResponse._islandRsaPubSignature))) {
                        VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerAnnotateFailure(836646278, i, null, "ISLAND_PUB_RSA_KEY_INVALID");
                        VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerEnd(836646278, i, (short) 3);
                        callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ISLAND_PUB_RSA_KEY_INVALID, "Register Island Public RSA Key Is Invalid"), devicePKEKeypair);
                        return;
                    }
                    VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerPoint(836646278, i, E2eeLoggingConstants.VERIFY_ISLAND_RSA_KEY);
                    if (!VestaClient.validateHsmKey(vestaServerInitResponse.islandEd25519Pub, vestaServerInitResponse.islandEd25519PubSignature)) {
                        VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerAnnotateFailure(836646278, i, null, "ISLAND_PUB_ED25519_KEY_INVALID");
                        VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerEnd(836646278, i, (short) 3);
                        callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ISLAND_PUB_ED25519_KEY_INVALID, "Register Island Public ED25519 Key Is Invalid"), devicePKEKeypair);
                        return;
                    }
                    VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerPoint(836646278, i, E2eeLoggingConstants.VERIFY_ISLAND_ED25519_KEY);
                    if (VestaClient.validateHsmKey(AbstractC44814L6t.A1a(vestaServerInitResponse._opaquePub), AbstractC44814L6t.A1a(vestaServerInitResponse._opaquePubSignature))) {
                        VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerPoint(836646278, i, E2eeLoggingConstants.VERIFY_ISLAND_OPAQUE_KEY);
                        VestaBackupKeypairRegisterModule.this.beginAndFinishRegister(registerBackupKeypairInput, AbstractC44814L6t.A1a(vestaServerInitResponse._islandRsaPub), vestaServerInitResponse.islandEd25519Pub, devicePKEKeypair, callback, i);
                    } else {
                        VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerAnnotateFailure(836646278, i, null, "ISLAND_OPAQUE_PUB_KEY_INVALID");
                        VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerEnd(836646278, i, (short) 3);
                        callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ISLAND_OPAQUE_PUB_KEY_INVALID, VestaBackupKeypairRegisterModule.REGISTER_ISLAND_OPAQUE_PUB_KEY_INVALID), devicePKEKeypair);
                    }
                } catch (C56852SYu e) {
                    String strA00 = C56852SYu.A00(e);
                    VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerAnnotateFailure(836646278, i, null, strA00);
                    VestaBackupKeypairRegisterModule.this.e2eeQplLogger.markerEnd(836646278, i, (short) 3);
                    callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, strA00), devicePKEKeypair);
                }
            }
        });
    }

    public final void registerBackupKeypair(DevicePKEKeypair devicePKEKeypair, RegisterBackupKeypairInput registerBackupKeypairInput, Callback callback) {
        C24750yX.A0G(devicePKEKeypair, 0);
        C18P.A1I(registerBackupKeypairInput, callback);
        int andIncrement = this.loggingId.getAndIncrement();
        this.e2eeQplLogger.markerStart(836646278, andIncrement);
        this.e2eeQplLogger.markerAnnotate(836646278, andIncrement, E2eeLoggingConstants.ANNOTATION_REGISTRATION_MODE, E2eeLoggingConstants.REGISTRATION_KEYPAIR_OVERRIDE_MODE);
        registerBackupKeypairHelper(registerBackupKeypairInput, devicePKEKeypair, callback, false, andIncrement);
    }

    public final void reregisterBackupKeypair(RegisterBackupKeypairInput registerBackupKeypairInput, DevicePKEKeypair devicePKEKeypair, Callback callback) {
        boolean zA1a = AbstractC22361AkM.A1a(registerBackupKeypairInput, devicePKEKeypair, callback);
        int andIncrement = this.loggingId.getAndIncrement();
        this.e2eeQplLogger.markerStart(836646278, andIncrement);
        this.e2eeQplLogger.markerAnnotate(836646278, andIncrement, E2eeLoggingConstants.ANNOTATION_REGISTRATION_MODE, E2eeLoggingConstants.REGISTRATION_CHANGE_PIN_MODE);
        registerBackupKeypairHelper(registerBackupKeypairInput, devicePKEKeypair, callback, zA1a, andIncrement);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }

    public final void registerBackupKeypair(RegisterBackupKeypairInput registerBackupKeypairInput, Callback callback) {
        C18O.A1K(registerBackupKeypairInput, 0, callback);
        int andIncrement = this.loggingId.getAndIncrement();
        this.e2eeQplLogger.markerStart(836646278, andIncrement);
        this.e2eeQplLogger.markerAnnotate(836646278, andIncrement, E2eeLoggingConstants.ANNOTATION_REGISTRATION_MODE, E2eeLoggingConstants.REGISTRATION_REGULAR_MODE);
        try {
            C46848MSs c46848MSsGeneratePKEKeypair = PublicKeyEncryption.generatePKEKeypair(registerBackupKeypairInput.pkeVersion);
            registerBackupKeypairHelper(registerBackupKeypairInput, new DevicePKEKeypair(c46848MSsGeneratePKEKeypair.A00, PublicKeyType.FOR_BACKUP, AbstractC44814L6t.A1a(c46848MSsGeneratePKEKeypair.A01), AbstractC44814L6t.A1a(c46848MSsGeneratePKEKeypair.A02), (int) AbstractC93734aB.A07(System.currentTimeMillis()), registerBackupKeypairInput.keyPairVersion), callback, false, andIncrement);
        } catch (MLX e) {
            this.e2eeQplLogger.markerAnnotateFailure(836646278, andIncrement, e, null);
            this.e2eeQplLogger.markerEnd(836646278, andIncrement, (short) 3);
            callback.onFailure(new BackupException(BackupException.BackupExceptionType.E2EE_CRYPTO_LIB_ERROR, e), null);
        }
    }
}
