package com.facebook.privacy.e2ee.backuprestore;

import com.facebook.privacy.e2ee.DevicePKEKeypair;
import com.facebook.privacy.e2ee.E2eeLoggingConstants;
import com.facebook.privacy.e2ee.E2eeQplLogger;
import com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider;
import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupContants;
import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException;
import com.facebook.privacy.e2ee.genericimpl.backup.common.VestaServerInitResponse;
import com.facebook.vesta.VestaClient;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56226RyZ;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C56852SYu;
import p000X.C57145Sgx;
import p000X.SUT;
import p000X.Sfe;

/* loaded from: classes11.dex */
public class VestaBackupKeypairRestoreModule {
    public static final Companion Companion = new Companion();
    public static final String LOGIN_NON_REGISTERED_VESTA_ACCOUNT = "Login non-registered vesta account";
    public static final String LOGIN_USER_PASSWORD_ATTEMPTS_EXHAUSTED = "User password attempts exhausted";
    public static final String RESTORED_PUBLIC_KEY_PAIR_BYTES_CANNOT_BE_DESERIALIZED = "Restored Public Key Pair Bytes Cannot Be Deserialized";
    public static final String RESTORE_ISLAND_ED25519_PUB_KEY_INVALID = "Restore Island Public ED25519 Key Is Invalid";
    public static final String RESTORE_ISLAND_OPAQUE_PUB_KEY_INVALID = "Restore Island Public OPAQUE Key Is Invalid";
    public static final String RESTORE_ISLAND_PUB_RSA_KEY_INVALID = "Restore Island Public RSA Key Is Invalid";
    public static final String VESTA_CLIENT_EXCEPTION_PREFIX = "VestaClientException: ";
    public static final String VESTA_CLIENT_INVALID_PASSWORD_EXCEPTION_PREFIX = "VestaClientInvalidPassword: ";
    public static final String VESTA_SERVER_LOGIN_FAILURE = "Vesta Server Login Failure";
    public final E2eeQplLogger e2eeQplLogger;
    public final AtomicInteger loggingId;
    public final IVestaServerRestoreProvider vestaServerRestoreProvider;

    public interface Callback {
        void onFailure(BackupException backupException, Integer num);

        void onSuccess(DevicePKEKeypair devicePKEKeypair);
    }

    /* renamed from: com.facebook.privacy.e2ee.backuprestore.VestaBackupKeypairRestoreModule$finishLogin$1 */
    public final class C02371 implements IVestaServerRestoreProvider.FinishLoginCallback {
        public final /* synthetic */ Callback $callback;
        public final /* synthetic */ int $loggingId;
        public final /* synthetic */ C57145Sgx $vestaClientFinishLoginResponse;
        public final /* synthetic */ VestaServerBeginLoginResponse $vestaServerBeginLoginResponse;

        public C02371(int i, Callback callback, C57145Sgx c57145Sgx, VestaServerBeginLoginResponse vestaServerBeginLoginResponse) {
            this.$loggingId = i;
            this.$callback = callback;
            this.$vestaClientFinishLoginResponse = c57145Sgx;
            this.$vestaServerBeginLoginResponse = vestaServerBeginLoginResponse;
        }

        @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider.FinishLoginCallback
        public void onFailure(Throwable th) {
            C24750yX.A0G(th, 0);
            VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerAnnotateFailure(836639441, this.$loggingId, th, null);
            VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerEnd(836639441, this.$loggingId, (short) 3);
            this.$callback.onFailure(new BackupException(BackupException.BackupExceptionType.NETWORK_PROVIDER_ERROR, th), this.$vestaServerBeginLoginResponse.loginAttemptsRemaining);
        }

