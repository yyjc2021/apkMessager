package p000X;

import android.content.Intent;
import com.facebook.common.util.TriState;

/* renamed from: X.H6w, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35906H6w implements InterfaceC44360KvO {
    @Override // p000X.InterfaceC44360KvO
    public TriState BYZ(Intent intent) {
        String action = intent.getAction();
        return (action == null || !action.startsWith("android.settings.")) ? TriState.UNSET : TriState.YES;
    }
}
