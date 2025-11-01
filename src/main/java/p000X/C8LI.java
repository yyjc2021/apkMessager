package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8LI */
/* loaded from: classes5.dex */
public final class C8LI {
    public C53062Yh A00;
    public InterfaceC78183kB A01;
    public InterfaceC78183kB A02;
    public boolean A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final AbstractC191298zS A08;
    public final C4H8 A09;
    public final Set A0A;

    public C8LI(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 65714);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 66479);
        this.A0A = new CopyOnWriteArraySet();
        this.A08 = new C191408zd(this, 13);
        this.A09 = new C187788sY(this, 8);
    }

    private final void A00() {
        Set set = this.A0A;
        if (set.isEmpty() && this.A03) {
            ((C49W) this.A06.A00.get()).CpX(this.A08);
            ((InterfaceC89804Gu) this.A05.A00.get()).Coy(this.A09);
            this.A03 = false;
        } else {
            if (set.isEmpty() || this.A03) {
                return;
            }
            ((C49W) this.A06.A00.get()).A7U(this.A08);
            ((InterfaceC89804Gu) this.A05.A00.get()).A6Q(this.A09);
            this.A03 = true;
            A01(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A01(C8LI c8li) {
        C5TN c5tn;
        C51332Ox c51332OxA00;
        C51332Ox c51332OxA002;
        FbUserSession fbUserSession = c8li.A04;
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 65584);
        C0M4 c0m4 = c8li.A06.A00;
        ThreadSummary threadSummary = ((C40531pn) ((C49W) c0m4.get())).A06;
        C0M4 c0m42 = c8li.A05.A00;
        ImmutableList immutableListAdI = ((C4FH) c0m42.get()).AdI();
        if (((C40531pn) ((C49W) c0m4.get())).A0N || threadSummary == null) {
            c5tn = null;
            if (!immutableListAdI.isEmpty()) {
                ImmutableList.Builder builder = new ImmutableList.Builder();
                if (immutableListAdI.size() == 1) {
                    String str = ((C8MC) immutableListAdI.get(0)).A09;
                    if (str != null && str.length() != 0) {
                        builder.add((Object) str);
                    }
                } else {
                    C4GG it = immutableListAdI.iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        String str2 = ((C8MC) it.next()).A08;
                        if (str2 != null && str2.length() != 0) {
                            builder.add((Object) str2);
                        }
                    }
                }
                ImmutableList immutableListBuild = builder.build();
                if (!immutableListBuild.isEmpty()) {
                    c29931Lm.get();
                    c5tn = threadSummary != null ? new C5TN(null, immutableListBuild, threadSummary.A1s, -1L) : new C5TN(null, immutableListBuild, null, -1L);
                }
            }
        } else {
            c5tn = ((C5TM) c29931Lm.get()).A04(threadSummary);
        }
        boolean z = !C24750yX.areEqual(c5tn, c8li.A00);
        c8li.A00 = c5tn;
        C29931Lm c29931Lm2 = new C29931Lm(fbUserSession, 16670);
        ThreadSummary threadSummary2 = ((C40531pn) ((C49W) c0m4.get())).A06;
        ImmutableList immutableListAdI2 = ((C4FH) c0m42.get()).AdI();
        if (!((C40531pn) ((C49W) c0m4.get())).A0N && threadSummary2 != null) {
            c51332OxA00 = ((C36571hz) c29931Lm2.get()).A0J(threadSummary2, true);
            c51332OxA002 = ((C36571hz) c29931Lm2.get()).A0J(threadSummary2, false);
        } else if (immutableListAdI2.isEmpty()) {
            c51332OxA00 = null;
            c51332OxA002 = null;
        } else {
            ImmutableList.Builder builder2 = new ImmutableList.Builder();
            C4GG it2 = immutableListAdI2.iterator();
            C24750yX.A0C(it2);
            while (it2.hasNext()) {
                builder2.add((Object) new UserKey(EnumC27841Bf.FACEBOOK, ((C8MC) it2.next()).A03.A03));
            }
            C36571hz c36571hz = (C36571hz) c29931Lm2.get();
            ImmutableList immutableListBuild2 = builder2.build();
            C51162Od c51162Od = new C51162Od();
            c51162Od.A03 = (C51182Of) c36571hz.A0A.get();
            c51162Od.A07 = immutableListBuild2;
            EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
            c51162Od.A01(enumC51172Oe);
            c51332OxA00 = c51162Od.A00();
            C36571hz c36571hz2 = (C36571hz) c29931Lm2.get();
            ImmutableList immutableListBuild3 = builder2.build();
            C51162Od c51162Od2 = new C51162Od();
            c51162Od2.A03 = (C51182Of) c36571hz2.A0A.get();
            c51162Od2.A07 = C36571hz.A08(immutableListBuild3);
            c51162Od2.A01(enumC51172Oe);
            c51332OxA002 = c51162Od2.A00();
        }
        boolean z2 = (C24750yX.areEqual(c8li.A01, c51332OxA00) && C24750yX.areEqual(c8li.A02, c51332OxA002)) ? false : true;
        c8li.A01 = c51332OxA00;
        c8li.A02 = c51332OxA002;
        if (z || z2) {
            Iterator it3 = c8li.A0A.iterator();
            while (it3.hasNext()) {
                ((InterfaceC21970AdT) it3.next()).CZf();
            }
        }
    }

    public void A02(InterfaceC21970AdT interfaceC21970AdT) {
        C24750yX.A0G(interfaceC21970AdT, 0);
        this.A0A.add(interfaceC21970AdT);
        A00();
    }

    public void A03(InterfaceC21970AdT interfaceC21970AdT) {
        C24750yX.A0G(interfaceC21970AdT, 0);
        this.A0A.remove(interfaceC21970AdT);
        A00();
    }

    public boolean A04() {
        C0M4 c0m4 = this.A06.A00;
        ThreadSummary threadSummary = AbstractC165627oS.A0u(c0m4).A06;
        return threadSummary != null ? threadSummary.A29 : (AbstractC165627oS.A0j(this.A07).A03 || ((C4FH) C273418w.A0D(this.A05)).AdI().size() != 1 || AbstractC165627oS.A0u(c0m4).A03 == 0 || AbstractC165627oS.A0u(c0m4).A0L) ? false : true;
    }
}
