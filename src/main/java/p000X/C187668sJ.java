package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import org.json.JSONException;

/* renamed from: X.8sJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187668sJ implements EA0 {

    /* renamed from: $t */
    public final int f519$t = 0;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C187668sJ(Context context, FbUserSession fbUserSession, GKH gkh, C1CQ c1cq, UserKey userKey) {
        this.A01 = context;
        this.A04 = userKey;
        this.A02 = fbUserSession;
        this.A03 = c1cq;
        this.A00 = gkh;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    @Override // p000X.EA0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BsJ(View view, String str, int i) throws JSONException, NumberFormatException {
        boolean z;
        if (this.f519$t == 0) {
            C24750yX.A0G(view, 1);
            Context context = (Context) this.A01;
            ((C2BR) C273318u.A05(context, 66826)).A00(context, (FbUserSession) this.A02, (UserKey) this.A04).A02(new C35084GkI(2, view, this.A00, this.A03));
            return;
        }
        C24750yX.A0G(view, 1);
        A20 a20 = (A20) AbstractC272018e.A05(100203);
        C208489vQ c208489vQ = (C208489vQ) AbstractC272018e.A05(67294);
        Context context2 = view.getContext();
        if (!AbstractC31971Xk.A00(context2)) {
            z = AbstractC40721qH.A00(context2);
        }
        ThreadKey threadKey = (ThreadKey) this.A02;
        FbUserSession fbUserSession = (FbUserSession) this.A00;
        String strA02 = a20.A02(fbUserSession, threadKey, z, false);
        ImmutableList immutableList = (ImmutableList) this.A01;
        C24750yX.A0C(context2);
        ((C145146q2) AbstractC29061Hl.A06(fbUserSession, 67411)).A04(threadKey, null, null, immutableList, i);
        c208489vQ.A00("Thread", C0RG.A02, strA02);
        if (i != 10) {
            throw AnonymousClass001.A0q("VideoCallTitlebarButtonListener can only handle video call actions");
        }
        C125125um c125125um = (C125125um) AbstractC272018e.A05(66084);
        if (!ThreadKey.A0W(threadKey) && !ThreadKey.A0q(threadKey) && !ThreadKey.A0X(threadKey)) {
            if (ThreadKey.A0V(threadKey) || threadKey.A1L()) {
                c125125um.A04(context2, fbUserSession, threadKey, (ImmutableList) this.A03, strA02, false, true);
                return;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("No video call handler defined for ");
            C18960nH.A0G("MessengerVideoCallTitlebarButtonListenerProvider", AnonymousClass001.A0b(threadKey.A06, sbA0k));
            return;
        }
        Object objA0U = AbstractC12100Xa.A0U((ImmutableList) this.A03);
        C24750yX.A0C(objA0U);
        Long lA0g = AbstractC18180ln.A0g((String) objA0U);
        if (lA0g != null) {
            long jLongValue = lA0g.longValue();
            if (AbstractC203349kd.A00(context2, fbUserSession, PfT.A05)) {
                return;
            }
            c125125um.A05(context2, fbUserSession, threadKey, strA02, jLongValue, true);
        }
    }

    @Override // p000X.EA0
    public void CDQ(int i) {
    }

    public C187668sJ(FbUserSession fbUserSession, ThreadKey threadKey, C168507uL c168507uL, ImmutableList immutableList) {
        this.A01 = immutableList;
        this.A02 = threadKey;
        this.A00 = fbUserSession;
        this.A04 = c168507uL;
        this.A03 = C6S7.A00(immutableList);
    }
}
