package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mci.PrivacyContext;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.86h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1730886h implements InterfaceC22052Aeo {
    public final FbUserSession A00;
    public final C273418w A01;
    public final InterfaceC22134AgK A02;
    public final C61Y A03;

    public C1730886h(FbUserSession fbUserSession, InterfaceC22134AgK interfaceC22134AgK, C61Y c61y) {
        C24750yX.A0G(interfaceC22134AgK, 2);
        C24750yX.A0G(c61y, 3);
        this.A00 = fbUserSession;
        this.A02 = interfaceC22134AgK;
        this.A03 = c61y;
        this.A01 = C273518x.A00(68574);
    }

    @Override // p000X.InterfaceC22052Aeo
    public void Bv4(InterfaceC164647mX interfaceC164647mX, List list) {
        C18P.A1I(interfaceC164647mX, list);
        C1297669b c1297669b = C1297669b.A00;
        InterfaceC118405he interfaceC118405heB09 = interfaceC164647mX.B09(c1297669b);
        if (interfaceC118405heB09 == null) {
            throw C18N.A0j();
        }
        Integer num = ((C130816Dl) interfaceC118405heB09).A00;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            if (!list.isEmpty()) {
                if (AbstractC171267z2.A00.compare(interfaceC164647mX, ((C131016Ek) ((InterfaceC21908AcS) AbstractC12100Xa.A0W(list))).A00) >= 0) {
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                    this.A03.A00(new C6CW(num2, abstractC187088rA.A08, abstractC187088rA.A0A, false));
                    return;
                }
            }
            C61Y c61y = this.A03;
            AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX;
            String str = abstractC187088rA2.A08;
            c61y.A00(new C6CW(num2, str, abstractC187088rA2.A0A, false));
            this.A02.DHY(str);
            return;
        }
        InterfaceC118405he interfaceC118405heB092 = interfaceC164647mX.B09(c1297669b);
        if (interfaceC118405heB092 == null) {
            throw C18N.A0j();
        }
        Long lA0g = AbstractC18180ln.A0g(((C130816Dl) interfaceC118405heB092).A01);
        if (lA0g != null) {
            long jLongValue = lA0g.longValue();
            C37781kC c37781kC = (C37781kC) AbstractC29061Hl.A06(this.A00, 65700);
            PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(this.A01)).A00("195771409088126");
            C21269AEy c21269AEy = new C21269AEy();
            c21269AEy.A00 = interfaceC164647mX;
            c21269AEy.A01 = AbstractC93734aB.A1C(this);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
            C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
            int iA00 = AbstractC1070851f.A00("loadMessageReplySourceVicinity", "mca");
            c1070751e.A00 = iA00;
            c1070751e.D4A(c21269AEy);
            C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new C56267RzJ(c1070751e, privacyContextA00, c37781kC, iA00, 3, jLongValue), false), iA00);
        }
    }
}
