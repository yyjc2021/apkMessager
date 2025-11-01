package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.common.util.TriState;

/* loaded from: classes7.dex */
public final class H6o implements InterfaceC44360KvO {
    /* JADX WARN: Removed duplicated region for block: B:31:0x002a  */
    @Override // p000X.InterfaceC44360KvO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TriState BYZ(Intent intent) {
        String type;
        String strA00;
        String action = intent.getAction();
        if ("android.intent.action.VIEW".equals(action)) {
            Uri data = intent.getData();
            if (data != null && AnonymousClass001.A1Q(data, "content")) {
                strA00 = C18M.A00(79);
                type = data.getAuthority();
                if (strA00.equals(type)) {
                    return TriState.YES;
                }
            }
        } else if ("android.intent.action.INSERT".equals(action) || "android.intent.action.INSERT_OR_EDIT".equals(action)) {
            type = intent.getType();
            strA00 = "vnd.android.cursor.item/contact";
            if (strA00.equals(type)) {
            }
        }
        return TriState.UNSET;
    }
}
