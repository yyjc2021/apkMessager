package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.upsell.activity.StorageSettingsEbUpsellActivity;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapViewerOverflowMenuFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.reels.unreadsettings.UnreadReelsSettingsActivity;
import com.facebook.messaging.reels.unreadviewer.UnreadReelsViewerActionMenuDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.composer.gallery.expandable.permission.ManagePartialPermissionMenuFragment;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DRA implements UBW {

    /* renamed from: $t */
    public final int f1280$t;
    public final Object A00;

    public DRA(Object obj, int i) {
        this.f1280$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
    @Override // p000X.UBW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Intent intentA0E;
        String str;
        Cn0 cn0;
        Integer num;
        C5W c5w;
        Function0 function0;
        String str2;
        C0X0 parentFragmentManager;
        int i;
        C4C1 c4c1;
        C4C1 c4c12;
        switch (this.f1280$t) {
            case 0:
                MsgrQuicksnapViewerOverflowMenuFragment msgrQuicksnapViewerOverflowMenuFragment = (MsgrQuicksnapViewerOverflowMenuFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C26983Cml c26983Cml = msgrQuicksnapViewerOverflowMenuFragment.A00;
                c4c1 = msgrQuicksnapViewerOverflowMenuFragment;
                if (c26983Cml != null) {
                    MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = c26983Cml.A00;
                    View view2 = msgrQuicksnapViewerFragment.mView;
                    c4c1 = msgrQuicksnapViewerOverflowMenuFragment;
                    if (view2 != null) {
                        ViewPager2 viewPager2 = (ViewPager2) view2.findViewById(R.id._name_removed__res_0x7f0b1284);
                        c4c1 = msgrQuicksnapViewerOverflowMenuFragment;
                        if (viewPager2 != null) {
                            C23179AyX c23179AyX = msgrQuicksnapViewerFragment.A04;
                            if (c23179AyX != null) {
                                C23934BRl c23934BRl = (C23934BRl) ((AbstractC56454S8e) c23179AyX).A00.A02.get(viewPager2.A00);
                                String str3 = c23934BRl.A04;
                                msgrQuicksnapViewerFragment.A0O.getValue();
                                FbUserSession fbUserSession = msgrQuicksnapViewerFragment.A0C;
                                c4c1 = msgrQuicksnapViewerOverflowMenuFragment;
                                if (C18N.A1X(C1CO.A05(fbUserSession), 72342990320379278L)) {
                                    ViewModel viewModelA0J = AbstractC22353AkE.A0J(msgrQuicksnapViewerFragment.A0P);
                                    AbstractC42681u7.A02(null, null, C29053DmF.A01(viewModelA0J, fbUserSession, str3, null, 35), AbstractC22353AkE.A15(viewModelA0J, str3, 1), 3);
                                    C93834aM c93834aMA0X = AbstractC22361AkM.A0X(msgrQuicksnapViewerFragment);
                                    View view3 = msgrQuicksnapViewerFragment.mView;
                                    if (view3 != null) {
                                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(msgrQuicksnapViewerFragment.A0D);
                                        String strA0q = AbstractC22356AkH.A0q(msgrQuicksnapViewerFragment, c23934BRl.A03, 2132027532);
                                        C24750yX.A0C(strA0q);
                                        c93834aMA0X.A03(view3, migColorSchemeA0o, strA0q);
                                    }
                                    AbstractC165627oS.A0N().A08(new RunnableC28625DeA(msgrQuicksnapViewerFragment), 1000L);
                                    c4c1 = msgrQuicksnapViewerOverflowMenuFragment;
                                }
                            }
                            str = "adapter";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                    }
                }
                c4c1.A0z();
                return;
            case 1:
                MsgrQuicksnapViewerOverflowMenuFragment msgrQuicksnapViewerOverflowMenuFragment2 = (MsgrQuicksnapViewerOverflowMenuFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C26983Cml c26983Cml2 = msgrQuicksnapViewerOverflowMenuFragment2.A00;
                c4c1 = msgrQuicksnapViewerOverflowMenuFragment2;
                if (c26983Cml2 != null) {
                    MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment2 = c26983Cml2.A00;
                    View view4 = msgrQuicksnapViewerFragment2.mView;
                    c4c1 = msgrQuicksnapViewerOverflowMenuFragment2;
                    if (view4 != null) {
                        ViewPager2 viewPager22 = (ViewPager2) view4.findViewById(R.id._name_removed__res_0x7f0b1284);
                        c4c1 = msgrQuicksnapViewerOverflowMenuFragment2;
                        if (viewPager22 != null) {
                            C23179AyX c23179AyX2 = msgrQuicksnapViewerFragment2.A04;
                            if (c23179AyX2 != null) {
                                C23934BRl c23934BRl2 = (C23934BRl) ((AbstractC56454S8e) c23179AyX2).A00.A02.get(viewPager22.A00);
                                String str4 = c23934BRl2.A04;
                                BSi bSi = (BSi) AbstractC12100Xa.A0V(c23934BRl2.A06);
                                if (bSi == null || (str2 = bSi.A03) == null) {
                                    str2 = "";
                                }
                                HRJ hrj = (HRJ) C273418w.A0D(msgrQuicksnapViewerFragment2.A0F);
                                FbUserSession fbUserSession2 = msgrQuicksnapViewerFragment2.A0C;
                                C0X0 c0x0A0C = AbstractC22355AkG.A0C(msgrQuicksnapViewerFragment2);
                                C135276Vx c135276Vx = (C135276Vx) hrj;
                                AbstractC93764aE.A0j(0, fbUserSession2, str4, str2);
                                UserKey userKeyA0a = C18N.A0a(str4);
                                GD9 gd9A0b = AbstractC22360AkL.A0b(c135276Vx);
                                gd9A0b.A08 = EnumC113315Th.A0M;
                                gd9A0b.A00 = EnumC113335Tj.A0p;
                                gd9A0b.A0B = str2;
                                gd9A0b.A04 = ThreadKey.A0E(Long.parseLong(str4));
                                gd9A0b.A07 = userKeyA0a;
                                c135276Vx.A06.A03(c0x0A0C, fbUserSession2, new FRXParams(gd9A0b));
                                c4c1 = msgrQuicksnapViewerOverflowMenuFragment2;
                            }
                            str = "adapter";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                    }
                }
                c4c1.A0z();
                return;
            case 2:
            case 14:
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return;
            case 3:
                ((C24125Bak) this.A00).A00.DA5(new C6M(), C6M.__redex_internal_original_name);
                return;
            case 4:
                C25725C6x c25725C6x = (C25725C6x) this.A00;
                c25725C6x.A07 = !c25725C6x.A07;
                AnonymousClass001.A09().post(new RunnableC28631DeG(c25725C6x));
                boolean z = c25725C6x.A07;
                FbUserSession fbUserSession3 = c25725C6x.A01;
                if (fbUserSession3 != null) {
                    MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSession3, 66406);
                    boolean z2 = c25725C6x.A06;
                    Long lValueOf = Long.valueOf(c25725C6x.A00);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    if (interfaceExecutorC879147rARm.CtE(z2 ? new GxA(3, mailboxFeature, lValueOf, mailboxFutureImplA04, null, z) : new GxA(3, mailboxFeature, null, mailboxFutureImplA04, lValueOf, z))) {
                        return;
                    }
                    mailboxFutureImplA04.cancel(false);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 5:
                function0 = ((C24415BfQ) this.A00).A02;
                function0.invoke();
                return;
            case 6:
                UnreadReelsViewerActionMenuDialogFragment unreadReelsViewerActionMenuDialogFragment = (UnreadReelsViewerActionMenuDialogFragment) this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                C26994Cmw c26994Cmw = unreadReelsViewerActionMenuDialogFragment.A00;
                if (c26994Cmw == null) {
                    str = "listener";
                } else {
                    B4X b4x = c26994Cmw.A00;
                    if (b4x.A04 == null) {
                        str = "unreadReelsLogger";
                    } else {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_reels_recap_click_event");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A0C();
                            C23309B1p c23309B1p = new C23309B1p();
                            AbstractC22360AkL.A14(C2KN.A0R, c23309B1p);
                            c62112rgA0A.A7h(c23309B1p, "surface");
                            C23311B1r c23311B1r = new C23311B1r();
                            c23311B1r.A01(C2KS.A06, "type");
                            C23310B1q c23310B1q = new C23310B1q();
                            c23310B1q.A01(EnumC81693qi.A1g, "type");
                            AbstractC22360AkL.A15(c23311B1r, c23310B1q, c62112rgA0A, "button");
                        }
                        AbstractC22361AkM.A11(C18N.A0E(b4x.getContext(), UnreadReelsSettingsActivity.class), b4x);
                        InterfaceC875145m interfaceC875145m = b4x.A01;
                        str = "contentViewManager";
                        if (interfaceC875145m != null) {
                            c4c1 = unreadReelsViewerActionMenuDialogFragment;
                            if (interfaceC875145m.Baj()) {
                                InterfaceC875145m interfaceC875145m2 = b4x.A01;
                                if (interfaceC875145m2 != null) {
                                    interfaceC875145m2.Coh(B4X.__redex_internal_original_name);
                                    c4c1 = unreadReelsViewerActionMenuDialogFragment;
                                }
                            }
                            c4c1.A0z();
                            return;
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 7:
                cn0 = ((C24542BhT) this.A00).A02;
                num = C0RG.A04;
                C24750yX.A0G(num, 0);
                c5w = (C5W) cn0.A00.A02.getValue();
                C0M4 c0m4 = c5w.A01.A00;
                Boolean bool = ((C8MN) c0m4.get()).A01.A01;
                Boolean boolA0K = AnonymousClass001.A0K();
                boolean zAreEqual = C24750yX.areEqual(bool, boolA0K);
                if ((num == C0RG.A04 || zAreEqual) && !(num == C0RG.A05 && zAreEqual)) {
                    return;
                }
                C273418w.A0G(((C8JM) C273418w.A0D(c5w.A00)).A06);
                ((C8MN) c0m4.get()).A04();
                boolean zAreEqual2 = C24750yX.areEqual(((C8MN) c0m4.get()).A01.A01, boolA0K);
                if (c5w.A0V().isPresent()) {
                    return;
                }
                BW1 bw1 = new BW1();
                bw1.A00 = zAreEqual2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c5w.A0a(bw1);
                return;
            case 8:
                cn0 = ((C24542BhT) this.A00).A02;
                num = C0RG.A05;
                C24750yX.A0G(num, 0);
                c5w = (C5W) cn0.A00.A02.getValue();
                C0M4 c0m42 = c5w.A01.A00;
                Boolean bool2 = ((C8MN) c0m42.get()).A01.A01;
                Boolean boolA0K2 = AnonymousClass001.A0K();
                boolean zAreEqual3 = C24750yX.areEqual(bool2, boolA0K2);
                if (num == C0RG.A04) {
                    return;
                } else {
                    return;
                }
                C273418w.A0G(((C8JM) C273418w.A0D(c5w.A00)).A06);
                ((C8MN) c0m42.get()).A04();
                boolean zAreEqual22 = C24750yX.areEqual(((C8MN) c0m42.get()).A01.A01, boolA0K2);
                if (c5w.A0V().isPresent()) {
                }
                break;
            case 9:
                C24750yX.A0G(view, 0);
                ((C209369xS) this.A00).A01.onClick(view);
                return;
            case 10:
                C25703C6a c25703C6a = (C25703C6a) this.A00;
                c25703C6a.A04 = !c25703C6a.A04;
                boolean z3 = c25703C6a.A05;
                str = "conversationId";
                C34231GDt c34231GDt = (C34231GDt) C273418w.A0D(c25703C6a.A06);
                FbUserSession fbUserSession4 = c25703C6a.A00;
                if (z3) {
                    if (fbUserSession4 != null) {
                        String str5 = c25703C6a.A02;
                        if (str5 != null) {
                            c34231GDt.A03(fbUserSession4, c25703C6a.A04, str5);
                            if (c25703C6a.A00 != null) {
                                AbstractC78323kT.A00(EnumC78313kS.A1A, null, null, null, C18O.A0x("is_on", String.valueOf(c25703C6a.A04)));
                                AnonymousClass001.A09().post(new RunnableC28634DeJ(c25703C6a));
                                return;
                            }
                        }
                        C24750yX.A0O(str);
                    }
                    C24750yX.A0O("fbUserSession");
                } else {
                    if (fbUserSession4 != null) {
                        String str6 = c25703C6a.A02;
                        if (str6 != null) {
                            c34231GDt.A02(fbUserSession4, c25703C6a.A04, str6);
                            if (c25703C6a.A00 != null) {
                            }
                        }
                        C24750yX.A0O(str);
                    }
                    C24750yX.A0O("fbUserSession");
                }
                throw C0RU.createAndThrow();
            case 11:
                C25706C6d c25706C6d = ((C24428Bfd) this.A00).A01.A00;
                CXp cXp = c25706C6d.A03;
                if (cXp == null) {
                    str = "viewData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                Context contextRequireContext = c25706C6d.requireContext();
                ((C27627Cyt) C273418w.A0D(cXp.A0E)).A00("STORAGE_SETTINGS_TURN_ON_SECURE_STORAGE_CLICK");
                C21n c21n = (C21n) AbstractC22358AkJ.A0x(AbstractC22361AkM.A0v(cXp.A06));
                int iOrdinal = c21n == null ? -1 : c21n.ordinal();
                if (iOrdinal == 0) {
                    ((C27627Cyt) C273418w.A0D(cXp.A0E)).A02("EB_FLOW_TYPE", "EB_SETUP");
                    intentA0E = C18N.A0E(contextRequireContext, StorageSettingsEbUpsellActivity.class);
                } else {
                    if (iOrdinal != 2) {
                        return;
                    }
                    ((C27627Cyt) C273418w.A0D(cXp.A0E)).A02("EB_FLOW_TYPE", "EB_RESTORE");
                    intentA0E = AbstractC26378CcU.A00(contextRequireContext, EnumC25999CMt.A06, CJR.A03, false, false);
                }
                AbstractC22362AkN.A15(contextRequireContext, intentA0E, cXp.A0B);
                return;
            case 12:
                C25724C6v c25724C6v = (C25724C6v) this.A00;
                c25724C6v.A07 = !c25724C6v.A07;
                c25724C6v.A1d();
                boolean z4 = c25724C6v.A07;
                FbUserSession fbUserSession5 = c25724C6v.A01;
                if (fbUserSession5 != null) {
                    C112715Pz c112715Pz = (C112715Pz) C1C7.A02(null, fbUserSession5, 66406);
                    int iA00 = AbstractC165627oS.A00(z4 ? 1 : 0);
                    C0M4 c0m43 = c25724C6v.A09.A00;
                    long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m43).generateNewFlowId(586032996);
                    C18O.A1I(AbstractC22355AkG.A0b(c0m43), "thread_setting", jGenerateNewFlowId, false);
                    AbstractC22355AkG.A0b(c0m43).flowAnnotate(jGenerateNewFlowId, "is_typing_indicator_enabled", String.valueOf(!z4));
                    boolean z5 = c25724C6v.A06;
                    Long lValueOf2 = Long.valueOf(c25724C6v.A00);
                    if (z5) {
                        c112715Pz.A06(new C28270DSq(c25724C6v, jGenerateNewFlowId, 3), lValueOf2, null, iA00);
                        return;
                    } else {
                        c112715Pz.A06(new C28270DSq(c25724C6v, jGenerateNewFlowId, 4), null, lValueOf2, iA00);
                        return;
                    }
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 13:
                C25709C6g c25709C6g = (C25709C6g) this.A00;
                C165727oc c165727oc = c25709C6g.A01;
                if (c165727oc != null) {
                    boolean z6 = !c165727oc.A01.A00(EnumC165757of.A02);
                    C165727oc c165727oc2 = c25709C6g.A01;
                    if (c165727oc2 != null) {
                        c25709C6g.requireContext();
                        c165727oc2.A00(new DRZ(c25709C6g, z6), z6);
                        return;
                    }
                }
                str = "consentManager";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 15:
                C25121Bqo c25121Bqo = (C25121Bqo) this.A00;
                NotesAudienceControlType notesAudienceControlType = c25121Bqo.A08;
                c25121Bqo.A07.A07(notesAudienceControlType == NotesAudienceControlType.A03 ? 4 : 14);
                InterfaceC875145m interfaceC875145m3 = c25121Bqo.A05;
                if (interfaceC875145m3.Baj()) {
                    C23353B4z c23353B4z = new C23353B4z();
                    c23353B4z.A0C = new C29977E3s(c25121Bqo, 48);
                    c23353B4z.A0B = new C29977E3s(c25121Bqo, 49);
                    C24750yX.A0G(notesAudienceControlType, 0);
                    c23353B4z.A09 = notesAudienceControlType;
                    AbstractC22352AkD.A19(c23353B4z, interfaceC875145m3, C23353B4z.__redex_internal_original_name);
                    return;
                }
                return;
            case 16:
                ManagePartialPermissionMenuFragment managePartialPermissionMenuFragment = (ManagePartialPermissionMenuFragment) this.A00;
                InterfaceC30136E9w interfaceC30136E9w = managePartialPermissionMenuFragment.A00;
                c4c1 = managePartialPermissionMenuFragment;
                if (interfaceC30136E9w != null) {
                    interfaceC30136E9w.CSw();
                    c4c1 = managePartialPermissionMenuFragment;
                }
                c4c1.A0z();
                return;
            case 17:
                ManagePartialPermissionMenuFragment managePartialPermissionMenuFragment2 = (ManagePartialPermissionMenuFragment) this.A00;
                InterfaceC30136E9w interfaceC30136E9w2 = managePartialPermissionMenuFragment2.A00;
                c4c1 = managePartialPermissionMenuFragment2;
                if (interfaceC30136E9w2 != null) {
                    interfaceC30136E9w2.Bu0();
                    c4c1 = managePartialPermissionMenuFragment2;
                }
                c4c1.A0z();
                return;
            case 18:
                C4C1 c4c13 = ((C24657BjK) this.A00).A03.A00;
                parentFragmentManager = c4c13.getParentFragmentManager();
                i = 1457;
                c4c12 = c4c13;
                parentFragmentManager.A1P(AbstractC93724aA.A00(i), Bundle.EMPTY);
                c4c1 = c4c12;
                c4c1.A0z();
                return;
            case 19:
                C4C1 c4c14 = ((C24657BjK) this.A00).A03.A00;
                parentFragmentManager = c4c14.getParentFragmentManager();
                i = 1458;
                c4c12 = c4c14;
                parentFragmentManager.A1P(AbstractC93724aA.A00(i), Bundle.EMPTY);
                c4c1 = c4c12;
                c4c1.A0z();
                return;
        }
    }
}
