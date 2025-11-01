package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33678Ftg {
    public final G67 A00;

    public C33678Ftg(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey, HPU hpu, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        G67 g67 = new G67();
        g67.A03 = C1Y9.A02;
        g67.A0B = C1YE.A01;
        g67.A00 = context;
        g67.A01 = lifecycleOwner;
        g67.A0D = hpu;
        g67.A08 = threadKey;
        g67.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = g67;
    }
}
