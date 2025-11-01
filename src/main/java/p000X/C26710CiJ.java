package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26710CiJ {
    public final C27823D8a A00;

    public C26710CiJ(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, E9M e9m, String str, boolean z) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C27823D8a c27823D8a = new C27823D8a();
        c27823D8a.A03 = C1Y9.A02;
        c27823D8a.A08 = C1YE.A01;
        c27823D8a.A00 = context;
        c27823D8a.A09 = z;
        c27823D8a.A07 = e9m;
        c27823D8a.A01 = lifecycleOwner;
        c27823D8a.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c27823D8a;
    }
}
