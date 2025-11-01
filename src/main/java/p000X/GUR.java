package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.attribution.ChatHeadsReplyFlowHandlerActivity;
import com.facebook.messaging.composer.block.CantReplyDialogFragment;
import com.facebook.messaging.groups.threadactions.AdminActionDialogFragment;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.EditDisplayNameParams;
import com.facebook.messaging.users.displayname.ChangeDisplayNameSettingsFragment;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GUR implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1766$t;
    public final Object A00;
    public final Object A01;

    public GUR(FRXParams fRXParams, FeedbackReportFragment feedbackReportFragment, int i) {
        this.f1766$t = i;
        if (11 - i != 0) {
            this.A01 = feedbackReportFragment;
            this.A00 = fRXParams;
        } else {
            this.A00 = fRXParams;
            this.A01 = feedbackReportFragment;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:358:0x01b3  */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) throws NumberFormatException {
        C34445GSt c34445GSt;
        FLF flf;
        String str;
        C1ES c1es;
        HQ1 hq1;
        int i2;
        HRJ hrjA0J;
        C35161Glb c35161Glb;
        C89744Gn c89744Gn;
        Integer numValueOf;
        Boolean boolA0g;
        FbUserSession fbUserSession;
        switch (this.f1766$t) {
            case 0:
                dialogInterface.dismiss();
                ChatHeadsReplyFlowHandlerActivity.A01((Intent) this.A00, (ChatHeadsReplyFlowHandlerActivity) this.A01);
                return;
            case 1:
                C18N.A1I(((TCW) this.A00).A01.edit(), C24N.A09, false);
                return;
            case 2:
                ((InterfaceC30127E9n) this.A00).Cfy(1001);
                return;
            case 3:
                CantReplyDialogFragment cantReplyDialogFragment = (CantReplyDialogFragment) this.A01;
                C34356GJr c34356GJr = cantReplyDialogFragment.A00;
                if (c34356GJr == null) {
                    str = "blockUtils";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                Context context = cantReplyDialogFragment.getContext();
                if (context == null) {
                    throw AnonymousClass001.A0O();
                }
                C24750yX.A0G(fbUserSession2, 0);
                C140926iV c140926iVA0K = ECH.A0K(c34356GJr.A01);
                C273418w.A0G(c34356GJr.A00);
                c140926iVA0K.A0M(context, C34356GJr.A00(c34356GJr, "/help/messenger-app/1723537124537415"), fbUserSession2, "BlockUtils.openLearnMoreLinkForCantReply");
                cantReplyDialogFragment.A10();
                return;
            case 4:
                AdminActionDialogFragment adminActionDialogFragment = (AdminActionDialogFragment) this.A01;
                FX7 fx7 = (FX7) C273418w.A0D(adminActionDialogFragment.A0C);
                FbUserSession fbUserSession3 = adminActionDialogFragment.A01;
                if (fbUserSession3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FLU flu = (FLU) this.A00;
                ThreadKey threadKey = adminActionDialogFragment.A04;
                if (threadKey == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ThreadSummary threadSummary = adminActionDialogFragment.A05;
                FLU flu2 = FLU.A04;
                C33776FvX c33776FvX = flu == flu2 ? new C33776FvX(adminActionDialogFragment) : null;
                HO2 ho2A14 = adminActionDialogFragment.A06;
                if (ho2A14 == null) {
                    HTL htl = (HTL) C273418w.A0D(adminActionDialogFragment.A0H);
                    FbUserSession fbUserSession4 = adminActionDialogFragment.A01;
                    if (fbUserSession4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ho2A14 = htl.A14(adminActionDialogFragment.getContext(), fbUserSession4, new C35535Gty(adminActionDialogFragment, 1));
                }
                C0X0 c0x0A0C = AbstractC22355AkG.A0C(adminActionDialogFragment);
                Context contextRequireContext = adminActionDialogFragment.requireContext();
                int i3 = 2;
                EnumC28011By enumC28011By = threadSummary != null ? threadSummary.A0c : null;
                if (flu == null) {
                    adminActionDialogFragment.A0z();
                } else {
                    int iOrdinal = flu.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            if (iOrdinal != 2) {
                                if (iOrdinal == 3) {
                                    if (threadSummary == null) {
                                        throw AnonymousClass001.A0P("Check failed.");
                                    }
                                    i2 = 1010;
                                }
                            } else {
                                if (threadSummary == null || c33776FvX == null) {
                                    throw AnonymousClass001.A0P("Check failed.");
                                }
                                if (threadSummary.A08 != 0) {
                                    ECH.A0J(fx7.A01).DA0(c0x0A0C, fbUserSession3, EnumC113335Tj.A0N, threadSummary, EnumC113315Th.A0D);
                                    hrjA0J = ECH.A0J(fx7.A01);
                                    c35161Glb = new C35161Glb(c33776FvX, 1);
                                } else {
                                    MarketplaceThreadData marketplaceThreadData = threadSummary.A0l;
                                    if (marketplaceThreadData != null) {
                                        String str2 = ((UserKey) AbstractC93744aC.A0f(fx7.A00, 66272)).f3830id;
                                        MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData.A00;
                                        String str3 = marketplaceThreadUserData != null ? marketplaceThreadUserData.A08 : null;
                                        MarketplaceThreadUserData marketplaceThreadUserData2 = marketplaceThreadData.A01;
                                        String str4 = marketplaceThreadUserData2 != null ? marketplaceThreadUserData2.A08 : null;
                                        if (AbstractC18140lj.A0c(str2, str4, true) && str3 != null) {
                                            C135276Vx.A04(c0x0A0C, fbUserSession3, EnumC113335Tj.A0O, (C135276Vx) ECH.A0J(fx7.A01), threadKey, threadSummary, EnumC113315Th.A0D, C0RG.A00, str3);
                                            hrjA0J = ECH.A0J(fx7.A01);
                                        } else if (!AbstractC18140lj.A0c(str2, str3, true) || str4 == null) {
                                            C18960nH.A0G("MarketplaceReporting", "Failed to start FRX for thread leave");
                                        } else {
                                            C135276Vx.A04(c0x0A0C, fbUserSession3, EnumC113335Tj.A0Y, (C135276Vx) ECH.A0J(fx7.A01), threadKey, threadSummary, EnumC113315Th.A0D, C0RG.A00, str4);
                                            hrjA0J = ECH.A0J(fx7.A01);
                                            i3 = 3;
                                        }
                                        c35161Glb = new C35161Glb(c33776FvX, i3);
                                    }
                                    AdminActionDialogFragment adminActionDialogFragment2 = c33776FvX.A00;
                                    adminActionDialogFragment2.A0z();
                                    AdminActionDialogFragment.A06(adminActionDialogFragment2);
                                }
                                hrjA0J.A5R(c35161Glb);
                            }
                        } else {
                            if (threadSummary == null) {
                                throw AnonymousClass001.A0P("Check failed.");
                            }
                            i2 = 1002;
                        }
                        ho2A14.DAf(threadKey, i2, false);
                    } else {
                        ((C4HN) C273418w.A0D(fx7.A02)).ALz(contextRequireContext, enumC28011By, threadKey, null, -1).show();
                    }
                    if (flu != flu2) {
                    }
                }
                if (flu != FLU.A03 || (hq1 = adminActionDialogFragment.A03) == null) {
                    return;
                }
                hq1.C4K();
                return;
            case 5:
                ((G8H) this.A01).A00();
                return;
            case 6:
                c34445GSt = (C34445GSt) this.A01;
                flf = (FLF) this.A00;
                c34445GSt.A0A(flf);
                return;
            case 7:
                GD5 gd5 = ((FeedbackReportFragment) this.A01).A08;
                if (gd5 == null) {
                    throw AnonymousClass001.A0O();
                }
                User user = (User) this.A00;
                FeedbackReportFragment feedbackReportFragment = gd5.A04;
                if (feedbackReportFragment == null) {
                    throw AnonymousClass001.A0O();
                }
                FbUserSession fbUserSession5 = feedbackReportFragment.A00;
                if (fbUserSession5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                AbstractC32837Fd4 abstractC32837Fd4 = (AbstractC32837Fd4) C1C7.A02(null, fbUserSession5, 98581);
                boolean zA1X = AbstractC93744aC.A1X(user.A02(), C2MA.FULLY_BLOCKED);
                FbUserSession fbUserSession6 = feedbackReportFragment.A00;
                if (fbUserSession6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA1H = ECF.A1H(user);
                ThreadKey threadKey2 = feedbackReportFragment.A0M;
                FNA fna = FNA.A0C;
                String strA0i = C18P.A0i();
                EnumC32520FNw enumC32520FNw = EnumC32520FNw.DEFAULT;
                ThreadSummary threadSummary2 = feedbackReportFragment.A0N;
                abstractC32837Fd4.A01(fbUserSession6, new C31762EsC(enumC32520FNw, threadKey2, fna, null, threadSummary2 != null ? threadSummary2.A1Y : null, strA1H, null, strA0i, zA1X), null);
                return;
            case 8:
                GD5 gd52 = ((FeedbackReportFragment) this.A01).A08;
                if (gd52 == null) {
                    throw AnonymousClass001.A0O();
                }
                User user2 = (User) this.A00;
                String strA1H2 = ECF.A1H(user2);
                ThreadKey threadKey3 = gd52.A05;
                FNA fna2 = FNA.A0C;
                EnumC32520FNw enumC32520FNw2 = gd52.A01;
                ThreadSummary threadSummary3 = gd52.A06;
                Long l = threadSummary3 != null ? threadSummary3.A1Y : null;
                C24750yX.A0G(enumC32520FNw2, 4);
                C31762EsC c31762EsC = new C31762EsC(enumC32520FNw2, threadKey3, fna2, null, l, strA1H2, null, C18O.A0e(), true);
                FbUserSession fbUserSession7 = gd52.A02;
                ((GLE) AbstractC29061Hl.A04(gd52.A00, fbUserSession7, 82105)).A05(fbUserSession7, c31762EsC, null);
                FeedbackReportFragment feedbackReportFragment2 = gd52.A04;
                if (feedbackReportFragment2 == null) {
                    throw AnonymousClass001.A0O();
                }
                feedbackReportFragment2.A1d(user2, true);
                return;
            case 9:
                FeedbackReportFragment feedbackReportFragment3 = (FeedbackReportFragment) this.A01;
                GSA gsa = feedbackReportFragment3.A0B;
                if (gsa != null) {
                    gsa.A05((FbUserSession) this.A00, true, AnonymousClass001.A1S(FeedbackReportFragment.A06(feedbackReportFragment3)));
                    return;
                }
                return;
            case 10:
                c34445GSt = ((FeedbackReportFragment) this.A01).A07;
                if (c34445GSt == null) {
                    throw AnonymousClass001.A0O();
                }
                flf = (FLF) this.A00;
                if (FLF.A0I == flf) {
                    C34445GSt.A01(c34445GSt);
                    return;
                }
                c34445GSt.A0A(flf);
                return;
            case 11:
                C24750yX.A0G(dialogInterface, 0);
                dialogInterface.cancel();
                FRXParams fRXParams = (FRXParams) this.A00;
                FeedbackReportFragment feedbackReportFragment4 = (FeedbackReportFragment) this.A01;
                C135286Vy c135286Vy = feedbackReportFragment4.A06;
                if (c135286Vy == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FbUserSession fbUserSession8 = feedbackReportFragment4.A00;
                if (fbUserSession8 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ThreadKey threadKey4 = feedbackReportFragment4.A0M;
                EnumC113335Tj enumC113335Tj = fRXParams.A00;
                C24750yX.A0C(enumC113335Tj);
                String str5 = feedbackReportFragment4.A0T;
                EnumC113315Th enumC113315Th = fRXParams.A09;
                C24750yX.A0C(enumC113315Th);
                c135286Vy.A07(fbUserSession8, enumC113335Tj, threadKey4, enumC113315Th, str5);
                ((GE3) C273418w.A0D(feedbackReportFragment4.A0j)).A03("report_canceled");
                return;
            case 12:
                C34445GSt c34445GSt2 = ((FeedbackReportFragment) this.A01).A07;
                if (c34445GSt2 == null) {
                    throw AnonymousClass001.A0O();
                }
                FLF flf2 = (FLF) this.A00;
                c34445GSt2.A0D.A03("report_started");
                if (c34445GSt2.A0G.A15()) {
                    C34445GSt.A03(c34445GSt2, flf2);
                    return;
                } else {
                    C34445GSt.A05(c34445GSt2, flf2, true);
                    return;
                }
            case 13:
                C24750yX.A0G(dialogInterface, 0);
                dialogInterface.cancel();
                FeedbackReportFragment feedbackReportFragment5 = (FeedbackReportFragment) this.A01;
                ((GE3) C273418w.A0D(feedbackReportFragment5.A0j)).A03("report_canceled");
                FRXParams fRXParams2 = (FRXParams) this.A00;
                C135286Vy c135286Vy2 = feedbackReportFragment5.A06;
                if (c135286Vy2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FbUserSession fbUserSession9 = feedbackReportFragment5.A00;
                if (fbUserSession9 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ThreadKey threadKey5 = feedbackReportFragment5.A0M;
                EnumC113335Tj enumC113335Tj2 = fRXParams2.A00;
                C24750yX.A0C(enumC113335Tj2);
                String str6 = feedbackReportFragment5.A0T;
                EnumC113315Th enumC113315Th2 = fRXParams2.A09;
                C24750yX.A0C(enumC113315Th2);
                c135286Vy2.A07(fbUserSession9, enumC113335Tj2, threadKey5, enumC113315Th2, str6);
                return;
            case 14:
                FeedbackReportFragment feedbackReportFragment6 = (FeedbackReportFragment) this.A01;
                GSA gsa2 = feedbackReportFragment6.A0B;
                if (gsa2 != null) {
                    FbUserSession fbUserSession10 = feedbackReportFragment6.A00;
                    if (fbUserSession10 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    GSA.A01(fbUserSession10, gsa2, (ImmutableList) this.A00, true);
                    return;
                }
                return;
            case 15:
                C1GB c1gb = ((C41681s6) this.A00).A02;
                if (c1gb == null || (c89744Gn = ((C32020Exg) c1gb).A01) == null) {
                    return;
                }
                if (i == ((AbstractCollection) this.A01).size()) {
                    boolA0g = AnonymousClass001.A0K();
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(i);
                    boolA0g = C18N.A0g();
                }
                G0N g0n = new G0N();
                g0n.A01 = numValueOf;
                g0n.A00 = boolA0g;
                c89744Gn.A00(g0n);
                return;
            case 16:
                C32996Fgv c32996Fgv = (C32996Fgv) this.A01;
                C34677GdV c34677GdV = (C34677GdV) C273418w.A0D(c32996Fgv.A05);
                c34677GdV.A08.clear();
                c34677GdV.A09.clear();
                C34677GdV c34677GdV2 = (C34677GdV) C273418w.A0D(c32996Fgv.A05);
                c34677GdV2.A06.clear();
                c34677GdV2.A07.clear();
                ((Activity) this.A00).finish();
                return;
            case 17:
                C30607EVz c30607EVz = ((Fx6) this.A00).A00;
                C34229GDq c34229GDq = c30607EVz.A0K;
                User user3 = (User) this.A01;
                c34229GDq.A03(user3);
                C30607EVz.A0G(c30607EVz, null, user3, -1, -1);
                return;
            case 18:
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                Ff1 ff1 = (Ff1) this.A01;
                ThreadSummary threadSummary4 = (ThreadSummary) this.A00;
                String str7 = ff1.A04;
                long j = threadSummary4.A0i.A04;
                if (C2TH.A08(threadSummary4)) {
                    String str8 = "thread_details";
                    switch (str7.hashCode()) {
                        case -855114483:
                            if (!str7.equals("thread_details")) {
                                return;
                            }
                            C273418w.A0G(ff1.A03);
                            fbUserSession = ff1.A00;
                            C24750yX.A0G(fbUserSession, 0);
                            C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 192, 2, 109, 50, C30185ECc.A00(str8));
                            return;
                        case -784302711:
                            if (str7.equals("delete_thread_dialog")) {
                                C273418w.A0G(ff1.A03);
                                fbUserSession = ff1.A00;
                                str8 = "channel_delete_dialog";
                                C24750yX.A0G(fbUserSession, 0);
                                C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 192, 2, 109, 50, C30185ECc.A00(str8));
                                return;
                            }
                            return;
                        case -348845384:
                            if (!str7.equals("thread_settings")) {
                                return;
                            }
                            C273418w.A0G(ff1.A03);
                            fbUserSession = ff1.A00;
                            C24750yX.A0G(fbUserSession, 0);
                            C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 192, 2, 109, 50, C30185ECc.A00(str8));
                            return;
                        case 1930819188:
                            if (str7.equals("thread_menu")) {
                                C273418w.A0G(ff1.A03);
                                fbUserSession = ff1.A00;
                                str8 = "long_press_menu";
                                C24750yX.A0G(fbUserSession, 0);
                                C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 192, 2, 109, 50, C30185ECc.A00(str8));
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            case 19:
                C135656Xq c135656Xq = (C135656Xq) this.A01;
                ((GDD) C273418w.A0D(c135656Xq.A06)).A00(AbstractC22358AkJ.A0B((User) this.A00), "block_dialog_cancel", c135656Xq.A01);
                return;
            case 20:
                C135656Xq c135656Xq2 = (C135656Xq) this.A01;
                if (c135656Xq2.A00 != null) {
                    GDD gdd = (GDD) C273418w.A0D(c135656Xq2.A06);
                    String str9 = ((User) this.A00).A17;
                    gdd.A00(AbstractC93734aB.A09(str9), "block_dialog_ok", c135656Xq2.A01);
                    C135646Xp c135646Xp = c135656Xq2.A00;
                    if (c135646Xp != null) {
                        FbUserSession fbUserSession11 = c135656Xq2.A04;
                        ThreadSummary threadSummary5 = c135646Xp.A00;
                        if (threadSummary5 != null) {
                            c135646Xp.A04 = true;
                            c135646Xp.A03 = "blocked";
                            AbstractC272018e.A05(100608);
                            ThreadKey threadKey6 = threadSummary5.A0i;
                            FNA fna3 = FNA.A0K;
                            EnumC32520FNw enumC32520FNwA01 = GR6.A01(threadSummary5);
                            Long l2 = threadSummary5.A1Y;
                            C24750yX.A0G(enumC32520FNwA01, 4);
                            ((GLE) C1C7.A02(null, fbUserSession11, 82105)).A05(fbUserSession11, new C31762EsC(enumC32520FNwA01, threadKey6, fna3, null, l2, str9, null, C18O.A0e(), true), new GvV(c135646Xp));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ChangeDisplayNameSettingsFragment changeDisplayNameSettingsFragment = (ChangeDisplayNameSettingsFragment) this.A01;
                Name name = (Name) this.A00;
                C1ER c1er = changeDisplayNameSettingsFragment.A04;
                if (c1er == null || (c1es = c1er.A04) == C1ES.INIT || c1es == C1ES.COMPLETED) {
                    if (changeDisplayNameSettingsFragment.A02 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (C18N.A1X(C1CO.A08(), 36326232094497795L)) {
                        ExecutorService executorService = changeDisplayNameSettingsFragment.A09;
                        if (executorService != null) {
                            executorService.execute(new HDD(changeDisplayNameSettingsFragment, name));
                            return;
                        }
                        str = "uiThreadExecutorService";
                    } else {
                        Bundle bundleA0G = C18N.A0G();
                        String strA00 = C18M.A00(1243);
                        EditDisplayNameParams editDisplayNameParams = new EditDisplayNameParams();
                        editDisplayNameParams.A00 = name;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bundleA0G.putParcelable(strA00, editDisplayNameParams);
                        BlueServiceOperationFactory blueServiceOperationFactory = changeDisplayNameSettingsFragment.A03;
                        if (blueServiceOperationFactory == null) {
                            str = "blueServiceOperationFactory";
                        } else {
                            CallerContext callerContextA06 = CallerContext.A06(ChangeDisplayNameSettingsFragment.class);
                            FbUserSession fbUserSession12 = changeDisplayNameSettingsFragment.A02;
                            if (fbUserSession12 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            changeDisplayNameSettingsFragment.A04 = C1EO.A00(bundleA0G, fbUserSession12, callerContextA06, blueServiceOperationFactory, C18M.A00(566), -1582047746).A05(new C34820Gfu(changeDisplayNameSettingsFragment.requireContext(), 2132021930));
                            GPW gpw = changeDisplayNameSettingsFragment.A07;
                            if (gpw != null) {
                                GPW.A01(gpw, "edit_name_change_started");
                                C5LB c5lbA0d = ECH.A0d(changeDisplayNameSettingsFragment.A0E);
                                C1ER c1er2 = changeDisplayNameSettingsFragment.A04;
                                C24750yX.A0F(c1er2);
                                c5lbA0d.A04(new C30632EYr(changeDisplayNameSettingsFragment, 1), C1ER.A00(c1er2, true), "submit_name_change");
                                return;
                            }
                            str = "editProfileLogger";
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
            default:
                return;
        }
    }

    public GUR(Object obj, Object obj2, int i) {
        this.f1766$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
