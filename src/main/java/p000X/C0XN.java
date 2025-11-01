package p000X;

import android.app.job.JobParameters;
import android.content.Intent;

/* renamed from: X.0XN */
/* loaded from: classes.dex */
public abstract class C0XN implements InterfaceC058803j {
    public boolean A00;
    public final AnonymousClass071 A01;
    public final AbstractJobServiceC12560aI A02;

    public C0XN(AbstractJobServiceC12560aI abstractJobServiceC12560aI) {
        C24750yX.A0G(abstractJobServiceC12560aI, 1);
        this.A01 = new AnonymousClass071();
        C0RJ.A00();
        this.A02 = abstractJobServiceC12560aI;
    }

    public abstract int A00(Intent intent, int i);

    public abstract void A02();

    public abstract void A03(JobParameters jobParameters);

    public abstract boolean A04(JobParameters jobParameters);

    @Override // p000X.InterfaceC058803j
    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        return this.A01.A00(obj);
    }

    public void A01() {
        this.A02.A02();
    }

    @Override // p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        C24750yX.A0I(obj, obj2);
        this.A01.A01(obj, obj2);
    }
}
