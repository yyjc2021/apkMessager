package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.user.UserDataModel;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.ENk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30445ENk extends MutableLiveData {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public FZ5 A04;
    public UserKey A05;

    public static void A00(FbUserSession fbUserSession, C30445ENk c30445ENk) {
        c30445ENk.A02.get();
        UserKey userKey = c30445ENk.A05;
        if (userKey.type != EnumC27841Bf.FACEBOOK) {
            A01(fbUserSession, c30445ENk);
            return;
        }
        if (userKey.f3830id.isEmpty()) {
            ((C22G) c30445ENk.A03.get()).A00(c30445ENk, new UserDataModel(null, "ERROR"));
            C18960nH.A0E("MsysUserResource", "findById using Msys failed. UserKey is empty!");
        } else {
            ((C475527g) C1C7.A04(fbUserSession, 16751)).A07(new Gn6(fbUserSession, c30445ENk), ImmutableList.m411of((Object) C18O.A0c(userKey.f3830id)));
        }
    }

    public static void A01(FbUserSession fbUserSession, C30445ENk c30445ENk) {
        String str;
        User userA00 = ECH.A0f(fbUserSession).A00(c30445ENk.A05);
        C22G c22g = (C22G) c30445ENk.A03.get();
        if (userA00 == null) {
            userA00 = null;
            str = "ERROR";
        } else {
            str = "SUCCESS";
        }
        c22g.A00(c30445ENk, new UserDataModel(userA00, str));
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        A00(this.A01, this);
        FZ5 fz5 = this.A04;
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(fz5.A01)), new EGR(fz5, 4), "com.facebook.orca.users.ACTION_USERS_UPDATED");
        fz5.A00 = c28301DrA0N;
        c28301DrA0N.Cm1();
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        C4EB c4eb = this.A04.A00;
        if (c4eb != null) {
            c4eb.DGl();
        }
    }
}
