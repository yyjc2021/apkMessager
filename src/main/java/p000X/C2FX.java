package p000X;

import android.graphics.Paint;
import java.util.concurrent.Executor;

/* renamed from: X.2FX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2FX extends C49E {
    public int A00;
    public int A01;
    public C2CD A02;
    public final C2DT A03;
    public volatile C2D5 A04;

    public C2FX(Paint paint, C2DT c2dt, Executor executor) {
        super(paint, executor);
        this.A03 = c2dt;
    }

    @Override // p000X.C49E
    public C4AG A05() {
        return this.A03.A09(this.A02, super.A01);
    }

    @Override // p000X.C49E
    public /* bridge */ /* synthetic */ Object A06() {
        C2D5 c2d5;
        if (this.A04 != null) {
            synchronized (this.A07) {
                c2d5 = this.A04;
            }
            if (c2d5 != null) {
                return c2d5.A00();
            }
        }
        return null;
    }

    @Override // p000X.C49E
    public void A07() {
        C2D2.A04((C2D2) this.A08);
    }

    @Override // p000X.C49E
    public /* bridge */ /* synthetic */ boolean A08(Object obj) {
        C2D2 c2d2 = (C2D2) obj;
        if (c2d2 == null) {
            return true;
        }
        try {
            this.A04 = (C2D5) c2d2.A09();
            return true;
        } catch (ClassCastException unused) {
            return false;
        }
    }
}
