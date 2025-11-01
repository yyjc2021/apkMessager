package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.2NI */
/* loaded from: classes2.dex */
public final class C2NI {
    public final C273418w A00;
    public final Context A01;
    public final C49Y A02;
    public final C1Ae A03;

    public C2NI(C1Ae c1Ae) {
        this.A03 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A00 = C273318u.A03(interfaceC76673fl, 65552);
        Context context = (Context) AbstractC272018e.A08(null, interfaceC76673fl, 66026);
        this.A01 = context;
        C24750yX.A0G(context, 1);
        this.A02 = (C49Y) C28231Dh.A01(context, 65619);
    }

    public final void A00(UserKey userKey) {
        C24750yX.A0G(userKey, 0);
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        arrayListA0u.add(userKey);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06((InterfaceC90234Iy) C273418w.A0D(this.A00));
        A02(arrayListA0u);
    }

    @NeverInline
    public final void A01(UserKey userKey) {
        Intent intentA08 = AnonymousClass001.A08("com.facebook.user.broadcast.ACTION_USERNAME_UPDATED");
        intentA08.putExtra("updated_user", userKey);
        this.A02.Cur(intentA08);
    }

    public final void A02(ArrayList arrayList) {
        Intent intent = new Intent("com.facebook.orca.users.ACTION_USERS_UPDATED");
        intent.putParcelableArrayListExtra("updated_users", arrayList);
        this.A02.Cur(intent);
    }
}
