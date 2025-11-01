package p000X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.edithistory.SearchClearAllHistoryDialogFragment;
import com.facebook.messaging.search.singlepickerview.SinglePickerSearchView;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.users.displayname.ChangeDisplayNameSettingsActivity;
import com.facebook.messaging.users.displayname.ChangeDisplayNameSettingsFragment;
import com.facebook.messaging.wellbeing.safetyecosystem.authenticinteractions.ondevicesafetydetection.userconsent.view.ScamDetectionUpsellNuxFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;
import com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet.BlockUserBottomSheetFragment;
import com.facebook.messaging.wellbeing.selfremediation.groupignore.nux.GroupIgnoreNuxFragment;
import com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.threadsettingsrow.IgnoreMessagesThreadSettingsRow;
import com.facebook.messaging.wellbeing.selfremediation.restrict.nux.blocknux.NotReadyToBlockRestrictNuxFragment;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.messenger.common.contactselector.PaymentContactSelectorActivity;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.smartcapture.logging.SelfieCaptureLogger;
import com.facebook.smartcapture.logging.SelfieCaptureLoggingEvents;
import com.facebook.smartcapture.p109ui.DefaultSelfieCaptureUi;
import com.facebook.smartcapture.view.BaseSelfieCaptureActivity;
import com.facebook.smartcapture.view.SelfieReviewActivity;
import com.facebook.user.model.User;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Gah */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34509Gah implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1795$t;
    public final Object A00;

    public ViewOnClickListenerC34509Gah(Object obj, int i) {
        this.f1795$t = i;
        this.A00 = obj;
    }

    public static ViewOnClickListenerC34509Gah A00(Object obj, int i) {
        return new ViewOnClickListenerC34509Gah(obj, i);
    }

    public static HMD A01(ViewOnClickListenerC34509Gah viewOnClickListenerC34509Gah) {
        return (HMD) ((AbstractC32375FDl) viewOnClickListenerC34509Gah.A00).A00.get();
    }

    public static void A02(View view, Object obj, int i) {
        view.setOnClickListener(new ViewOnClickListenerC34509Gah(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:658:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:708:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x087f  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x09ca  */
    /* JADX WARN: Removed duplicated region for block: B:792:0x0a54  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws NumberFormatException {
        int iA05;
        int i;
        String str;
        String str2;
        FbUserSession fbUserSession;
        Context contextRequireContext;
        C140926iV c140926iVA0K;
        Uri uriA00;
        String str3;
        BlockUserPersistingState blockUserPersistingState;
        AbstractC32837Fd4 abstractC32837Fd4;
        FbUserSession fbUserSession2;
        C31762EsC c31762EsC;
        Integer num;
        Context context;
        int i2;
        String string;
        InterfaceC36385HQk interfaceC36385HQk;
        GLE gle;
        FbUserSession fbUserSession3;
        C31762EsC c31762EsC2;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        HOO hoo;
        EOS c32382FDs;
        Context context2;
        LayoutInflater layoutInflaterFrom;
        int i3;
        HMC hmc;
        DefaultSelfieCaptureUi defaultSelfieCaptureUi;
        HOO hoo2;
        switch (this.f1795$t) {
            case 0:
                iA05 = C0DX.A05(583503543);
                Fragment fragment = (Fragment) this.A00;
                EL0 el0 = EVm.A0J;
                new SearchClearAllHistoryDialogFragment().A0x(fragment.getChildFragmentManager(), "clear_all_history_dialog");
                i = 1751155507;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(-256450975);
                ((C25049Bpe) this.A00).A01.A00.A0z();
                i = -1589000630;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(1324227493);
                InterfaceC36377HQc interfaceC36377HQc = (InterfaceC36377HQc) ((EMP) this.A00).A0D.get();
                if (interfaceC36377HQc != null) {
                    interfaceC36377HQc.Cfb();
                }
                i = -460586749;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                EWB.A03(((GE7) this.A00).A0C.A00, C0RG.A01);
                return;
            case 4:
                iA05 = C0DX.A05(577684507);
                SinglePickerSearchView singlePickerSearchView = (SinglePickerSearchView) this.A00;
                LinearLayout.LayoutParams layoutParams = SinglePickerSearchView.A03;
                View.OnClickListener onClickListener = singlePickerSearchView.A00;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                i = -1491268925;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                ((EW4) this.A00).Bqr();
                return;
            case 6:
                EW4 ew4 = ((C33920Fy9) this.A00).A00;
                ew4.A0H.CfU(true);
                EW4.A07(ew4);
                View view2 = ew4.mView;
                if (view2 != null) {
                    AbstractC1072652a.A01(view2);
                    return;
                }
                return;
            case 7:
                iA05 = C0DX.A05(-340247874);
                ((InterfaceC36406HRg) this.A00).CSa();
                i = -572403525;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(-629665171);
                Activity activity = (Activity) this.A00;
                activity.setResult(0, AbstractC76803hP.A03());
                activity.finish();
                i = 1989426741;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(-1406784836);
                ((C6Y4) this.A00).A00();
                i = 907199955;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(1600412707);
                View.OnClickListener onClickListener2 = ((C32400FFo) this.A00).A01;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
                i = 1581750664;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(-381977189);
                ((ChangeDisplayNameSettingsActivity) this.A00).onBackPressed();
                i = 2085350520;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(905534513);
                ChangeDisplayNameSettingsFragment.A01((ChangeDisplayNameSettingsFragment) this.A00);
                i = 1272622206;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(-24295737);
                ScamDetectionUpsellNuxFragment scamDetectionUpsellNuxFragment = (ScamDetectionUpsellNuxFragment) this.A00;
                scamDetectionUpsellNuxFragment.A04 = true;
                C34417GQj c34417GQj = scamDetectionUpsellNuxFragment.A02;
                if (c34417GQj == null) {
                    str = "scamDetectionLogger";
                } else {
                    FOB fob = FOB.SCAM_DETECTION_ON_PAGE;
                    ThreadKey threadKey3 = scamDetectionUpsellNuxFragment.A01;
                    str = "threadKey";
                    if (threadKey3 != null) {
                        c34417GQj.A04(fob, threadKey3);
                        FbUserSession fbUserSession4 = scamDetectionUpsellNuxFragment.A00;
                        if (fbUserSession4 == null) {
                            str = "fbUserSession";
                        } else {
                            D4W d4w = new D4W(fbUserSession4, scamDetectionUpsellNuxFragment.requireContext());
                            String str4 = scamDetectionUpsellNuxFragment.A03;
                            if (str4 == null) {
                                str = "otherUserId";
                            } else {
                                ThreadKey threadKey4 = scamDetectionUpsellNuxFragment.A01;
                                if (threadKey4 != null) {
                                    d4w.A00(scamDetectionUpsellNuxFragment, str4, AbstractC93744aC.A0n(threadKey4));
                                    scamDetectionUpsellNuxFragment.A0z();
                                    i = 2039215726;
                                    C0DX.A0B(i, iA05);
                                    return;
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 14:
                iA05 = C0DX.A05(221073438);
                F4G f4g = (F4G) this.A00;
                str = "fbUserSession";
                if (f4g.A00 != null) {
                    String strA0k = C18O.A0k(C1CO.A03(), 72906318230389270L);
                    GTB gtbA0W = AbstractC22359AkK.A0W();
                    FbUserSession fbUserSession5 = f4g.A00;
                    if (fbUserSession5 != null) {
                        gtbA0W.A0B(f4g.requireContext(), AbstractC93734aB.A0H(strA0k), fbUserSession5);
                        i = -344233500;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 15:
                iA05 = C0DX.A05(751812949);
                C34150G9l c34150G9l = (C34150G9l) this.A00;
                GTD gtd = c34150G9l.A00;
                User user = c34150G9l.A01;
                if (GTD.A0E(gtd)) {
                    C27760D2v.A00((C27760D2v) C273418w.A0D(gtd.A06), "learn_more_tapped", null);
                    BlockUserFragment blockUserFragmentA02 = GTD.A02(gtd);
                    C34356GJr c34356GJr = (C34356GJr) AbstractC272018e.A05(100598);
                    str2 = "fbUserSession";
                    if (!user.A0D()) {
                        if (AbstractC93754aD.A1Y(blockUserFragmentA02.A0E) || user.A05) {
                            fbUserSession = blockUserFragmentA02.A00;
                            if (fbUserSession != null) {
                                contextRequireContext = blockUserFragmentA02.requireContext();
                                c140926iVA0K = ECH.A0K(c34356GJr.A01);
                                uriA00 = C34356GJr.A00(c34356GJr, "/help/messenger-app/863157058843539/ref=learn_more");
                                str3 = "BlockUtils.openLearnMoreLinkForBlockInMSplitThread";
                                c140926iVA0K.A0M(contextRequireContext, uriA00, fbUserSession, str3);
                                C34447GSv c34447GSv = (C34447GSv) gtd.A0Q.getValue();
                                ThreadKey threadKeyA00 = GTD.A00(gtd);
                                blockUserPersistingState = gtd.A0N;
                                str2 = "state";
                                if (blockUserPersistingState != null) {
                                }
                            }
                        } else {
                            FbUserSession fbUserSession6 = blockUserFragmentA02.A00;
                            if (fbUserSession6 != null) {
                                c34356GJr.A01(fbUserSession6, blockUserFragmentA02.requireContext());
                                C34447GSv c34447GSv2 = (C34447GSv) gtd.A0Q.getValue();
                                ThreadKey threadKeyA002 = GTD.A00(gtd);
                                blockUserPersistingState = gtd.A0N;
                                str2 = "state";
                                if (blockUserPersistingState != null) {
                                }
                            }
                        }
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    fbUserSession = blockUserFragmentA02.A00;
                    if (fbUserSession != null) {
                        contextRequireContext = blockUserFragmentA02.requireContext();
                        c140926iVA0K = ECH.A0K(c34356GJr.A01);
                        uriA00 = C34356GJr.A00(c34356GJr, "/help/messenger-app/3115643275145823/ref=learn_more");
                        str3 = "BlockUtils.openLearnMoreLinkForPageBlock";
                        c140926iVA0K.A0M(contextRequireContext, uriA00, fbUserSession, str3);
                        C34447GSv c34447GSv22 = (C34447GSv) gtd.A0Q.getValue();
                        ThreadKey threadKeyA0022 = GTD.A00(gtd);
                        blockUserPersistingState = gtd.A0N;
                        str2 = "state";
                        if (blockUserPersistingState != null) {
                            String str5 = blockUserPersistingState.A04.f3830id;
                            C24750yX.A0C(str5);
                            BlockUserPersistingState blockUserPersistingState2 = gtd.A0N;
                            if (blockUserPersistingState2 != null) {
                                FNA fnaA00 = blockUserPersistingState2.A00();
                                C24750yX.A0C(fnaA00);
                                EnumC32520FNw enumC32520FNw = gtd.A01;
                                if (enumC32520FNw == null) {
                                    str2 = "sourceType";
                                } else {
                                    BlockUserPersistingState blockUserPersistingState3 = gtd.A0N;
                                    if (blockUserPersistingState3 != null) {
                                        EnumC32502FMu enumC32502FMuA01 = blockUserPersistingState3.A01();
                                        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c34447GSv22.A01), C18M.A00(1716)), MinidumpReader.MODULE_FULL_SIZE);
                                        if (C0JZ.A00(c56332fOA0I)) {
                                            ECI.A1F(c56332fOA0I, fnaA00);
                                            C34447GSv.A05(c56332fOA0I, threadKeyA0022, c34447GSv22, enumC32502FMuA01, str5);
                                            if (threadKeyA0022 != null) {
                                                long jA0w = threadKeyA0022.A0w();
                                                if (Long.valueOf(jA0w) == null) {
                                                    jA0w = 0;
                                                }
                                                ECJ.A0w(c56332fOA0I, enumC32520FNw, jA0w);
                                            }
                                            C0DX.A0B(i, iA05);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                i = -1072794361;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(1498118251);
                C24750yX.A0G(view, 0);
                C34408GPy c34408GPy = (C34408GPy) this.A00;
                if (c34408GPy.A0T == C0RG.A0Y) {
                    User user2 = c34408GPy.A0S;
                    int iOrdinal = user2.A02().ordinal();
                    if (iOrdinal == 2) {
                        C34408GPy.A01(c34408GPy, 5);
                        c34408GPy.A0T = C0RG.A01;
                        abstractC32837Fd4 = (AbstractC32837Fd4) C273418w.A0D(c34408GPy.A07);
                        fbUserSession2 = c34408GPy.A03;
                        String str6 = c34408GPy.A0U;
                        if (str6 != null) {
                            String strA00 = C34408GPy.A00(c34408GPy);
                            ThreadSummary threadSummary = c34408GPy.A0I;
                            ThreadKey threadKey5 = threadSummary != null ? threadSummary.A0i : null;
                            FNA fna = c34408GPy.A0J;
                            EnumC32502FMu enumC32502FMu = c34408GPy.A0K;
                            EnumC32520FNw enumC32520FNwA00 = c34408GPy.A02;
                            if (enumC32520FNwA00 == null) {
                                C273418w.A0G(c34408GPy.A0E);
                                enumC32520FNwA00 = GR6.A00(threadSummary != null ? threadSummary.A0i : null);
                            }
                            c31762EsC = new C31762EsC(enumC32520FNwA00, threadKey5, fna, enumC32502FMu, null, strA00, null, str6, false);
                            abstractC32837Fd4.A01(fbUserSession2, c31762EsC, c34408GPy.A0N);
                            num = c34408GPy.A0T;
                            if (num != C0RG.A00) {
                            }
                        }
                        str2 = "requestId";
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    if (iOrdinal == 1) {
                        C34408GPy.A01(c34408GPy, 6);
                        c34408GPy.A0T = C0RG.A0N;
                        gle = (GLE) C273418w.A0D(c34408GPy.A0A);
                        fbUserSession3 = c34408GPy.A03;
                        String str7 = c34408GPy.A0U;
                        if (str7 != null) {
                            String strA002 = C34408GPy.A00(c34408GPy);
                            ThreadSummary threadSummary2 = c34408GPy.A0I;
                            ThreadKey threadKey6 = threadSummary2 != null ? threadSummary2.A0i : null;
                            FNA fna2 = c34408GPy.A0J;
                            EnumC32502FMu enumC32502FMu2 = c34408GPy.A0K;
                            EnumC32520FNw enumC32520FNwA002 = c34408GPy.A02;
                            if (enumC32520FNwA002 == null) {
                                C273418w.A0G(c34408GPy.A0E);
                                enumC32520FNwA002 = GR6.A00(threadSummary2 != null ? threadSummary2.A0i : null);
                            }
                            c31762EsC2 = new C31762EsC(enumC32520FNwA002, threadKey6, fna2, enumC32502FMu2, null, strA002, null, str7, false);
                            gle.A05(fbUserSession3, c31762EsC2, c34408GPy.A0O);
                            num = c34408GPy.A0T;
                            if (num != C0RG.A00) {
                            }
                        }
                        str2 = "requestId";
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    if (AbstractC34394GLv.A01(user2)) {
                        C34408GPy.A01(c34408GPy, 1);
                        c34408GPy.A0T = C0RG.A0C;
                        gle = (GLE) C273418w.A0D(c34408GPy.A0A);
                        fbUserSession3 = c34408GPy.A03;
                        String str8 = c34408GPy.A0U;
                        if (str8 != null) {
                            String strA003 = C34408GPy.A00(c34408GPy);
                            ThreadSummary threadSummary3 = c34408GPy.A0I;
                            ThreadKey threadKey7 = threadSummary3 != null ? threadSummary3.A0i : null;
                            FNA fna3 = c34408GPy.A0J;
                            EnumC32502FMu enumC32502FMu3 = c34408GPy.A0K;
                            EnumC32520FNw enumC32520FNwA003 = c34408GPy.A02;
                            if (enumC32520FNwA003 == null) {
                                C273418w.A0G(c34408GPy.A0E);
                                enumC32520FNwA003 = GR6.A00(threadSummary3 != null ? threadSummary3.A0i : null);
                            }
                            c31762EsC2 = new C31762EsC(enumC32520FNwA003, threadKey7, fna3, enumC32502FMu3, null, strA003, null, str8, true);
                            gle.A05(fbUserSession3, c31762EsC2, c34408GPy.A0O);
                            num = c34408GPy.A0T;
                            if (num != C0RG.A00 || num == C0RG.A0C) {
                                context = c34408GPy.A00;
                                i2 = 2132019272;
                            } else {
                                if (num == C0RG.A01 || num == C0RG.A0N) {
                                    context = c34408GPy.A00;
                                    i2 = 2132034804;
                                }
                                interfaceC36385HQk = c34408GPy.A0P;
                                if (interfaceC36385HQk != null) {
                                    interfaceC36385HQk.Bnf(c34408GPy.A0T);
                                }
                            }
                            string = context.getString(i2);
                            if (string != null) {
                                view.announceForAccessibility(string);
                            }
                            interfaceC36385HQk = c34408GPy.A0P;
                            if (interfaceC36385HQk != null) {
                            }
                        }
                    } else {
                        C34408GPy.A01(c34408GPy, 0);
                        c34408GPy.A0T = C0RG.A00;
                        abstractC32837Fd4 = (AbstractC32837Fd4) C273418w.A0D(c34408GPy.A07);
                        fbUserSession2 = c34408GPy.A03;
                        String str9 = c34408GPy.A0U;
                        if (str9 != null) {
                            String strA004 = C34408GPy.A00(c34408GPy);
                            ThreadSummary threadSummary4 = c34408GPy.A0I;
                            ThreadKey threadKey8 = threadSummary4 != null ? threadSummary4.A0i : null;
                            FNA fna4 = c34408GPy.A0J;
                            EnumC32502FMu enumC32502FMu4 = c34408GPy.A0K;
                            EnumC32520FNw enumC32520FNwA004 = c34408GPy.A02;
                            if (enumC32520FNwA004 == null) {
                                C273418w.A0G(c34408GPy.A0E);
                                enumC32520FNwA004 = GR6.A00(threadSummary4 != null ? threadSummary4.A0i : null);
                            }
                            c31762EsC = new C31762EsC(enumC32520FNwA004, threadKey8, fna4, enumC32502FMu4, null, strA004, null, str9, true);
                            abstractC32837Fd4.A01(fbUserSession2, c31762EsC, c34408GPy.A0N);
                            num = c34408GPy.A0T;
                            if (num != C0RG.A00) {
                                context = c34408GPy.A00;
                                i2 = 2132019272;
                                string = context.getString(i2);
                                if (string != null) {
                                }
                                interfaceC36385HQk = c34408GPy.A0P;
                                if (interfaceC36385HQk != null) {
                                }
                            }
                        }
                    }
                    str2 = "requestId";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                    C0DX.A0B(i, iA05);
                    return;
                }
                i = -1177509979;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(-444755273);
                C34408GPy c34408GPy2 = (C34408GPy) this.A00;
                C34408GPy.A01(c34408GPy2, 2);
                ((C187228rQ) C273418w.A0D(c34408GPy2.A08)).A04(c34408GPy2.A00, AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/204908296312159?ref=learn_more"), c34408GPy2.A03, EnumC93794aH.A1V);
                i = 84113238;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(-31270228);
                C34408GPy c34408GPy3 = (C34408GPy) this.A00;
                C34408GPy.A01(c34408GPy3, 3);
                CHG chg = MigBottomSheetDialogFragment.A00;
                C0X0 c0x0 = c34408GPy3.A01;
                User user3 = c34408GPy3.A0S;
                FNA fna5 = c34408GPy3.A0J;
                ThreadSummary threadSummary5 = c34408GPy3.A0I;
                AbstractC93764aE.A13(c0x0, user3, fna5);
                long jA0B = AbstractC22358AkJ.A0B(user3);
                String strA0z = AbstractC22353AkE.A0z(user3);
                FOX foxA01 = fna5.A01();
                Long l = null;
                if (threadSummary5 != null) {
                    threadKey = threadSummary5.A0i;
                    l = threadSummary5.A1Y;
                } else {
                    threadKey = null;
                }
                C31761EsB c31761EsB = new C31761EsB(foxA01, null, threadKey, l, strA0z, 48, jA0B);
                NotReadyToBlockRestrictNuxFragment notReadyToBlockRestrictNuxFragment = new NotReadyToBlockRestrictNuxFragment();
                notReadyToBlockRestrictNuxFragment.A00 = c31761EsB;
                notReadyToBlockRestrictNuxFragment.A02 = user3;
                if (!c0x0.A1S() && !c0x0.A0B) {
                    notReadyToBlockRestrictNuxFragment.A0x(c0x0, "not_ready_to_block_restrict_nux_fragment");
                }
                BlockUserBottomSheetFragment blockUserBottomSheetFragment = c34408GPy3.A0M;
                if (blockUserBottomSheetFragment != null) {
                    blockUserBottomSheetFragment.A0z();
                }
                i = -1911859032;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(-1851065425);
                AbstractC22352AkD.A1Q(this.A00);
                i = 83006077;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(-1601436307);
                GroupIgnoreNuxFragment groupIgnoreNuxFragment = (GroupIgnoreNuxFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSessionA0L = C18P.A0L(groupIgnoreNuxFragment);
                ThreadSummary threadSummary6 = groupIgnoreNuxFragment.A01;
                if (threadSummary6 != null && (threadKey2 = threadSummary6.A0i) != null) {
                    GQY gqy = groupIgnoreNuxFragment.A02;
                    if (gqy == null) {
                        str2 = "msysSdkMutationService";
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    gqy.A03(threadKey2);
                    if (groupIgnoreNuxFragment.A00 != null) {
                        InterfaceC12540aG interfaceC12540aGA0J = C18P.A0J(fbUserSessionA0L);
                        String strA005 = C18M.A00(1400);
                        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aGA0J, strA005);
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, strA005);
                            C2M9 c2m9 = threadKey2.A06;
                            if (c2m9 != null) {
                                int iOrdinal2 = c2m9.ordinal();
                                int i4 = 1;
                                if (iOrdinal2 != 1) {
                                    i4 = 4;
                                    if (iOrdinal2 != 13) {
                                        i4 = 0;
                                    }
                                }
                                C62112rg.A07(c62112rgA0A, "thread_type", i4);
                                AbstractC93734aB.A1M(c62112rgA0A, "long_press");
                                c62112rgA0A.Beo();
                            }
                            C0DX.A0B(i, iA05);
                            return;
                        }
                    }
                }
                groupIgnoreNuxFragment.A10();
                i = -1307600401;
                C0DX.A0B(i, iA05);
                return;
            case 21:
                iA05 = C0DX.A05(-711084267);
                C09Z c09z = (C09Z) this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                c09z.A10();
                i = -860005000;
                C0DX.A0B(i, iA05);
                return;
            case 22:
                iA05 = C0DX.A05(1583549400);
                IgnoreMessagesThreadSettingsRow ignoreMessagesThreadSettingsRow = (IgnoreMessagesThreadSettingsRow) this.A00;
                ThreadSummary threadSummary7 = ignoreMessagesThreadSettingsRow.A05;
                if (threadSummary7 == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A0B(1798480578, iA05);
                    throw illegalStateExceptionA0O;
                }
                C0X0 c0x02 = ignoreMessagesThreadSettingsRow.A01;
                if (C0A8.A01(c0x02)) {
                    long jGenerateNewFlowId = AbstractC93744aC.A0O(ignoreMessagesThreadSettingsRow.A03).generateNewFlowId(57147395);
                    C18O.A1I(AbstractC93744aC.A0O(ignoreMessagesThreadSettingsRow.A03), "thread_settings_row", jGenerateNewFlowId, false);
                    FbUserSession fbUserSession7 = ignoreMessagesThreadSettingsRow.A02;
                    FNA fna6 = FNA.A0c;
                    C24750yX.A0G(fbUserSession7, 0);
                    ECJ.A0s(c0x02, threadSummary7, fna6, jGenerateNewFlowId);
                }
                i = 1329072366;
                C0DX.A0B(i, iA05);
                return;
            case 23:
                iA05 = C0DX.A05(-1528887594);
                G55 g55 = (G55) this.A00;
                ((GLK) C273418w.A0D(g55.A03)).A02(g55.A04);
                NotReadyToBlockRestrictNuxFragment notReadyToBlockRestrictNuxFragment2 = g55.A05;
                if (notReadyToBlockRestrictNuxFragment2 != null) {
                    notReadyToBlockRestrictNuxFragment2.A0z();
                }
                i = 405304020;
                C0DX.A0B(i, iA05);
                return;
            case 24:
                iA05 = C0DX.A05(108758131);
                G55 g552 = (G55) this.A00;
                G55.A00(g552, new HIs(C273418w.A0D(g552.A02), 5));
                NotReadyToBlockRestrictNuxFragment notReadyToBlockRestrictNuxFragment3 = g552.A05;
                if (notReadyToBlockRestrictNuxFragment3 != null) {
                    notReadyToBlockRestrictNuxFragment3.A0z();
                }
                i = 823188841;
                C0DX.A0B(i, iA05);
                return;
            case 25:
                iA05 = C0DX.A05(419360802);
                G5s g5s = ((EVW) this.A00).A01;
                if (g5s == null) {
                    str2 = "presenter";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                EVW evw = g5s.A0B;
                if (evw != null) {
                    evw.A06.getValue();
                    GGI.A00(evw.requireView(), null, null);
                }
                i = 98305248;
                C0DX.A0B(i, iA05);
                return;
            case 26:
                iA05 = C0DX.A05(687006195);
                F4F f4f = (F4F) this.A00;
                C34106G5n c34106G5n = f4f.A04;
                if (c34106G5n == null) {
                    str = "presenter";
                } else {
                    ReachabilitySetting reachabilitySetting = f4f.A05;
                    if (reachabilitySetting != null) {
                        String str10 = reachabilitySetting.A09;
                        if (str10 != null && str10.length() != 0) {
                            GRg gRg = (GRg) C273418w.A0D(c34106G5n.A07);
                            FbUserSession fbUserSession8 = c34106G5n.A01;
                            String str11 = reachabilitySetting.A06;
                            C24750yX.A0C(str11);
                            gRg.A05(reachabilitySetting.A00(), str11, str10);
                            c34106G5n.A09.A1e();
                            ((C34134G8l) C273418w.A0D(c34106G5n.A02)).A00(c34106G5n.A00, fbUserSession8, new GvM(c34106G5n, reachabilitySetting), str10);
                        } else if (reachabilitySetting.A00() == EnumC32498FMq.TEEN_VIEW_ONLY_IN_COOLDOWN) {
                            F4F f4f2 = c34106G5n.A09;
                            C44827L7j c44827L7j = (C44827L7j) C273418w.A0D(f4f2.A0C);
                            Context contextRequireContext2 = f4f2.requireContext();
                            C0X0 c0x03 = f4f2.mFragmentManager;
                            C24750yX.A0C(c0x03);
                            C44827L7j.A02(contextRequireContext2, c0x03, f4f2.A0B, c44827L7j, AbstractC165607oQ.A0D("com.bloks.www.fb-and-messenger.family_center.supervision_cooldown_teen_view").A00(), 100, 32);
                        }
                        i = -1408844627;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "reachabilitySetting";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 27:
                iA05 = C0DX.A05(994254790);
                ((HOE) this.A00).CBX();
                i = 1325120854;
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(-822839843);
                ((PaymentContactSelectorActivity) this.A00).onBackPressed();
                i = 1652869544;
                C0DX.A0B(i, iA05);
                return;
            case 29:
                iA05 = C0DX.A05(-1669141664);
                WeakReference weakReference = ((P4e) this.A00).A00;
                if (weakReference != null && (hoo = (HOO) weakReference.get()) != null) {
                    hoo.BsB();
                }
                i = -2048812890;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = C0DX.A05(-1424317333);
                FragmentActivity activity2 = ((Fragment) this.A00).getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                }
                i = 2046252102;
                C0DX.A0B(i, iA05);
                return;
            case 31:
                iA05 = C0DX.A05(-1952004501);
                WeakReference weakReference2 = ((P4e) this.A00).A00;
                if (weakReference2 == null) {
                    i = -1520904318;
                } else {
                    HOO hoo3 = (HOO) weakReference2.get();
                    if (hoo3 != null) {
                        hoo3.BsB();
                    }
                    i = -398288093;
                }
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(1234532060);
                FragmentActivity activity3 = ((Fragment) this.A00).getActivity();
                if (activity3 != null) {
                    activity3.onBackPressed();
                }
                i = -556650708;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = C0DX.A05(-1032372612);
                ((C37302Hmr) this.A00).A00();
                i = -1388299285;
                C0DX.A0B(i, iA05);
                return;
            case 34:
                iA05 = C0DX.A05(-1615920521);
                P4f p4f = (P4f) this.A00;
                ArrayList arrayList = p4f.A0X;
                C24750yX.A0K(arrayList, "null cannot be cast to non-null type java.util.ArrayList<android.view.View>");
                Iterator itA0z = C18N.A0z(arrayList);
                while (itA0z.hasNext()) {
                    ((View) C18N.A0o(itA0z)).setVisibility(0);
                }
                AbstractC93754aD.A17(p4f.A0A);
                i = 724665610;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(-323631049);
                ((Fragment) this.A00).requireActivity().onBackPressed();
                i = 1510345719;
                C0DX.A0B(i, iA05);
                return;
            case 36:
                iA05 = C0DX.A05(909722139);
                P4f p4f2 = (P4f) this.A00;
                ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA00 = A00(p4f2, 35);
                Context contextRequireContext3 = p4f2.requireContext();
                C24750yX.A0K(contextRequireContext3, C18M.A00(2));
                View view3 = p4f2.A08;
                C24750yX.A0K(view3, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) view3;
                ArrayList arrayList2 = p4f2.A0X;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                int childCount = viewGroup.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    if (childAt.getVisibility() == 0) {
                        childAt.setVisibility(8);
                        ArrayList arrayList3 = p4f2.A0X;
                        if (arrayList3 != null) {
                            arrayList3.add(childAt);
                        }
                    }
                }
                if (p4f2.A0T == null) {
                    if (p4f2 instanceof P4c) {
                        c32382FDs = new FDt(contextRequireContext3);
                        context2 = c32382FDs.getContext();
                        layoutInflaterFrom = LayoutInflater.from(context2);
                        i3 = C01932._name_removed__res_0x7f1e081a;
                    } else {
                        c32382FDs = new C32382FDs(contextRequireContext3);
                        context2 = c32382FDs.getContext();
                        layoutInflaterFrom = LayoutInflater.from(context2);
                        i3 = C01932._name_removed__res_0x7f1e070c;
                    }
                    layoutInflaterFrom.inflate(i3, (ViewGroup) c32382FDs, true);
                    C24750yX.A0C(context2);
                    ECL.A0E(context2, c32382FDs, R.id._name_removed__res_0x7f0b1390);
                    p4f2.A0T = c32382FDs;
                    ECI.A0C(c32382FDs, R.id._name_removed__res_0x7f0b1392).setText(AbstractC22354AkF.A0x(p4f2, 2132023664));
                    EOS eos = p4f2.A0T;
                    if (eos != null) {
                        ECI.A0C(eos, R.id._name_removed__res_0x7f0b1391).setText(AbstractC22354AkF.A0x(p4f2, 2132023663));
                    }
                    EOS eos2 = p4f2.A0T;
                    if (eos2 != null) {
                        String strA0x = AbstractC22354AkF.A0x(p4f2, 2132023662);
                        TextView textViewA0C = ECI.A0C(eos2, R.id._name_removed__res_0x7f0b138f);
                        textViewA0C.setText(strA0x);
                        textViewA0C.setOnClickListener(viewOnClickListenerC34509GahA00);
                    }
                }
                EOS eos3 = p4f2.A0T;
                C24750yX.A0K(eos3, "null cannot be cast to non-null type com.facebook.smartcapture.view.BaseCancelActionSheetView");
                C37302Hmr c37302Hmr = new C37302Hmr(contextRequireContext3, eos3, AbstractC41984JtF.A01(contextRequireContext3, R.attr._name_removed__res_0x7f040b8f), false);
                EOS eos4 = p4f2.A0T;
                if (eos4 != null) {
                    String strA0x2 = AbstractC22354AkF.A0x(p4f2, 2132023661);
                    ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA002 = A00(c37302Hmr, 33);
                    TextView textViewA0C2 = ECI.A0C(eos4, R.id._name_removed__res_0x7f0b138d);
                    textViewA0C2.setText(strA0x2);
                    textViewA0C2.setOnClickListener(viewOnClickListenerC34509GahA002);
                }
                FrameLayout frameLayout = p4f2.A0A;
                if (frameLayout != null) {
                    frameLayout.addView(c37302Hmr);
                }
                c37302Hmr.A00 = A00(p4f2, 34);
                FrameLayout frameLayout2 = p4f2.A0A;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
                c37302Hmr.A01();
                i = -469289531;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(-495338023);
                C39024Iew c39024Iew = (C39024Iew) this.A00;
                SelfieCaptureLogger selfieCaptureLogger = ((AbstractC39018Ieq) c39024Iew).A00;
                if (selfieCaptureLogger != null) {
                    selfieCaptureLogger.logButtonClick(SelfieCaptureLoggingEvents.SHOW_PHOTO_REQUIREMENTS);
                }
                Interpolator interpolator = C39024Iew.A0N;
                FragmentActivity activity4 = c39024Iew.getActivity();
                if (activity4 != null) {
                    FrameLayout frameLayout3 = c39024Iew.A01;
                    str2 = "overlayContainer";
                    if (frameLayout3 != null) {
                        frameLayout3.removeAllViews();
                        LayoutInflater.Factory activity5 = c39024Iew.getActivity();
                        if ((activity5 instanceof HMC) && (hmc = (HMC) activity5) != null && (defaultSelfieCaptureUi = ((BaseSelfieCaptureActivity) hmc).A06) != null) {
                            int iA01 = AbstractC41984JtF.A01(activity4, R.attr._name_removed__res_0x7f040b8f);
                            EOT eot = new EOT(activity4, ((AbstractC39022Ieu) c39024Iew).A00, defaultSelfieCaptureUi);
                            C37302Hmr c37302Hmr2 = new C37302Hmr(activity4, eot, iA01, false);
                            FrameLayout frameLayout4 = c39024Iew.A01;
                            if (frameLayout4 != null) {
                                frameLayout4.addView(c37302Hmr2);
                                c37302Hmr2.A01();
                                eot.A00 = A00(c37302Hmr2, 38);
                            }
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                i = 1135103533;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(1682005197);
                ((C37302Hmr) this.A00).A00();
                i = -1744284847;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(449298984);
                C32380FDq c32380FDq = (C32380FDq) this.A00;
                ImageView imageView = c32380FDq.A05;
                C24750yX.A0F(imageView);
                imageView.setVisibility(8);
                ImageButton imageButton = c32380FDq.A02;
                C24750yX.A0F(imageButton);
                imageButton.setVisibility(8);
                VideoView videoView = c32380FDq.A06;
                C24750yX.A0F(videoView);
                videoView.setVisibility(0);
                VideoView videoView2 = c32380FDq.A06;
                C24750yX.A0F(videoView2);
                videoView2.start();
                C37103Hia c37103Hia = c32380FDq.A08;
                if (c37103Hia != null) {
                    c37103Hia.start();
                }
                i = -1784565601;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = C0DX.A05(395829240);
                FragmentActivity activity6 = ((Fragment) this.A00).getActivity();
                if (activity6 != null) {
                    activity6.onBackPressed();
                }
                i = 601379511;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = C0DX.A05(-426021467);
                HMD hmdA01 = A01(this);
                if (hmdA01 != null) {
                    SelfieReviewActivity selfieReviewActivity = (SelfieReviewActivity) hmdA01;
                    selfieReviewActivity.A2i(selfieReviewActivity.A00);
                }
                i = -1868186990;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA05 = C0DX.A05(2081838153);
                Object objA01 = A01(this);
                if (objA01 != null) {
                    Activity activity7 = (Activity) objA01;
                    activity7.setResult(1002, null);
                    activity7.finish();
                }
                i = 361348345;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA05 = C0DX.A05(780971862);
                Object objA012 = A01(this);
                if (objA012 != null) {
                    Activity activity8 = (Activity) objA012;
                    activity8.setResult(1003, null);
                    activity8.finish();
                }
                i = -995089435;
                C0DX.A0B(i, iA05);
                return;
            case 44:
                iA05 = C0DX.A05(-550030965);
                C32380FDq c32380FDq2 = (C32380FDq) this.A00;
                C32380FDq.A01(A00(c32380FDq2, 43), c32380FDq2);
                i = 443462909;
                C0DX.A0B(i, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(1601783969);
                ((ComponentActivity) this.A00).onBackPressed();
                i = 1267182467;
                C0DX.A0B(i, iA05);
                return;
            case 46:
                iA05 = C0DX.A05(-880433438);
                C32380FDq c32380FDq3 = (C32380FDq) this.A00;
                FragmentActivity activity9 = c32380FDq3.getActivity();
                if (activity9 != null) {
                    C32380FDq.A01(A00(activity9, 45), c32380FDq3);
                }
                i = -1559828628;
                C0DX.A0B(i, iA05);
                return;
            case 47:
                iA05 = C0DX.A05(33989376);
                ((C37302Hmr) this.A00).A00();
                i = -2047942326;
                C0DX.A0B(i, iA05);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA05 = C0DX.A05(-1954066278);
                C32380FDq c32380FDq4 = (C32380FDq) this.A00;
                List list = c32380FDq4.A0C;
                C24750yX.A0F(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setVisibility(0);
                }
                ECH.A1C(c32380FDq4.A01);
                i = 744210488;
                C0DX.A0B(i, iA05);
                return;
            case 49:
                iA05 = C0DX.A05(730279323);
                Object obj = ((AbstractC32374FDk) this.A00).A00;
                if (obj != null) {
                    BaseSelfieCaptureActivity baseSelfieCaptureActivity = (BaseSelfieCaptureActivity) obj;
                    SelfieCaptureLogger logger = baseSelfieCaptureActivity.getLogger();
                    if (logger != null) {
                        logger.logButtonClick(SelfieCaptureLoggingEvents.SELFIE_TIMER_START_AGAIN);
                    }
                    baseSelfieCaptureActivity.setResult(1002, null);
                    baseSelfieCaptureActivity.finish();
                }
                i = -314451675;
                C0DX.A0B(i, iA05);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                iA05 = C0DX.A05(1685125142);
                Object obj2 = ((AbstractC32374FDk) this.A00).A00;
                if (obj2 != null) {
                    BaseSelfieCaptureActivity baseSelfieCaptureActivity2 = (BaseSelfieCaptureActivity) obj2;
                    SelfieCaptureLogger logger2 = baseSelfieCaptureActivity2.getLogger();
                    if (logger2 != null) {
                        logger2.logButtonClick(SelfieCaptureLoggingEvents.SELFIE_TIMER_START_AGAIN);
                    }
                    baseSelfieCaptureActivity2.setResult(1002, null);
                    baseSelfieCaptureActivity2.finish();
                }
                i = 1888695260;
                C0DX.A0B(i, iA05);
                return;
            case 51:
                iA05 = C0DX.A05(-1875546104);
                C32381FDr c32381FDr = (C32381FDr) this.A00;
                FragmentActivity activity10 = c32381FDr.getActivity();
                if (activity10 != null) {
                    FrameLayout frameLayout5 = c32381FDr.A00;
                    if (frameLayout5 != null) {
                        frameLayout5.removeAllViews();
                    }
                    LayoutInflater.Factory activity11 = c32381FDr.getActivity();
                    if (activity11 instanceof HMC) {
                        C24750yX.A0K(activity11, "null cannot be cast to non-null type com.facebook.smartcapture.ui.SelfieCaptureUiActivity");
                        DefaultSelfieCaptureUi defaultSelfieCaptureUi2 = ((BaseSelfieCaptureActivity) ((HMC) activity11)).A06;
                        int iA012 = AbstractC41984JtF.A01(activity10, R.attr._name_removed__res_0x7f040b8f);
                        EOT eot2 = new EOT(activity10, ((AbstractC39022Ieu) c32381FDr).A00, defaultSelfieCaptureUi2);
                        C37302Hmr c37302Hmr3 = new C37302Hmr(activity10, eot2, iA012, false);
                        FrameLayout frameLayout6 = c32381FDr.A00;
                        if (frameLayout6 != null) {
                            frameLayout6.addView(c37302Hmr3);
                        }
                        c37302Hmr3.A01();
                        eot2.A00 = A00(c37302Hmr3, 52);
                    }
                }
                i = 1883215685;
                C0DX.A0B(i, iA05);
                return;
            case 52:
                iA05 = C0DX.A05(-751965209);
                ((C37302Hmr) this.A00).A00();
                i = -2094049064;
                C0DX.A0B(i, iA05);
                return;
            case 53:
                iA05 = C0DX.A05(1231603623);
                WeakReference weakReference3 = ((P4e) this.A00).A00;
                if (weakReference3 != null && (hoo2 = (HOO) weakReference3.get()) != null) {
                    hoo2.BsB();
                }
                i = -118131865;
                C0DX.A0B(i, iA05);
                return;
            case 54:
                iA05 = C0DX.A05(-1622305205);
                ((Fragment) this.A00).requireActivity().onBackPressed();
                i = 111225177;
                C0DX.A0B(i, iA05);
                return;
            case 55:
                iA05 = C0DX.A05(1637522627);
                HMD hmdA012 = A01(this);
                if (hmdA012 != null) {
                    SelfieReviewActivity selfieReviewActivity2 = (SelfieReviewActivity) hmdA012;
                    selfieReviewActivity2.A2i(selfieReviewActivity2.A00);
                }
                i = -1851286170;
                C0DX.A0B(i, iA05);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                iA05 = C0DX.A05(-571610804);
                Object objA013 = A01(this);
                if (objA013 != null) {
                    Activity activity12 = (Activity) objA013;
                    activity12.setResult(1003, null);
                    activity12.finish();
                }
                i = -1941141567;
                C0DX.A0B(i, iA05);
                return;
            case 57:
                iA05 = C0DX.A05(1390404073);
                C32379FDp c32379FDp = (C32379FDp) this.A00;
                C32379FDp.A01(A00(c32379FDp, 56), c32379FDp);
                i = -1313045215;
                C0DX.A0B(i, iA05);
                return;
            case 58:
                iA05 = C0DX.A05(-527354576);
                ((ComponentActivity) this.A00).onBackPressed();
                i = -1469221493;
                C0DX.A0B(i, iA05);
                return;
            case 59:
                iA05 = C0DX.A05(-2050221202);
                C32379FDp c32379FDp2 = (C32379FDp) this.A00;
                FragmentActivity activity13 = c32379FDp2.getActivity();
                if (activity13 != null) {
                    C32379FDp.A01(A00(activity13, 58), c32379FDp2);
                }
                i = 1355012223;
                C0DX.A0B(i, iA05);
                return;
            case 60:
                iA05 = C0DX.A05(825459775);
                ((C37302Hmr) this.A00).A00();
                i = 1697065976;
                C0DX.A0B(i, iA05);
                return;
            case 61:
                iA05 = C0DX.A05(-1005321357);
                C32379FDp c32379FDp3 = (C32379FDp) this.A00;
                List list2 = c32379FDp3.A01;
                C24750yX.A0F(list2);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).setVisibility(0);
                }
                ECH.A1C(c32379FDp3.A00);
                i = -1700476068;
                C0DX.A0B(i, iA05);
                return;
            case 62:
                iA05 = C0DX.A05(493069204);
                View.OnClickListener onClickListener3 = ((EOT) this.A00).A00;
                if (onClickListener3 != null) {
                    onClickListener3.onClick(view);
                }
                i = 1148014788;
                C0DX.A0B(i, iA05);
                return;
            default:
                iA05 = C0DX.A05(-1171020445);
                i = -1655779439;
                C0DX.A0B(i, iA05);
                return;
        }
    }
}
