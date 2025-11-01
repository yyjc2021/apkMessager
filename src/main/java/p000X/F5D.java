package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class F5D extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        H4U h4u = (H4U) C32393FEv.A00((C32393FEv) c34199GCc.A02, 28);
        ((F5L) this.A01.get()).A0h(bundle, h4u.actionTimestamp.longValue());
        long jLongValue = h4u.threadFbid.longValue();
        this.A03.get();
        ThreadKey threadKeyA00 = C868742j.A00(jLongValue);
        ImmutableList immutableListA01 = ((C30293EGx) this.A04.get()).A01(this.A00, threadKeyA00 == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) threadKeyA00));
        if (C0DB.A00(immutableListA01)) {
            AbstractC35722Gzq.A0W(this.A02, this, immutableListA01);
        }
    }
}
