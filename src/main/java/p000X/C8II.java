package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8II */
/* loaded from: classes5.dex */
public final class C8II {
    public int A00;
    public int A01;
    public CM9 A02;
    public BOE A03;
    public InterfaceC21966AdP A04;
    public C4H8 A05;
    public ImmutableSet A06;
    public Integer A07;
    public String A08;
    public List A09;
    public boolean A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final Set A0I;
    public final Stack A0J;
    public final FbUserSession A0K;

    public C8II(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0K = fbUserSession;
        this.A0I = new CopyOnWriteArraySet();
        this.A0J = new Stack();
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        C24750yX.A0C(regularImmutableSet);
        this.A06 = regularImmutableSet;
        this.A0F = AbstractC29061Hl.A02(fbUserSession, 68166);
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 68165);
        this.A0G = AbstractC29061Hl.A02(fbUserSession, 65714);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 67469);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 67894);
        this.A0H = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A0C = C273518x.A00(16424);
        this.A05 = new C4H8() { // from class: X.8IJ
            @Override // p000X.C4H8
            public void CJD() {
                C8II.A00(this.A00);
            }

            @Override // p000X.C4H8
            public void CJE() {
            }

            @Override // p000X.C4H8
            public void CJG() {
            }
        };
        this.A04 = new InterfaceC21966AdP() { // from class: X.8IK
            @Override // p000X.InterfaceC21966AdP
            public final void CWM(C21312AGs c21312AGs) {
                C8II c8ii = this.A00;
                List list = c21312AGs.eligibleParticipants;
                ImmutableSet immutableSetA08 = list != null ? ImmutableSet.A08(list) : RegularImmutableSet.A05;
                boolean zAreEqual = C24750yX.areEqual(immutableSetA08, c8ii.A06);
                c8ii.A06 = immutableSetA08;
                if (zAreEqual) {
                    return;
                }
                C8II.A00(c8ii);
                if (((C8IE) C273418w.A0D(c8ii.A0D)).A0I) {
                    C273418w.A07(c8ii.A0C).A06(new RunnableC21522APy(c8ii));
                }
            }
        };
    }

    public static final void A00(C8II c8ii) {
        ArrayList arrayList = new ArrayList();
        C4GG it = ((C4FH) c8ii.A0G.A00.get()).AdH().iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            C8MC c8mc = (C8MC) it.next();
            if (C8MF.A03(c8mc) && !c8ii.A06.contains(c8mc.A03.A03)) {
                arrayList.add(c8mc);
            }
        }
        c8ii.A09 = arrayList;
        Iterator it2 = c8ii.A0I.iterator();
        while (it2.hasNext()) {
            C197359Ri c197359Ri = ((C208719vt) it2.next()).A00;
            C197359Ri.A00(c197359Ri.A01, c197359Ri);
        }
    }

    @NeverInline
    public CLC A01() {
        Stack stack = this.A0J;
        if (stack.isEmpty() || stack.peek() == null) {
            return CLC.A04;
        }
        Object objPeek = stack.peek();
        C24750yX.A0C(objPeek);
        return (CLC) objPeek;
    }

    public void A02() {
        Stack stack = this.A0J;
        if (stack.isEmpty()) {
            return;
        }
        stack.pop();
        Iterator it = this.A0I.iterator();
        while (it.hasNext()) {
            C197359Ri c197359Ri = ((C208719vt) it.next()).A00;
            FbUserSession fbUserSession = c197359Ri.A01;
            C197359Ri.A00(fbUserSession, c197359Ri);
            ((InterfaceC22289Aj9) AbstractC29061Hl.A04(c197359Ri.A00, fbUserSession, 68165)).DJ0();
        }
    }

    public void A03(CM9 cm9, BOE boe, Integer num, String str, int i, int i2) {
        BOE boe2;
        if (boe != null) {
            int size = this.A06.size();
            if (!((C22709Aq9) AbstractC29061Hl.A06(this.A0K, 69040)).A03(boe)) {
                C0M4 c0m4 = this.A0D.A00;
                if (!C18N.A1X(C1CO.A09(c0m4), 36313544762400054L) && C18N.A1X(C1CO.A09(c0m4), 36313544763252025L) && !AbstractC165637oT.A0m(this.A0H).A0N && size >= i && ((boe2 = AbstractC165627oS.A0g(this.A0E).A00) == null || boe2.A0m() == null)) {
                    A04(boe);
                    return;
                }
            }
            Iterator it = this.A0I.iterator();
            while (it.hasNext()) {
                C197359Ri c197359Ri = ((C208719vt) it.next()).A00;
                C8II c8ii = (C8II) AbstractC29061Hl.A04(c197359Ri.A00, c197359Ri.A01, 65974);
                c8ii.A03 = boe;
                c8ii.A00 = i2;
                c8ii.A01 = i;
                c8ii.A02 = cm9;
                c8ii.A07 = num;
                c8ii.A08 = str;
                c8ii.A05(CLC.A05);
            }
        }
    }

    public void A04(BOE boe) {
        String strA0l;
        for (C208719vt c208719vt : this.A0I) {
            if (boe == null) {
                throw AnonymousClass001.A0O();
            }
            if (boe.A0m() != null && (strA0l = boe.A0l()) != null && strA0l.length() != 0) {
                C197359Ri c197359Ri = c208719vt.A00;
                if (!c197359Ri.A0D.get()) {
                    String strA0m = boe.A0m();
                    if (strA0m == null) {
                        ((C22539AnJ) C273418w.A0D(c197359Ri.A03)).A02(CO6.A0D, c197359Ri.A01).A01();
                    } else {
                        FbUserSession fbUserSession = c197359Ri.A01;
                        ((C8QA) AbstractC29061Hl.A04(c197359Ri.A00, fbUserSession, 67469)).A07 = true;
                        C197359Ri.A00(fbUserSession, c197359Ri);
                        FbUserSession fbUserSession2 = c197359Ri.A01;
                        if (((C8Q7) AbstractC29061Hl.A04(c197359Ri.A00, fbUserSession2, 66476)).A00) {
                            ((CowatchPlayerApi) C273418w.A0D(c197359Ri.A04)).endSession("coplay", "coplay_amd");
                        }
                        if (C8JG.A03(((AbstractC191338zW) c197359Ri).A00)) {
                            ((C8GT) AbstractC29061Hl.A04(c197359Ri.A00, fbUserSession2, 66079)).A04(((AbstractC191338zW) c197359Ri).A01, C0RG.A0Y);
                        }
                        ((C22709Aq9) AbstractC29061Hl.A06(fbUserSession2, 69040)).A02(boe, new C21175ABf(c197359Ri, strA0m));
                    }
                }
            }
        }
    }

    public void A05(CLC clc) {
        this.A0J.push(clc);
        Iterator it = this.A0I.iterator();
        while (it.hasNext()) {
            C197359Ri c197359Ri = ((C208719vt) it.next()).A00;
            FbUserSession fbUserSession = c197359Ri.A01;
            C197359Ri.A00(fbUserSession, c197359Ri);
            ((InterfaceC22289Aj9) AbstractC29061Hl.A04(c197359Ri.A00, fbUserSession, 68165)).DJ0();
        }
    }
}
