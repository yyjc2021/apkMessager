package p000X;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KHp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42697KHp implements InterfaceC44471KxD {

    /* renamed from: $t */
    public final int f2426$t;
    public final Object A00;

    public C42697KHp(Object obj, int i) {
        this.f2426$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44471KxD
    public void BQH(Throwable th) {
        if (this.f2426$t == 0) {
            ((Function1) this.A00).invoke(null);
        } else {
            C18960nH.A0N("ImageFetcher", " Fail to fetch image.", th != null ? th.toString() : null);
            ((InterfaceC09350Kg) this.A00).resumeWith(null);
        }
    }

    @Override // p000X.InterfaceC44471KxD
    public void BR2(Bitmap bitmap, C2D2 c2d2, String str) {
        if (this.f2426$t == 0) {
            AbstractC22352AkD.A1V(this.A00, bitmap);
        } else {
            C24750yX.A0I(bitmap, str);
            ((InterfaceC09350Kg) this.A00).resumeWith(new BTP(bitmap, c2d2, str));
        }
    }
}
