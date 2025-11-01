package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.zero.service.ZeroInterstitialEligibilityManager;

/* renamed from: X.Hy4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37822Hy4 extends L7A {
    public C37822Hy4() {
        super(C271818c.A00(9), C271818c.A00(49438));
    }

    @Override // p000X.L7A
    public /* bridge */ /* synthetic */ void A01(Context context, Intent intent, Object obj) {
        ((ZeroInterstitialEligibilityManager) obj).A02(context, "broadcast_receiver", null);
    }
}
