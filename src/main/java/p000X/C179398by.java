package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionDetailsModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseSuggestedQuestionListModel;

/* renamed from: X.8by */
/* loaded from: classes5.dex */
public final class C179398by {
    public final FbUserSession A00;
    public final C273418w A01;

    public C179398by(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 100673);
    }

    public AutomatedResponseCustomQuestionDetailsModel A00() {
        return ((C179408bz) this.A01.A00.get()).A02();
    }

    public AutomatedResponseSuggestedQuestionListModel A01() {
        StringBuilder sbA0k;
        String str;
        C179408bz c179408bz = (C179408bz) C273418w.A0D(this.A01);
        C179408bz.A00(c179408bz);
        try {
            String strA0q = AbstractC93754aD.A0q(C179408bz.A00(c179408bz), c179408bz.A05);
            if (strA0q.length() > 0) {
                return (AutomatedResponseSuggestedQuestionListModel) ((C4n5) C273418w.A0D(c179408bz.A02)).A02(strA0q, AutomatedResponseSuggestedQuestionListModel.class);
            }
        } catch (AWP e) {
            e = e;
            sbA0k = AnonymousClass001.A0k();
            str = "Failed to deserialize faq suggested question: ";
            C18960nH.A0E("BusinessInboxFAQDetailsCacheHandler", AnonymousClass001.A0Z(e, str, sbA0k));
            return null;
        } catch (ClassCastException e2) {
            e = e2;
            sbA0k = AnonymousClass001.A0k();
            str = "Failed to deserialize faq faq suggested question: ";
            C18960nH.A0E("BusinessInboxFAQDetailsCacheHandler", AnonymousClass001.A0Z(e, str, sbA0k));
            return null;
        }
        return null;
    }
}
