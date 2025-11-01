package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.PriorityQueue;

/* renamed from: X.Jr6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41885Jr6 {
    public static final CallerContext A07 = CallerContext.A0B(C41885Jr6.class.getName());
    public J5T A00;
    public C40289J8k A01;
    public boolean A02;
    public final C273418w A05 = C273318u.A00(65552);
    public final C273418w A03 = C273518x.A00(65725);
    public final C273418w A04 = C273318u.A00(147607);
    public final PriorityQueue A06 = new PriorityQueue(10, new C43198Kag());

    public static final void A00(C41885Jr6 c41885Jr6, FbUserSession fbUserSession) {
        if (c41885Jr6.A02) {
            return;
        }
        PriorityQueue priorityQueue = c41885Jr6.A06;
        if (priorityQueue.isEmpty()) {
            return;
        }
        Object objPoll = priorityQueue.poll();
        C24750yX.A0C(objPoll);
        J5T j5t = (J5T) objPoll;
        C0M4 c0m4 = c41885Jr6.A03.A00;
        if (((C1GO) c0m4.get()).A0C() != null) {
            C273418w.A0G(c41885Jr6.A04);
            String str = j5t.A04;
            boolean zA0V = C24750yX.A0V(fbUserSession, str);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "fb4a_stories_surfaces_error_handler");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str);
                c62112rgA0A.A7f(AbstractC50862Ofx.A00(296), "STORY_INSTANT_FEEDBACK");
                c62112rgA0A.A0E("action");
                c62112rgA0A.Beo();
            }
            c41885Jr6.A02 = zA0V;
            Activity activityA0C = ((C1GO) c0m4.get()).A0C();
            C24750yX.A0F(activityA0C);
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(activityA0C);
            c41885Jr6.A00 = j5t;
            I10 i10A0q = AbstractC40385JCc.A00(c41681s6A0L).A0q(j5t.A00);
            i10A0q.A06 = j5t.A03;
            i10A0q.A03 = null;
            Integer num = C0RG.A00;
            C41693Jlu c41693JluA00 = AbstractC40386JCd.A00(c41681s6A0L);
            c41693JluA00.A00 = i10A0q;
            c41693JluA00.A01 = new K7N(c41885Jr6, j5t, fbUserSession);
            c41693JluA00.A03 = num;
            C40289J8k c40289J8kA01 = c41693JluA00.A01(A07);
            c41885Jr6.A01 = c40289J8kA01;
            C24750yX.A0F(c40289J8kA01);
            c40289J8kA01.A01();
        }
    }

    public final void A01(J5T j5t) {
        this.A06.offer(j5t);
        FbUserSession fbUserSession = C19p.A07;
        A00(this, C273418w.A04(this.A05));
    }
}
