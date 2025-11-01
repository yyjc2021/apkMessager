package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.inject.FbInjector;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Platform;

/* loaded from: classes7.dex */
public final class Gg2 implements C4G0 {
    public Context A00;
    public FbUserSession A01;
    public C49Y A02;
    public C117295fK A03;
    public C117365fR A04;
    public HOL A05;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            case 1:
                return "VALID_FBID_RETURNED";
            case 2:
                return "NO_EXISTING_MEDIA_FOUND";
            case 3:
                return "INVALID_RESULT_RETURNED";
            case 4:
                return "SERVER_SIDE_FAILED";
            case 5:
                return "MQTT_FAILED";
            default:
                return "NO_HASH_AVAILABLE";
        }
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        GKF gkfA01;
        Integer num;
        OperationResult operationResultA03;
        String str = c1nl.A06;
        if (!C18M.A00(476).equals(str)) {
            throw AbstractC10760Rg.A04("Unknown operation type: ", str);
        }
        MediaResource mediaResource = (MediaResource) c1nl.A00.getParcelable("mediaResource");
        C117365fR c117365fR = this.A04;
        AbstractC93744aC.A17(FbInjector.A00());
        boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(C117365fR.A00(c117365fR, GLD.A00(mediaResource)));
        C117295fK c117295fK = this.A03;
        if (zStringIsNullOrEmpty) {
            c117295fK.A0E(mediaResource, A00(C0RG.A0u), null);
            return OperationResult.A03(EnumC37701k2.OTHER, "Failed to get hash for media resource");
        }
        String strA01 = c117365fR.A01(mediaResource);
        GC9 gc9A00 = GC9.A00(mediaResource);
        InterfaceC50553OYf interfaceC50553OYf = c117295fK.A00;
        C7Qi c7Qi = (C7Qi) interfaceC50553OYf.AsH(gc9A00);
        if (c7Qi != null) {
            C2R7 c2r7 = c7Qi.A01;
            C117295fK.A03(c2r7, c7Qi.A02, "dedup_query_start");
            c2r7.A0E("original_sha256", strA01);
        }
        Integer num2 = C0RG.A00;
        C81243pv c81243pvCfH = this.A05.CfH();
        try {
            try {
                C2L6 c2l6A0v = AbstractC93734aB.A0v();
                C1BN.A06((InterfaceC90234Iy) AbstractC93744aC.A0b(65552));
                c2l6A0v.A0r("mhash", C117365fR.A00(c117365fR, GLD.A00(mediaResource)));
                try {
                    gkfA01 = C81243pv.A00(c81243pvCfH.A05.A00(new C35699Gyy(this), "/get_media_resp"), c81243pvCfH, "/get_media", AbstractC29281Ij.A0E(c2l6A0v.toString()), 3000L);
                } catch (RemoteException e) {
                    gkfA01 = GKF.A01(e, c81243pvCfH.A02.now());
                }
                if (gkfA01.A04) {
                    Long l = (Long) gkfA01.A03;
                    long jLongValue = l.longValue();
                    if (jLongValue == -1) {
                        num = C0RG.A0Y;
                        operationResultA03 = OperationResult.A03(EnumC37701k2.MQTT_SEND_FAILURE, "MQTT failed to get response from server");
                    } else if (jLongValue == 0) {
                        num = C0RG.A0C;
                        operationResultA03 = new OperationResult(String.valueOf(l), null);
                    } else if (jLongValue > 0) {
                        num = C0RG.A01;
                        operationResultA03 = new OperationResult(String.valueOf(l), null);
                        C49Y c49y = this.A02;
                        Intent intentA08 = AnonymousClass001.A08(AbstractC93724aA.A00(320));
                        intentA08.putExtra("resource", mediaResource);
                        c49y.Cur(intentA08);
                    } else {
                        num = C0RG.A0N;
                        operationResultA03 = OperationResult.A03(EnumC37701k2.NO_ERROR, "Invalid result returned from MQTT get_media");
                    }
                    String strA00 = A00(num);
                    C7Qi c7Qi2 = (C7Qi) interfaceC50553OYf.AsH(GC9.A00(mediaResource));
                    if (c7Qi2 != null) {
                        C2R7 c2r72 = c7Qi2.A01;
                        C117295fK.A03(c2r72, c7Qi2.A02, AbstractC93724aA.A00(1094));
                        c2r72.A0E(AbstractC93724aA.A00(1095), strA00);
                        if (jLongValue > 0) {
                            c2r72.A0D("dedup_fbid", jLongValue);
                        }
                    }
                } else {
                    c117295fK.A0E(mediaResource, A00(C0RG.A0j), gkfA01.A02);
                    operationResultA03 = gkfA01.A02();
                }
                return operationResultA03;
            } catch (Exception e2) {
                c117295fK.A0E(mediaResource, A00(num2), e2);
                throw e2;
            }
        } finally {
            c81243pvCfH.A07();
        }
    }
}
