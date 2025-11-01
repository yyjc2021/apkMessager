package p000X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ayu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23202Ayu extends AbstractC89334Eq {
    public ViewGroup A00;
    public FbUserSession A01;
    public C27302CsH A02;
    public S2B A03;
    public MigColorScheme A04;
    public String A05;
    public boolean A06;

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        C24750yX.A0G(recyclerView, 0);
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.A0K;
        if (linearLayoutManager != null) {
            int iA1r = linearLayoutManager.A1r();
            boolean z = this.A06;
            if (z) {
                if (iA1r != 0) {
                    return;
                }
            } else if (iA1r <= 0) {
                return;
            }
            boolean z2 = !z;
            this.A06 = z2;
            C27302CsH.A00(this.A00, this.A01, this.A03, this.A04, this.A05, z2);
        }
    }
}
