package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.credentials.CBLFacebookCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import java.util.HashMap;

/* renamed from: X.DcJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28529DcJ implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ L8B A02;
    public final /* synthetic */ C37971kW A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ HashMap A05;
    public final /* synthetic */ C0BN A06;

    public C28529DcJ(Context context, FbUserSession fbUserSession, L8B l8b, C37971kW c37971kW, Integer num, HashMap map, C0BN c0bn) {
        this.A02 = l8b;
        this.A06 = c0bn;
        this.A03 = c37971kW;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = num;
        this.A05 = map;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        HashMap map = this.A05;
        String message = th.getMessage();
        if (message == null) {
            message = "graph_call_failed";
        }
        map.put("error", message);
        L8B l8b = this.A02;
        Integer num = C0RG.A0r;
        Integer num2 = C0RG.A01;
        L8B.A01(L8C.A0A, l8b, num, num2, C0RG.A0N, num2, null, null, map);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HashMap map;
        String message;
        OperationResult operationResult = (OperationResult) obj;
        if (operationResult != null) {
            Bundle bundleA08 = operationResult.A08();
            if (bundleA08 != null) {
                try {
                    CBLFacebookCredentials cBLFacebookCredentials = (CBLFacebookCredentials) bundleA08.getParcelable("result");
                    if (cBLFacebookCredentials != null) {
                        String str = cBLFacebookCredentials.mUserId;
                        String str2 = cBLFacebookCredentials.mNonce;
                        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
                            this.A05.put("error", "uid_or_nonce_null_or_empty");
                        } else {
                            L8B l8b = this.A02;
                            Integer num = C0RG.A0q;
                            Integer num2 = C0RG.A01;
                            L8C l8c = L8C.A0A;
                            L8B.A00(l8c, l8b, num, num2, C0RG.A0N, num2);
                            this.A06.element = true;
                            this.A03.A07(this.A00, this.A01, l8c, this.A04, str, str2);
                        }
                    } else {
                        this.A05.put("error", "null_credentials");
                    }
                } catch (Exception e) {
                    map = this.A05;
                    message = e.getMessage();
                    if (message == null) {
                        message = "unknown_error";
                    }
                }
            } else {
                map = this.A05;
                message = "null_bundle";
            }
            map.put("error", message);
        }
        if (this.A06.element) {
            return;
        }
        L8B l8b2 = this.A02;
        HashMap map2 = this.A05;
        C24750yX.A0G(map2, 0);
        Integer num3 = C0RG.A0r;
        Integer num4 = C0RG.A01;
        L8B.A01(L8C.A0A, l8b2, num3, num4, C0RG.A0N, num4, null, null, map2);
    }
}
