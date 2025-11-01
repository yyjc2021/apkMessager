package p000X;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6Yr */
/* loaded from: classes4.dex */
public final class C135876Yr {
    public final void A00(RecyclerView recyclerView, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(recyclerView, 1);
        if (Build.VERSION.SDK_INT < 31 || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342159281278692337L)) {
            return;
        }
        recyclerView.A1B(C135886Ys.A00);
    }
}
