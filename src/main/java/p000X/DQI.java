package p000X;

import android.view.View;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;

/* loaded from: classes6.dex */
public final class DQI implements E89, InterfaceC36401HRb {
    public final /* synthetic */ B4E A00;

    public DQI(B4E b4e) {
        this.A00 = b4e;
    }

    @Override // p000X.E89
    public void CIg(View view, Object obj) {
        C24750yX.A0G(obj, 1);
        if (obj.equals(AbstractC44809L6o.A00(72))) {
            B4E b4e = this.A00;
            b4e.A03 = null;
            EA5 ea5 = b4e.A01;
            if (ea5 != null) {
                ea5.Cbz();
            }
        } else if (obj instanceof CommunityCategory) {
            B4E b4e2 = this.A00;
            CommunityCategory communityCategory = (CommunityCategory) obj;
            b4e2.A03 = communityCategory;
            EA5 ea52 = b4e2.A01;
            if (ea52 != null) {
                ea52.Btr(communityCategory);
            }
        }
        B4E.A01(this.A00);
    }

    @Override // p000X.InterfaceC36401HRb
    public void CcD() {
        EA5 ea5 = this.A00.A01;
        if (ea5 != null) {
            ea5.CcF();
        }
    }
}
