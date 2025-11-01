package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class LZm extends C4JS {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ C28371Dz A03;
    public final /* synthetic */ SettableFuture A04;

    public LZm(Uri uri, C28371Dz c28371Dz, SettableFuture settableFuture, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A04 = settableFuture;
        this.A02 = uri;
        this.A03 = c28371Dz;
    }

    @Override // p000X.C4JS
    public void A03(C4AG c4ag) {
        SettableFuture settableFuture;
        C48073Mt8 c48073Mt8;
        C24750yX.A0G(c4ag, 0);
        if (c4ag.BXc()) {
            C2D2 c2d2 = (C2D2) c4ag.BAr();
            if (c2d2 == null || !(c2d2.A09() instanceof C2D5)) {
                settableFuture = this.A04;
                c48073Mt8 = C48073Mt8.A03;
            } else {
                Object objA09 = c2d2.A09();
                C24750yX.A0K(objA09, ECE.A00(16));
                Bitmap bitmap = ((C2D5) objA09).A04;
                C24750yX.A0C(bitmap);
                int i = this.A01;
                int i2 = this.A00;
                int[] iArr = new int[i * i2];
                bitmap.getPixels(iArr, 0, i, 0, 0, i, i2);
                Bitmap.Config config = bitmap.getConfig();
                settableFuture = this.A04;
                Uri uri = this.A02;
                c48073Mt8 = new C48073Mt8();
                c48073Mt8.A00 = config;
                c48073Mt8.A02 = iArr;
                c48073Mt8.A01 = uri;
            }
            settableFuture.set(c48073Mt8);
            C1E6.A0E(LFk.A00(c2d2, 5), settableFuture, this.A03);
        }
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        C24750yX.A0G(c4ag, 0);
        if (c4ag.Anr() != null) {
            this.A04.cancel(true);
        }
    }
}
