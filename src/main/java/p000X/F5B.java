package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class F5B extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        H2O h2o = (H2O) C32393FEv.A00((C32393FEv) c34199GCc.A02, 29);
        long jLongValue = h2o.threadFbid.longValue();
        this.A03.get();
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) C868742j.A00(jLongValue));
        ((F5V) this.A01.get()).A0h(immutableListM411of, c34199GCc.A00, h2o.watermarkTimestamp.longValue());
        ImmutableList immutableListA01 = ((C30293EGx) this.A04.get()).A01(this.A00, immutableListM411of);
        if (C0DB.A00(immutableListA01)) {
            AbstractC35722Gzq.A0W(this.A02, this, immutableListA01);
        }
    }
}
