package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.livelocation.plugins.core.activitybanner.LiveLocationActivityBanner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class KAY implements L0H {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ LiveLocationActivityBanner A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C60P A03;
    public final /* synthetic */ InterfaceC165037nE A04;
    public final /* synthetic */ LC1 A05;

    public KAY(Context context, LiveLocationActivityBanner liveLocationActivityBanner, ThreadKey threadKey, C60P c60p, InterfaceC165037nE interfaceC165037nE, LC1 lc1) {
        this.A05 = lc1;
        this.A00 = context;
        this.A01 = liveLocationActivityBanner;
        this.A03 = c60p;
        this.A04 = interfaceC165037nE;
        this.A02 = threadKey;
    }

    public static final ImmutableList A00(JYM jym) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(jym.A07);
        while (c4ggA0e.hasNext()) {
            JYN jyn = (JYN) c4ggA0e.next();
            C24750yX.A0F(jyn);
            if (JDJ.A00(jyn)) {
                builder.add((Object) jyn.A07);
            }
        }
        return C1C4.A01(builder);
    }

    @Override // p000X.InterfaceC44212Ksu
    public /* bridge */ /* synthetic */ void Cpr(JZ9 jz9) throws Resources.NotFoundException {
        String strA0v;
        int i;
        Object[] objArr;
        Object obj;
        Object obj2;
        int size;
        Object[] objArr2;
        int size2;
        String strA0A;
        C24750yX.A0G(jz9, 0);
        Object objA00 = JZ9.A00(jz9);
        C24750yX.A0C(objA00);
        JYM jym = (JYM) objA00;
        C24750yX.A0G(jym, 0);
        int i2 = jym.A04;
        if (i2 <= 0 && i2 != -1 && A00(jym).isEmpty()) {
            this.A05.A00();
            return;
        }
        LC1 lc1 = this.A05;
        Context context = this.A00;
        String strA0u = ECH.A0u(context, 2132024719);
        LiveLocationActivityBanner liveLocationActivityBanner = this.A01;
        C60P c60p = this.A03;
        boolean z = i2 > 0 || i2 == -1;
        Resources resources = context.getResources();
        String strA0k = AbstractC93744aC.A0k(resources, 2132024721);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(A00(jym));
        while (c4ggA0e.hasNext()) {
            String strA0h = AnonymousClass001.A0h(c4ggA0e);
            C24750yX.A0F(strA0h);
            ThreadSummary threadSummary = c60p.A02;
            if (threadSummary != null) {
                UserKey userKeyA0a = C18N.A0a(strA0h);
                FbUserSession fbUserSession = liveLocationActivityBanner.A02;
                User userA00 = ((C48332Ba) AbstractC29061Hl.A06(fbUserSession, 65744)).A00(userKeyA0a);
                if (userA00 != null) {
                    strA0A = ((C36611i3) AbstractC29061Hl.A06(fbUserSession, 16671)).A0A(threadSummary, userA00);
                } else {
                    C24750yX.A0F(userKeyA0a);
                    C4GG c4ggA0e2 = C18N.A0e(threadSummary.A1B);
                    while (c4ggA0e2.hasNext()) {
                        ThreadParticipant threadParticipant = (ThreadParticipant) c4ggA0e2.next();
                        C24750yX.A0F(threadParticipant);
                        if (C24750yX.areEqual(C2NN.A00(threadParticipant), userKeyA0a)) {
                            strA0A = C2NN.A01(threadParticipant);
                        }
                    }
                }
                if (strA0A != null && strA0A.length() != 0) {
                    builder.add((Object) strA0A);
                }
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        int size3 = immutableListA01.size();
        if (size3 != 0) {
            if (size3 != 1) {
                if (size3 != 2) {
                    if (size3 != 3) {
                        if (z) {
                            size = immutableListA01.size() + 1;
                            objArr2 = new Object[3];
                            objArr2[0] = strA0k;
                            objArr2[1] = immutableListA01.get(0);
                            size2 = immutableListA01.size() - 1;
                        } else {
                            size = immutableListA01.size();
                            objArr2 = new Object[3];
                            objArr2[0] = immutableListA01.get(0);
                            objArr2[1] = immutableListA01.get(1);
                            size2 = immutableListA01.size() - 2;
                        }
                        objArr2[2] = Integer.valueOf(size2);
                        strA0v = resources.getQuantityString(R.plurals._name_removed__res_0x7f12005d, size, objArr2);
                    } else if (z) {
                        strA0v = resources.getQuantityString(R.plurals._name_removed__res_0x7f12005d, 4, C18O.A1a(strA0k, immutableListA01.get(0), 2));
                    } else {
                        i = 2132024718;
                        objArr = new Object[3];
                        objArr[0] = immutableListA01.get(0);
                        objArr[1] = immutableListA01.get(1);
                        obj2 = immutableListA01.get(2);
                    }
                    C24750yX.A0C(strA0v);
                } else if (z) {
                    i = 2132024718;
                    objArr = new Object[3];
                    objArr[0] = strA0k;
                    objArr[1] = immutableListA01.get(0);
                    obj2 = immutableListA01.get(1);
                } else {
                    i = 2132024720;
                    objArr = new Object[2];
                    objArr[0] = immutableListA01.get(0);
                    obj = immutableListA01.get(1);
                    objArr[1] = obj;
                    strA0v = resources.getString(i, objArr);
                    C24750yX.A0C(strA0v);
                }
                objArr[2] = obj2;
                strA0v = resources.getString(i, objArr);
                C24750yX.A0C(strA0v);
            } else if (z) {
                i = 2132024720;
                objArr = new Object[2];
                objArr[0] = strA0k;
                obj = immutableListA01.get(0);
                objArr[1] = obj;
                strA0v = resources.getString(i, objArr);
                C24750yX.A0C(strA0v);
            } else {
                i = 2132024717;
                objArr = new Object[]{immutableListA01.get(0)};
                strA0v = resources.getString(i, objArr);
                C24750yX.A0C(strA0v);
            }
        } else if (z) {
            long j = i2;
            strA0v = j == -1 ? AbstractC22353AkE.A0v(context, 2132024729) : ((JVJ) C273418w.A0D(liveLocationActivityBanner.A03)).A00(TimeUnit.MINUTES.toMillis(j));
        } else {
            strA0v = "";
        }
        lc1.A01(new C6YA(new A7l(this.A02, this.A04, 6), null, null, null, null, null, null, AbstractC93724aA.A00(390), strA0v, strA0u, null, null, 0, false));
    }
}
