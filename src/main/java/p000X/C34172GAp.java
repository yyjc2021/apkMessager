package p000X;

import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.GAp */
/* loaded from: classes7.dex */
public final class C34172GAp {
    public WeakReference A00;
    public boolean A01;
    public final C273418w A03 = C273318u.A00(100283);
    public final Handler A02 = AnonymousClass001.A09();
    public final List A04 = AnonymousClass001.A0t();

    public final void A00(FbUserSession fbUserSession) {
        WeakReference weakReference;
        RecyclerView recyclerView;
        AbstractC882949k abstractC882949k;
        View viewFindViewWithTag;
        C24750yX.A0G(fbUserSession, 0);
        List<FUY> list = this.A04;
        if (list.isEmpty() || (weakReference = this.A00) == null || (recyclerView = (RecyclerView) weakReference.get()) == null || (abstractC882949k = recyclerView.A0K) == null) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (FUY fuy : list) {
            View viewA17 = abstractC882949k.A17(fuy.A00);
            if (viewA17 != null && (viewFindViewWithTag = viewA17.findViewWithTag(AbstractC165597oP.A00(39))) != null) {
                AbstractC22356AkH.A1V(fuy, viewFindViewWithTag, arrayListA0t);
            }
        }
        list.clear();
        int i = 0;
        this.A01 = false;
        Handler handler = this.A02;
        handler.removeCallbacksAndMessages(null);
        int size = arrayListA0t.size();
        for (Object obj : arrayListA0t) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            double dMin = Math.min(i, 12) / size;
            handler.postDelayed(new KWT(fbUserSession, this, (C03R) obj), (long) (dMin * dMin * (3.0d - (2.0d * dMin)) * 500.0d));
            i = i2;
        }
    }
}
