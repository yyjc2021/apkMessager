package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.GrQ */
/* loaded from: classes7.dex */
public final class C35401GrQ implements HR5 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C35341GqN A01;
    public final /* synthetic */ C33759FvD A02;
    public final /* synthetic */ EEv A03;

    public C35401GrQ(C35341GqN c35341GqN, C33759FvD c33759FvD, EEv eEv, int i) {
        this.A01 = c35341GqN;
        this.A03 = eEv;
        this.A00 = i;
        this.A02 = c33759FvD;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKi(PlatformSearchUserData platformSearchUserData, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKk(ThreadSummary threadSummary, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKl(G3O g3o, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKm(C31757Es4 c31757Es4, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKq(MessageSearchMessageModel messageSearchMessageModel, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKs(MessageSearchThreadModel messageSearchThreadModel, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKx(User user, Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        C24750yX.A0G(user, 0);
        C35341GqN c35341GqN = this.A01;
        InterfaceC36423HSd interfaceC36423HSd = this.A03.A00;
        C24750yX.A0B(interfaceC36423HSd);
        int i = this.A00;
        C33759FvD c33759FvD = this.A02;
        C30417EMf c30417EMf = c35341GqN.A03;
        FN5 fn5 = c35341GqN.A01;
        C35387GrB c35387GrB = new C35387GrB(c35341GqN, c33759FvD, interfaceC36423HSd, c30246EEu, i);
        C35378Gqz c35378Gqz = new C35378Gqz();
        Integer num = C0RG.A00;
        C18O.A1M(c30417EMf, 1, fn5);
        C24750yX.A0G(num, 11);
        C1083656w c1083656wA00 = new EMD(fn5, c35378Gqz, c35387GrB, c30417EMf, null, user, num, null, true, false, true, false).A00();
        if (c1083656wA00 == null) {
            return null;
        }
        DRJ drj = new DRJ(i, 0, c30246EEu, interfaceC36423HSd, c35341GqN, c33759FvD);
        Gv9 gv9 = new Gv9(c35341GqN, c33759FvD, interfaceC36423HSd, c30246EEu, i);
        c1083656wA00.A04 = drj;
        c1083656wA00.A05 = gv9;
        AnonymousClass575 anonymousClass575A0K = ECI.A0K(AbstractC22353AkE.A0W(c1083656wA00), drj);
        String strA1H = ECF.A1H(user);
        C1088159c c1088159c = new C1088159c();
        c1088159c.A00 = anonymousClass575A0K;
        c1088159c.A01 = null;
        c1088159c.A02 = strA1H;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1088159c;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DL7(C32731FaG c32731FaG) {
        return null;
    }
}
