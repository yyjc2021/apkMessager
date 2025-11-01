package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.common.util.TriState;

/* loaded from: classes7.dex */
public final class H6n implements InterfaceC44360KvO {
    @Override // p000X.InterfaceC44360KvO
    public TriState BYZ(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if (AbstractC93724aA.A00(68).equals(extras.getString(AbstractC44809L6o.A00(22)))) {
                return TriState.YES;
            }
        }
        return TriState.UNSET;
    }
}
