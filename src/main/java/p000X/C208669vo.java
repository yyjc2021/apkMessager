package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9vo */
/* loaded from: classes5.dex */
public final class C208669vo {
    public final C273418w A00 = C273318u.A00(68091);

    public final boolean A00(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        ImmutableList immutableList;
        if (!(interfaceC164647mX instanceof C5W2)) {
            return false;
        }
        C5W2 c5w2 = (C5W2) interfaceC164647mX;
        String str = c5w2.A03;
        if (AbstractC18130li.A0Q(str) || c5w2.A0F) {
            return false;
        }
        C24750yX.A0Q(0, str, "?");
        if (!str.endsWith("?")) {
            return false;
        }
        AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = ((C179398by) C1C7.A05(fbUserSession, 66612)).A00().A00;
        if ((automatedResponseCustomQuestionListModel != null && (immutableList = automatedResponseCustomQuestionListModel.A00) != null && immutableList.size() >= 4) || !C18N.A1X(C1CO.A08(), 2342157103730401358L)) {
            return false;
        }
        C273418w.A0G(this.A00);
        return AnonymousClass237.A00();
    }
}
