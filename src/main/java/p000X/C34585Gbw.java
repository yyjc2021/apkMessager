package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;
import java.util.AbstractCollection;
import java.util.Iterator;

/* renamed from: X.Gbw */
/* loaded from: classes7.dex */
public final class C34585Gbw implements InterfaceC36417HRx {
    public final /* synthetic */ AbstractC21115A8x A00;
    public final /* synthetic */ C32127EzR A01;

    public C34585Gbw(AbstractC21115A8x abstractC21115A8x, C32127EzR c32127EzR) {
        this.A00 = abstractC21115A8x;
        this.A01 = c32127EzR;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        C24750yX.A0G(th, 0);
        this.A00.onError(th);
    }

    @Override // p000X.InterfaceC36417HRx
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        LiveLocationSession liveLocationSession;
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        C24750yX.A0G(abstractCollection, 0);
        C32127EzR c32127EzR = this.A01;
        AbstractC21115A8x abstractC21115A8x = this.A00;
        Iterator it = abstractCollection.iterator();
        while (true) {
            if (!it.hasNext()) {
                liveLocationSession = null;
                break;
            }
            liveLocationSession = (LiveLocationSession) it.next();
            if (C24750yX.areEqual(liveLocationSession.A05, c32127EzR.A04) && liveLocationSession.A01 > C273418w.A00(c32127EzR.A01)) {
                break;
            }
        }
        abstractC21115A8x.A00(liveLocationSession);
    }
}
