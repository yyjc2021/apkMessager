package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;

/* renamed from: X.FfK */
/* loaded from: classes7.dex */
public final class C32929FfK {
    public View A00;
    public C58462jc A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public InterfaceC36298HMz A04;
    public InterfaceC36408HRi A05;

    public void A00(FbUserSession fbUserSession) {
        if (this.A00 == null || this.A01 == null) {
            return;
        }
        EKY eky = (EKY) this.A02.get();
        View view = this.A00;
        EIM eimAyG = this.A05.AyG();
        Preconditions.checkNotNull(eimAyG);
        int i = eimAyG.A02;
        EIM eimAyG2 = this.A05.AyG();
        Preconditions.checkNotNull(eimAyG2);
        EKZ ekzA02 = eky.A02(view, fbUserSession, this.A01, new IFC(i, eimAyG2.A01, 0), 0);
        EKY.A01.A01(this.A00, ekzA02);
    }
}
