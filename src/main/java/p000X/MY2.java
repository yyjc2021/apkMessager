package p000X;

import android.util.SparseArray;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class MY2 {
    public SparseArray A00;
    public FbUserSession A01;
    public C0M4 A02;
    public P2pPaymentConfig A03;
    public P2pPaymentData A04;
    public ImmutableList A05;

    /* JADX WARN: Multi-variable type inference failed */
    public void A00() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.A00;
            if (i >= sparseArray.size()) {
                return;
            }
            N3y n3y = (N3y) this.A05.get(sparseArray.keyAt(i));
            View view = (View) sparseArray.valueAt(i);
            if (view != null) {
                n3y.A0B(view, this.A03, this.A04);
            }
            i++;
        }
    }
}
