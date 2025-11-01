package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionDetailsModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GCh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34204GCh {
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ AutomatedResponseCustomQuestionDetailsModel A01;
    public final /* synthetic */ F4J A02;
    public final /* synthetic */ ImmutableList A03;

    public C34204GCh(C41681s6 c41681s6, AutomatedResponseCustomQuestionDetailsModel automatedResponseCustomQuestionDetailsModel, F4J f4j, ImmutableList immutableList) {
        this.A02 = f4j;
        this.A01 = automatedResponseCustomQuestionDetailsModel;
        this.A03 = immutableList;
        this.A00 = c41681s6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A00(int i) {
        ImmutableList immutableList;
        AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel;
        F4J f4j = this.A02;
        GE2 ge2 = f4j.A01;
        if (ge2 == null) {
            C24750yX.A0O("faqLogger");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = ge2.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1650));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business_inbox_faq");
            C62112rg.A03(new C30533ERm(), c62112rgA0A, fbUserSession);
        }
        AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = this.A01.A00;
        if (automatedResponseCustomQuestionListModel == null || (immutableList = automatedResponseCustomQuestionListModel.A00) == null || (automatedResponseCustomQuestionModel = (AutomatedResponseCustomQuestionModel) immutableList.get(i)) == null) {
            return;
        }
        f4j.A1e(automatedResponseCustomQuestionModel, "edit");
    }

    public void A01(int i) {
        ImmutableList immutableList;
        F4J f4j = this.A02;
        GE2 ge2 = f4j.A01;
        if (ge2 == null) {
            C24750yX.A0O("faqLogger");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = ge2.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1653));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business_inbox_faq");
            C62112rg.A03(new C30536ERp(), c62112rgA0A, fbUserSession);
        }
        String str = (String) AbstractC12100Xa.A0a(this.A03, i);
        if (str == null) {
            str = "";
        }
        AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = this.A01.A00;
        f4j.A1e(AbstractC33211Fln.A00(str, (automatedResponseCustomQuestionListModel == null || (immutableList = automatedResponseCustomQuestionListModel.A00) == null) ? 0 : immutableList.size()), "add");
    }
}
