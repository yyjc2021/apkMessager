package p000X;

import com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider;
import com.facebook.privacy.e2ee.backuprestore.VestaBackupKeypairRestoreModule;
import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException;
import com.facebook.privacy.e2ee.genericimpl.backup.common.VestaFleetKeyListBundleResponsePayload;
import com.facebook.vesta.VestaClient;

/* renamed from: X.TSs */
/* loaded from: classes11.dex */
public final class C58564TSs {
    public IVestaServerRestoreProvider A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;

    public static final String A00(Exception exc) {
        StringBuilder sbA0k;
        String message;
        if (exc instanceof BackupException) {
            int iOrdinal = ((BackupException) exc).exceptionType.ordinal();
            message = iOrdinal != 14 ? iOrdinal != 15 ? "UNKNOWN ERROR" : "EMPTY OTA BUNDLE FIELD" : "NO OTA BUNDLE AVAILABLE";
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Vesta App Code Error: ");
        } else {
            boolean z = exc instanceof C56852SYu;
            sbA0k = AnonymousClass001.A0k();
            if (z) {
                sbA0k.append("Vesta Client Error: ");
                sbA0k.append(((C56852SYu) exc).error.ordinal());
                return sbA0k.toString();
            }
            sbA0k.append("Unknown Error: ");
            message = exc.getMessage();
        }
        sbA0k.append(message);
        return sbA0k.toString();
    }

    public static void A01(U9L u9l, C58564TSs c58564TSs, BackupException.BackupExceptionType backupExceptionType, String str) {
        u9l.C4X(new BackupException(backupExceptionType, new Throwable(str)), c58564TSs.A01, c58564TSs.A02);
    }

    public static final boolean A02(THN thn, U9L u9l, C58564TSs c58564TSs, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        try {
            if (!VestaClient.validateHsmKey(bArr, bArr2)) {
                C18960nH.A0E("VestaBackupRestoreModule", "Failed to validate HSM fleet key");
                thn.A02();
                A01(u9l, c58564TSs, BackupException.BackupExceptionType.ISLAND_PUB_RSA_KEY_INVALID, VestaBackupKeypairRestoreModule.RESTORE_ISLAND_PUB_RSA_KEY_INVALID);
                return false;
            }
            thn.A02.markerPoint(thn.A00, thn.A01, "verified_island_rsa_key");
            if (!VestaClient.validateHsmKey(bArr3, bArr4)) {
                C18960nH.A0E("VestaBackupRestoreModule", "Failed to validate HSM ED25519 public key");
                thn.A00();
                A01(u9l, c58564TSs, BackupException.BackupExceptionType.ISLAND_PUB_ED25519_KEY_INVALID, VestaBackupKeypairRestoreModule.RESTORE_ISLAND_ED25519_PUB_KEY_INVALID);
                return false;
            }
            thn.A02.markerPoint(thn.A00, thn.A01, "verified_island_ed25519_key");
            if (VestaClient.validateHsmKey(bArr5, bArr6)) {
                thn.A02.markerPoint(thn.A00, thn.A01, "verified_island_opaque_key");
                return true;
            }
            C18960nH.A0E("VestaBackupRestoreModule", "Failed to validate HSM OPAQUE public key");
            thn.A01();
            A01(u9l, c58564TSs, BackupException.BackupExceptionType.ISLAND_OPAQUE_PUB_KEY_INVALID, "Restore Island OPAQUE Public Key Is Invalid");
            return false;
        } catch (C56852SYu e) {
            C56852SYu.A03(e, "Unexpected Vesta client exception on signature validation, error code: ", "VestaBackupRestoreModule");
            String strA00 = C56852SYu.A00(e);
            C56852SYu.A01(thn, e);
            A01(u9l, c58564TSs, BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, strA00);
            return false;
        }
    }

