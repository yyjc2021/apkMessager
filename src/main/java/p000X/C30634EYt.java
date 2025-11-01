package p000X;

import com.facebook.fbservice.service.ServiceException;
import java.util.concurrent.CancellationException;

/* renamed from: X.EYt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30634EYt extends C4CG {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C34673GdR A01;

    public C30634EYt(C34673GdR c34673GdR, int i) {
        this.A01 = c34673GdR;
        this.A00 = i;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        C273418w.A0C(this.A01.A05).markerEnd(5505173, this.A00, (short) 2);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C24750yX.A0G(th, 0);
        C273418w.A0C(this.A01.A05).markerEnd(5505173, this.A00, th instanceof ServiceException ? (short) 433 : (short) 105);
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        C273418w.A0C(this.A01.A05).markerEnd(5505173, this.A00, (short) 4);
    }
}
