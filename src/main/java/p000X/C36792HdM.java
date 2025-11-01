package p000X;

/* renamed from: X.HdM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36792HdM implements U8N {
    public final /* synthetic */ C1279360w A00;

    public C36792HdM(C1279360w c1279360w) {
        this.A00 = c1279360w;
    }

    @Override // p000X.U8N
    public /* bridge */ /* synthetic */ Object DFj(Object obj) {
        Object obj2;
        HT4 ht4A0J;
        C36798HdS c36798HdS;
        C36799HdT c36799HdTA0w;
        C36800HdU c36800HdUA0w;
        C36801HdV c36801HdVA0w;
        C36802HdW c36802HdWA0w;
        String strA0t;
        Throwable th;
        ENZ enz = (ENZ) obj;
        C24750yX.A0G(enz, 1);
        if (enz.A01() && (th = enz.A05) != null) {
            return new C37005Hgu(AbstractC36794HdO.A00(enz), th);
        }
        if (((C112265Nr) enz).A02 != 2 || (obj2 = ((C112265Nr) enz).A04) == null) {
            return C36976HgQ.A00;
        }
        C104284ub c104284ub = (C104284ub) AbstractC272018e.A05(49419);
        String str = null;
        HT4 ht4 = (HT4) obj2;
        if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C58462jc.class, -105763668, -1542164683)) != null && (c36798HdS = (C36798HdS) ht4A0J.A0K(-2001937414, C36798HdS.class, 1015453512)) != null && (c36799HdTA0w = c36798HdS.A0w()) != null && (c36800HdUA0w = c36799HdTA0w.A0w()) != null && (c36801HdVA0w = c36800HdUA0w.A0w()) != null && (c36802HdWA0w = c36801HdVA0w.A0w()) != null && (strA0t = c36802HdWA0w.A0t(1502950793)) != null && strA0t.length() != 0) {
            str = strA0t;
        }
        C24750yX.A0G(c104284ub, 1);
        HYD hydA00 = AbstractC36531HXi.A00(c104284ub, str);
        if (hydA00 != null) {
            return new C36795HdP(hydA00, AbstractC36794HdO.A00(enz));
        }
        AbstractC36971HgL.A02("MSGBloksScreenDataFetchSpec", "BloksParseResult is empty");
        return C39372Int.A00;
    }
}
