package p000X;

import android.app.Activity;
import android.os.Handler;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import redex.C$StoreFenceHelper;

/* renamed from: X.3ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78053ju extends M8U {
    public C0SN A00;
    public C33631cM A01;

    public static void A00(Activity activity, C33591cI c33591cI, C33631cM c33631cM) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        OYH oyhA01 = AbstractC48406N3h.A01(activity);
        C78053ju c78053ju = (C78053ju) oyhA01.AdR(C78053ju.class, "ConnectionlessLifecycleHelper");
        if (c78053ju == null) {
            c78053ju = new C78053ju(GoogleApiAvailability.A00, oyhA01);
            c78053ju.A00 = new C0SN(0);
            c78053ju.A01 = c33631cM;
            ((AbstractC48406N3h) c78053ju).A00.A5U(c78053ju, "ConnectionlessLifecycleHelper");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c78053ju.A00.add(c33591cI);
        c33631cM.A06(c78053ju);
    }

    @Override // p000X.AbstractC48406N3h
    public final void A02() {
        if (this.A00.isEmpty()) {
            return;
        }
        this.A01.A06(this);
    }

    @Override // p000X.M8U, p000X.AbstractC48406N3h
    public final void A03() {
        super.A03();
        if (this.A00.isEmpty()) {
            return;
        }
        this.A01.A06(this);
    }

    @Override // p000X.M8U, p000X.AbstractC48406N3h
    public final void A04() {
        super.A04();
        C33631cM c33631cM = this.A01;
        synchronized (C33631cM.A0I) {
            if (c33631cM.A01 == this) {
                c33631cM.A01 = null;
                c33631cM.A0A.clear();
            }
        }
    }

    @Override // p000X.M8U
    public final void A07() {
        Handler handler = this.A01.A06;
        handler.sendMessage(handler.obtainMessage(3));
    }

    @Override // p000X.M8U
    public final void A08(ConnectionResult connectionResult, int i) {
        this.A01.A05(connectionResult, i);
    }
}