    public static final boolean A03(VestaFleetKeyListBundleResponsePayload vestaFleetKeyListBundleResponsePayload, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) throws C56852SYu, BackupException {
        if (vestaFleetKeyListBundleResponsePayload == null) {
            C18960nH.A0E("VestaBackupRestoreModule", "Missing Fleet Keys when it was expected in EB Vesta OTA Bundle");
            throw AbstractC56224RyX.A0b(BackupException.BackupExceptionType.NO_OTA_BUNDLE_AVAILABLE, "Missing Fleet Keys when it was expected in EB Vesta OTA Bundle");
        }
        byte[] fleetKeyList = vestaFleetKeyListBundleResponsePayload.getFleetKeyList();
        if (fleetKeyList == null || fleetKeyList.length == 0) {
            C18960nH.A0E("VestaBackupRestoreModule", "Missing Fleet Keys when it was expected in EB Vesta OTA Bundle");
            throw AbstractC56224RyX.A0b(BackupException.BackupExceptionType.EMPTY_OTA_BUNDLE_FIELD, "Missing Fleet Keys when it was expected in EB Vesta OTA Bundle");
        }
        byte[] fleetKeyListSignatureMessage = vestaFleetKeyListBundleResponsePayload.getFleetKeyListSignatureMessage();
        if (fleetKeyListSignatureMessage == null || fleetKeyListSignatureMessage.length == 0) {
            C18960nH.A0E("VestaBackupRestoreModule", "Missing Fleet Key Signature Message when it was expected in EB Vesta OTA Bundle");
            throw AbstractC56224RyX.A0b(BackupException.BackupExceptionType.EMPTY_OTA_BUNDLE_FIELD, "Missing Fleet Key Signature Message when it was expected in EB Vesta OTA Bundle");
        }
        byte[] fleetKeyListSignature1 = vestaFleetKeyListBundleResponsePayload.getFleetKeyListSignature1();
        if (fleetKeyListSignature1 == null || fleetKeyListSignature1.length == 0) {
            C18960nH.A0E("VestaBackupRestoreModule", "Missing Fleet Key Signature 1 when it was expected in EB Vesta OTA Bundle");
            throw AbstractC56224RyX.A0b(BackupException.BackupExceptionType.EMPTY_OTA_BUNDLE_FIELD, "Missing Fleet Key Signature 1 when it was expected in EB Vesta OTA Bundle");
        }
        byte[] fleetKeyListSignature2 = vestaFleetKeyListBundleResponsePayload.getFleetKeyListSignature2();
        if (fleetKeyListSignature2 == null || fleetKeyListSignature2.length == 0) {
            C18960nH.A0E("VestaBackupRestoreModule", "Missing Fleet Key Signature 2 when it was expected in EB Vesta OTA Bundle");
            throw AbstractC56224RyX.A0b(BackupException.BackupExceptionType.EMPTY_OTA_BUNDLE_FIELD, "Missing Fleet Key Signature 2 when it was expected in EB Vesta OTA Bundle");
        }
        byte[] bArr7 = new byte[4096];
        int iValidateHsmKeysWithOtaBundleNative = VestaClient.validateHsmKeysWithOtaBundleNative(bArr, bArr2, bArr5, bArr6, bArr3, bArr4, (byte) 1, fleetKeyList, fleetKeyListSignatureMessage, fleetKeyListSignature1, fleetKeyListSignature2, bArr7);
        if (iValidateHsmKeysWithOtaBundleNative == 0) {
            return VestaClient.parseNativeResults(bArr7)[0][0] != 0;
        }
        throw new C56852SYu(iValidateHsmKeysWithOtaBundleNative);
    }

    public final void A04(THN thn, U9L u9l, String str, String str2, String str3, boolean z, boolean z2) {
        String strA0i = str3;
        C24750yX.A0G(str, 0);
        if (str3 == null) {
            strA0i = C18P.A0i();
        }
        thn.A02.markerAnnotate(thn.A00, thn.A01, "request_uuid", strA0i);
        try {
            Sfe sfeBeginLogin = VestaClient.beginLogin(AbstractC44813L6s.A1Z("UTF-8", str));
            thn.A02.markerPoint(thn.A00, thn.A01, "init_and_begin_login_vesta_client");
            thn.A02.markerPoint(thn.A00, thn.A01, "init_and_begin_login_network_start");
            thn.A02.markerAnnotate(thn.A00, thn.A01, "init_and_begin_login_network_start", "debug_logging_begin");
            IVestaServerRestoreProvider iVestaServerRestoreProvider = this.A00;
            String strA00 = AbstractC57442SnM.A00(this.A03);
            byte[] bArr = sfeBeginLogin.A01;
            C24750yX.A0B(bArr);
            iVestaServerRestoreProvider.initAndBeginLogin(strA00, str2, bArr, new C59133Tis(thn, u9l, this, sfeBeginLogin, str2, strA0i, z, z2), strA0i);
        } catch (C56852SYu e) {
            C18960nH.A0H("VestaBackupRestoreModule", AbstractC10760Rg.A0Z("Unexpected Vesta client exception on beginLogin, error code: ", e.error.name()), e);
            String strA002 = C56852SYu.A00(e);
            C56852SYu.A01(thn, e);
            A01(u9l, this, BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, strA002);
        }
    }
}
