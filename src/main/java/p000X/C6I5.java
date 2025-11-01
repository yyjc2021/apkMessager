package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.6I5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6I5 {
    public LithoView A00;
    public C6I3 A01;
    public PlayerOrigin A02;
    public C6J9 A03;
    public C6IC A04;
    public C39140IhC A05;
    public String A06;
    public AnonymousClass899 A07;
    public final FbUserSession A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final LinkedList A0D;
    public final Set A0E;
    public final AtomicBoolean A0F;
    public final AtomicBoolean A0G;
    public final C6I6 A0H;
    public final List A0I;

    public C6I5(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        this.A08 = fbUserSession;
        this.A01 = C6I3.A0F;
        this.A0C = C273518x.A00(66885);
        this.A09 = C27791Ba.A00(context, 68962);
        this.A0H = (C6I6) C28231Dh.A01(context, 68961);
        this.A0B = C273518x.A00(66698);
        this.A0A = C273318u.A00(147507);
        this.A0F = new AtomicBoolean(false);
        List listSingletonList = Collections.singletonList(this.A09.A00.get());
        C24750yX.A0C(listSingletonList);
        this.A0I = new ArrayList(listSingletonList);
        this.A0D = new LinkedList();
        this.A0G = new AtomicBoolean(false);
        this.A0E = new CopyOnWriteArraySet();
    }

    public static final C167227rv A00(C6I5 c6i5) {
        if (c6i5.A06 == null || c6i5.A02 == null) {
            return null;
        }
        C131276Fw c131276Fw = (C131276Fw) C273418w.A0D(c6i5.A0C);
        String str = c6i5.A06;
        PlayerOrigin playerOrigin = c6i5.A02;
        C24750yX.A0F(playerOrigin);
        return c131276Fw.A07(playerOrigin, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C88Y A01(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9, C6IC c6ic, C6I5 c6i5, Set set) {
        boolean zA1V;
        AbstractC188128tk abstractC188128tk = new AbstractC188128tk() { // from class: X.9V5
        };
        if (!c6i5.A0G.get()) {
            C51119OkP c51119OkP = (C51119OkP) C273418w.A0D(c6i5.A0B);
            if (c51119OkP.A02) {
                zA1V = c51119OkP.A01;
            } else {
                zA1V = C18N.A1V(C1DO.A09, c51119OkP.A0A, 36312423777572006L);
                c51119OkP.A01 = zA1V;
                c51119OkP.A02 = true;
            }
            if (!zA1V) {
                abstractC188128tk.A02 = true;
            }
        }
        if (set != null) {
            List list = c6i5.A0I;
            list.clear();
            list.add(C273418w.A0D(c6i5.A09));
            if (!set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (((EnumC39803IvA) it.next()).ordinal() == 2 && c6i3 != C6I3.A0B && !c6j9.A03.A1I) {
                        list.add(c6i5.A0H);
                    }
                }
            }
        }
        C273418w.A0G(c6i5.A0A);
        float f = (float) c6j9.A00;
        C88Z c88zA05 = C88Y.A05(c41681s6);
        c88zA05.A2Q(c6j9.A01);
        c88zA05.A2T(abstractC188128tk);
        c88zA05.A2S(playerOrigin);
        c88zA05.A2R(c6i3);
        c88zA05.A2U(c6j9);
        c88zA05.A2P(f);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List list2 = c6i5.A0I;
        C24750yX.A0G(list2, 0);
        C88Y c88y = c88zA05.A01;
        c88y.A0M = list2;
        c88zA05.A2V(true);
        c88y.A0G = c6ic;
        c88zA05.A2W(c6i5.A0F.get());
        return c88zA05.A2N();
    }

    public final AnonymousClass899 A02() {
        if (this.A07 == null) {
            AnonymousClass899 anonymousClass899 = new AnonymousClass899(null, (C131276Fw) C273418w.A0D(this.A0C));
            this.A07 = anonymousClass899;
            anonymousClass899.A01.set(true);
        }
        AnonymousClass899 anonymousClass8992 = this.A07;
        C24750yX.A0F(anonymousClass8992);
        return anonymousClass8992;
    }

    public final void A03(EnumC105054wK enumC105054wK, float f) {
        C6IC c6icA07;
        C167227rv c167227rvA00 = A00(this);
        if (c167227rvA00 == null || (c6icA07 = c167227rvA00.A07()) == null) {
            return;
        }
        C6IV c6iv = new C6IV();
        c6iv.A00 = f;
        c6iv.A01 = enumC105054wK;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c6icA07.A0A(c6iv);
    }
}
