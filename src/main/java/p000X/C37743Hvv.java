package p000X;

import android.text.TextUtils;
import com.facebook.locationsharing.core.models.LiveLocationSession;

/* renamed from: X.Hvv */
/* loaded from: classes8.dex */
public final class C37743Hvv extends AbstractC21115A8x {

    /* renamed from: $t */
    public final int f2222$t;
    public final Object A00;
    public final Object A01;

    public C37743Hvv(Object obj, Object obj2, int i) {
        this.f2222$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.AbstractC21115A8x
    public /* bridge */ /* synthetic */ void A00(Object obj) {
        LiveLocationSession liveLocationSession = (LiveLocationSession) obj;
        if (this.f2222$t != 0) {
            if (liveLocationSession == null) {
                ((InterfaceC36416HRw) this.A01).onSuccess();
                return;
            }
            C42340K3t c42340K3t = (C42340K3t) this.A00;
            c42340K3t.A00.DDP(new C42326K3f((InterfaceC36416HRw) this.A01, c42340K3t, liveLocationSession), liveLocationSession);
            return;
        }
        LiveLocationSession liveLocationSession2 = (LiveLocationSession) this.A01;
        if (liveLocationSession2.equals(liveLocationSession)) {
            return;
        }
        if (liveLocationSession == null) {
            ((EGB) this.A00).A03();
        } else if (TextUtils.equals(liveLocationSession2.A08, liveLocationSession.A08) || (JDI.A00(liveLocationSession2) && liveLocationSession.A0A)) {
            ((AbstractC32131EzV) this.A00).A00.DJo(new C42328K3h(this, 0), liveLocationSession2);
        }
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        if (this.f2222$t != 0) {
            ((HRT) this.A01).onError(th);
        } else {
            ((EGB) this.A00).A05(th);
        }
    }
}
