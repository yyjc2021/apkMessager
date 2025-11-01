package p000X;

import android.content.Intent;
import com.facebook.common.util.TriState;

/* loaded from: classes7.dex */
public final class H6p implements InterfaceC44360KvO {
    @Override // p000X.InterfaceC44360KvO
    public TriState BYZ(Intent intent) {
        return AbstractC17990lQ.A00(intent.getData()) ? TriState.YES : TriState.UNSET;
    }
}
