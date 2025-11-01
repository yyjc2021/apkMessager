package p000X;

import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;

/* renamed from: X.K1m, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42281K1m implements C0KU {
    public final /* synthetic */ AppCompatActivity A00;

    public C42281K1m(AppCompatActivity appCompatActivity) {
        this.A00 = appCompatActivity;
    }

    @Override // p000X.C0KU
    public void By6() {
        AppCompatActivity appCompatActivity = this.A00;
        AbstractC42013Jtn abstractC42013JtnA2e = appCompatActivity.A2e();
        HZ0 hz0 = (HZ0) abstractC42013JtnA2e;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(hz0.A0j);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(hz0);
        } else {
            layoutInflaterFrom.getFactory2();
        }
        appCompatActivity.savedStateRegistryController.A00.A00("androidx:appcompat");
        abstractC42013JtnA2e.A0L();
    }
}
