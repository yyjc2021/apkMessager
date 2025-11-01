package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class F5C extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        ((F5K) this.A01.get()).A0h(bundle);
        C30293EGx c30293EGx = (C30293EGx) this.A04.get();
        FbUserSession fbUserSession = this.A00;
        this.A03.get();
        ImmutableList immutableListA01 = c30293EGx.A01(fbUserSession, ImmutableList.m411of((Object) C868742j.A00(((H1A) C32393FEv.A00((C32393FEv) c34199GCc.A02, 25)).threadFbid.longValue())));
        if (C0DB.A00(immutableListA01)) {
            AbstractC35722Gzq.A0W(this.A02, this, immutableListA01);
        }
    }
}
