package p000X;

import android.content.Intent;
import com.facebook.common.util.TriState;

/* renamed from: X.H6x, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35907H6x implements InterfaceC44360KvO {
    @Override // p000X.InterfaceC44360KvO
    public TriState BYZ(Intent intent) {
        String action = intent.getAction();
        return (action == null || !(action.equals("android.provider.Telephony.ACTION_CHANGE_DEFAULT") || (action.equals("android.app.role.action.REQUEST_ROLE") && intent.getExtras() != null && "android.app.role.SMS".equals(intent.getExtras().get("android.intent.extra.ROLE_NAME"))))) ? TriState.UNSET : TriState.YES;
    }
}
