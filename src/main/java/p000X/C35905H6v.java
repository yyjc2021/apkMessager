package p000X;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.common.util.TriState;

/* renamed from: X.H6v */
/* loaded from: classes7.dex */
public final class C35905H6v implements InterfaceC44360KvO {
    @Override // p000X.InterfaceC44360KvO
    public TriState BYZ(Intent intent) {
        return (intent == null || TextUtils.isEmpty(intent.getAction()) || !AnonymousClass001.A1W("android.intent.action.GET_CONTENT", intent) || TextUtils.isEmpty(intent.getType()) || !intent.getType().equals("image/*")) ? TriState.UNSET : TriState.YES;
    }
}
