package p000X;

import android.content.Intent;
import android.content.IntentFilter;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.L9q */
/* loaded from: classes9.dex */
public final class C44876L9q {
    public static final IntentFilter A02 = new IntentFilter("android.intent.action.HEADSET_PLUG");
    public Intent A00;
    public boolean A01 = false;

    @NeverInline
    public C44876L9q() {
    }

    public Integer A00() {
        Intent intentA00;
        if (this.A01) {
            intentA00 = this.A00;
        } else {
            intentA00 = C03Z.A00(new C63012tB(new LAW(this, 1), "android.intent.action.HEADSET_PLUG"), C18P.A0H(), A02);
            this.A00 = intentA00;
            this.A01 = true;
        }
        return intentA00 != null ? intentA00.getIntExtra("state", 0) == 0 ? C0RG.A01 : C0RG.A0C : C0RG.A00;
    }
}
