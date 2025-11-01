package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F5U extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;

    public static ImmutableList A00(F5U f5u, C34199GCc c34199GCc) {
        f5u.A03.get();
        return ImmutableList.m411of((Object) C868742j.A00(((H0Q) C32393FEv.A00((C32393FEv) c34199GCc.A02, 26)).threadFbid.longValue()));
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ImmutableList immutableListA01 = ((C30293EGx) this.A04.get()).A01(this.A00, A00(this, c34199GCc));
        ((F5M) this.A01.get()).A0h(A00(this, c34199GCc));
        if (C0DB.A00(immutableListA01)) {
            AbstractC35722Gzq.A0W(this.A02, this, immutableListA01);
        }
    }
}
