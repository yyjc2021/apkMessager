package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.Nca, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48879Nca implements LifecycleEventObserver {
    public final /* synthetic */ LLK A02;
    public final /* synthetic */ NOT A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public boolean A01 = false;
    public Long A00 = AnonymousClass002.A06();

    public C48879Nca(LLK llk, NOT not, String str, boolean z) {
        this.A02 = llk;
        this.A03 = not;
        this.A05 = z;
        this.A04 = str;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        String stringExtra;
        LLK llk = this.A02;
        if (llk.getIntent() == null || (stringExtra = llk.getIntent().getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID")) == null) {
            stringExtra = "";
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            NOT not = this.A03;
            boolean z = this.A05;
            NOT.A01(new LUE(llk.A0A, not, "mai_play_store_launched", stringExtra, 0L, z), not);
            NOT.A01(new LUC(llk.A0A, not, this.A04, stringExtra, z), not);
            this.A01 = true;
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME && this.A01) {
            NOT not2 = this.A03;
            NOT.A01(new LUE(llk.A0A, not2, "mai_play_store_dismissed", stringExtra, System.currentTimeMillis() - this.A00.longValue(), this.A05), not2);
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }
}