        @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider.FinishLoginCallback
        public void onSuccess(VestaServerFinishLoginResponse vestaServerFinishLoginResponse) throws C56852SYu {
            C24750yX.A0G(vestaServerFinishLoginResponse, 0);
            VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerPoint(836639441, this.$loggingId, E2eeLoggingConstants.FINISH_LOGIN_NETWORK_CALL);
            if (!vestaServerFinishLoginResponse.loginSuccess) {
                AbstractC56226RyZ.A19(this, "VESTA_SERVER_ERROR");
                this.$callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_SERVER_ERROR, VestaBackupKeypairRestoreModule.VESTA_SERVER_LOGIN_FAILURE), vestaServerFinishLoginResponse.attemptsRemaining);
                return;
            }
            if (vestaServerFinishLoginResponse.getLoginPayload() == null) {
                AbstractC56226RyZ.A19(this, "VESTA_SERVER_ERROR");
                this.$callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_SERVER_ERROR, VestaBackupKeypairRestoreModule.VESTA_SERVER_LOGIN_FAILURE), vestaServerFinishLoginResponse.attemptsRemaining);
                return;
            }
            try {
                byte[] loginPayload = vestaServerFinishLoginResponse.getLoginPayload();
                C57145Sgx c57145Sgx = this.$vestaClientFinishLoginResponse;
                byte[] bArr = c57145Sgx.A02;
                byte[] bArr2 = c57145Sgx.A00;
                VestaClient vestaClient = VestaClient.$redex_init_class;
                byte[] bArr3 = new byte[4096];
                int iUnpackLoginPayloadNative = VestaClient.unpackLoginPayloadNative(loginPayload, bArr, bArr2, bArr3);
                if (iUnpackLoginPayloadNative != 0) {
                    throw new C56852SYu(iUnpackLoginPayloadNative);
                }
                byte[] bArr4 = VestaClient.parseNativeResults(bArr3)[0];
                VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerPoint(836639441, this.$loggingId, E2eeLoggingConstants.UNPACK_LOGIN_PAYLOAD);
                DevicePKEKeypair.Companion companion = DevicePKEKeypair.Companion;
                C24750yX.A0B(bArr4);
                DevicePKEKeypair devicePKEKeypairDeserializeDevicePKEKeypair = companion.deserializeDevicePKEKeypair(bArr4);
                if (devicePKEKeypairDeserializeDevicePKEKeypair != null) {
                    VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerEnd(836639441, this.$loggingId, (short) 2);
                    this.$callback.onSuccess(devicePKEKeypairDeserializeDevicePKEKeypair);
                } else {
                    VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerAnnotateFailure(836639441, this.$loggingId, null, "BACKUP_KEY_PAIR_SERIALIZATION_ERROR");
                    VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerEnd(836639441, this.$loggingId, (short) 3);
                    this.$callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.BACKUP_KEY_PAIR_SERIALIZATION_ERROR, VestaBackupKeypairRestoreModule.RESTORED_PUBLIC_KEY_PAIR_BYTES_CANNOT_BE_DESERIALIZED), vestaServerFinishLoginResponse.attemptsRemaining);
                }
            } catch (C56852SYu e) {
                String strA00 = C56852SYu.A00(e);
                AbstractC56226RyZ.A19(this, strA00);
                this.$callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, strA00), vestaServerFinishLoginResponse.attemptsRemaining);
            }
        }
    }

    public VestaBackupKeypairRestoreModule(IVestaServerRestoreProvider iVestaServerRestoreProvider, E2eeQplLogger e2eeQplLogger) {
        C18P.A1I(iVestaServerRestoreProvider, e2eeQplLogger);
        this.vestaServerRestoreProvider = iVestaServerRestoreProvider;
        this.e2eeQplLogger = e2eeQplLogger;
        this.loggingId = AbstractC36437HSs.A16();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginAndFinishLogin(final RestoreBackupKeypairInput restoreBackupKeypairInput, final byte[] bArr, final Callback callback, final int i) {
        try {
            String str = restoreBackupKeypairInput.pin;
            final Sfe sfeBeginLogin = VestaClient.beginLogin(str != null ? AbstractC44813L6s.A1Z("UTF-8", str) : BackupContants.DEFAULT_PASSWORD);
            this.e2eeQplLogger.markerPoint(836639441, i, E2eeLoggingConstants.BEGIN_LOGIN_VESTA_CLIENT);
            IVestaServerRestoreProvider iVestaServerRestoreProvider = this.vestaServerRestoreProvider;
            String str2 = restoreBackupKeypairInput.productUseCase;
            String str3 = restoreBackupKeypairInput.clientId;
            byte[] bArr2 = sfeBeginLogin.A01;
            C24750yX.A0B(bArr2);
            iVestaServerRestoreProvider.beginLogin(str2, str3, bArr2, new IVestaServerRestoreProvider.BeginLoginCallback() { // from class: com.facebook.privacy.e2ee.backuprestore.VestaBackupKeypairRestoreModule.beginAndFinishLogin.1
                @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider.BeginLoginCallback
                public void onFailure(Throwable th) {
                    C24750yX.A0G(th, 0);
                    VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerAnnotateFailure(836639441, i, th, null);
                    VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerEnd(836639441, i, (short) 3);
                    callback.onFailure(new BackupException(BackupException.BackupExceptionType.NETWORK_PROVIDER_ERROR, th), null);
                }

                @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider.BeginLoginCallback
                public void onSuccess(VestaServerBeginLoginResponse vestaServerBeginLoginResponse) {
                    C24750yX.A0G(vestaServerBeginLoginResponse, 0);
                    VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerPoint(836639441, i, E2eeLoggingConstants.BEGIN_LOGIN_NETWORK_CALL);
                    VestaBackupKeypairRestoreModule vestaBackupKeypairRestoreModule = VestaBackupKeypairRestoreModule.this;
                    RestoreBackupKeypairInput restoreBackupKeypairInput2 = restoreBackupKeypairInput;
                    byte[] bArr3 = sfeBeginLogin.A00;
                    C24750yX.A0B(bArr3);
                    vestaBackupKeypairRestoreModule.finishLogin(restoreBackupKeypairInput2, vestaServerBeginLoginResponse, bArr3, bArr, callback, i);
                }
            }, "");
        } catch (C56852SYu e) {
            String strA00 = C56852SYu.A00(e);
            this.e2eeQplLogger.markerAnnotateFailure(836639441, i, null, strA00);
            this.e2eeQplLogger.markerEnd(836639441, i, (short) 3);
            callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, strA00), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishLogin(RestoreBackupKeypairInput restoreBackupKeypairInput, VestaServerBeginLoginResponse vestaServerBeginLoginResponse, byte[] bArr, byte[] bArr2, Callback callback, int i) {
        try {
            C57145Sgx c57145SgxFinishLogin = VestaClient.finishLogin(AbstractC44814L6t.A1a(vestaServerBeginLoginResponse._opaqueL2), AbstractC44814L6t.A1a(vestaServerBeginLoginResponse._opaqueL2Sig), bArr2, bArr);
            this.e2eeQplLogger.markerPoint(836639441, i, E2eeLoggingConstants.FINISH_LOGIN_VESTA_CLIENT);
            IVestaServerRestoreProvider iVestaServerRestoreProvider = this.vestaServerRestoreProvider;
            String str = restoreBackupKeypairInput.productUseCase;
            String str2 = restoreBackupKeypairInput.clientId;
            byte[] bArr3 = c57145SgxFinishLogin.A01;
            C24750yX.A0B(bArr3);
            iVestaServerRestoreProvider.finishLogin(str, str2, bArr3, new C02371(i, callback, c57145SgxFinishLogin, vestaServerBeginLoginResponse), "");
        } catch (C56852SYu e) {
            String strA00 = C56852SYu.A00(e);
            this.e2eeQplLogger.markerAnnotateFailure(836639441, i, null, strA00);
            this.e2eeQplLogger.markerEnd(836639441, i, (short) 3);
            SUT sut = e.error;
            callback.onFailure(sut == SUT.INVALID_USER_PASSWORD ? AbstractC56224RyX.A0b(BackupException.BackupExceptionType.INVALID_USER_PASSWORD, AnonymousClass001.A0Z(sut, VESTA_CLIENT_INVALID_PASSWORD_EXCEPTION_PREFIX, AnonymousClass001.A0k())) : AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, strA00), vestaServerBeginLoginResponse.loginAttemptsRemaining);
        }
    }

    public final void restoreBackupKeypair(final RestoreBackupKeypairInput restoreBackupKeypairInput, final Callback callback) {
        C24750yX.A0I(restoreBackupKeypairInput, callback);
        final int andIncrement = this.loggingId.getAndIncrement();
        this.e2eeQplLogger.markerStart(836639441, andIncrement);
        this.vestaServerRestoreProvider.initLogin(restoreBackupKeypairInput.productUseCase, restoreBackupKeypairInput.clientId, new IVestaServerRestoreProvider.InitLoginCallback() { // from class: com.facebook.privacy.e2ee.backuprestore.VestaBackupKeypairRestoreModule.restoreBackupKeypair.1
            @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider.InitLoginCallback
            public void onFailure(Throwable th) {
                C24750yX.A0G(th, 0);
                VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerAnnotateFailure(836639441, andIncrement, th, null);
                VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerEnd(836639441, andIncrement, (short) 3);
                callback.onFailure(new BackupException(BackupException.BackupExceptionType.NETWORK_PROVIDER_ERROR, th), null);
            }

            @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider.InitLoginCallback
            public void onSuccess(VestaServerInitResponse vestaServerInitResponse) {
                Callback callback2;
                BackupException backupExceptionA0b;
                int i;
                C24750yX.A0G(vestaServerInitResponse, 0);
                VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerPoint(836639441, andIncrement, E2eeLoggingConstants.INIT_LOGIN_NETWORK_CALL);
                if (vestaServerInitResponse.isRegistered) {
                    Integer num = vestaServerInitResponse.loginAttemptsRemaining;
                    if (num == null || num.intValue() != 0) {
                        try {
                            if (!VestaClient.validateHsmKey(AbstractC44814L6t.A1a(vestaServerInitResponse._islandRsaPub), AbstractC44814L6t.A1a(vestaServerInitResponse._islandRsaPubSignature))) {
                                VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerAnnotateFailure(836639441, andIncrement, null, "ISLAND_PUB_RSA_KEY_INVALID");
                                VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerEnd(836639441, andIncrement, (short) 3);
                                callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ISLAND_PUB_RSA_KEY_INVALID, VestaBackupKeypairRestoreModule.RESTORE_ISLAND_PUB_RSA_KEY_INVALID), vestaServerInitResponse.loginAttemptsRemaining);
                                return;
                            }
                            VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerPoint(836639441, andIncrement, E2eeLoggingConstants.VERIFY_ISLAND_RSA_KEY);
                            if (!VestaClient.validateHsmKey(vestaServerInitResponse.islandEd25519Pub, vestaServerInitResponse.islandEd25519PubSignature)) {
                                VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerAnnotateFailure(836639441, andIncrement, null, "ISLAND_PUB_ED25519_KEY_INVALID");
                                VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerEnd(836639441, andIncrement, (short) 3);
                                callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ISLAND_PUB_ED25519_KEY_INVALID, VestaBackupKeypairRestoreModule.RESTORE_ISLAND_ED25519_PUB_KEY_INVALID), vestaServerInitResponse.loginAttemptsRemaining);
                                return;
                            }
                            VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerPoint(836639441, andIncrement, E2eeLoggingConstants.VERIFY_ISLAND_ED25519_KEY);
                            if (VestaClient.validateHsmKey(AbstractC44814L6t.A1a(vestaServerInitResponse._opaquePub), AbstractC44814L6t.A1a(vestaServerInitResponse._opaquePubSignature))) {
                                VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerPoint(836639441, andIncrement, E2eeLoggingConstants.VERIFY_ISLAND_OPAQUE_KEY);
                                VestaBackupKeypairRestoreModule.this.beginAndFinishLogin(restoreBackupKeypairInput, vestaServerInitResponse.islandEd25519Pub, callback, andIncrement);
                                return;
                            } else {
                                VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerAnnotateFailure(836639441, andIncrement, null, "ISLAND_OPAQUE_PUB_KEY_INVALID");
                                VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerEnd(836639441, andIncrement, (short) 3);
                                callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ISLAND_OPAQUE_PUB_KEY_INVALID, VestaBackupKeypairRestoreModule.RESTORE_ISLAND_OPAQUE_PUB_KEY_INVALID), vestaServerInitResponse.loginAttemptsRemaining);
                                return;
                            }
                        } catch (C56852SYu e) {
                            String strA00 = C56852SYu.A00(e);
                            VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerAnnotateFailure(836639441, andIncrement, null, strA00);
                            VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerEnd(836639441, andIncrement, (short) 3);
                            callback.onFailure(AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, strA00), vestaServerInitResponse.loginAttemptsRemaining);
                            return;
                        }
                    }
                    callback2 = callback;
                    backupExceptionA0b = AbstractC56224RyX.A0b(BackupException.BackupExceptionType.USER_PASSWORD_ATTEMPTS_EXHAUSTED, VestaBackupKeypairRestoreModule.LOGIN_USER_PASSWORD_ATTEMPTS_EXHAUSTED);
                    i = 0;
                } else {
                    VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerAnnotateFailure(836639441, andIncrement, null, "NOT_REGISTERED");
                    VestaBackupKeypairRestoreModule.this.e2eeQplLogger.markerEnd(836639441, andIncrement, (short) 3);
                    callback2 = callback;
                    backupExceptionA0b = AbstractC56224RyX.A0b(BackupException.BackupExceptionType.NOT_REGISTERED, VestaBackupKeypairRestoreModule.LOGIN_NON_REGISTERED_VESTA_ACCOUNT);
                    i = vestaServerInitResponse.loginAttemptsRemaining;
                }
                callback2.onFailure(backupExceptionA0b, i);
            }
        }, "");
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }
}
