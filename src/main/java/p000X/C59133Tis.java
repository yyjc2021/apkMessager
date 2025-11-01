package p000X;

import com.facebook.privacy.e2ee.E2eeLoggingConstants;
import com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider;
import com.facebook.privacy.e2ee.backuprestore.VestaBackupKeypairRestoreModule;
import com.facebook.privacy.e2ee.backuprestore.VestaServerBeginLoginResponse;
import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException;
import com.facebook.privacy.e2ee.genericimpl.backup.common.VestaFleetKeyListBundleResponsePayload;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.vesta.VestaClient;

/* renamed from: X.Tis, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59133Tis implements IVestaServerRestoreProvider.BeginLoginCallback {
    public final /* synthetic */ THN A00;
    public final /* synthetic */ U9L A01;
    public final /* synthetic */ C58564TSs A02;
    public final /* synthetic */ Sfe A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public C59133Tis(THN thn, U9L u9l, C58564TSs c58564TSs, Sfe sfe, String str, String str2, boolean z, boolean z2) {
        this.A00 = thn;
        this.A02 = c58564TSs;
        this.A01 = u9l;
        this.A06 = z;
        this.A07 = z2;
        this.A05 = str;
        this.A03 = sfe;
        this.A04 = str2;
    }

    @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider.BeginLoginCallback
    public void onFailure(Throwable th) {
        U9L u9l;
        BackupException backupException;
        Integer num;
        Integer num2;
        C24750yX.A0G(th, 0);
        THN thn = this.A00;
        String message = th.getMessage();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = thn.A02;
        int i = thn.A00;
        int i2 = thn.A01;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, "init_and_begin_login_network_call_error");
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "failure_type", "init_and_begin_login_network_call_error");
        AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, message, i, i2);
        if (th instanceof C56849SYo) {
            C56849SYo c56849SYo = (C56849SYo) th;
            Integer num3 = c56849SYo.vestaErrorCode;
            if (num3 == null) {
                return;
            }
            int iIntValue = num3.intValue();
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = thn.A02;
            int i3 = thn.A00;
            int i4 = thn.A01;
            lightweightQuickPerformanceLogger2.markerAnnotate(i3, i4, "vesta_service_error_code", iIntValue);
            lightweightQuickPerformanceLogger2.markerPoint(i3, i4, "vesta_service_error");
            Integer num4 = c56849SYo.attemptsRemaining;
            if (num4 != null) {
                C58564TSs c58564TSs = this.A02;
                int iIntValue2 = num4.intValue();
                Integer num5 = c56849SYo.loginTimeoutRemainingSecs;
                if (num5 != null) {
                    int iIntValue3 = num5.intValue();
                    c58564TSs.A01 = num4;
                    c58564TSs.A02 = num5;
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = thn.A02;
                    int i5 = thn.A00;
                    int i6 = thn.A01;
                    lightweightQuickPerformanceLogger3.markerAnnotate(i5, i6, AbstractC44809L6o.A00(328), iIntValue2);
                    lightweightQuickPerformanceLogger3.markerAnnotate(i5, i6, "backoff_seconds", iIntValue3);
                }
            }
            u9l = this.A01;
            backupException = new BackupException(BackupException.BackupExceptionType.VESTA_SERVER_ERROR, th);
            C58564TSs c58564TSs2 = this.A02;
            num = c58564TSs2.A01;
            num2 = c58564TSs2.A02;
        } else {
            u9l = this.A01;
            backupException = new BackupException(BackupException.BackupExceptionType.NETWORK_PROVIDER_ERROR, th);
            C58564TSs c58564TSs3 = this.A02;
            num = c58564TSs3.A01;
            num2 = c58564TSs3.A02;
        }
        u9l.C4X(backupException, num, num2);
    }

    @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider.BeginLoginCallback
    public void onSuccess(VestaServerBeginLoginResponse vestaServerBeginLoginResponse) {
        C58564TSs c58564TSs;
        U9L u9l;
        BackupException backupExceptionA0b;
        boolean zA02;
        C24750yX.A0G(vestaServerBeginLoginResponse, 0);
        THN thn = this.A00;
        thn.A02.markerPoint(thn.A00, thn.A01, "init_and_begin_login_network_success");
        thn.A02.markerAnnotate(thn.A00, thn.A01, "init_and_begin_login_network_success", "debug_logging_success");
        Integer num = vestaServerBeginLoginResponse.loginAttemptsRemaining;
        Integer num2 = vestaServerBeginLoginResponse.loginTimeoutSecsOnFailure;
        byte[] islandRsaPub = vestaServerBeginLoginResponse.getIslandRsaPub();
        byte[] islandRsaPubSignature = vestaServerBeginLoginResponse.getIslandRsaPubSignature();
        byte[] islandEd25519Pub = vestaServerBeginLoginResponse.getIslandEd25519Pub();
        byte[] islandEd25519PubSignature = vestaServerBeginLoginResponse.getIslandEd25519PubSignature();
        byte[] opaquePub = vestaServerBeginLoginResponse.getOpaquePub();
        byte[] opaquePubSignature = vestaServerBeginLoginResponse.getOpaquePubSignature();
        VestaFleetKeyListBundleResponsePayload vestaFleetKeyListBundleResponsePayload = vestaServerBeginLoginResponse._vestaFleetKeyListBundle;
        if (num != null) {
            this.A02.A01 = vestaServerBeginLoginResponse.loginAttemptsRemaining;
        }
        if (num2 != null) {
            this.A02.A02 = vestaServerBeginLoginResponse.loginTimeoutSecsOnFailure;
        }
        if (num == null || num.intValue() != 0) {
            c58564TSs = this.A02;
            boolean z = this.A06;
            boolean z2 = this.A07;
            u9l = this.A01;
            boolean zA03 = false;
            if (islandRsaPub == null || islandRsaPubSignature == null) {
                C18960nH.A0E("VestaBackupRestoreModule", "Null island RSA public key or signature");
                thn.A02();
                backupExceptionA0b = AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ISLAND_PUB_RSA_KEY_INVALID, VestaBackupKeypairRestoreModule.RESTORE_ISLAND_PUB_RSA_KEY_INVALID);
            } else if (islandEd25519Pub == null || islandEd25519PubSignature == null) {
                C18960nH.A0E("VestaBackupRestoreModule", "Null island ED25519 public key or signature");
                thn.A00();
                backupExceptionA0b = AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ISLAND_PUB_ED25519_KEY_INVALID, VestaBackupKeypairRestoreModule.RESTORE_ISLAND_ED25519_PUB_KEY_INVALID);
            } else if (opaquePub == null || opaquePubSignature == null) {
                C18960nH.A0E("VestaBackupRestoreModule", "Null OPAQUE public key or signature");
                thn.A01();
                backupExceptionA0b = AbstractC56224RyX.A0b(BackupException.BackupExceptionType.ISLAND_OPAQUE_PUB_KEY_INVALID, "Restore Island OPAQUE Public Key Is Invalid");
            } else {
                try {
                    if (z2) {
                        thn.A02.markerPoint(thn.A00, thn.A01, "vesta_ota_source_of_truth");
                        try {
                            zA02 = C58564TSs.A03(vestaFleetKeyListBundleResponsePayload, islandRsaPub, islandRsaPubSignature, islandEd25519Pub, islandEd25519PubSignature, opaquePub, opaquePubSignature);
                        } catch (Exception e) {
                            if (e instanceof C56852SYu) {
                                C56852SYu.A01(thn, (C56852SYu) e);
                            }
                            C18960nH.A0H("VestaBackupRestoreModule", AbstractC10760Rg.A1C("Unexpected Vesta client exception on signature validation: ", e), e);
                            String strA00 = C58564TSs.A00(e);
                            C24750yX.A0G(strA00, 0);
                            thn.A02.markerAnnotate(thn.A00, thn.A01, "vesta_ota_bundle_failure", strA00);
                            zA02 = C58564TSs.A02(thn, u9l, c58564TSs, islandRsaPub, islandRsaPubSignature, islandEd25519Pub, islandEd25519PubSignature, opaquePub, opaquePubSignature);
                        }
                    } else {
                        if (!z) {
                            try {
                                if (!VestaClient.validateHsmKey(islandRsaPub, islandRsaPubSignature)) {
                                    C18960nH.A0E("VestaBackupRestoreModule", "Failed to validate HSM fleet key");
                                    thn.A02();
                                    C58564TSs.A01(u9l, c58564TSs, BackupException.BackupExceptionType.ISLAND_PUB_RSA_KEY_INVALID, VestaBackupKeypairRestoreModule.RESTORE_ISLAND_PUB_RSA_KEY_INVALID);
                                    return;
                                }
                                thn.A02.markerPoint(thn.A00, thn.A01, "verified_island_rsa_key");
                                if (!VestaClient.validateHsmKey(islandEd25519Pub, islandEd25519PubSignature)) {
                                    C18960nH.A0E("VestaBackupRestoreModule", "Failed to validate HSM ED25519 public key");
                                    thn.A00();
                                    C58564TSs.A01(u9l, c58564TSs, BackupException.BackupExceptionType.ISLAND_PUB_ED25519_KEY_INVALID, VestaBackupKeypairRestoreModule.RESTORE_ISLAND_ED25519_PUB_KEY_INVALID);
                                    return;
                                }
                                thn.A02.markerPoint(thn.A00, thn.A01, "verified_island_ed25519_key");
                                if (!VestaClient.validateHsmKey(opaquePub, opaquePubSignature)) {
                                    C18960nH.A0E("VestaBackupRestoreModule", "Failed to validate HSM OPAQUE public key");
                                    thn.A01();
                                    C58564TSs.A01(u9l, c58564TSs, BackupException.BackupExceptionType.ISLAND_OPAQUE_PUB_KEY_INVALID, "Restore Island OPAQUE Public Key Is Invalid");
                                    return;
                                }
                                thn.A02.markerPoint(thn.A00, thn.A01, "verified_island_opaque_key");
                                thn.A02.markerAnnotate(thn.A00, thn.A01, "init_and_begin_keys_verified", "debug_logging_keys_verified");
                                String str = this.A05;
                                byte[] bArr = this.A03.A00;
                                C24750yX.A0B(bArr);
                                byte[] nonNullIslandEd25519Pub = vestaServerBeginLoginResponse.getNonNullIslandEd25519Pub();
                                String str2 = this.A04;
                                C57145Sgx c57145SgxFinishLogin = VestaClient.finishLogin(AbstractC44814L6t.A1a(vestaServerBeginLoginResponse._opaqueL2), AbstractC44814L6t.A1a(vestaServerBeginLoginResponse._opaqueL2Sig), nonNullIslandEd25519Pub, bArr);
                                thn.A02.markerPoint(thn.A00, thn.A01, E2eeLoggingConstants.FINISH_LOGIN_VESTA_CLIENT);
                                thn.A02.markerPoint(thn.A00, thn.A01, "finish_login_network_start");
                                IVestaServerRestoreProvider iVestaServerRestoreProvider = c58564TSs.A00;
                                String strA002 = AbstractC57442SnM.A00(c58564TSs.A03);
                                byte[] bArr2 = c57145SgxFinishLogin.A01;
                                C24750yX.A0B(bArr2);
                                iVestaServerRestoreProvider.finishLogin(strA002, str, bArr2, new C59134Tit(thn, u9l, c58564TSs, c57145SgxFinishLogin), str2);
                                return;
                            } catch (C56852SYu e2) {
                                C56852SYu.A03(e2, "Unexpected Vesta client exception on signature validation, error code: ", "VestaBackupRestoreModule");
                                String strA003 = C56852SYu.A00(e2);
                                C56852SYu.A01(thn, e2);
                                C58564TSs.A01(u9l, c58564TSs, BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, strA003);
                                return;
                            }
                        }
                        thn.A02.markerPoint(thn.A00, thn.A01, "vesta_ota_bundle_baked_in_start");
                        zA02 = C58564TSs.A02(thn, u9l, c58564TSs, islandRsaPub, islandRsaPubSignature, islandEd25519Pub, islandEd25519PubSignature, opaquePub, opaquePubSignature);
                        thn.A02.markerPoint(thn.A00, thn.A01, "vesta_ota_bundle_baked_in_end_and_ota_start");
                        try {
                            zA03 = C58564TSs.A03(vestaFleetKeyListBundleResponsePayload, islandRsaPub, islandRsaPubSignature, islandEd25519Pub, islandEd25519PubSignature, opaquePub, opaquePubSignature);
                        } catch (Exception e3) {
                            if (e3 instanceof C56852SYu) {
                                C56852SYu.A01(thn, (C56852SYu) e3);
                            }
                            C18960nH.A0H("VestaBackupRestoreModule", AbstractC10760Rg.A1C("Unexpected Vesta client exception on signature validation: ", e3), e3);
                            String strA004 = C58564TSs.A00(e3);
                            C24750yX.A0G(strA004, 0);
                            thn.A02.markerAnnotate(thn.A00, thn.A01, "vesta_ota_bundle_failure", strA004);
                        }
                        thn.A02.markerPoint(thn.A00, thn.A01, "vesta_ota_bundle_ota_end");
                        thn.A02.markerAnnotate(thn.A00, thn.A01, "vesta_ota_bundle_shadow_test_result", zA02 ? zA03 ? "success" : "fail_with_ota_denial" : zA03 ? "fail_with_baked_in_denial" : "fail_with_both_denial");
                    }
                    C57145Sgx c57145SgxFinishLogin2 = VestaClient.finishLogin(AbstractC44814L6t.A1a(vestaServerBeginLoginResponse._opaqueL2), AbstractC44814L6t.A1a(vestaServerBeginLoginResponse._opaqueL2Sig), nonNullIslandEd25519Pub, bArr);
                    thn.A02.markerPoint(thn.A00, thn.A01, E2eeLoggingConstants.FINISH_LOGIN_VESTA_CLIENT);
                    thn.A02.markerPoint(thn.A00, thn.A01, "finish_login_network_start");
                    IVestaServerRestoreProvider iVestaServerRestoreProvider2 = c58564TSs.A00;
                    String strA0022 = AbstractC57442SnM.A00(c58564TSs.A03);
                    byte[] bArr22 = c57145SgxFinishLogin2.A01;
                    C24750yX.A0B(bArr22);
                    iVestaServerRestoreProvider2.finishLogin(strA0022, str, bArr22, new C59134Tit(thn, u9l, c58564TSs, c57145SgxFinishLogin2), str2);
                    return;
                } catch (C56852SYu e4) {
                    C56852SYu.A03(e4, "Unexpected Vesta client exception on finishLogin, error code: ", "VestaBackupRestoreModule");
                    String strA005 = C56852SYu.A00(e4);
                    C56852SYu.A01(thn, e4);
                    SUT sut = e4.error;
                    backupExceptionA0b = sut == SUT.INVALID_USER_PASSWORD ? AbstractC56224RyX.A0b(BackupException.BackupExceptionType.INVALID_USER_PASSWORD, AnonymousClass001.A0Z(sut, VestaBackupKeypairRestoreModule.VESTA_CLIENT_INVALID_PASSWORD_EXCEPTION_PREFIX, AnonymousClass001.A0k())) : AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, strA005);
                }
                if (!zA02) {
                    return;
                }
                thn.A02.markerAnnotate(thn.A00, thn.A01, "init_and_begin_keys_verified", "debug_logging_keys_verified");
                String str3 = this.A05;
                byte[] bArr3 = this.A03.A00;
                C24750yX.A0B(bArr3);
                byte[] nonNullIslandEd25519Pub2 = vestaServerBeginLoginResponse.getNonNullIslandEd25519Pub();
                String str22 = this.A04;
            }
        } else {
            u9l = this.A01;
            backupExceptionA0b = AbstractC56224RyX.A0b(BackupException.BackupExceptionType.USER_PASSWORD_ATTEMPTS_EXHAUSTED, VestaBackupKeypairRestoreModule.LOGIN_USER_PASSWORD_ATTEMPTS_EXHAUSTED);
            c58564TSs = this.A02;
        }
        u9l.C4X(backupExceptionA0b, c58564TSs.A01, c58564TSs.A02);
    }
}
