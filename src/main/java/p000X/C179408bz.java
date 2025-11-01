package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionDetailsModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionSettingModel;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.8bz */
/* loaded from: classes5.dex */
public final class C179408bz {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C28051Cd A03;
    public final C28051Cd A04;
    public final C28051Cd A05;
    public final C273418w A06;

    public C179408bz(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A06 = C273518x.A00(65663);
        this.A02 = C273518x.A00(98422);
        this.A01 = C273518x.A00(16587);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        C28051Cd c28051Cd = C23A.A0I;
        C28051Cd c28051Cd2 = (C28051Cd) c28051Cd.A06(AbstractC10760Rg.A0Z(str, "/")).A06("faq_setting");
        C24750yX.A0C(c28051Cd2);
        this.A04 = c28051Cd2;
        C28051Cd c28051Cd3 = (C28051Cd) c28051Cd.A06(AbstractC10760Rg.A0Z(str, "/")).A06("faq_list");
        C24750yX.A0C(c28051Cd3);
        this.A03 = c28051Cd3;
        C28051Cd c28051Cd4 = (C28051Cd) c28051Cd.A06(AbstractC10760Rg.A0Z(str, "/")).A06("faq_suggested_questions_list");
        C24750yX.A0C(c28051Cd4);
        this.A05 = c28051Cd4;
    }

    public static final FbSharedPreferences A00(C179408bz c179408bz) {
        return (FbSharedPreferences) c179408bz.A06.A00.get();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.8bz) */
    public static final synchronized void A01(AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel, C179408bz c179408bz, boolean z) {
        C48c c48cEdit;
        synchronized (c179408bz) {
            if (automatedResponseCustomQuestionSettingModel == null) {
                c48cEdit = A00(c179408bz).edit();
                c48cEdit.Co4(c179408bz.A04);
            } else {
                String strA03 = ((C4n5) C273418w.A0D(c179408bz.A02)).A03(automatedResponseCustomQuestionSettingModel);
                c48cEdit = A00(c179408bz).edit();
                c48cEdit.CkF(c179408bz.A04, strA03);
            }
            c48cEdit.commit();
            if (z) {
                C1OF c1of = (C1OF) C273418w.A0D(c179408bz.A01);
                Intent intent = new Intent();
                intent.setAction("faq_details_cache_updated");
                C1OF.A02(intent, c1of);
            }
        }
    }

    public final AutomatedResponseCustomQuestionDetailsModel A02() {
        AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = null;
        A00(this);
        try {
            String strBGH = A00(this).BGH(this.A04);
            if (strBGH == null) {
                strBGH = "";
            }
            automatedResponseCustomQuestionSettingModel = strBGH.length() > 0 ? (AutomatedResponseCustomQuestionSettingModel) ((C4n5) C273418w.A0D(this.A02)).A02(strBGH, AutomatedResponseCustomQuestionSettingModel.class) : null;
            String strBGH2 = A00(this).BGH(this.A03);
            String str = strBGH2 != null ? strBGH2 : "";
            if (str.length() > 0) {
                automatedResponseCustomQuestionListModel = (AutomatedResponseCustomQuestionListModel) ((C4n5) C273418w.A0D(this.A02)).A02(str, AutomatedResponseCustomQuestionListModel.class);
            }
        } catch (AWP | ClassCastException e) {
            C18960nH.A0E("BusinessInboxFAQDetailsCacheHandler", AnonymousClass001.A0Z(e, "Failed to deserialize faq details: ", AnonymousClass001.A0k()));
        }
        return new AutomatedResponseCustomQuestionDetailsModel(automatedResponseCustomQuestionListModel, automatedResponseCustomQuestionSettingModel);
    }

    public final synchronized void A03(AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel) {
        C48c c48cEdit;
        if (automatedResponseCustomQuestionListModel == null) {
            c48cEdit = A00(this).edit();
            c48cEdit.Co4(this.A03);
        } else {
            String strA03 = ((C4n5) C273418w.A0D(this.A02)).A03(automatedResponseCustomQuestionListModel);
            c48cEdit = A00(this).edit();
            c48cEdit.CkF(this.A03, strA03);
        }
        c48cEdit.commitImmediately();
        C1OF c1of = (C1OF) C273418w.A0D(this.A01);
        Intent intent = new Intent();
        intent.setAction("faq_details_cache_updated");
        C1OF.A02(intent, c1of);
    }
}
