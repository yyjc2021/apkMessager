package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.wellbeing.ondevicenudity.modelloader.NudityModelDownloadManager;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H6M implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C7p7 A04;
    public final C32871Fdj A05;

    public H6M(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(16406);
        this.A02 = AbstractC93754aD.A0Q(49548);
        C32871Fdj c32871Fdj = new C32871Fdj();
        c32871Fdj.A00 = fbUserSession;
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 16585);
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        c32871Fdj.A01 = new C32244F7v((C4GJ) c29931LmA0L.get());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c32871Fdj;
        this.A04 = (C7p7) C1C7.A05(fbUserSession, 68337);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 131545);
    }

    public static final void A00(H6M h6m, String str, boolean z) {
        h6m.A04.A00.put(str, z ? C7p8.A03 : C7p8.A02);
    }

    public static final void A01(H6M h6m, boolean z) {
        C7p7 c7p7 = h6m.A04;
        Object obj = c7p7.A00.get(AbstractC33413FpE.A00(1));
        if (obj == null) {
            obj = C7p8.A04;
        }
        if (C18O.A1W(obj, C7p8.A03) == z || !z) {
            return;
        }
        NudityModelDownloadManager nudityModelDownloadManager = (NudityModelDownloadManager) C273418w.A0D(h6m.A03);
        if (C18N.A1X(C1CO.A03(), 72342809931228328L)) {
            nudityModelDownloadManager.A02();
        }
    }

    public void A02(Function1 function1, int i, boolean z) {
        C1OB c1obA02 = C1O9.A02(this.A00);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A05("setting_key", Integer.valueOf(i));
        GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, Boolean.valueOf(z), "new_value"), graphQlQueryParamSetA0U, "input");
        SettableFuture settableFutureA06 = c1obA02.A06(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31398Elx.class, "UpdateMessengerSafetySettingMutation", null, null, "fbandroid", 623723047, 0, 1832997454L, 1832997454L, false, true)));
        C273418w.A0J(this.A01, new H8L(i, 3, this, function1), settableFutureA06);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals(C18M.A00(1161))) {
            throw C18P.A0c(str);
        }
        C32871Fdj c32871Fdj = this.A05;
        ECa eCa = new ECa(this, 5);
        C32244F7v c32244F7v = c32871Fdj.A01;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c32244F7v.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, EDK.A01(c32244F7v, mailboxFutureImplA04, 73), false);
        mailboxFutureImplA04.addResultCallback(new ECr((Function1) eCa, 99));
        C0M4 c0m4 = this.A02.A00;
        if (((C95214d3) c0m4.get()).A0F("messenger_safety_settings_subscription")) {
            return;
        }
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C31394Elt.class, null, "MSGReadMessengerUserSafetySettingsQuery", null, "fbandroid", null, -222412890, 0, 4270403102L, 4270403102L, false, true));
        c84793wtA0F.enableStreamBatching();
        ((C95214d3) c0m4.get()).A09(this.A00, C34862Ggd.A00, new C34864Ggf(this, 7), c84793wtA0F, "messenger_safety_settings_subscription", C273418w.A0E(this.A01));
    }
}
