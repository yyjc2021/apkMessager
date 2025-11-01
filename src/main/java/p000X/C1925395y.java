package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;

/* renamed from: X.95y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1925395y implements InterfaceC55676Rmd {

    /* renamed from: $t */
    public final int f648$t;
    public final Object A00;

    public C1925395y(Object obj, int i) {
        this.f648$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC55676Rmd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CKa(Integer num) {
        InterfaceC22241AiL interfaceC22241AiL;
        C1923995e c1923995e;
        if (this.f648$t != 0) {
            C24750yX.A0G(num, 0);
            switch (num.intValue()) {
                case 0:
                    C199429ba c199429ba = ((C207869ti) this.A00).A04.A00.A01;
                    if (c199429ba != null) {
                        Iterator it = c199429ba.A00.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC22247AiR) it.next()).CKo();
                        }
                        return;
                    }
                    break;
                case 1:
                case 2:
                case 7:
                case 8:
                case 9:
                case 10:
                default:
                    return;
                case 3:
                    C207869ti c207869ti = (C207869ti) this.A00;
                    C207869ti.A00(c207869ti);
                    c207869ti.A04.A00();
                    return;
                case 4:
                    C207869ti.A00((C207869ti) this.A00);
                    return;
                case 5:
                    C199429ba c199429ba2 = ((C207869ti) this.A00).A04.A00.A01;
                    if (c199429ba2 != null) {
                        Iterator it2 = c199429ba2.A00.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC22247AiR) it2.next()).CKe();
                        }
                        return;
                    }
                    break;
                case 6:
                    C199429ba c199429ba3 = ((C207869ti) this.A00).A04.A00.A01;
                    if (c199429ba3 != null) {
                        Iterator it3 = c199429ba3.A00.iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC22247AiR) it3.next()).CKj();
                        }
                        return;
                    }
                    break;
                case 11:
                    C199429ba c199429ba4 = ((C207869ti) this.A00).A04.A00.A01;
                    if (c199429ba4 != null) {
                        Iterator it4 = c199429ba4.A00.iterator();
                        while (it4.hasNext()) {
                            ((InterfaceC22247AiR) it4.next()).CKh();
                        }
                        return;
                    }
                    break;
            }
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        C24750yX.A0G(num, 0);
        C1924195i c1924195i = (C1924195i) this.A00;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c1924195i.getContext());
        switch (num.intValue()) {
            case 0:
                C1923995e c1923995e2 = c1924195i.A07;
                interfaceC22241AiL = c1923995e2 != null ? c1923995e2.A04 : null;
                C24750yX.A0F(interfaceC22241AiL);
                interfaceC22241AiL.CKo();
                c1923995e = c1924195i.A07;
                if (c1923995e != null && num == C0RG.A0u) {
                    c1923995e.A04.CKj();
                }
                C1924195i.A08(c1924195i);
                if (C18N.A1X((InterfaceC88924Cq) c1924195i.A0F.get(), 36318544102832061L)) {
                    return;
                }
                C1924195i.A09(c1924195i);
                return;
            case 1:
            case 2:
            case 3:
                C1923995e c1923995e3 = c1924195i.A07;
                interfaceC22241AiL = c1923995e3 != null ? c1923995e3.A04 : null;
                C24750yX.A0F(interfaceC22241AiL);
                interfaceC22241AiL.CKV();
                if (num == C0RG.A0N) {
                    C1924195i.A03(fbUserSessionA0G, c1924195i);
                }
                C1924195i.A06(c1924195i);
                return;
            case 4:
                c1924195i.A0D();
                return;
            case 5:
                C1923995e c1923995e4 = c1924195i.A07;
                interfaceC22241AiL = c1923995e4 != null ? c1923995e4.A04 : null;
                C24750yX.A0F(interfaceC22241AiL);
                interfaceC22241AiL.CKe();
                C1924195i.A08(c1924195i);
                C1924195i.A03(fbUserSessionA0G, c1924195i);
                return;
            case 6:
                c1923995e = c1924195i.A07;
                if (c1923995e != null) {
                    c1923995e.A04.CKj();
                    break;
                }
                C1924195i.A08(c1924195i);
                if (C18N.A1X((InterfaceC88924Cq) c1924195i.A0F.get(), 36318544102832061L)) {
                }
                break;
            case 7:
                C1924195i.A03(fbUserSessionA0G, c1924195i);
                return;
            default:
                return;
        }
    }
}
