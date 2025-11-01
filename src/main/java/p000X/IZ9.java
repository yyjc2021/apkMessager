package p000X;

import android.content.Context;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class IZ9 extends AbstractC41979JtA {
    public Context A00;
    public ImageView A01;
    public FbUserSession A02;
    public C64X A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C40902JXf A08;
    public KDA A09;
    public String A0A;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    @Override // p000X.AbstractC41979JtA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0K(C6HZ c6hz, JZM jzm, boolean z) {
        boolean z2;
        super.A0K(c6hz, jzm, z);
        if (A04() == null || this.A01 == null) {
            return;
        }
        if (!z) {
            z2 = A0R(c6hz, jzm);
        }
        this.A01.setVisibility(z2 ? 0 : 8);
    }
}
