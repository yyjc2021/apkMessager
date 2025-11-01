package p000X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.platform.common.action.PlatformAppCall;

/* renamed from: X.LzD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46385LzD extends MPJ {
    public int A00;
    public Activity A01;
    public C35291fi A02;
    public PlatformAppCall A03;
    public C51p A04;
    public C06I A05;
    public String A06;
    public boolean A07;

    public abstract Intent A00(Intent intent, FbUserSession fbUserSession);

    public abstract String A01();

    public abstract String A02();

    public void A03(Bundle bundle) {
        Bundle bundle2;
        C2R7 c2r7A0H;
        String strA01;
        String string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
        C45060LNd c45060LNdA00 = C45060LNd.A00(this.A02);
        if (string != null) {
            bundle2 = null;
            c2r7A0H = ECF.A0H("platform_share_failed_with_error");
            c2r7A0H.A0E("pigeon_reserved_keyword_module", "platform_message_dialog");
            String str = this.A03.A01;
            strA01 = A01();
            String strA02 = A02();
            if (str != null) {
                AbstractC44815L6u.A18(c2r7A0H, str, strA02);
                c2r7A0H.A0E("error_response", string);
                c2r7A0H.A0E("method", strA01);
            }
            c2r7A0H = null;
        } else {
            bundle2 = null;
            c2r7A0H = ECF.A0H("platform_share_failed_publish");
            c2r7A0H.A0E("pigeon_reserved_keyword_module", "platform_message_dialog");
            String str2 = this.A03.A01;
            strA01 = A01();
            String strA022 = A02();
            if (str2 != null) {
                AbstractC44815L6u.A18(c2r7A0H, str2, strA022);
                c2r7A0H.A0E("method", strA01);
            }
            c2r7A0H = null;
        }
        c45060LNdA00.A02(c2r7A0H);
        NOk nOk = super.A00;
        if (nOk != null) {
            NOk.A01(bundle2, bundle, nOk);
        }
    }
}
