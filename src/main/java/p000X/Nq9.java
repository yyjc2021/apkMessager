package p000X;

import android.content.Context;
import com.facebook.ixt.enrollmenttrigger.IXTEnrollmentActivity;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nq9 implements OWO {
    public final /* synthetic */ C48023MsG A00;
    public final /* synthetic */ MSC A01;

    public Nq9(C48023MsG c48023MsG, MSC msc) {
        this.A01 = msc;
        this.A00 = c48023MsG;
    }

    @Override // p000X.OWO
    public void C4R() {
        this.A00.A02.A00();
    }

    @Override // p000X.OWO
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C49530Nq6 c49530Nq6;
        JT1 jt1 = (JT1) obj;
        C48023MsG c48023MsG = this.A00;
        MXy mXy = c48023MsG.A02;
        if (jt1 != null) {
            c49530Nq6 = new C49530Nq6();
            c49530Nq6.A00 = jt1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c49530Nq6 = null;
        }
        mXy.A00 = c49530Nq6;
        Context context = c48023MsG.A00;
        AbstractC44814L6t.A10(C18N.A0E(context, IXTEnrollmentActivity.class), context);
    }
}
