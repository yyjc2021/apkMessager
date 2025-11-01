package p000X;

import android.content.Context;
import android.os.Handler;
import redex.C$StoreFenceHelper;

/* renamed from: X.EYo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30629EYo extends C34820Gfu {
    public Handler A00;
    public Runnable A01;

    public C30629EYo(Context context, int i) {
        super(context, i);
        this.A00 = AnonymousClass001.A09();
        this.A01 = new H9Q(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C34820Gfu, p000X.OWE
    public void ABM() {
        this.A00.postDelayed(this.A01, 500L);
    }

    @Override // p000X.C34820Gfu, p000X.OWE
    public void DDQ() {
        this.A00.removeCallbacks(this.A01);
        super.DDQ();
    }
}
