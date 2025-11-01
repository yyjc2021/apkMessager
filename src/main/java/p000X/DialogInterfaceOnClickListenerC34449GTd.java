package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.GTd */
/* loaded from: classes7.dex */
public final class DialogInterfaceOnClickListenerC34449GTd implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1762$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final String A03;

    public DialogInterfaceOnClickListenerC34449GTd(EVl eVl, String str, int i, int i2, int i3) {
        this.f1762$t = i3;
        this.A02 = eVl;
        if (i3 != 0) {
            this.A03 = str;
            this.A00 = i;
            this.A01 = i2;
        } else {
            this.A01 = i;
            this.A03 = str;
            this.A00 = i2;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2;
        C33727Fuc c33727Fuc;
        ThreadKey threadKey;
        String str;
        String str2;
        String strA00;
        if (this.f1762$t == 0) {
            EVl eVl = (EVl) this.A02;
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(eVl.A0H);
            if (eVl.A00 != null) {
                boolean zA1X = C18N.A1X(ECF.A0w(82554), 72343484241029093L);
                if (zA1X) {
                    EVl.A03(eVl, eVl.A02, this.A01);
                }
                GDW gdw = (GDW) c0m4A0I.get();
                FbUserSession fbUserSession = eVl.A00;
                if (fbUserSession != null) {
                    Context contextRequireContext = eVl.requireContext();
                    long jA01 = EVl.A01(eVl);
                    i2 = this.A01;
                    int i3 = this.A00;
                    HK7 hk7 = new HK7(i3, eVl, zA1X);
                    if (C18N.A1X(ECF.A0w(82554), 72343484241029093L)) {
                        String strA002 = AbstractC33031Fij.A00(i2);
                        C33729Fue c33729Fue = (C33729Fue) C273418w.A0D(gdw.A03);
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        graphQlQueryParamSetA0U.A06("community_id", String.valueOf(jA01));
                        graphQlQueryParamSetA0U.A06("notification_setting", strA002);
                        C273418w.A0J(c33729Fue.A00, new C28534DcO(hk7, 17), AbstractC22359AkK.A0t(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30865EdG.class, "CommunityNotificationSettingMutation", null, null, "fbandroid", -1286715103, 0, 4255455133L, 4255455133L, false, true))));
                    } else {
                        C273418w.A0G(gdw.A02);
                        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(GEa.A00(contextRequireContext, fbUserSession, jA01).A03);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35645Gwu(i2, 1, jA01, mailboxFeatureA0Z, mailboxFutureImplA04), false);
                        hk7.invoke(true);
                    }
                    Context contextRequireContext2 = eVl.requireContext();
                    C100474md c100474md = (C100474md) C273418w.A0D(eVl.A0I);
                    FbUserSession fbUserSession2 = eVl.A00;
                    if (fbUserSession2 != null) {
                        C5V0 c5v0A00 = c100474md.A00(contextRequireContext2, fbUserSession2, 10097);
                        String strA0t = eVl.A04;
                        if (strA0t == null) {
                            strA0t = C18N.A0t(contextRequireContext2, 2132020462);
                        }
                        c5v0A00.A0K(strA0t);
                        c5v0A00.A0J(contextRequireContext2.getString(2132020485));
                        C1518078k.A04(c5v0A00, eVl.A0J);
                        ((C1518078k) c5v0A00).A05 = 100;
                        ((C1518078k) c5v0A00).A04 = 0;
                        c5v0A00.A0f = true;
                        ECH.A0P(eVl.A0K).A07(ECG.A04(c5v0A00), null, 10097);
                        dialogInterface.dismiss();
                        c33727Fuc = (C33727Fuc) C273418w.A0D(eVl.A0G);
                        threadKey = eVl.A03;
                        str = this.A03;
                        str2 = eVl.A0M;
                        strA00 = AbstractC33031Fij.A00(i3);
                    }
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        dialogInterface.dismiss();
        EVl eVl2 = (EVl) this.A02;
        c33727Fuc = (C33727Fuc) C273418w.A0D(eVl2.A0G);
        threadKey = eVl2.A03;
        str = this.A03;
        str2 = eVl2.A0L;
        strA00 = AbstractC33031Fij.A00(this.A00);
        i2 = this.A01;
        String strA003 = AbstractC33031Fij.A00(i2);
        C24750yX.A0G(str2, 2);
        AbstractC22357AkI.A0S(c33727Fuc.A00).A03(new CommunityMessagingLoggerModel(null, null, threadKey != null ? C18O.A0g(threadKey) : null, str, null, null, "community_notif_setting_dialog", "messenger", "community_level_notif_setting_confirm", null, null, AbstractC165637oT.A0z("new_setting", strA003, C18N.A17("update_notif_confirm", str2), C18N.A17("old_setting", strA00))));
    }
}
