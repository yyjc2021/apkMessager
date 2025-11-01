package p000X;

import android.content.Intent;
import com.facebook.common.util.TriState;

/* renamed from: X.H6s, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35902H6s implements InterfaceC44360KvO {
    @Override // p000X.InterfaceC44360KvO
    public TriState BYZ(Intent intent) {
        String action = intent.getAction();
        return (action == null || !AbstractC44809L6o.A00(319).equals(action)) ? TriState.UNSET : TriState.YES;
    }
}
