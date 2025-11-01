package p000X;

import androidx.fragment.app.FragmentActivity;

/* renamed from: X.G8q */
/* loaded from: classes7.dex */
public final class C34139G8q {
    public final /* synthetic */ C34664GdI A00;

    public C34139G8q(C34664GdI c34664GdI) {
        this.A00 = c34664GdI;
    }

    public void A00(Throwable th) {
        C18960nH.A0H(C34664GdI.__redex_internal_original_name, "unable to fetch blocked user list", th);
        EVd eVd = this.A00.A0D;
        AbstractC165617oR.A1T(ECH.A0e(eVd.A08), 2132023213);
        C34664GdI c34664GdI = eVd.A01;
        if (c34664GdI == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        FragmentActivity activity = c34664GdI.A0D.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
