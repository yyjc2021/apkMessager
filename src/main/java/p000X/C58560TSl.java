package p000X;

import com.facebook.privacy.e2ee.genericimpl.backup.common.VestaFleetKeyListBundleResponsePayload;
import com.facebook.vesta.VestaClient;

/* renamed from: X.TSl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58560TSl {
    public C57178Si0 A00;

    public static C56850SYp A00(SUR sur, String str) {
        return new C56850SYp(null, sur, new Throwable(str));
    }

    public static final String A01(Exception exc) {
        StringBuilder sbA0k;
        String message;
        if (exc instanceof C56850SYp) {
            int iOrdinal = ((C56850SYp) exc).exceptionType.ordinal();
            message = iOrdinal != 7 ? iOrdinal != 8 ? "UNKNOWN ERROR" : "EMPTY OTA BUNDLE FIELD" : "NO OTA BUNDLE AVAILABLE";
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

    public static final boolean A02(THA tha, TMB tmb, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        C56850SYp c56850SYpA00;
        try {
            boolean zValidateHsmKey = VestaClient.validateHsmKey(bArr, bArr2);
            tha.A02.markerPoint(tha.A00, tha.A01, "verified_island_rsa_key");
            if (zValidateHsmKey) {
                boolean zValidateHsmKey2 = VestaClient.validateHsmKey(bArr3, bArr4);
                tha.A02.markerPoint(tha.A00, tha.A01, "verified_island_ed25519_key");
                if (zValidateHsmKey2) {
                    boolean zValidateHsmKey3 = VestaClient.validateHsmKey(bArr5, bArr6);
                    tha.A02.markerPoint(tha.A00, tha.A01, "verified_island_opaque_key");
                    if (zValidateHsmKey3) {
                        return true;
                    }
                    C18960nH.A0E("VestaRegisterModule", "Failed to validate island OPAQUE key signature");
                    tha.A01();
                    c56850SYpA00 = A00(SUR.A04, "Register Opaque Public Key is Invalid");
                } else {
                    C18960nH.A0E("VestaRegisterModule", "Failed to validate island ED25519 key signature");
                    tha.A00();
                    c56850SYpA00 = A00(SUR.A05, "Register Island Public ED25519 Key Is Invalid");
                }
            } else {
                C18960nH.A0E("VestaRegisterModule", "Failed to validate island RSA key signature");
                tha.A02();
                c56850SYpA00 = A00(SUR.A06, "Register Island Public RSA Key Is Invalid");
            }
            tmb.A01(c56850SYpA00);
            return false;
        } catch (C56852SYu e) {
            C56852SYu.A03(e, "Unexpected Vesta client exception on signature validation, error code: ", "VestaRegisterModule");
            C56852SYu.A02(tha, e);
            TMB.A00(null, SUR.A09, tmb, e);
            return false;
        }
    }

    public static final boolean A03(VestaFleetKeyListBundleResponsePayload vestaFleetKeyListBundleResponsePayload, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) throws C56852SYu, C56850SYp {
        if (vestaFleetKeyListBundleResponsePayload == null) {
            C18960nH.A0E("VestaRegisterModule", "Missing Fleet Keys when it was expected in EB Vesta OTA Bundle");
            throw A00(SUR.A08, "Missing Fleet Keys when it was expected in EB Vesta OTA Bundle");
        }
        byte[] fleetKeyList = vestaFleetKeyListBundleResponsePayload.getFleetKeyList();
        if (fleetKeyList == null || fleetKeyList.length == 0) {
            C18960nH.A0E("VestaRegisterModule", "Missing Fleet Keys when it was expected in EB Vesta OTA Bundle");
            throw A00(SUR.A03, "Missing Fleet Keys when it was expected in EB Vesta OTA Bundle");
        }
        byte[] fleetKeyListSignatureMessage = vestaFleetKeyListBundleResponsePayload.getFleetKeyListSignatureMessage();
        if (fleetKeyListSignatureMessage == null || fleetKeyListSignatureMessage.length == 0) {
            C18960nH.A0E("VestaRegisterModule", "Missing Fleet Key Signature Message when it was expected in EB Vesta OTA Bundle");
            throw A00(SUR.A03, "Missing Fleet Key Signature Message when it was expected in EB Vesta OTA Bundle");
        }
        byte[] fleetKeyListSignature1 = vestaFleetKeyListBundleResponsePayload.getFleetKeyListSignature1();
        if (fleetKeyListSignature1 == null || fleetKeyListSignature1.length == 0) {
            C18960nH.A0E("VestaRegisterModule", "Missing Fleet Key Signature 1 when it was expected in EB Vesta OTA Bundle");
            throw A00(SUR.A03, "Missing Fleet Key Signature 1 when it was expected in EB Vesta OTA Bundle");
        }
        byte[] fleetKeyListSignature2 = vestaFleetKeyListBundleResponsePayload.getFleetKeyListSignature2();
        if (fleetKeyListSignature2 == null || fleetKeyListSignature2.length == 0) {
            C18960nH.A0E("VestaRegisterModule", "Missing Fleet Key Signature 2 when it was expected in EB Vesta OTA Bundle");
            throw A00(SUR.A03, "Missing Fleet Key Signature 2 when it was expected in EB Vesta OTA Bundle");
        }
        byte[] bArr7 = new byte[4096];
        int iValidateHsmKeysWithOtaBundleNative = VestaClient.validateHsmKeysWithOtaBundleNative(bArr, bArr2, bArr5, bArr6, bArr3, bArr4, (byte) 2, fleetKeyList, fleetKeyListSignatureMessage, fleetKeyListSignature1, fleetKeyListSignature2, bArr7);
        if (iValidateHsmKeysWithOtaBundleNative == 0) {
            return VestaClient.parseNativeResults(bArr7)[0][0] != 0;
        }
        throw new C56852SYu(iValidateHsmKeysWithOtaBundleNative);
    }
}
