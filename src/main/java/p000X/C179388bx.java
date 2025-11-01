package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8bx */
/* loaded from: classes5.dex */
public final class C179388bx {
    public final C273418w A02 = C273518x.A00(66068);
    public final C273418w A01 = C273518x.A00(16759);
    public final C273418w A00 = C273318u.A00(68091);

    public final boolean A00(FbUserSession fbUserSession, Message message) {
        String str;
        ImmutableList immutableList;
        AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = ((C179398by) C1C7.A02(null, fbUserSession, 66612)).A00().A00;
        if ((automatedResponseCustomQuestionListModel != null && (immutableList = automatedResponseCustomQuestionListModel.A00) != null && immutableList.size() >= 4) || !C2A7.A0H(message)) {
            return false;
        }
        ImmutableList immutableList2 = message.A10;
        if (immutableList2 != null && !immutableList2.isEmpty()) {
            return false;
        }
        this.A01.A00.get();
        if (C2A7.A0B(fbUserSession, message) || (str = message.A0F().A00) == null || !str.endsWith("?") || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342157103730401358L)) {
            return false;
        }
        this.A00.A00.get();
        return AnonymousClass237.A00();
    }
}
