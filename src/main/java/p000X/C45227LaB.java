package p000X;

import com.facebook.fbservice.service.ServiceException;

/* renamed from: X.LaB */
/* loaded from: classes9.dex */
public final class C45227LaB extends AbstractC30612EWe {
    public final /* synthetic */ C48074MtB A00;
    public final /* synthetic */ AbstractC45223La7 A01;
    public final /* synthetic */ NG5 A02;

    public C45227LaB(C48074MtB c48074MtB, AbstractC45223La7 abstractC45223La7, NG5 ng5) {
        this.A02 = ng5;
        this.A00 = c48074MtB;
        this.A01 = abstractC45223La7;
    }

    @Override // p000X.C45I
    public void A02(Object obj) {
        this.A02.A02(this.A00, true);
        this.A01.onSuccess(obj);
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        this.A02.A02(this.A00, false);
        this.A01.onFailure(serviceException);
    }
}
