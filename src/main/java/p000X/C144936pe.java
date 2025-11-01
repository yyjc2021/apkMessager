package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6pe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144936pe implements InterfaceC164017lR {
    public FbUserSession A00;
    public C273418w A01;
    public ThreadKey A02;

    @Override // p000X.InterfaceC164017lR
    public void BeO(long j) {
        C37781kC c37781kC = (C37781kC) C273418w.A0D(this.A01);
        long j2 = this.A02.A01;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37781kC, 0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientMessageRangeLoadMoreAfter");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new S0L(c1070751eA07, c37781kC, iA02, 1, j2, j), false), iA02);
    }

    @Override // p000X.InterfaceC164017lR
    public void BeP(long j) {
        C37781kC c37781kC = (C37781kC) C273418w.A0D(this.A01);
        long j2 = this.A02.A01;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37781kC, 0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientMessageRangeLoadMoreBefore");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new S0L(c1070751eA07, c37781kC, iA02, 0, j2, j), false), iA02);
    }
}
