package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.6Ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135996Ze {
    public long A00;
    public ThreadKey A01;
    public ThreadSummary A02;
    public String A03;
    public boolean A04;
    public long A05;
    public final FbUserSession A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C136036Zi A0B;
    public final C136016Zg A0C;
    public final C136026Zh A0D;
    public final UnopenedContentPillController A0E;
    public final C136046Zj A0F;
    public final C186188pa A0G;
    public final C41681s6 A0H;
    public final C136006Zf A0I;

    public C135996Ze(Context context, FrameLayout frameLayout, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC21983Adg interfaceC21983Adg, InterfaceC165367nq interfaceC165367nq, C6ZZ c6zz, C135956Za c135956Za, C135966Zb c135966Zb, C135976Zc c135976Zc) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(frameLayout, 3);
        C24750yX.A0G(interfaceC165367nq, 4);
        C24750yX.A0G(c0x0, 5);
        this.A06 = fbUserSession;
        this.A0H = new C41681s6(context);
        this.A0I = (C136006Zf) AbstractC272018e.A05(69166);
        C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(171);
        this.A0G = c186188pa;
        this.A0A = C273318u.A00(173);
        this.A08 = C273318u.A00(172);
        this.A09 = C273318u.A00(69167);
        this.A07 = C27791Ba.A00(context, 68367);
        this.A0C = new C136016Zg(context, frameLayout, fbUserSession, interfaceC165367nq, c6zz);
        AbstractC272018e.A0F((C4MP) this.A08.A00.get());
        try {
            C136026Zh c136026Zh = new C136026Zh(context, frameLayout, fbUserSession, c135956Za);
            AbstractC272018e.A0D();
            this.A0D = c136026Zh;
            AbstractC272018e.A0F(c186188pa);
            C136036Zi c136036Zi = new C136036Zi(context, frameLayout, fbUserSession, interfaceC165367nq, c135966Zb);
            AbstractC272018e.A0D();
            this.A0B = c136036Zi;
            AbstractC272018e.A0F((C4MP) this.A0A.A00.get());
            C136046Zj c136046Zj = new C136046Zj(context, frameLayout, fbUserSession, interfaceC165367nq, c135976Zc);
            AbstractC272018e.A0D();
            this.A0F = c136046Zj;
            this.A09.A00.get();
            this.A0E = new UnopenedContentPillController(context, fbUserSession, frameLayout, interfaceC165367nq, interfaceC21983Adg);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static final void A00(TriState triState, TriState triState2, ThreadSummary threadSummary, C135996Ze c135996Ze) {
        long jAuf;
        c135996Ze.A00 = threadSummary.A0C;
        c135996Ze.A03 = threadSummary.A1p;
        c135996Ze.A04 = true;
        if (A01(threadSummary, c135996Ze)) {
            C136016Zg c136016Zg = c135996Ze.A0C;
            long j = c135996Ze.A05;
            c136016Zg.A05 = threadSummary;
            c136016Zg.A04 = triState2;
            c136016Zg.A01 = (int) j;
            c136016Zg.A06 = AbstractC066106z.A00().toString();
            ThreadSummary threadSummary2 = c136016Zg.A05;
            if (threadSummary2 == null) {
                throw AnonymousClass001.A0O();
            }
            c136016Zg.A03 = threadSummary2.A0C;
            C134476Sv c134476Sv = (C134476Sv) c136016Zg.A0C;
            int size = c134476Sv.A0Q.size();
            while (true) {
                size--;
                if (-1 >= size) {
                    jAuf = 0;
                    break;
                }
                InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) c134476Sv.A0Q.get(size);
                if (interfaceC22329Ajq instanceof C181488gO) {
                    jAuf = ((C181488gO) interfaceC22329Ajq).Auf();
                    break;
                }
            }
            c136016Zg.A02 = jAuf;
            c136016Zg.A00 = Integer.MIN_VALUE;
            if (C136016Zg.A03(c136016Zg)) {
                C136016Zg.A02(c136016Zg);
            }
            ((C35301fk) AbstractC29061Hl.A06(c136016Zg.A0A, 68397)).A00(c136016Zg.A0D);
        }
        C136026Zh c136026Zh = c135996Ze.A0D;
        if (c136026Zh != null) {
            c136026Zh.A00 = threadSummary;
            if (ThreadKey.A0k(threadSummary.A0i)) {
                C136026Zh.A00(c136026Zh);
            }
            ((C35301fk) AbstractC29061Hl.A06(c136026Zh.A04, 68397)).A00(c136026Zh.A06);
        }
        C136036Zi c136036Zi = c135996Ze.A0B;
        c136036Zi.A05 = threadSummary;
        c136036Zi.A01 = triState2;
        c136036Zi.A02 = triState;
        ((C35301fk) AbstractC29061Hl.A06(c136036Zi.A0C, 68397)).A00(c136036Zi.A0F);
        C136046Zj c136046Zj = c135996Ze.A0F;
        c136046Zj.A01 = threadSummary;
        ((C35301fk) AbstractC29061Hl.A06(c136046Zj.A06, 68397)).A00(c136046Zj.A09);
        C136046Zj.A01(c136046Zj);
        UnopenedContentPillController unopenedContentPillController = c135996Ze.A0E;
        if (unopenedContentPillController != null) {
            unopenedContentPillController.onThreadOpened(threadSummary, triState, triState2, c135996Ze.A05);
        }
    }

    public static final boolean A01(ThreadSummary threadSummary, C135996Ze c135996Ze) {
        ThreadKey threadKey;
        if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !ThreadKey.A0q(threadKey)) {
            return true;
        }
        User userA00 = ((C48332Ba) AbstractC29061Hl.A06(c135996Ze.A06, 65744)).A00(new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(threadKey.A02)));
        return userA00 == null || !userA00.A2B;
    }

    public final void A02(TriState triState, TriState triState2, ThreadKey threadKey, long j) {
        C24750yX.A0G(threadKey, 0);
        if (this.A01 == null) {
            this.A01 = threadKey;
            this.A05 = j;
            ThreadSummary threadSummary = this.A02;
            if (threadSummary == null || !threadKey.equals(threadSummary.A0i) || this.A04) {
                return;
            }
            ThreadSummary threadSummary2 = this.A02;
            if (threadSummary2 == null) {
                throw AnonymousClass001.A0P("ThreadSummary is null after `isThreadLoaded()");
            }
            A00(triState, triState2, threadSummary2, this);
        }
    }
}
