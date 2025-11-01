package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Arrays;

/* renamed from: X.Gie */
/* loaded from: classes7.dex */
public final class C34986Gie implements HMW {
    public C28291Dn A00;
    public C51S A01;

    /* JADX WARN: Removed duplicated region for block: B:57:0x0071  */
    @Override // p000X.HMW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BPm(Uri uri) {
        String strA0v;
        boolean z;
        ThreadKey threadKeyA0M;
        if (!AnonymousClass001.A1Q(uri, "fb-messenger") && !AnonymousClass001.A1Q(uri, "fb-messenger-secure")) {
            return false;
        }
        if (!"autocompose".equals(uri.getAuthority()) && !"compose".equals(uri.getAuthority())) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("tid");
        String queryParameter2 = uri.getQueryParameter("ttype");
        if (queryParameter == null || queryParameter2 == null) {
            strA0v = "com.facebook.orca.ACTION_AUTO_COMPOSE";
        } else {
            if (queryParameter2.equals(ConstantsKt.CAMERA_ID_BACK)) {
                threadKeyA0M = this.A01.A02(Long.parseLong(queryParameter));
            } else {
                if (queryParameter2.equals("2")) {
                    threadKeyA0M = ECH.A0M(queryParameter);
                }
                strA0v = "com.facebook.orca.ACTION_AUTO_COMPOSE";
            }
            strA0v = AbstractC93744aC.A0v("com.facebook.orca.ACTION_AUTO_COMPOSE_%s", Arrays.copyOf(new Object[]{threadKeyA0M}, 1));
        }
        Intent intentA08 = AnonymousClass001.A08(strA0v);
        String queryParameter3 = uri.getQueryParameter(MDp.__redex_internal_original_name);
        if (queryParameter3 != null) {
            z = queryParameter3.equals(ConstantsKt.CAMERA_ID_FRONT) ? false : true;
        }
        intentA08.putExtra("send", z);
        String queryParameter4 = uri.getQueryParameter("m");
        intentA08.putExtra("text", queryParameter4 == null ? "" : Uri.decode(queryParameter4));
        return this.A00.A02(intentA08);
    }
}
