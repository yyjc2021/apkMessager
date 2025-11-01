package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.integrity.frx.messagepicker.MessagePickerFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes6.dex */
public final class DS2 implements S2B {

    /* renamed from: $t */
    public final int f1301$t;
    public final Object A00;
    public final boolean A01;

    public DS2(int i, Object obj, boolean z) {
        this.f1301$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x00f1, code lost:
    
        if (r5 != false) goto L187;
     */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    @Override // p000X.S2B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        String str;
        C27581Cxz c27581Cxz;
        String str2;
        C41999JtV c41999JtV;
        C205689pL c205689pL;
        C26199CYf c26199CYf;
        C26199CYf c26199CYf2;
        JXR jxr;
        InterfaceC44604KzO interfaceC44604KzO;
        boolean z;
        switch (this.f1301$t) {
            case 0:
                B5Y b5y = (B5Y) this.A00;
                boolean z2 = this.A01;
                DA3 da3A0X = AbstractC22358AkJ.A0X(b5y.A0B);
                b5y.A0D.getValue();
                C0K4 c0k4 = b5y.A0E;
                String strA08 = AiBotCreationViewModel.A08(c0k4);
                C2ON c2onA01 = AiBotCreationViewModel.A01(c0k4);
                String strA07 = AiBotCreationViewModel.A07(c0k4);
                C62112rg c62112rgA02 = DA3.A02(da3A0X);
                if (c62112rgA02.isSampled()) {
                    AbstractC22363AkO.A17(c2onA01, c62112rgA02, strA07, "image_upload_album_selected", strA08);
                }
                CEU ceu = b5y.A02;
                if (ceu != null) {
                    c41999JtV = ceu.A04;
                    break;
                } else {
                    return;
                }
            case 1:
                B4F b4f = (B4F) this.A00;
                boolean z3 = this.A01;
                CET cet = b4f.A04;
                if (cet != null) {
                    str2 = "fbUserSession";
                    FbUserSession fbUserSession = b4f.A01;
                    if (z3) {
                        if (fbUserSession != null) {
                            c26199CYf2 = cet.A03;
                            c41999JtV = c26199CYf2.A06;
                            if (c41999JtV != null || (jxr = c41999JtV.A0P) == null || (interfaceC44604KzO = jxr.A08) == null) {
                                return;
                            }
                            interfaceC44604KzO.BjH();
                            return;
                        }
                    } else if (fbUserSession != null) {
                        c26199CYf = cet.A03;
                        c41999JtV = c26199CYf.A06;
                        if (c41999JtV == null) {
                            c41999JtV.A06();
                            return;
                        }
                        return;
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return;
            case 2:
                B4I b4i = (B4I) this.A00;
                boolean z4 = this.A01;
                CES ces = b4i.A04;
                if (ces != null) {
                    str2 = "fbUserSession";
                    FbUserSession fbUserSession2 = b4i.A01;
                    if (z4) {
                        if (fbUserSession2 != null) {
                            c26199CYf2 = ces.A03;
                            c41999JtV = c26199CYf2.A06;
                            if (c41999JtV != null) {
                                return;
                            } else {
                                return;
                            }
                        }
                    } else if (fbUserSession2 != null) {
                        c26199CYf = ces.A03;
                        c41999JtV = c26199CYf.A06;
                        if (c41999JtV == null) {
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return;
            case 3:
                boolean z5 = this.A01;
                C25037BpS c25037BpS = (C25037BpS) this.A00;
                CLH[] clhArr = C25037BpS.A08;
                C23364B5k c23364B5k = c25037BpS.A01;
                if (z5) {
                    InterfaceC44599KzJ interfaceC44599KzJ = c23364B5k.A02;
                    if (interfaceC44599KzJ != null) {
                        interfaceC44599KzJ.AOh(null, C0RG.A0F);
                        return;
                    }
                    return;
                }
                C18N.A1I(C18P.A0W().edit(), C18O.A0K(C1DM.A0c, String.valueOf(c23364B5k.A00)), true);
                C27438Cv6 c27438Cv6 = (C27438Cv6) C273418w.A0D(c23364B5k.A09);
                CLH clh = ((C27581Cxz) C273418w.A0D(c23364B5k.A0A)).A00().A01;
                String strValueOf = String.valueOf(c23364B5k.A00);
                String str3 = c23364B5k.A03;
                String str4 = c23364B5k.A04;
                if (str4 == null) {
                    str2 = "parentSurface";
                } else {
                    C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(c27438Cv6.A00);
                    if (clh == null) {
                        str = null;
                        c22724AqUA0S.A03(new CommunityMessagingLoggerModel(!str4.equals("thread_view") ? CO8.A0m : str4.equals("qp_banner") ? CO8.A0c : null, null, str3, null, null, null, str, "rsvp_sheet", "event_rsvp_sheet_respond", null, null, C18O.A0x("event_id", strValueOf)));
                        C27224Cqt c27224Cqt = (C27224Cqt) C273418w.A0D(c23364B5k.A0B);
                        long j = c23364B5k.A00;
                        long j2 = c23364B5k.A01;
                        FbUserSession fbUserSessionA0L = C18P.A0L(c23364B5k);
                        C24750yX.A0G(fbUserSessionA0L, 2);
                        c27581Cxz = c27224Cqt.A00;
                        str2 = "uiModel";
                        if (c27581Cxz != null) {
                            CLH clh2 = c27581Cxz.A00().A01;
                            if (clh2 != null) {
                                C273418w.A0G(c27224Cqt.A02);
                                C27581Cxz c27581Cxz2 = c27224Cqt.A00;
                                if (c27581Cxz2 != null) {
                                    CLH clh3 = c27581Cxz2.A00().A00;
                                    C24750yX.A0G(clh3, 3);
                                    MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSessionA0L, 65699);
                                    int i = clh2.value;
                                    int i2 = clh3.value;
                                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59054ThT(mailboxFeature, mailboxFutureImplA04, i, i2, 0, j, j2), false);
                                }
                            }
                            InterfaceC44599KzJ interfaceC44599KzJ2 = c23364B5k.A02;
                            if (interfaceC44599KzJ2 != null) {
                                interfaceC44599KzJ2.AOh(null, C0RG.A0D);
                                return;
                            }
                            return;
                        }
                    } else {
                        int iOrdinal = clh.ordinal();
                        if (iOrdinal == 1) {
                            str = "going_button";
                        } else if (iOrdinal == 4 || iOrdinal == 2) {
                            str = "maybe_button";
                        } else if (iOrdinal == 5 || iOrdinal == 3) {
                            str = "not_going_button";
                        }
                        c22724AqUA0S.A03(new CommunityMessagingLoggerModel(!str4.equals("thread_view") ? CO8.A0m : str4.equals("qp_banner") ? CO8.A0c : null, null, str3, null, null, null, str, "rsvp_sheet", "event_rsvp_sheet_respond", null, null, C18O.A0x("event_id", strValueOf)));
                        C27224Cqt c27224Cqt2 = (C27224Cqt) C273418w.A0D(c23364B5k.A0B);
                        long j3 = c23364B5k.A00;
                        long j22 = c23364B5k.A01;
                        FbUserSession fbUserSessionA0L2 = C18P.A0L(c23364B5k);
                        C24750yX.A0G(fbUserSessionA0L2, 2);
                        c27581Cxz = c27224Cqt2.A00;
                        str2 = "uiModel";
                        if (c27581Cxz != null) {
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 4:
                if (this.A01) {
                    C9MG c9mg = (C9MG) this.A00;
                    String strA0j = AnonymousClass001.A0j(AnonymousClass001.A13(c9mg.A02.A00.entrySet().iterator()));
                    C24750yX.A0F(strA0j);
                    if (strA0j.length() <= 0 || (c205689pL = c9mg.A01) == null) {
                        return;
                    }
                    MessagePickerFragment messagePickerFragment = c205689pL.A00;
                    C27261CrZ c27261CrZ = messagePickerFragment.A01;
                    if (c27261CrZ != null) {
                        InterfaceC44543KyP interfaceC44543KyP = c27261CrZ.A01;
                        C36443HSz c36443HSz = new C36443HSz();
                        c36443HSz.A04(AbstractC16250gj.A1D(strA0j), 0);
                        c36443HSz.A04(c27261CrZ.A03, 1);
                        c36443HSz.A04(c27261CrZ.A02, 2);
                        AbstractC36680HbT.A00(c27261CrZ.A00, c36443HSz.A01(), interfaceC44543KyP);
                    }
                    messagePickerFragment.A10();
                    return;
                }
                return;
            default:
                F4I f4i = (F4I) this.A00;
                Context context = f4i.getContext();
                if (f4i.A04 == null || context == null || F4I.A01(f4i) == null) {
                    return;
                }
                C32996Fgv c32996FgvA01 = F4I.A01(f4i);
                if (c32996FgvA01 == null) {
                    throw AnonymousClass001.A0O();
                }
                if (f4i.A02 == null) {
                    str2 = "fbUserSession";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                boolean z6 = this.A01;
                GUS gus = new GUS(f4i, 60);
                if (!z6) {
                    z = C18N.A1X(C1CO.A03(), 72340842836203462L);
                }
                C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(c32996FgvA01.A02)).A04(context);
                c23061AwOA04.A0M(z ? 2132027579 : 2132027578);
                c23061AwOA04.A05(z ? 2132027575 : 2132027574);
                c23061AwOA04.A0K(false);
                c23061AwOA04.A0D(gus, z ? 2132027577 : 2132027576);
                c23061AwOA04.A0B(null, 2132027314);
                c23061AwOA04.A03();
                return;
        }
    }
}
