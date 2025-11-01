package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes8.dex */
public final class IZ8 extends AbstractC41979JtA {
    public Context A00;
    public FbUserSession A01;
    public C64X A02;
    public C0M4 A03;
    public C0M4 A04;
    public LithoView A05;
    public C40902JXf A06;
    public String A07;
    public String A08;

    @Override // p000X.AbstractC41979JtA
    public void A0K(C6HZ c6hz, JZM jzm, boolean z) {
        LithoView lithoView;
        super.A0K(c6hz, jzm, z);
        if (A04() == null || (lithoView = this.A05) == null) {
            return;
        }
        lithoView.setVisibility(AbstractC36437HSs.A04(z ? 1 : 0));
    }
}
