package p000X;

import com.facebook.privacy.e2ee.E2eeLoggingConstants;
import com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider;
import com.facebook.privacy.e2ee.backuprestore.VestaBackupKeypairRestoreModule;
import com.facebook.privacy.e2ee.backuprestore.VestaServerFinishLoginResponse;
import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.vesta.VestaClient;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* renamed from: X.Tit, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59134Tit implements IVestaServerRestoreProvider.FinishLoginCallback {
    public final /* synthetic */ THN A00;
    public final /* synthetic */ U9L A01;
    public final /* synthetic */ C58564TSs A02;
    public final /* synthetic */ C57145Sgx A03;

    public C59134Tit(THN thn, U9L u9l, C58564TSs c58564TSs, C57145Sgx c57145Sgx) {
        this.A00 = thn;
        this.A02 = c58564TSs;
        this.A01 = u9l;
        this.A03 = c57145Sgx;
    }

    @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider.FinishLoginCallback
    public void onFailure(Throwable th) {
        Integer num;
        C24750yX.A0G(th, 0);
        THN thn = this.A00;
        String message = th.getMessage();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = thn.A02;
        int i = thn.A00;
        int i2 = thn.A01;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, "finish_login_network_end");
        lightweightQuickPerformanceLogger.markerPoint(i, i2, "finish_login_network_call_error");
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "failure_type", "finish_login_network_call_error");
        AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, message, i, i2);
        if ((th instanceof C56849SYo) && (num = ((C56849SYo) th).vestaErrorCode) != null) {
            int iIntValue = num.intValue();
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = thn.A02;
            int i3 = thn.A00;
            int i4 = thn.A01;
            lightweightQuickPerformanceLogger2.markerAnnotate(i3, i4, "vesta_service_error_code", iIntValue);
            lightweightQuickPerformanceLogger2.markerPoint(i3, i4, "vesta_service_error");
            U9L u9l = this.A01;
            BackupException backupException = new BackupException(BackupException.BackupExceptionType.VESTA_SERVER_ERROR, th);
            C58564TSs c58564TSs = this.A02;
            u9l.C4X(backupException, c58564TSs.A01, c58564TSs.A02);
        }
        U9L u9l2 = this.A01;
        BackupException backupException2 = new BackupException(BackupException.BackupExceptionType.NETWORK_PROVIDER_ERROR, th);
        C58564TSs c58564TSs2 = this.A02;
        u9l2.C4X(backupException2, c58564TSs2.A01, c58564TSs2.A02);
    }

    @Override // com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider.FinishLoginCallback
    public void onSuccess(VestaServerFinishLoginResponse vestaServerFinishLoginResponse) throws C56852SYu {
        U9L u9l;
        BackupException backupExceptionA0b;
        Integer num;
        Integer num2;
        C24750yX.A0G(vestaServerFinishLoginResponse, 0);
        THN thn = this.A00;
        thn.A02.markerPoint(thn.A00, thn.A01, "finish_login_network_end");
        thn.A02.markerPoint(thn.A00, thn.A01, "finish_login_network_call_success");
        Integer num3 = vestaServerFinishLoginResponse.attemptsRemaining;
        if (num3 != null) {
            this.A02.A01 = num3;
        }
        if (!vestaServerFinishLoginResponse.loginSuccess) {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = thn.A02;
            int i = thn.A00;
            int i2 = thn.A01;
            lightweightQuickPerformanceLogger.markerPoint(i, i2, "finish_login_failure");
            lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "failure_reason", "vesta_service_error");
            u9l = this.A01;
            backupExceptionA0b = AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_SERVER_ERROR, VestaBackupKeypairRestoreModule.VESTA_SERVER_LOGIN_FAILURE);
            C58564TSs c58564TSs = this.A02;
            num = c58564TSs.A01;
            num2 = c58564TSs.A02;
        } else {
            if (vestaServerFinishLoginResponse.getLoginPayload() != null) {
                try {
                    byte[] loginPayload = vestaServerFinishLoginResponse.getLoginPayload();
                    C57145Sgx c57145Sgx = this.A03;
                    byte[] bArr = c57145Sgx.A02;
                    byte[] bArr2 = c57145Sgx.A00;
                    VestaClient vestaClient = VestaClient.$redex_init_class;
                    byte[] bArr3 = new byte[4096];
                    int iUnpackLoginPayloadProtoNative = VestaClient.unpackLoginPayloadProtoNative(loginPayload, bArr, bArr2, bArr3);
                    if (iUnpackLoginPayloadProtoNative != 0) {
                        throw new C56852SYu(iUnpackLoginPayloadProtoNative);
                    }
                    byte[] bArr4 = VestaClient.parseNativeResults(bArr3)[0];
                    thn.A02.markerPoint(thn.A00, thn.A01, E2eeLoggingConstants.UNPACK_LOGIN_PAYLOAD);
                    C24750yX.A0B(bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    C24750yX.A0D(charset);
                    this.A01.onSuccess(new String(bArr4, charset));
                    return;
                } catch (C56852SYu e) {
                    C18960nH.A0H("VestaBackupRestoreModule", AbstractC10760Rg.A0Z("Unexpected Vesta client exception on unpackLoginPayloadProto, error code: ", e.error.name()), e);
                    String strA00 = C56852SYu.A00(e);
                    C56852SYu.A01(thn, e);
                    U9L u9l2 = this.A01;
                    BackupException backupExceptionA0b2 = AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_CLIENT_ERROR, strA00);
                    C58564TSs c58564TSs2 = this.A02;
                    u9l2.C4X(backupExceptionA0b2, c58564TSs2.A01, c58564TSs2.A02);
                    return;
                }
            }
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = thn.A02;
            int i3 = thn.A00;
            int i4 = thn.A01;
            lightweightQuickPerformanceLogger2.markerPoint(i3, i4, "finish_login_failure");
            lightweightQuickPerformanceLogger2.markerAnnotate(i3, i4, "failure_reason", "vesta_service_error");
            u9l = this.A01;
            backupExceptionA0b = AbstractC56224RyX.A0b(BackupException.BackupExceptionType.VESTA_SERVER_ERROR, VestaBackupKeypairRestoreModule.VESTA_SERVER_LOGIN_FAILURE);
            C58564TSs c58564TSs3 = this.A02;
            num = c58564TSs3.A01;
            num2 = c58564TSs3.A02;
        }
        u9l.C4X(backupExceptionA0b, num, num2);
    }
}
