package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aistudio.clickhandler.ThreadSettingsAiStudioClickHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.DbR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28476DbR implements HOZ {

    /* renamed from: $t */
    public final int f1379$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C28476DbR(int i, Object obj, Object obj2, Object obj3) {
        this.f1379$t = i;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4 A[PHI: r2
      0x00b4: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String) binds: [B:33:0x00b1, B:21:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // p000X.HOZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        String string;
        CNE cne;
        C22367AkT c22367AkTA0G;
        boolean z;
        Long l;
        Long l2;
        if (this.f1379$t != 0) {
            C24750yX.A0G(view, 0);
            BR5 br5 = (BR5) ((HeterogeneousMap) this.A01).A00(BR5.A03);
            String str = null;
            if (br5 != null) {
                l2 = br5.A00;
                str = br5.A01;
            } else {
                l2 = null;
            }
            D9Z d9z = (D9Z) AbstractC272018e.A05(82351);
            long jA0A = AbstractC93754aD.A0A(l2);
            C56332fO c56332fOA02 = D9Z.A02(d9z);
            if (C0JZ.A00(c56332fOA02)) {
                AbstractC22362AkN.A1E(c56332fOA02, "thread_details_ai_insights_clicked", jA0A);
            }
            C75.A0A.A00(AbstractC44921yC.A00(view), (ThreadKey) this.A02, String.valueOf(l2), str);
            return;
        }
        BR5 br52 = (BR5) ((HeterogeneousMap) this.A01).A00(BR5.A03);
        C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
        D9J d9j = (D9J) AbstractC272018e.A05(82349);
        ThreadSettingsAiStudioClickHandler threadSettingsAiStudioClickHandler = (ThreadSettingsAiStudioClickHandler) this.A02;
        FbUserSession fbUserSession = (FbUserSession) this.A00;
        ThreadKey threadKey = threadSettingsAiStudioClickHandler.A02;
        C2ON c2on = c34781eiA0U.A1T(C18O.A0g(threadKey)) ? C2ON.A0k : c34781eiA0U.A1M(fbUserSession, threadKey, true) ? C2ON.A0X : C2ON.A0u;
        if (br52 == null || (l = br52.A00) == null) {
            string = null;
            if (br52 == null) {
                cne = CNE.FIRST_PARTY;
            }
            d9j.A04(cne, c2on, string);
            c22367AkTA0G = C18O.A0G();
            if (c22367AkTA0G == null) {
                Context context = threadSettingsAiStudioClickHandler.A00;
                C0X0 c0x0 = threadSettingsAiStudioClickHandler.A01;
                C24750yX.A0G(context, 0);
                if (!AbstractC31971Xk.A00(context)) {
                    z = AbstractC40721qH.A00(context);
                }
                c22367AkTA0G.A08(context, c0x0, c2on, null, true, z);
                return;
            }
            return;
        }
        string = l.toString();
        if (br52.A02) {
            cne = CNE.UGC;
        }
        d9j.A04(cne, c2on, string);
        c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G == null) {
        }
    }
}
