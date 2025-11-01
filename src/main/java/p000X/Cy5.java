package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class Cy5 {
    public final LiveData A00;
    public final CW8 A01;

    public Cy5(Context context, ThreadKey threadKey) {
        CW8 cw8 = new CW8();
        cw8.A07 = threadKey;
        C03b c03bA01 = AnonymousClass016.A01(C22605AoO.A01(context, 25));
        cw8.A09 = c03bA01;
        cw8.A03 = AbstractC29061Hl.A02((AnonymousClass473) c03bA01.getValue(), 82862);
        cw8.A04 = AbstractC22358AkJ.A0R(cw8.A09, 66406);
        cw8.A02 = AbstractC22354AkF.A0F();
        cw8.A05 = AbstractC165607oQ.A0J();
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        cw8.A01 = mutableLiveDataA0A;
        cw8.A00 = mutableLiveDataA0A;
        cw8.A06 = new BT0(3, null, false, 9, null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = cw8;
        this.A00 = Transformations.map(mutableLiveDataA0A, E1T.A00);
    }

    public final void A00() {
        CW8 cw8 = this.A01;
        C25750CBo c25750CBo = cw8.A08;
        if (c25750CBo != null) {
            c25750CBo.DGk();
        }
        cw8.A0B = false;
        cw8.A0A = false;
        cw8.A0C = false;
        cw8.A06 = new BT0(3, null, false, 9, null);
    }

    public final void A01() {
        CW8 cw8 = this.A01;
        if (cw8.A0B) {
            return;
        }
        cw8.A0B = true;
        cw8.A0A = true;
        BT0 bt0 = new BT0(3, null, false, 9, null);
        cw8.A06 = bt0;
        RepositoryHelperKt.A07(cw8.A07, (C112715Pz) C273418w.A0D(cw8.A04), new C22538AnI(40, bt0, cw8));
    }
}
