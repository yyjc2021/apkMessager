package p000X;

import com.facebook.base.activity.FbFragmentActivity;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class MXy {
    public OZU A00;
    public MTZ A01;
    public MUI A02;
    public C273418w A03;
    public String A04;
    public Set A05;

    public final void A00() {
        this.A04 = null;
        this.A01 = null;
        this.A02 = null;
        this.A00 = null;
        AbstractC44815L6u.A1G((C58402jW) C273418w.A0D(this.A03), false);
        Iterator it = this.A05.iterator();
        while (it.hasNext()) {
            FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) ((InterfaceC50406ORh) it.next());
            this.A05.remove(fbFragmentActivity);
            fbFragmentActivity.finish();
        }
    }
}
