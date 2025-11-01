package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.common.util.TriState;

/* renamed from: X.H6t */
/* loaded from: classes7.dex */
public final class C35903H6t implements InterfaceC44360KvO {
    @Override // p000X.InterfaceC44360KvO
    public TriState BYZ(Intent intent) {
        Uri data = intent.getData();
        return (data == null || !AnonymousClass001.A1Q(data, "smsto")) ? TriState.UNSET : TriState.YES;
    }
}
