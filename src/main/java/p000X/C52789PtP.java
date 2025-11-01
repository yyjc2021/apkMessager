package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.PtP, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52789PtP {
    public long A00;
    public Context A01;
    public FbUserSession A02;
    public C53900QiG A03;
    public C273418w A04;
    public C54517R9e A05;
    public C54037Qmk A06;

    public void A00(ViewGroup viewGroup) {
        C54037Qmk c54037Qmk = this.A06;
        if (c54037Qmk != null) {
            FrameLayout frameLayout = c54037Qmk.A09;
            if (C24750yX.areEqual(frameLayout.getParent(), viewGroup)) {
                return;
            }
            viewGroup.addView(frameLayout);
            C54037Qmk.A02(c54037Qmk, c54037Qmk.A00 % 2);
        }
    }
}
