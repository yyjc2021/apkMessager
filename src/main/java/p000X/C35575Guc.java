package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.nativepagereply.plugins.savedreplies.mesettings.BusinessInboxSavedRepliesSetting;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;

/* renamed from: X.Guc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35575Guc implements UBW {

    /* renamed from: $t */
    public final int f1918$t;
    public final Object A00;
    public final boolean A01;

    public C35575Guc(int i, Object obj, boolean z) {
        this.f1918$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        SettableFuture settableFutureA0h;
        C4LW c4lwA00;
        C273418w c273418w;
        String str;
        switch (this.f1918$t) {
            case 0:
                C33703Fu8 c33703Fu8 = (C33703Fu8) this.A00;
                boolean z = this.A01;
                F4O f4o = c33703Fu8.A00;
                F4O.A0H(f4o, new C22430AlU(2, f4o, z));
                return;
            case 1:
                G2N g2n = (G2N) this.A00;
                boolean z2 = !this.A01;
                F4I f4i = g2n.A02;
                C273418w.A0G(f4i.A0R);
                str = "fbUserSession";
                if (f4i.A02 != null) {
                    if (!C18N.A1X(C1CO.A03(), 72341693240385017L)) {
                        f4i.A09 = z2;
                        G89 g89 = (G89) C273418w.A0D(f4i.A0P);
                        if (f4i.A02 != null) {
                            g89.A00(z2);
                            C131226Fj c131226Fj = (C131226Fj) C273418w.A0D(f4i.A0O);
                            FbUserSession fbUserSession = f4i.A02;
                            if (fbUserSession != null) {
                                MailboxFeature mailboxFeature = (MailboxFeature) (C18N.A1X(C1CO.A08(), 36323887042417475L) ? AbstractC272018e.A09(c131226Fj.A00, 65603) : c131226Fj.A03.get());
                                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35639Gwo(10, mailboxFutureImplA04, mailboxFeature, z2), false);
                                mailboxFutureImplA04.addResultCallback(C273418w.A0E(c131226Fj.A05.A00), new C35639Gwo(0, fbUserSession, c131226Fj, z2));
                                f4i.A1d();
                                return;
                            }
                        }
                    } else {
                        if (g2n.A00) {
                            return;
                        }
                        g2n.A00 = true;
                        G89 g892 = (G89) C273418w.A0D(f4i.A0P);
                        if (f4i.A02 != null) {
                            g892.A00(z2);
                            Object objA0D = C273418w.A0D(f4i.A0N);
                            FbUserSession fbUserSession2 = f4i.A02;
                            if (fbUserSession2 != null) {
                                f4i.requireContext();
                                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, Boolean.valueOf(!z2), "messenger_story_badging_disabled"), graphQlQueryParamSetA0U, "data");
                                settableFutureA0h = AbstractC22361AkM.A0h(fbUserSession2, graphQlQueryParamSetA0U, new C84803wu(C31197Eif.class, "UpdateMontageBadgeSettingMutation", null, "data", "fbandroid", -260099746, 96, 322565671L, 322565671L, false, true));
                                ED8.A03(settableFutureA0h, objA0D, fbUserSession2, AbstractC93734aB.A1F(16437), 43);
                                C24750yX.A0F(settableFutureA0h);
                                c4lwA00 = g2n.A01;
                                c273418w = f4i.A0V;
                                C273418w.A0J(c273418w, c4lwA00, settableFutureA0h);
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
                G2N g2n2 = (G2N) this.A00;
                boolean z3 = !this.A01;
                F4I f4i2 = g2n2.A02;
                ((C40974Ja4) C273418w.A0D(f4i2.A0S)).A01(EnumC81693qi.A23, C2KN.A0T, C2KO.A17, C2KS.A06, null, null);
                f4i2.A08 = z3;
                G9a g9a = (G9a) C273418w.A0D(f4i2.A0Q);
                if (g9a == null) {
                    throw AnonymousClass001.A0O();
                }
                FbUserSession fbUserSession3 = f4i2.A02;
                if (fbUserSession3 == null) {
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                f4i2.requireContext();
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(113);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(112);
                c58472jeA0H2.A07("crosspost_setting", Boolean.valueOf(z3));
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, "IG", "destination_app");
                C06T.A00(c06tA0Q, "STORY", AbstractC76793hO.A00(18));
                C06T.A00(c06tA0Q, "STORY", C18M.A00(398));
                AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H2, "app_surface");
                arrayListA0t.add(c58472jeA0H2);
                c58472jeA0H.A0B("crosspost_app_surface_list", arrayListA0t);
                c58472jeA0H.A0A("source_app", "FB");
                C06T c06tA0H = ECI.A0H(anonymousClass067, c58472jeA0H, "config_request");
                GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(c06tA0H, graphQlQueryParamSetA0U2, "configs_request");
                settableFutureA0h = AbstractC22361AkM.A0h(fbUserSession3, graphQlQueryParamSetA0U2, new C84803wu(C31198Eig.class, "UpdateMontageXpostSettingMutation", null, "configs_request", "fbandroid", -1511172128, 96, 4105464226L, 4105464226L, false, true));
                C273418w.A0J(g9a.A01, new H91(2, g9a, z3), settableFutureA0h);
                C24750yX.A0F(settableFutureA0h);
                c4lwA00 = EDM.A00(f4i2, 45);
                c273418w = f4i2.A0V;
                C273418w.A0J(c273418w, c4lwA00, settableFutureA0h);
                return;
            default:
                BusinessInboxSavedRepliesSetting businessInboxSavedRepliesSetting = (BusinessInboxSavedRepliesSetting) this.A00;
                C34419GQl c34419GQl = (C34419GQl) C273418w.A0D(businessInboxSavedRepliesSetting.A04);
                FbUserSession fbUserSession4 = businessInboxSavedRepliesSetting.A01;
                boolean z4 = this.A01;
                c34419GQl.A00 = "setting";
                if (z4) {
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession4;
                    C28051Cd c28051CdA01 = C23A.A01(fbUserSessionImpl.A00, fbUserSessionImpl.A01);
                    C24750yX.A0C(c28051CdA01);
                    AbstractC22359AkK.A1Q(C273418w.A0A(businessInboxSavedRepliesSetting.A03), c28051CdA01);
                }
                C273418w.A0G(businessInboxSavedRepliesSetting.A02);
                C34389GLm.A00(businessInboxSavedRepliesSetting.A00, fbUserSession4, "setting");
                return;
        }
    }
}
