package p000X;

import com.facebook.quicksilver.QuicksilverActivity;

/* renamed from: X.Nmh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49357Nmh implements EA2 {
    public final /* synthetic */ QuicksilverActivity A00;
    public final /* synthetic */ Runnable A01;

    public C49357Nmh(QuicksilverActivity quicksilverActivity, Runnable runnable) {
        this.A01 = runnable;
        this.A00 = quicksilverActivity;
    }

    @Override // p000X.EA2
    public void C1H(boolean z) {
        if (z) {
            this.A00.finish();
        } else {
            this.A01.run();
        }
    }

    @Override // p000X.EA2
    public void CIb() {
        this.A00.finish();
    }

    @Override // p000X.EA2
    public void CMS() {
        this.A01.run();
    }
}
