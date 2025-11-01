package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.mediastats.gen.MediaStats;
import com.facebook.rsys.mediastats.gen.MediaStatsListener;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.9Rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197289Rb extends C8r3 {
    public BTN A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final MediaStatsListener A04;
    public final FbUserSession A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197289Rb(FbUserSession fbUserSession, Context context) {
        super("StatsOverlayRsysPresenter");
        C18P.A1I(fbUserSession, context);
        this.A05 = fbUserSession;
        this.A01 = context;
        this.A03 = AbstractC165607oQ.A0J();
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        this.A04 = new MediaStatsListener() { // from class: X.9UG
            @Override // com.facebook.rsys.mediastats.gen.MediaStatsListener
            public void onMediaStats(ArrayList arrayList) {
                UserKey userKey;
                UserKey userKey2;
                C24750yX.A0G(arrayList, 0);
                C197289Rb c197289Rb = this.A00;
                BTN btn = c197289Rb.A00;
                if (btn == null || (userKey = (UserKey) btn.A00) == null || userKey.f3830id == null) {
                    return;
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    String str = ((MediaStats) next).userId;
                    BTN btn2 = c197289Rb.A00;
                    if (C24750yX.areEqual(str, (btn2 == null || (userKey2 = (UserKey) btn2.A00) == null) ? null : userKey2.f3830id)) {
                        arrayListA0t.add(next);
                    }
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj : arrayListA0t) {
                    if (((MediaStats) obj).channelType == 0) {
                        arrayListA0t2.add(obj);
                    }
                }
                MediaStats mediaStats = (MediaStats) AbstractC12100Xa.A0V(arrayListA0t2);
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                for (Object obj2 : arrayListA0t) {
                    if (((MediaStats) obj2).channelType == 1) {
                        arrayListA0t3.add(obj2);
                    }
                }
                C273418w.A0E(c197289Rb.A03).execute(new RunnableC21666AVm(c197289Rb, mediaStats, (MediaStats) AbstractC12100Xa.A0V(arrayListA0t3)));
            }
        };
    }
}
