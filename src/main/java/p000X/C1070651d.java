package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.51d */
/* loaded from: classes4.dex */
public final class C1070651d extends MailboxFeature {
    public static L7B A00 = new C30204ECx(4);

    public C1070751e A00(MailboxCallback mailboxCallback, Object obj, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "loadSdkQuerySearchAndroidMessengerBcf");
        if (mailboxCallback != null) {
            c1070751eA07.D4A(mailboxCallback);
        }
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59081Thu(c1070751eA07, this, obj, str, iA02, z, z2, z3, z4), false), iA02);
        return c1070751eA07;
    }

    public C1070751e A01(MailboxCallback mailboxCallback, Object obj, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "loadSdkQuerySearchAndroidMessengerOmnipicker");
        if (mailboxCallback != null) {
            c1070751eA07.D4A(mailboxCallback);
        }
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59096Ti9(c1070751eA07, this, obj, str, iA02, z, z2, z3, z4, z5, z6, z7, z8), false), iA02);
        return c1070751eA07;
    }

    public C1070751e A02(PrivacyContext privacyContext, Number number, String str, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "loadMessageSearchResults");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59058ThX(c1070751eA07, privacyContext, this, number, str, iA02, i), false), iA02);
        return c1070751eA07;
    }

    public C1070751e A03(PrivacyContext privacyContext, String str, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "loadFTSACTMessageSearchLoadClientMessagePk");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new GxJ(c1070751eA07, privacyContext, this, str, iA02, j), false), iA02);
        return c1070751eA07;
    }

    public C1070751e A04(Number number, String str, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "loadMessageSearchQueryStatus");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new Th9(c1070751eA07, this, number, str, iA02, i), false), iA02);
        return c1070751eA07;
    }

    public void A05() {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("clearSearchTables", "direct_db_procedures");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new EDH(iA00, 5, this, c1070751e));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }

    public void A06(int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runUpdatePymkFriendStatus");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new S1U(iA02, i, 1, j, this, c1070751eA07), false), iA02);
    }

    public void A07(long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runDeleteUserFromPymk");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59008Tgf(iA02, 0, j, c1070751eA07, this), false), iA02);
    }

    public void A08(MailboxCallback mailboxCallback, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(mailboxCallback, c1070751eA07, "loadQueryStateRankScores");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C30238EEl(c1070751eA07, this, iA00, i, 0), false), iA00);
    }

    public void A09(MailboxCallback mailboxCallback, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("loadSearchNullstatePymk", "direct_db_procedures");
        c1070751e.A00 = iA00;
        c1070751e.D4A(mailboxCallback);
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C30238EEl(c1070751e, this, iA00, i, 1));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }

    public void A0A(MailboxCallback mailboxCallback, PrivacyContext privacyContext, Number number, String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(mailboxCallback, c1070751eA07, "loadLoadStatusForQuery");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new EGC(c1070751eA07, privacyContext, this, number, str, iA00, 1), false), iA00);
    }

    public void A0B(MailboxCallback mailboxCallback, PrivacyContext privacyContext, Number number, String str, String str2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(mailboxCallback, c1070751eA07, "loadLoadStatusForFilteredQuery");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59057ThW(c1070751eA07, privacyContext, this, number, str, str2, iA00), false), iA00);
    }
}
