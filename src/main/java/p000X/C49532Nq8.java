package p000X;

import android.content.Context;
import com.facebook.ixt.enrollmenttrigger.IXTEnrollmentActivity;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nq8, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49532Nq8 implements OWO {
    public final /* synthetic */ C48023MsG A00;
    public final /* synthetic */ MSC A01;

    public C49532Nq8(C48023MsG c48023MsG, MSC msc) {
        this.A01 = msc;
        this.A00 = c48023MsG;
    }

    @Override // p000X.OWO
    public void C4R() {
        this.A00.A02.A00();
    }

    @Override // p000X.OWO
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C49531Nq7 c49531Nq7;
        C58462jc c58462jc = (C58462jc) obj;
        C48023MsG c48023MsG = this.A00;
        MXy mXy = c48023MsG.A02;
        if (c58462jc != null) {
            c49531Nq7 = new C49531Nq7();
            c49531Nq7.A00 = c58462jc;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c49531Nq7 = null;
        }
        mXy.A00 = c49531Nq7;
        Context context = c48023MsG.A00;
        AbstractC44814L6t.A10(C18N.A0E(context, IXTEnrollmentActivity.class), context);
    }
}
