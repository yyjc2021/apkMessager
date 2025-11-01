package p000X;

import android.view.View;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes11.dex */
public final class SLc extends HU3 {
    public final /* synthetic */ C56626SMb A00;

    public SLc(C56626SMb c56626SMb) {
        this.A00 = c56626SMb;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        C56626SMb c56626SMb = this.A00;
        SettableFuture settableFuture = c56626SMb.A05;
        if (settableFuture != null) {
            settableFuture.set(null);
            c56626SMb.A05 = null;
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        float fA01 = (float) AbstractC36438HSt.A01(c113475Ty);
        View view = this.A00.A00;
        view.setScaleX(fA01);
        view.setScaleY(fA01);
        view.setAlpha(fA01);
    }
}
