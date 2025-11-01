package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.meta.common.appcontext.AppContext;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Axr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23140Axr extends ViewModel {
    public final LiveData A00;
    public final MutableLiveData A01;
    public final C273418w A02 = AbstractC22354AkF.A0F();

    public C23140Axr() {
        Context contextA01 = AppContext.A01();
        List listA1H = AbstractC16250gj.A1H(new BTO(C18N.A0t(contextA01, 2132032055), AbstractC16250gj.A1H(contextA01.getString(2132032071), contextA01.getString(2132032069), contextA01.getString(2132032067), contextA01.getString(2132032068), contextA01.getString(2132032070))), new BTO(C18N.A0t(contextA01, 2132032054), AbstractC16250gj.A1H(contextA01.getString(2132032057), contextA01.getString(2132032061), contextA01.getString(2132032058), contextA01.getString(2132032060), contextA01.getString(2132032059))), new BTO(C18N.A0t(contextA01, 2132032056), AbstractC16250gj.A1H(contextA01.getString(2132032062), contextA01.getString(2132032066), contextA01.getString(2132032063), contextA01.getString(2132032065), contextA01.getString(2132032064))));
        BQJ bqj = new BQJ();
        bqj.A03 = false;
        bqj.A01 = listA1H;
        bqj.A00 = 0;
        bqj.A02 = false;
        bqj.A04 = true;
        bqj.A06 = false;
        bqj.A05 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(bqj);
        this.A01 = mutableLiveDataA0B;
        this.A00 = mutableLiveDataA0B;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027 A[PHI: r6
      0x0027: PHI (r6v1 boolean) = (r6v0 boolean), (r6v4 boolean) binds: [B:8:0x0022, B:10:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[PHI: r6
      0x002e: PHI (r6v3 boolean) = (r6v1 boolean), (r6v4 boolean) binds: [B:12:0x002c, B:10:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(boolean z) {
        boolean z2;
        MutableLiveData mutableLiveData = this.A01;
        BQJ bqj = (BQJ) mutableLiveData.getValue();
        if (bqj != null) {
            int i = bqj.A00;
            int i2 = i - 1;
            if (z) {
                i2 = i + 1;
            }
            List list = bqj.A01;
            C24750yX.A0G(list, 0);
            int iA02 = AbstractC066207a.A02(i2, 0, AnonymousClass001.A05(list));
            boolean z3 = true;
            if (iA02 <= 0) {
                z3 = false;
                if (iA02 >= 0) {
                    z2 = iA02 < AnonymousClass001.A05(list);
                }
            }
            boolean zA1P = AnonymousClass001.A1P(iA02, AnonymousClass001.A05(list));
            boolean z4 = bqj.A03;
            List list2 = bqj.A01;
            boolean z5 = bqj.A05;
            C24750yX.A0G(list2, 1);
            BQJ bqj2 = new BQJ();
            bqj2.A03 = z4;
            bqj2.A01 = list2;
            bqj2.A00 = iA02;
            bqj2.A02 = z3;
            bqj2.A04 = z2;
            bqj2.A06 = zA1P;
            bqj2.A05 = z5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22360AkL.A13(mutableLiveData, this.A02, bqj2);
        }
    }
}
