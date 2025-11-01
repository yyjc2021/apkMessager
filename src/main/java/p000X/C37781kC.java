package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.PrivacyContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.1kC */
/* loaded from: classes2.dex */
public final class C37781kC extends MailboxFeature {
    public static L7B A00 = new C62422sC(13);

    public C1070751e A00() {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("runTamClientPendingThreadCount", "direct_db_procedures");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C44875L9p(iA00, 1, this, c1070751e));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        return c1070751e;
    }

    public C1070751e A01(int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientAttachmentRangeLoadMoreBefore");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59026Tgx(iA02, i, 1, j, c1070751eA07, this), false), iA02);
        return c1070751eA07;
    }

    public C1070751e A02(long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "loadTamClientAttachmentRangeGetRangeInfo");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new S1L(c1070751eA07, this, iA02, 8, j), false), iA02);
        return c1070751eA07;
    }

    public C1070751e A03(InterfaceC113135Si interfaceC113135Si, InterfaceC114275Yq interfaceC114275Yq, MailboxCallback mailboxCallback, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, Number number8, Number number9, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, List list, int i, int i2, int i3, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA01 = AbstractC62092re.A01(mailboxCallback, c1070751eA07, "runTamClientXmaSendStandalone");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59112TiP(interfaceC113135Si, interfaceC114275Yq, c1070751eA07, this, number, number2, number3, number4, number5, number6, number7, number8, number9, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, list, iA01, i, i2, i3, j), false), iA01);
        return c1070751eA07;
    }

    public C1070751e A04(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(mailboxCallback, c1070751eA07, "runTamClientMessageDelete");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new S1L(c1070751eA07, this, iA00, 3, j), false), iA00);
        return c1070751eA07;
    }

    @NeverInline
    public C1070751e A05(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA01 = AbstractC62092re.A01(mailboxCallback, c1070751eA07, "runTamClientMessageUnsend");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new S1L(c1070751eA07, this, iA01, 2, j), false), iA01);
        return c1070751eA07;
    }

    public C1070751e A06(String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "loadTamClientQuerySavedSticker");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C44870L9j(c1070751eA07, this, str, iA02, 3), false), iA02);
        return c1070751eA07;
    }

    public C1070751e A07(String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "mCATamAttachmentManagerCreateContentTokenFromPath");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C44870L9j(c1070751eA07, this, str, iA03, 4), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A08(String str, int i, long j, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "mCATamAttachmentManagerResolveContentToken");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C35652Gxb(this, c1070751eA07, str, iA03, i, 1, j, z), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A09(String str, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientAddStickerToCollection");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C56251Rz2(c1070751eA07, this, str, iA02, 1, j), false), iA02);
        return c1070751eA07;
    }

    public C1070751e A0A(String str, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientRemoveCustomStickerFromCollection");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C56251Rz2(c1070751eA07, this, str, iA02, 2, j), false), iA02);
        return c1070751eA07;
    }

    public C1070751e A0B(byte[] bArr) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "mCATamAttachmentManagerCreateContentTokenFromData");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C56315S0j(iA03, 2, bArr, c1070751eA07, this), false), iA03);
        return c1070751eA07;
    }

    public void A0C(int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamTransportAttachmentUpdateInterventionType");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59026Tgx(iA02, i, 2, j, c1070751eA07, this), false), iA02);
    }

    public void A0D(long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("runTamClientAttachmentMarkIsOpened", "direct_db_procedures");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new S1L(c1070751e, this, iA00, 5, j));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }

    public final void A0E(InterfaceC113135Si interfaceC113135Si, InterfaceC114275Yq interfaceC114275Yq, MailboxCallback mailboxCallback, Number number, Number number2, Number number3, Number number4, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, long j) {
        A03(interfaceC113135Si, interfaceC114275Yq, mailboxCallback, null, number, number2, number3, number4, null, null, null, null, null, null, str, null, str2, str3, null, str4, null, null, null, null, null, null, null, str5, str6, null, str7, str8, null, null, null, str9, null, null, null, 0, i, 0, j);
    }

    public void A0F(InterfaceC113135Si interfaceC113135Si, MailboxCallback mailboxCallback, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, int i, int i2, int i3, int i4, long j, long j2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA01 = AbstractC62092re.A01(mailboxCallback, c1070751eA07, "runTamClientXmaReplyWithSticker");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59111TiO(interfaceC113135Si, c1070751eA07, this, number, number2, number3, number4, number5, number6, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, iA01, i, i2, i3, i4, j, j2), false), iA01);
    }

    public void A0G(InterfaceC113135Si interfaceC113135Si, MailboxCallback mailboxCallback, Number number, Number number2, Number number3, String str, String str2, String str3, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, List list12, List list13, List list14, List list15, List list16, List list17, List list18, List list19, List list20, List list21, List list22, long j, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "sendAttachmentMessage");
        c1070751eA07.D4A(mailboxCallback);
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new Gy7(interfaceC113135Si, c1070751eA07, this, number, number2, number3, str, str2, str3, list, list2, list3, list4, list5, list6, list7, list8, list9, list10, list11, list12, list13, list14, list15, list16, list17, list18, list19, list20, list21, list22, iA03, j, z), false), iA03);
    }

    public void A0H(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(mailboxCallback, c1070751eA07, "runTamClientMarkImmediateAfterSeenMessagesExpired");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new S1L(c1070751eA07, this, iA00, 4, j), false), iA00);
    }

    public void A0I(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA01 = AbstractC62092re.A01(mailboxCallback, c1070751eA07, "runTamClientThreadBannerDismiss");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new S1L(c1070751eA07, this, iA01, 7, j), false), iA01);
    }

    public void A0J(MailboxCallback mailboxCallback, long j, long j2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(mailboxCallback, c1070751eA07, "loadTamPollDetails");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59014Tgl(c1070751eA07, this, iA00, j, j2), false), iA00);
    }

    public void A0K(MailboxCallback mailboxCallback, PrivacyContext privacyContext, String str, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(mailboxCallback, c1070751eA07, "runTamClientContactUnblock");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59052ThR(c1070751eA07, privacyContext, this, str, iA00, 1, j), false), iA00);
    }

    public void A0L(MailboxCallback mailboxCallback, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i, int i2, long j, long j2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA01 = AbstractC62092re.A01(mailboxCallback, c1070751eA07, "runTamClientXmaReplyWithText");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59108TiL(c1070751eA07, this, number, number2, number3, number4, number5, number6, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, iA01, i, i2, j, j2), false), iA01);
    }

    public void A0M(MailboxCallback mailboxCallback, Number number, String str, String str2, int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(mailboxCallback, c1070751eA07, "runTamClientThreadBannerInsertLocalBanner");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59075Tho(c1070751eA07, this, number, str, str2, iA00, i, j), false), iA00);
    }

    public void A0N(MailboxCallback mailboxCallback, String str, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("runTamClientThreadSessionActivate", "direct_db_procedures");
        c1070751e.A00 = iA00;
        c1070751e.D4A(mailboxCallback);
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C56251Rz2(c1070751e, this, str, iA00, 4, j));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }

    public void A0O(MailboxCallback mailboxCallback, String str, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("runTamClientThreadSessionInsert", "direct_db_procedures");
        c1070751e.A00 = iA00;
        c1070751e.D4A(mailboxCallback);
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C56251Rz2(c1070751e, this, str, iA00, 3, j));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
    }

    public void A0P(MailboxCallback mailboxCallback, String str, long j, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(mailboxCallback, c1070751eA07, "runTamClientThreadScreenshotNotification");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59037ThC(c1070751eA07, this, str, iA00, j, z), false), iA00);
    }

    public void A0Q(Number number, String str, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientReactionSetOptimistic");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59052ThR(c1070751eA07, number, this, str, iA02, 0, j), false), iA02);
    }
}
