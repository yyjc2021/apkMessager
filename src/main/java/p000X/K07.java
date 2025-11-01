package p000X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.ipc.media.MediaItem;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.p070ui.searchbar.ExpressionSearchBarView;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.pages.common.requesttime.shared.cancelappointment.RejectAppointmentActivity;
import com.facebook.payments.confirmation.PrimaryActionPostPurchaseRowView;
import com.facebook.payments.invoice.creation.p087v2.model.ImageData;
import com.facebook.payments.invoice.creation.p087v2.p088ui.ImagePreviewActivity;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptActivity;
import com.facebook.payments.p2m.attachreceipt.models.BankAccountDetail;
import com.facebook.payments.p2m.attachreceipt.p089ui.AttachReceiptCopyButtonView;
import com.facebook.payments.p2m.attachreceipt.photopicker.AttachReceiptPhotoPickerActivity;
import com.facebook.payments.p2p.awareness.PaymentAwarenessLearnMoreFooterView;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryActivity;
import com.facebook.payments.p2p.p092ui.P2pPaymentMemoView;
import com.facebook.payments.transactionhub.views.HubIntroBrandingView;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.quicksilver.common.sharing.GameEntityShareExtras;
import com.facebook.quicksilver.common.sharing.GameShareExtras;
import com.facebook.quicksilver.views.common.QuicksilverShareMenuDialogFragment;
import com.facebook.rapidreporting.p101ui.friendselector.FRXFriendsAutoCompleteView;
import com.facebook.resources.p103ui.FbEditText;
import com.facebook.smartcapture.docauth.CaptureState;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.smartcapture.logging.IdCaptureButton;
import com.facebook.smartcapture.logging.IdCaptureLogger;
import com.facebook.smartcapture.logging.SelfieCaptureLogger;
import com.facebook.smartcapture.p109ui.PhotoRequirementsView;
import com.facebook.smartcapture.view.IdCaptureActivity;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.surveyplatform.remix.p113ui.RemixFooterFragment;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.plugins.VideoControlPlugin;
import com.facebook.widget.splitinput.SplitFieldCodeInputView;
import com.facebook.widget.text.BetterTextView;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.facebook.zero.common.util.CarrierAndSimMccMnc;
import com.facebook.zero.internal.ZeroE2ETestActivity;
import com.facebook.zero.messenger.free.AutoMessengerEducationalBottomsheet;
import com.facebook.zero.messenger.free.AutoMessengerNuxActivity;
import com.facebook.zero.messenger.optin.p120ui.ZeroMessengerOptInPreferenceActivity;
import com.facebook.zero.messenger.optin.p120ui.ZeroMessengerOptinActivity;
import com.facebook.zero.messenger.semi.activity.ZeroMessengerNuxActivity;
import com.facebook.zero.optin.activity.DialtoneOptinInterstitialActivityNew;
import com.facebook.zero.optin.activity.NativeOptinInterstitialActivity;
import com.facebook.zero.optin.activity.NativeTermsAndConditionsActivity;
import com.facebook.zero.optin.activity.ZeroOptinInterstitialActivity;
import com.facebook.zero.optin.activity.ZeroOptinInterstitialActivityBase;
import com.facebook.zero.protocol.params.ZeroOptinParams;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.ref.WeakReference;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K07 implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2315$t;
    public final Object A00;

    public K07(Object obj, int i) {
        this.f2315$t = i;
        this.A00 = obj;
    }

    public static final ValueAnimator A00(View view, long j, boolean z) {
        C24750yX.A0G(view, 0);
        float f = 0.0f;
        float f2 = 1.0f;
        if (!z) {
            f = 1.0f;
            f2 = 0.0f;
        }
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        AbstractC36436HSr.A1X(fArrA1Y, f, f2);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
        valueAnimatorOfFloat.setDuration(j);
        C36458HTw.A03(valueAnimatorOfFloat, view, 26);
        return valueAnimatorOfFloat;
    }

    public static void A01(View view, Object obj, int i) {
        view.setOnClickListener(new K07(obj, i));
    }

    public static void A02(Toolbar toolbar, Object obj, int i) {
        toolbar.A0P(new K07(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:1021:0x0e7d  */
    /* JADX WARN: Removed duplicated region for block: B:1156:0x13d7  */
    /* JADX WARN: Removed duplicated region for block: B:1163:0x13e4  */
    /* JADX WARN: Removed duplicated region for block: B:1166:0x1423  */
    /* JADX WARN: Removed duplicated region for block: B:1169:0x1427  */
    /* JADX WARN: Removed duplicated region for block: B:1181:0x1457  */
    /* JADX WARN: Removed duplicated region for block: B:1184:0x1495  */
    /* JADX WARN: Removed duplicated region for block: B:1187:0x14a8  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x07fa A[Catch: all -> 0x14b6, TryCatch #3 {all -> 0x14b6, blocks: (B:776:0x06cc, B:778:0x06d0, B:780:0x06f1, B:784:0x0702, B:785:0x0704, B:788:0x0715, B:792:0x071f, B:793:0x0721, B:795:0x0728, B:798:0x072d, B:805:0x0748, B:807:0x0770, B:809:0x077e, B:811:0x0793, B:823:0x07fa, B:824:0x080a, B:828:0x0813, B:1194:0x14b5, B:819:0x07f1, B:812:0x07a5, B:814:0x07bd, B:817:0x07df, B:818:0x07e6, B:816:0x07c3, B:804:0x073e, B:825:0x080b, B:827:0x0810), top: B:1221:0x06cc, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:964:0x0c05  */
    /* JADX WARN: Removed duplicated region for block: B:968:0x0c54  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws C0FX, InvalidKeySpecException, NoSuchPaddingException, Resources.NotFoundException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException {
        int iA05;
        Message message;
        String strValueOf;
        boolean zA03;
        TextView textView;
        TextView textView2;
        int i;
        GenericAdminMessageInfo genericAdminMessageInfo;
        ThreadKey threadKey;
        IllegalStateException illegalStateExceptionA0P;
        int i2;
        int i3;
        int i4;
        View view2;
        InterfaceC22325Ajm interfaceC22325Ajm;
        CallableC36721Hc9 callableC36721Hc9;
        C37819Hy1 c37819Hy1;
        String str;
        CallableC36721Hc9 callableC36721Hc92;
        C37819Hy1 c37819Hy12;
        String str2;
        boolean zA032;
        NH0 nh0;
        C48215Mw4 c48215Mw4;
        String str3;
        MJ1 mj1A00;
        InterfaceC44332Kus interfaceC44332Kus;
        InterfaceC44339Kv0 interfaceC44339Kv0;
        InterfaceC44339Kv0 interfaceC44339Kv02;
        C6JU c6ju;
        String str4;
        String str5;
        CharSequence charSequenceCoerceToText;
        PopupWindow popupWindow;
        String strA00;
        String strA002;
        switch (this.f2315$t) {
            case 0:
                iA05 = C0DX.A05(2132806885);
                IYN iyn = (IYN) this.A00;
                CallerContext callerContext = IYN.A0L;
                C181488gO c181488gO = iyn.A0F;
                String str6 = null;
                C8Z7 c8z7 = c181488gO != null ? c181488gO.A06 : null;
                C06D.A02(c8z7);
                boolean zA033 = c8z7.A03();
                C181488gO c181488gO2 = iyn.A0F;
                if (c181488gO2 != null) {
                    message = c181488gO2.A03;
                    if (message != null && (threadKey = message.A0V) != null) {
                        strValueOf = String.valueOf(AbstractC165617oR.A0j(threadKey));
                    }
                    genericAdminMessageInfo = message.A0D;
                    if (genericAdminMessageInfo != null) {
                        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                        if (genericAdminMessageExtensibleData == null) {
                            genericAdminMessageExtensibleData = null;
                        }
                        InstantGameInfoProperties instantGameInfoProperties = (InstantGameInfoProperties) genericAdminMessageExtensibleData;
                        if (instantGameInfoProperties != null) {
                            str6 = instantGameInfoProperties.A0A;
                        }
                    }
                    C2R7 c2r7 = new C2R7(!zA033 ? "game_rich_admin_message_tap_collapse" : "game_rich_admin_message_tap_expand");
                    c2r7.A0E("pigeon_reserved_keyword_module", AbstractC165597oP.A00(207));
                    c2r7.A0E("thread_id", strValueOf);
                    c2r7.A0E("game_id", str6);
                    C273418w c273418w = iyn.A0B;
                    C06D.A02(c273418w);
                    c2r7.A0C("number_of_top_scores", ((C37515HsA) C273418w.A0D(c273418w)).A03.size());
                    C273418w c273418w2 = iyn.A0C;
                    C06D.A02(c273418w2);
                    C35291fi c35291fiA08 = ECH.A08(c273418w2);
                    if (C37641HuG.A00 == null) {
                        synchronized (C37641HuG.class) {
                            if (C37641HuG.A00 == null) {
                                C37641HuG.A00 = new C37641HuG(c35291fiA08);
                            }
                        }
                    }
                    C37641HuG.A00.A03(c2r7);
                    C181488gO c181488gO3 = iyn.A0F;
                    C24750yX.A0F(c181488gO3);
                    zA03 = c181488gO3.A06.A03();
                    JYJ jyj = iyn.A0E;
                    C24750yX.A0F(jyj);
                    textView = jyj.A08;
                    if (textView == null) {
                        jyj.A01(zA03);
                    }
                    View view3 = jyj.A06;
                    C24750yX.A0F(view3);
                    view3.setVisibility(0);
                    View view4 = jyj.A04;
                    C24750yX.A0F(view4);
                    view4.setVisibility(0);
                    View view5 = jyj.A05;
                    C24750yX.A0F(view5);
                    view5.setClickable(false);
                    AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
                    JYJ.A00(animatorSetA0Q, jyj, zA03);
                    animatorSetA0Q.addListener(new C37014Hh9(jyj, 2, zA03));
                    C0ID.A00(animatorSetA0Q);
                    Preconditions.checkNotNull(textView);
                    boolean z = !zA03;
                    textView.startAnimation(AbstractC41103JcC.A01(z));
                    textView2 = jyj.A07;
                    if (textView2 != null) {
                        textView2.startAnimation(AbstractC41103JcC.A01(zA03));
                    }
                    C181488gO c181488gO4 = iyn.A0F;
                    C24750yX.A0F(c181488gO4);
                    c181488gO4.A06.A02(z);
                    if (!zA03) {
                        IYN.A00(iyn);
                    }
                    i = 1646837124;
                    C0DX.A0B(i, iA05);
                    return;
                }
                message = null;
                strValueOf = null;
                if (message != null) {
                    genericAdminMessageInfo = message.A0D;
                    if (genericAdminMessageInfo != null) {
                    }
                }
                C2R7 c2r72 = new C2R7(!zA033 ? "game_rich_admin_message_tap_collapse" : "game_rich_admin_message_tap_expand");
                c2r72.A0E("pigeon_reserved_keyword_module", AbstractC165597oP.A00(207));
                c2r72.A0E("thread_id", strValueOf);
                c2r72.A0E("game_id", str6);
                C273418w c273418w3 = iyn.A0B;
                C06D.A02(c273418w3);
                c2r72.A0C("number_of_top_scores", ((C37515HsA) C273418w.A0D(c273418w3)).A03.size());
                C273418w c273418w22 = iyn.A0C;
                C06D.A02(c273418w22);
                C35291fi c35291fiA082 = ECH.A08(c273418w22);
                if (C37641HuG.A00 == null) {
                }
                C37641HuG.A00.A03(c2r72);
                C181488gO c181488gO32 = iyn.A0F;
                C24750yX.A0F(c181488gO32);
                zA03 = c181488gO32.A06.A03();
                JYJ jyj2 = iyn.A0E;
                C24750yX.A0F(jyj2);
                textView = jyj2.A08;
                if (textView == null) {
                }
                View view32 = jyj2.A06;
                C24750yX.A0F(view32);
                view32.setVisibility(0);
                View view42 = jyj2.A04;
                C24750yX.A0F(view42);
                view42.setVisibility(0);
                View view52 = jyj2.A05;
                C24750yX.A0F(view52);
                view52.setClickable(false);
                AnimatorSet animatorSetA0Q2 = AbstractC36435HSq.A0Q();
                JYJ.A00(animatorSetA0Q2, jyj2, zA03);
                animatorSetA0Q2.addListener(new C37014Hh9(jyj2, 2, zA03));
                C0ID.A00(animatorSetA0Q2);
                Preconditions.checkNotNull(textView);
                boolean z2 = !zA03;
                textView.startAnimation(AbstractC41103JcC.A01(z2));
                textView2 = jyj2.A07;
                if (textView2 != null) {
                }
                C181488gO c181488gO42 = iyn.A0F;
                C24750yX.A0F(c181488gO42);
                c181488gO42.A06.A02(z2);
                if (!zA03) {
                }
                i = 1646837124;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(-1978472568);
                IYM iym = (IYM) this.A00;
                CallerContext callerContext2 = IYM.A0A;
                JYJ jyj3 = iym.A05;
                if (jyj3 != null) {
                    C181488gO c181488gO5 = iym.A06;
                    if (c181488gO5 != null) {
                        boolean zA034 = c181488gO5.A06.A03();
                        jyj3.A01(zA034);
                        boolean z3 = !zA034;
                        C181488gO c181488gO6 = iym.A06;
                        if (c181488gO6 != null) {
                            c181488gO6.A06.A02(z3);
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i2 = -1547604684;
                        }
                    } else {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i2 = -1069616700;
                    }
                    C0DX.A0B(i2, iA05);
                    throw illegalStateExceptionA0P;
                }
                i = -1747323831;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(-633364368);
                IYO.A04((IYO) this.A00);
                i = 1784624765;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(-1293409654);
                IYO iyo = (IYO) this.A00;
                CallerContext callerContext3 = IYO.A0N;
                Object objA06 = AbstractC29061Hl.A06(iyo.A0B, 114981);
                C06D.A02(objA06);
                if (((C40257J6u) objA06).A00()) {
                    C181488gO c181488gO7 = iyo.A0K;
                    if (c181488gO7 != null) {
                        C8Z7 c8z72 = c181488gO7.A06;
                        boolean zA035 = c8z72.A03();
                        IYO.A02(IYO.A00(iyo), iyo);
                        C40225J5o c40225J5o = iyo.A0J;
                        if (c40225J5o == null) {
                            View view6 = iyo.A05;
                            C24750yX.A0G(view6, 0);
                            View view7 = iyo.A03;
                            C06D.A02(view7);
                            C24750yX.A0C(view7);
                            View view8 = iyo.A02;
                            C24750yX.A0G(view8, 0);
                            TextView textView3 = iyo.A07;
                            C24750yX.A0G(textView3, 0);
                            View view9 = iyo.A04;
                            C24750yX.A0G(view9, 0);
                            c40225J5o = new C40225J5o();
                            c40225J5o.A04 = view6;
                            c40225J5o.A01 = view7;
                            c40225J5o.A02 = view8;
                            c40225J5o.A03 = view9;
                            c40225J5o.A05 = textView3;
                            Resources resources = view6.getResources();
                            c40225J5o.A00 = (int) Math.floor(((resources.getDisplayMetrics().widthPixels - (resources.getDimension(C01882._name_removed__res_0x7f190014) * 2.0f)) / 1.91f) + resources.getDimension(C01882._name_removed__res_0x7f19005b) + resources.getDimension(C01882._name_removed__res_0x7f19005b));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            iyo.A0J = c40225J5o;
                        }
                        if (zA035) {
                            i3 = c40225J5o.A00;
                            i4 = 0;
                            view2 = c40225J5o.A05;
                            C24750yX.A0F(view2);
                        } else {
                            i3 = 0;
                            i4 = c40225J5o.A00;
                            view2 = c40225J5o.A01;
                            C24750yX.A0F(view2);
                            AbstractC36438HSt.A1B(view2, 0);
                            View view10 = c40225J5o.A02;
                            C24750yX.A0F(view10);
                            view10.setVisibility(0);
                        }
                        view2.setVisibility(0);
                        View view11 = c40225J5o.A01;
                        C24750yX.A0F(view11);
                        ValueAnimator valueAnimatorA00 = AbstractC41103JcC.A00(view11, i3, i4, 400L);
                        boolean z4 = !zA035;
                        ValueAnimator valueAnimatorA002 = A00(view11, 400L, z4);
                        View view12 = c40225J5o.A02;
                        C24750yX.A0F(view12);
                        ValueAnimator valueAnimatorA003 = A00(view12, 400L, z4);
                        TextView textView4 = c40225J5o.A05;
                        C24750yX.A0F(textView4);
                        ValueAnimator valueAnimatorA004 = A00(textView4, 300L, zA035);
                        ArrayList arrayListA15 = ECG.A15(valueAnimatorA002);
                        arrayListA15.add(valueAnimatorA00);
                        arrayListA15.add(valueAnimatorA004);
                        arrayListA15.add(valueAnimatorA003);
                        AnimatorSet animatorSetA0Q3 = AbstractC36435HSq.A0Q();
                        animatorSetA0Q3.playTogether(arrayListA15);
                        animatorSetA0Q3.addListener(new C37014Hh9(c40225J5o, zA035));
                        C0ID.A00(animatorSetA0Q3);
                        c8z72.A02(z4);
                    }
                } else {
                    IYO.A04(iyo);
                }
                i = 334193281;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(-1239615338);
                C39186IiB c39186IiB = (C39186IiB) this.A00;
                C197449Rs c197449Rs = c39186IiB.A0A;
                if (c197449Rs != null && (interfaceC22325Ajm = c39186IiB.A09) != null) {
                    interfaceC22325Ajm.CFn(c197449Rs);
                }
                i = -664560171;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(-402171890);
                ((ExpressionSearchBarView) this.A00).A02.setText("");
                i = -1288024912;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(251172373);
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                C37776HxH c37776HxH = (C37776HxH) this.A00;
                C0X0 c0x0 = c37776HxH.mFragmentManager;
                C24750yX.A0C(c0x0);
                String strA003 = AbstractC41985JtG.A00((C36881iW) C273418w.A0D(c37776HxH.A03));
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("ARG_CARRIER_NAME", strA003);
                AutoMessengerEducationalBottomsheet autoMessengerEducationalBottomsheet = new AutoMessengerEducationalBottomsheet();
                autoMessengerEducationalBottomsheet.setArguments(bundleA0G);
                autoMessengerEducationalBottomsheet.A0x(c0x0, "AutoMessengerEducationalBottomsheet");
                i = -934305623;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(895675739);
                C37776HxH c37776HxH2 = (C37776HxH) this.A00;
                AbstractC93754aD.A0I(c37776HxH2.A02).post(new KSM(c37776HxH2));
                i = 872644456;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(-695550224);
                ((Dialog) this.A00).dismiss();
                i = -1396927353;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(-407017804);
                ((FbFragmentActivity) this.A00).onBackPressed();
                i = -1312647818;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(-885774133);
                C37770HxA.A01((C37770HxA) this.A00, "WHOLE_SERIES");
                i = 774523778;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(250502854);
                C37770HxA.A01((C37770HxA) this.A00, "");
                i = -723418218;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(1244926126);
                RejectAppointmentActivity.A1A((RejectAppointmentActivity) this.A00, "WHOLE_SERIES");
                i = -1072356477;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(1633036079);
                RejectAppointmentActivity.A1A((RejectAppointmentActivity) this.A00, "SINGLE_APPOINTMENT");
                i = -765977421;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(875395560);
                RejectAppointmentActivity.A1A((RejectAppointmentActivity) this.A00, "FUTURE_APPOINTMENTS");
                i = -207898265;
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(-1127117812);
                RejectAppointmentActivity rejectAppointmentActivity = (RejectAppointmentActivity) this.A00;
                boolean z5 = rejectAppointmentActivity.A07;
                C5LB c5lbA0d = ECH.A0d(rejectAppointmentActivity.A0B);
                if (z5) {
                    callableC36721Hc9 = new CallableC36721Hc9(rejectAppointmentActivity, 7);
                    c37819Hy1 = new C37819Hy1(rejectAppointmentActivity, 8);
                    str = "cancel_foa_appointment";
                } else {
                    callableC36721Hc9 = new CallableC36721Hc9(rejectAppointmentActivity, 8);
                    c37819Hy1 = new C37819Hy1(rejectAppointmentActivity, 10);
                    str = "cancel_appointment";
                }
                c5lbA0d.A08(c37819Hy1, str, callableC36721Hc9);
                i = 1081815833;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(456875021);
                RejectAppointmentActivity rejectAppointmentActivity2 = (RejectAppointmentActivity) this.A00;
                boolean z6 = rejectAppointmentActivity2.A07;
                C5LB c5lbA0d2 = ECH.A0d(rejectAppointmentActivity2.A0B);
                if (z6) {
                    callableC36721Hc92 = new CallableC36721Hc9(rejectAppointmentActivity2, 9);
                    c37819Hy12 = new C37819Hy1(rejectAppointmentActivity2, 11);
                    str2 = "decline_foa_appointment";
                } else {
                    callableC36721Hc92 = new CallableC36721Hc9(rejectAppointmentActivity2, 6);
                    c37819Hy12 = new C37819Hy1(rejectAppointmentActivity2, 7);
                    str2 = "admin_decline_appointment";
                }
                c5lbA0d2.A08(c37819Hy12, str2, callableC36721Hc92);
                i = -164798388;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(1332079477);
                ((RejectAppointmentActivity) this.A00).onBackPressed();
                i = -1697240785;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(1773390186);
                C46314Lwa c46314Lwa = (C46314Lwa) this.A00;
                if (c46314Lwa.getActivity() != null) {
                    FbEditText fbEditText = c46314Lwa.A01;
                    if (fbEditText == null) {
                        illegalStateExceptionA0P = AnonymousClass001.A0O();
                        i2 = 1137044850;
                        C0DX.A0B(i2, iA05);
                        throw illegalStateExceptionA0P;
                    }
                    fbEditText.requestFocus();
                    FragmentActivity activity = c46314Lwa.getActivity();
                    C24750yX.A0F(activity);
                    AbstractC22361AkM.A07(activity).showSoftInput(c46314Lwa.A01, 1);
                }
                i = -946005400;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(1417527282);
                Bundle bundleA0G2 = C18N.A0G();
                PrimaryActionPostPurchaseRowView primaryActionPostPurchaseRowView = (PrimaryActionPostPurchaseRowView) this.A00;
                bundleA0G2.putSerializable("extra_user_action", primaryActionPostPurchaseRowView.A00.Afs());
                ((PaymentsComponentViewGroup) primaryActionPostPurchaseRowView).A00.A05(new C47959MrA(bundleA0G2, C0RG.A0j));
                i = -1491553223;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(-303814539);
                ((FbFragmentActivity) this.A00).onBackPressed();
                i = -1435789967;
                C0DX.A0B(i, iA05);
                return;
            case 21:
                iA05 = C0DX.A05(1133459040);
                ImagePreviewActivity imagePreviewActivity = (ImagePreviewActivity) this.A00;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) imagePreviewActivity.A03.A0K;
                if (linearLayoutManager == null) {
                    i = -1485543520;
                } else {
                    int iA1q = linearLayoutManager.A1q();
                    imagePreviewActivity.A00 = iA1q;
                    ArrayList arrayList = imagePreviewActivity.A05;
                    if (arrayList == null) {
                        i = 1950263937;
                    } else {
                        ImageData imageData = (ImageData) arrayList.get(iA1q);
                        C2N6.A06(imageData);
                        if (imageData == null) {
                            throw AnonymousClass001.A0R("mImageID");
                        }
                        String str7 = imageData.A01;
                        String str8 = imageData.A02;
                        MediaItem mediaItem = imageData.A00;
                        String str9 = imageData.A03;
                        Intent intent = new Intent();
                        Bundle bundleA0G3 = C18N.A0G();
                        ImageData imageData2 = new ImageData();
                        C2N6.A07(str7, "imageID");
                        imageData2.A01 = str7;
                        C2N6.A07(str8, "imageURL");
                        imageData2.A02 = str8;
                        imageData2.A04 = false;
                        imageData2.A00 = mediaItem;
                        C2N6.A07(str9, "tabType");
                        imageData2.A03 = str9;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bundleA0G3.putParcelable("imageData", imageData2);
                        intent.putExtras(bundleA0G3);
                        AbstractC21730s9.A00(imagePreviewActivity, intent, -1);
                        imagePreviewActivity.finish();
                        i = -510713439;
                    }
                }
                C0DX.A0B(i, iA05);
                return;
            case 22:
                iA05 = C0DX.A05(2078866539);
                InterfaceC44114KrK interfaceC44114KrK = ((C37769Hx9) this.A00).A01;
                if (interfaceC44114KrK != null) {
                    AttachReceiptActivity.A1A((AttachReceiptActivity) interfaceC44114KrK);
                }
                i = -1161022142;
                C0DX.A0B(i, iA05);
                return;
            case 23:
                iA05 = C0DX.A05(34650389);
                C37783HxP c37783HxP = (C37783HxP) this.A00;
                LithoView lithoView = c37783HxP.A00;
                if (lithoView != null) {
                    lithoView.A0y();
                    C37783HxP.A01(c37783HxP, true);
                    InterfaceC44114KrK interfaceC44114KrK2 = c37783HxP.A01;
                    if (interfaceC44114KrK2 != null) {
                        AttachReceiptActivity attachReceiptActivity = (AttachReceiptActivity) interfaceC44114KrK2;
                        ViewOnClickListenerC37775HxG viewOnClickListenerC37775HxG = (ViewOnClickListenerC37775HxG) attachReceiptActivity.BH4().A0a(ViewOnClickListenerC37775HxG.__redex_internal_original_name);
                        if (viewOnClickListenerC37775HxG != null) {
                            A53 a53 = (A53) C273418w.A0D(attachReceiptActivity.A04);
                            if (attachReceiptActivity.A00 != null) {
                                a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "delete_photo");
                                viewOnClickListenerC37775HxG.A00 = null;
                                if (viewOnClickListenerC37775HxG.A02 != null) {
                                    viewOnClickListenerC37775HxG.A07 = false;
                                    ViewOnClickListenerC37775HxG.A01(viewOnClickListenerC37775HxG);
                                }
                            }
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                    }
                }
                i = -1467844864;
                C0DX.A0B(i, iA05);
                return;
            case 24:
                iA05 = C0DX.A05(908396468);
                InterfaceC44114KrK interfaceC44114KrK3 = ((C37783HxP) this.A00).A01;
                if (interfaceC44114KrK3 != null) {
                    AttachReceiptActivity attachReceiptActivity2 = (AttachReceiptActivity) interfaceC44114KrK3;
                    A53 a532 = (A53) C273418w.A0D(attachReceiptActivity2.A04);
                    if (attachReceiptActivity2.A00 != null) {
                        a532.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "photo_picker_opened");
                        C18O.A0M().A0A(attachReceiptActivity2, C18N.A0E(attachReceiptActivity2, AttachReceiptPhotoPickerActivity.class), 1);
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                i = 2075111343;
                C0DX.A0B(i, iA05);
                return;
            case 25:
                iA05 = C0DX.A05(-851998590);
                Object obj = ((C37760Hx0) this.A00).A02;
                if (obj != null) {
                    FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) obj;
                    fbFragmentActivity.setResult(0);
                    fbFragmentActivity.finish();
                }
                i = -583988653;
                C0DX.A0B(i, iA05);
                return;
            case 26:
                iA05 = C0DX.A05(213439247);
                InterfaceC44116KrM interfaceC44116KrM = ((C37760Hx0) this.A00).A02;
                if (interfaceC44116KrM != null) {
                    AttachReceiptPhotoPickerActivity attachReceiptPhotoPickerActivity = (AttachReceiptPhotoPickerActivity) interfaceC44116KrM;
                    String str10 = attachReceiptPhotoPickerActivity.A00;
                    if (str10 == null || str10.length() == 0) {
                        str10 = "";
                    }
                    Intent intent2 = new Intent();
                    intent2.putExtra("selected_photo_uri", str10);
                    AbstractC21730s9.A00.A00(attachReceiptPhotoPickerActivity, intent2, -1);
                    attachReceiptPhotoPickerActivity.finish();
                }
                i = -544640906;
                C0DX.A0B(i, iA05);
                return;
            case 27:
                iA05 = C0DX.A05(942183077);
                C37608Hth c37608Hth = (C37608Hth) this.A00;
                CallerContext callerContext4 = C37608Hth.A09;
                C37503Hry c37503Hry = c37608Hth.A02;
                A53 a533 = (A53) C273418w.A0D(c37503Hry.A01);
                FbUserSession fbUserSession = c37503Hry.A00;
                a533.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "copy_pressed");
                C37608Hth c37608Hth2 = c37503Hry.A02;
                if (c37608Hth2 != null) {
                    C24750yX.A0G(fbUserSession, 0);
                    AttachReceiptCopyButtonView attachReceiptCopyButtonView = c37608Hth2.A04;
                    attachReceiptCopyButtonView.A0U(AbstractC93734aB.A0B(attachReceiptCopyButtonView), fbUserSession, false);
                    c37608Hth2.A00.removeCallbacks(c37608Hth2.A08);
                }
                c37503Hry.A02 = c37608Hth;
                C24750yX.A0G(fbUserSession, 0);
                BetterTextView betterTextView = c37608Hth.A06;
                if (betterTextView != null) {
                    CharSequence text = betterTextView.getText();
                    C24750yX.A0C(text);
                    if (text.length() > 0) {
                        AttachReceiptCopyButtonView attachReceiptCopyButtonView2 = c37608Hth.A04;
                        Context context = attachReceiptCopyButtonView2.getContext();
                        Object systemService = context.getSystemService("clipboard");
                        C24750yX.A0K(systemService, AnonymousClass000.A00(3));
                        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Copied Text", betterTextView.getText()));
                        attachReceiptCopyButtonView2.A0U(context, fbUserSession, true);
                        c37608Hth.A00.postDelayed(c37608Hth.A08, 3000L);
                    }
                }
                BankAccountDetail bankAccountDetail = c37608Hth.A03;
                if (bankAccountDetail != null) {
                    String str11 = bankAccountDetail.A02;
                    if (str11 == null || str11.length() == 0) {
                        C40986JaG c40986JaG = c37503Hry.A03;
                        if (c40986JaG != null) {
                            C39319Imt c39319Imt = c40986JaG.A02;
                            C42012Jtl c42012JtlA00 = C42012Jtl.A00();
                            InterfaceC44153Krx interfaceC44153Krx = c39319Imt.A0E;
                            synchronized (c42012JtlA00.A03) {
                                zA032 = C42012Jtl.A03(interfaceC44153Krx, c42012JtlA00);
                            }
                            if (zA032) {
                                C40986JaG c40986JaG2 = c37503Hry.A03;
                                if (c40986JaG2 != null) {
                                    c40986JaG2.A02.A07(3);
                                }
                                c37503Hry.A03 = null;
                            }
                        }
                    } else {
                        try {
                            PackageManager packageManager = AbstractC93734aB.A0B(c37608Hth.A04).getPackageManager();
                            if (packageManager != null) {
                                packageManager.getPackageInfo(str11, 0);
                                View view13 = c37608Hth.A0I;
                                C24750yX.A0B(view13);
                                Context contextA0B = AbstractC93734aB.A0B(c37608Hth.A04);
                                BankAccountDetail bankAccountDetail2 = c37608Hth.A03;
                                C40986JaG c40986JaGA00 = AbstractC40470JFp.A00(null, view13, AbstractC165627oS.A14(contextA0B, bankAccountDetail2 != null ? bankAccountDetail2.A04 : null, 2132029578), -1);
                                c37503Hry.A03 = c40986JaGA00;
                                c40986JaGA00.A05(new ViewOnClickListenerC42238Jzv(c37503Hry, c37608Hth, str11, 1), 2132029577);
                                C40986JaG c40986JaG3 = c37503Hry.A03;
                                if (c40986JaG3 != null) {
                                    c40986JaG3.A03(3);
                                }
                                C40986JaG c40986JaG4 = c37503Hry.A03;
                                if (c40986JaG4 != null) {
                                    c40986JaG4.A01();
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                    }
                    C0DX.A0B(i, iA05);
                    return;
                }
                i = -2118385439;
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(1081627978);
                ((C09Z) this.A00).A0z();
                i = -505024362;
                C0DX.A0B(i, iA05);
                return;
            case 29:
                iA05 = C0DX.A05(149064728);
                Object obj2 = ((C37768Hx8) this.A00).A02;
                if (obj2 != null) {
                    ((FbFragmentActivity) obj2).finish();
                }
                i = 570546015;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = C0DX.A05(-1792104486);
                Intent intentA04 = AbstractC93744aC.A04(AbstractC93734aB.A0C(), "https://m.facebook.com/help/messenger-app/750020781733477");
                PaymentAwarenessLearnMoreFooterView paymentAwarenessLearnMoreFooterView = (PaymentAwarenessLearnMoreFooterView) this.A00;
                AbstractC36436HSr.A11(intentA04, paymentAwarenessLearnMoreFooterView, paymentAwarenessLearnMoreFooterView.A00.A03());
                i = 458727821;
                C0DX.A0B(i, iA05);
                return;
            case 31:
                iA05 = C0DX.A05(828985587);
                ((M2K) this.A00).A00.A03(AbstractC93744aC.A04(AbstractC93734aB.A0C(), "https://m.facebook.com/help/messenger-app/728431013914433"));
                i = 1608633611;
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(-771531976);
                Intent data = AbstractC93734aB.A0C().setData(Uri.parse("https://m.facebook.com/facebook_pay/transactions"));
                MessengerPayHistoryActivity messengerPayHistoryActivity = (MessengerPayHistoryActivity) this.A00;
                AbstractC36435HSq.A10(messengerPayHistoryActivity.A03).A02().A0B(messengerPayHistoryActivity, data);
                i = -549007771;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = C0DX.A05(-326562117);
                ((FbFragmentActivity) this.A00).finish();
                i = -421197055;
                C0DX.A0B(i, iA05);
                return;
            case 34:
                iA05 = C0DX.A05(1463247003);
                MessengerPayHistoryActivity messengerPayHistoryActivity2 = (MessengerPayHistoryActivity) this.A00;
                C37654HuT c37654HuTA00 = C37654HuT.A00((C35291fi) messengerPayHistoryActivity2.A01.get());
                C45075LNs c45075LNs = new C45075LNs("p2p_cancel_history");
                c45075LNs.A0E("pigeon_reserved_keyword_module", "p2p_settings");
                c37654HuTA00.A03(c45075LNs);
                messengerPayHistoryActivity2.finish();
                i = -944321621;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(1473097319);
                if (view.getId() == R.id._name_removed__res_0x7f0b16c1) {
                    P2pPaymentMemoView p2pPaymentMemoView = (P2pPaymentMemoView) this.A00;
                    CallerContext callerContext5 = P2pPaymentMemoView.A0A;
                    InterfaceC44530KyC interfaceC44530KyC = p2pPaymentMemoView.A04;
                    if (interfaceC44530KyC != null) {
                        interfaceC44530KyC.CZV();
                    }
                }
                i = 1746561453;
                C0DX.A0B(i, iA05);
                return;
            case 36:
                iA05 = C0DX.A05(-237574399);
                if (view.getId() == R.id._name_removed__res_0x7f0b0d70) {
                    P2pPaymentMemoView p2pPaymentMemoView2 = (P2pPaymentMemoView) this.A00;
                    CallerContext callerContext6 = P2pPaymentMemoView.A0A;
                    InterfaceC44530KyC interfaceC44530KyC2 = p2pPaymentMemoView2.A04;
                    if (interfaceC44530KyC2 != null) {
                        interfaceC44530KyC2.CDv();
                    }
                }
                i = -756364262;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(884244470);
                HubIntroBrandingView hubIntroBrandingView = (HubIntroBrandingView) this.A00;
                AbstractC36436HSr.A11(AbstractC93744aC.A04(AbstractC93734aB.A0C(), AbstractC44809L6o.A00(434)), hubIntroBrandingView, AbstractC36435HSq.A10(hubIntroBrandingView.A04).A05());
                i = 393325672;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(-2083287701);
                InterfaceC44329Kup interfaceC44329Kup = ((C37342HoG) this.A00).A02;
                if (interfaceC44329Kup == null) {
                    i = 202655546;
                } else {
                    interfaceC44329Kup.AOs();
                    i = -719004699;
                }
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(628433105);
                C42019Jtv c42019Jtv = (C42019Jtv) this.A00;
                if (c42019Jtv.A0Y) {
                    c42019Jtv.A07();
                } else {
                    c42019Jtv.A08();
                }
                i = 42336705;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = C0DX.A05(205972798);
                QuicksilverShareMenuDialogFragment quicksilverShareMenuDialogFragment = (QuicksilverShareMenuDialogFragment) this.A00;
                View.OnTouchListener onTouchListener = QuicksilverShareMenuDialogFragment.A06;
                JOQ joq = quicksilverShareMenuDialogFragment.A00;
                if (joq != null) {
                    QuicksilverActivity quicksilverActivity = joq.A00;
                    ((NP2) quicksilverActivity.A07.get()).A0A(EnumC46668MKu.A0u);
                    C38984Idi c38984Idi = (C38984Idi) ((AbstractC40275J7u) quicksilverActivity.A06.get());
                    C24750yX.A0G(quicksilverActivity.A2g(), 0);
                    LT8 lt8A00 = ((C48285Myc) AbstractC93744aC.A0c(c38984Idi.A00, 1, 132790)).A00();
                    if (lt8A00 != null && (c48215Mw4 = (nh0 = c38984Idi.A04).A09) != null) {
                        C34190GBr c34190GBr = (C34190GBr) C273418w.A0D(c38984Idi.A03);
                        N36 n36 = nh0.A0B;
                        if (c34190GBr.A01()) {
                            C0FM c0fmA0D = C09a.A00().A0D();
                            String str12 = c48215Mw4.A0f;
                            String str13 = c48215Mw4.A0g;
                            String string = null;
                            if (n36 == null || (mj1A00 = n36.A00()) == null) {
                                if (n36 == null) {
                                    str3 = null;
                                }
                                String str14 = c48215Mw4.A0m;
                                String str15 = c48215Mw4.A0i;
                                Uri uri = c48215Mw4.A08;
                                String strValueOf2 = uri != null ? "" : String.valueOf(uri);
                                GameEntityShareExtras gameEntityShareExtras = new GameEntityShareExtras();
                                ((GameShareExtras) gameEntityShareExtras).A01 = str12;
                                ((GameShareExtras) gameEntityShareExtras).A02 = str13;
                                ((GameShareExtras) gameEntityShareExtras).A03 = string;
                                ((GameShareExtras) gameEntityShareExtras).A00 = str3;
                                gameEntityShareExtras.A00 = C0RG.A0C;
                                gameEntityShareExtras.A03 = str14;
                                gameEntityShareExtras.A02 = str15;
                                gameEntityShareExtras.A01 = strValueOf2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                Intent type = new Intent(AnonymousClass000.A00(23)).addFlags(1).setPackage("com.facebook.katana").putExtra("extras_game_share_extras", gameEntityShareExtras).setType("application/instant-games");
                                C24750yX.A0C(type);
                                c0fmA0D.A0D(type, lt8A00, MI7.A05.code);
                            } else {
                                string = mj1A00.toString();
                            }
                            str3 = n36.A00;
                            String str142 = c48215Mw4.A0m;
                            String str152 = c48215Mw4.A0i;
                            Uri uri2 = c48215Mw4.A08;
                            if (uri2 != null) {
                            }
                            GameEntityShareExtras gameEntityShareExtras2 = new GameEntityShareExtras();
                            ((GameShareExtras) gameEntityShareExtras2).A01 = str12;
                            ((GameShareExtras) gameEntityShareExtras2).A02 = str13;
                            ((GameShareExtras) gameEntityShareExtras2).A03 = string;
                            ((GameShareExtras) gameEntityShareExtras2).A00 = str3;
                            gameEntityShareExtras2.A00 = C0RG.A0C;
                            gameEntityShareExtras2.A03 = str142;
                            gameEntityShareExtras2.A02 = str152;
                            gameEntityShareExtras2.A01 = strValueOf2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            Intent type2 = new Intent(AnonymousClass000.A00(23)).addFlags(1).setPackage("com.facebook.katana").putExtra("extras_game_share_extras", gameEntityShareExtras2).setType("application/instant-games");
                            C24750yX.A0C(type2);
                            c0fmA0D.A0D(type2, lt8A00, MI7.A05.code);
                        }
                    }
                    quicksilverShareMenuDialogFragment.A0z();
                }
                i = -1167045028;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = C0DX.A05(721159177);
                QuicksilverShareMenuDialogFragment quicksilverShareMenuDialogFragment2 = (QuicksilverShareMenuDialogFragment) this.A00;
                View.OnTouchListener onTouchListener2 = QuicksilverShareMenuDialogFragment.A06;
                ((NP2) C273418w.A0D(quicksilverShareMenuDialogFragment2.A05)).A0A(EnumC46668MKu.A0s);
                quicksilverShareMenuDialogFragment2.A0z();
                i = 41401289;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA05 = C0DX.A05(-43236816);
                QuicksilverShareMenuDialogFragment quicksilverShareMenuDialogFragment3 = (QuicksilverShareMenuDialogFragment) this.A00;
                View.OnTouchListener onTouchListener3 = QuicksilverShareMenuDialogFragment.A06;
                JOQ joq2 = quicksilverShareMenuDialogFragment3.A00;
                if (joq2 != null) {
                    QuicksilverActivity quicksilverActivity2 = joq2.A00;
                    ((NP2) quicksilverActivity2.A07.get()).A0A(EnumC46668MKu.A0v);
                    C38984Idi c38984Idi2 = (C38984Idi) ((AbstractC40275J7u) quicksilverActivity2.A06.get());
                    C24750yX.A0G(quicksilverActivity2.A2g(), 0);
                    NH0 nh02 = c38984Idi2.A04;
                    C48215Mw4 c48215Mw42 = nh02.A09;
                    if (c48215Mw42 != null) {
                        String str16 = c48215Mw42.A0f;
                        String str17 = c48215Mw42.A0g;
                        N36 n362 = nh02.A0B;
                        String strValueOf3 = String.valueOf(n362 != null ? n362.A00() : null);
                        N36 n363 = nh02.A0B;
                        String str18 = n363 != null ? n363.A00 : null;
                        String str19 = c48215Mw42.A0m;
                        String str20 = c48215Mw42.A0i;
                        Uri uri3 = c48215Mw42.A08;
                        String string2 = uri3 == null ? "" : uri3.toString();
                        GameEntityShareExtras gameEntityShareExtras3 = new GameEntityShareExtras();
                        ((GameShareExtras) gameEntityShareExtras3).A01 = str16;
                        ((GameShareExtras) gameEntityShareExtras3).A02 = str17;
                        ((GameShareExtras) gameEntityShareExtras3).A03 = strValueOf3;
                        ((GameShareExtras) gameEntityShareExtras3).A00 = str18;
                        gameEntityShareExtras3.A00 = C0RG.A0C;
                        gameEntityShareExtras3.A03 = str19;
                        gameEntityShareExtras3.A02 = str20;
                        gameEntityShareExtras3.A01 = string2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C18O.A0M().A0D(AbstractC33089Fjl.A00(gameEntityShareExtras3), ((C48285Myc) AbstractC165627oS.A12(c38984Idi2.A00, 132790)).A00(), MI7.A0C.code);
                    }
                    quicksilverShareMenuDialogFragment3.A0z();
                }
                i = 1992101073;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA05 = C0DX.A05(-47336395);
                C37334Hnx c37334Hnx = (C37334Hnx) this.A00;
                CallerContext callerContext7 = C37334Hnx.A09;
                FRXFriendsAutoCompleteView fRXFriendsAutoCompleteView = c37334Hnx.A07;
                if (fRXFriendsAutoCompleteView.A04 != null && (interfaceC44332Kus = fRXFriendsAutoCompleteView.A02) != null) {
                    interfaceC44332Kus.C74();
                }
                fRXFriendsAutoCompleteView.A04 = null;
                fRXFriendsAutoCompleteView.getEditableText().clear();
                i = -1533290847;
                C0DX.A0B(i, iA05);
                return;
            case 44:
                iA05 = C0DX.A05(24027936);
                FragmentActivity activity2 = ((Fragment) this.A00).getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                }
                i = -1012639262;
                C0DX.A0B(i, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(-1139093045);
                C39017Iep c39017Iep = (C39017Iep) this.A00;
                PhotoRequirementsView photoRequirementsView = c39017Iep.A0C;
                C24750yX.A0F(photoRequirementsView);
                photoRequirementsView.A02 = true;
                photoRequirementsView.removeAllViews();
                Context context2 = photoRequirementsView.getContext();
                C24750yX.A0F(context2);
                int iA06 = AbstractC43351vP.A06(AbstractC41984JtF.A01(context2, R.attr._name_removed__res_0x7f040b76), HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                View view14 = photoRequirementsView.A00;
                C24750yX.A0F(view14);
                C37302Hmr c37302Hmr = new C37302Hmr(context2, view14, iA06, false);
                photoRequirementsView.A01 = c37302Hmr;
                photoRequirementsView.addView(c37302Hmr);
                C37302Hmr c37302Hmr2 = photoRequirementsView.A01;
                C24750yX.A0F(c37302Hmr2);
                c37302Hmr2.A01();
                IdCaptureLogger idCaptureLogger = ((P4h) c39017Iep).A02;
                if (idCaptureLogger != null) {
                    idCaptureLogger.logButtonClick(IdCaptureButton.SHOW_PHOTO_REQUIREMENTS);
                }
                i = -155879823;
                C0DX.A0B(i, iA05);
                return;
            case 46:
                iA05 = C0DX.A05(-1264370739);
                P4d p4d = (P4d) this.A00;
                IdCaptureLogger idCaptureLogger2 = p4d.A02;
                if (idCaptureLogger2 != null) {
                    idCaptureLogger2.logButtonClick(IdCaptureButton.CAPTURE_STEP_BACK_BUTTON);
                }
                WeakReference weakReference = p4d.A00;
                if (weakReference != null && (interfaceC44339Kv0 = (InterfaceC44339Kv0) weakReference.get()) != null) {
                    interfaceC44339Kv0.Btb();
                }
                i = -39137022;
                C0DX.A0B(i, iA05);
                return;
            case 47:
                iA05 = C0DX.A05(-1463379264);
                WeakReference weakReference2 = ((P4d) this.A00).A00;
                if (weakReference2 != null && (interfaceC44339Kv02 = (InterfaceC44339Kv0) weakReference2.get()) != null) {
                    R8C r8c = ((IdCaptureActivity) interfaceC44339Kv02).A03;
                    if (r8c == null) {
                        C24750yX.A0O("presenter");
                        throw C0RU.createAndThrow();
                    }
                    r8c.A04 = CaptureState.CAPTURING_MANUAL;
                    R8C.A02(null, r8c, true);
                }
                i = -1754001883;
                C0DX.A0B(i, iA05);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA05 = C0DX.A05(-303470485);
                FragmentActivity activity3 = ((Fragment) this.A00).getActivity();
                if (activity3 != null) {
                    activity3.onBackPressed();
                }
                i = -187954342;
                C0DX.A0B(i, iA05);
                return;
            case 49:
                iA05 = C0DX.A05(-159092103);
                FragmentActivity activity4 = ((Fragment) this.A00).getActivity();
                if (activity4 != null) {
                    activity4.onBackPressed();
                }
                i = -767693383;
                C0DX.A0B(i, iA05);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                iA05 = C0DX.A05(-1342180881);
                WeakReference weakReference3 = ((C37437Hqd) this.A00).A00;
                if (weakReference3 != null) {
                    weakReference3.get();
                }
                i = 206647995;
                C0DX.A0B(i, iA05);
                return;
            case 51:
                iA05 = C0DX.A05(-330157862);
                C37323Hna c37323Hna = (C37323Hna) this.A00;
                SelfieCaptureLogger selfieCaptureLogger = c37323Hna.A02;
                if (selfieCaptureLogger != null) {
                    selfieCaptureLogger.logEvent("consent_picker_learn_more_click");
                }
                InterfaceC44340Kv1 interfaceC44340Kv1 = c37323Hna.A03;
                if (interfaceC44340Kv1 != null) {
                    interfaceC44340Kv1.CUP(c37323Hna.A04);
                }
                i = 1118822190;
                C0DX.A0B(i, iA05);
                return;
            case 52:
                iA05 = C0DX.A05(165223975);
                ((C37302Hmr) this.A00).A00();
                i = -617043682;
                C0DX.A0B(i, iA05);
                return;
            case 53:
                iA05 = C0DX.A05(-1389766157);
                C37296Hmi c37296Hmi = (C37296Hmi) this.A00;
                SelfieCaptureLogger selfieCaptureLogger2 = c37296Hmi.A02;
                if (selfieCaptureLogger2 != null) {
                    selfieCaptureLogger2.logEvent("consent_disclaimer_learn_more_click");
                }
                InterfaceC44340Kv1 interfaceC44340Kv12 = c37296Hmi.A03;
                if (interfaceC44340Kv12 != null) {
                    interfaceC44340Kv12.CUP(c37296Hmi.A04);
                }
                i = -1410145304;
                C0DX.A0B(i, iA05);
                return;
            case 54:
                iA05 = C0DX.A05(-391282134);
                ((C37302Hmr) this.A00).A00();
                i = -854803508;
                C0DX.A0B(i, iA05);
                return;
            case 55:
                iA05 = C0DX.A05(460453248);
                ((TextView) this.A00).setText("");
                i = -2134259481;
                C0DX.A0B(i, iA05);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                iA05 = C0DX.A05(-1901120521);
                GeneratedStickerSearchFragment generatedStickerSearchFragment = (GeneratedStickerSearchFragment) this.A00;
                List listA01 = GeneratedStickerSearchFragment.A06(generatedStickerSearchFragment).A01();
                String strA0w = C18N.A0w(listA01, new Random().nextInt(listA01.size()));
                EditText editText = generatedStickerSearchFragment.A00;
                if (editText != null) {
                    editText.setText(strA0w);
                }
                i = -1538353142;
                C0DX.A0B(i, iA05);
                return;
            case 57:
                iA05 = C0DX.A05(1337047306);
                GeneratedStickerSearchFragment.A0A((GeneratedStickerSearchFragment) this.A00);
                i = -1361344871;
                C0DX.A0B(i, iA05);
                return;
            case 58:
                iA05 = C0DX.A05(-241761274);
                C39066Ifc c39066Ifc = (C39066Ifc) this.A00;
                String str21 = C39066Ifc.__redex_internal_original_name;
                C40262J7d c40262J7d = c39066Ifc.A06;
                if (c40262J7d != null) {
                    c40262J7d.A00();
                }
                i = -52810470;
                C0DX.A0B(i, iA05);
                return;
            case 59:
                iA05 = C0DX.A05(-795206403);
                C39065Ifb c39065Ifb = (C39065Ifb) this.A00;
                List list = C44C.A0J;
                C40262J7d c40262J7d2 = c39065Ifb.A06;
                if (c40262J7d2 != null) {
                    c40262J7d2.A00();
                }
                i = 1326326416;
                C0DX.A0B(i, iA05);
                return;
            case 60:
                iA05 = C0DX.A05(2094629699);
                try {
                    RemixFooterFragment remixFooterFragment = (RemixFooterFragment) this.A00;
                    remixFooterFragment.A06.dismiss();
                    remixFooterFragment.A05.A00(EnumC39887IwW.CLICK_CLOSE_BUTTON);
                } catch (C79303mM e) {
                    C18960nH.A0M("RemixDismissibleFooterFragment", "%s: Error starting survey from intro, violated the state machine", e, "Survey Remix: ");
                }
                i = -710273928;
                C0DX.A0B(i, iA05);
                return;
            case 61:
                iA05 = C0DX.A05(1997202686);
                JXM jxm = (JXM) this.A00;
                AbstractC40249J6m abstractC40249J6m = jxm.A04;
                if (abstractC40249J6m != null) {
                    TitleBarButtonSpec titleBarButtonSpec = jxm.A05;
                    if (titleBarButtonSpec != null) {
                        C24750yX.A0F(view);
                        abstractC40249J6m.A00(titleBarButtonSpec);
                    }
                } else {
                    InterfaceC44341Kv2 interfaceC44341Kv2 = jxm.A03;
                    if (interfaceC44341Kv2 != null) {
                        C24750yX.A0F(view);
                        interfaceC44341Kv2.BnS();
                    }
                }
                i = 1837666;
                C0DX.A0B(i, iA05);
                return;
            case 62:
                iA05 = C0DX.A05(-803253043);
                AbstractC39151IhR abstractC39151IhR = (AbstractC39151IhR) this.A00;
                L6Q l6q = ((AbstractC36482HUz) abstractC39151IhR).A08;
                if (l6q == null) {
                    i = -1882059936;
                } else {
                    if (l6q.isPlaying() || l6q.BaE()) {
                        abstractC39151IhR.A0i();
                    } else {
                        abstractC39151IhR.A0j();
                    }
                    i = 147819715;
                }
                C0DX.A0B(i, iA05);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                iA05 = C0DX.A05(-765533362);
                VideoControlPlugin videoControlPlugin = (VideoControlPlugin) this.A00;
                Integer num = C0RG.A00;
                try {
                    C6IC c6ic = ((AbstractC36482HUz) videoControlPlugin).A06;
                    if (c6ic != null) {
                        videoControlPlugin.A02.setVisibility(8);
                        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) videoControlPlugin).A09;
                        String str22 = ((AbstractC36482HUz) videoControlPlugin).A0A;
                        PlayerOrigin playerOrigin = ((AbstractC36482HUz) videoControlPlugin).A03;
                        C6I3 c6i3 = videoControlPlugin.A0M;
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(videoControlPlugin.A04), "video_player_control_play_tap");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("event", "play_tap");
                            c62112rgA0A.A7f("video_plugin_session_id", "");
                            c62112rgA0A.A7f("surface", c6i3 != null ? c6i3.value : "");
                            c62112rgA0A.A7f("ui_signature", "nimbus");
                            String str23 = ((AbstractC36482HUz) videoControlPlugin).A0A;
                            c62112rgA0A.A7f(TraceFieldType.VideoId, str23 != null ? str23 : "");
                            c62112rgA0A.A7f("player_origin", playerOrigin != null ? playerOrigin.A00 : "");
                            if (playerOrigin == null || (str4 = playerOrigin.A01) == null) {
                                str4 = "";
                            }
                            c62112rgA0A.A7f("player_suborigin", str4);
                            c62112rgA0A.Beo();
                        }
                        if (anonymousClass899 == null || str22 == null || playerOrigin == null) {
                            c6ju = new C6JU(EnumC105054wK.A2g, -1);
                        } else {
                            if (c6i3 != null) {
                                C6J9 c6j9A0E = videoControlPlugin.A0E();
                                C0M4 c0m4 = videoControlPlugin.A03.A00;
                                c0m4.get();
                                AbstractC165637oT.A12(C18P.A0H());
                                boolean zA1X = C18N.A1X(C1CO.A08(), 36312174668943893L);
                                HVB.A02(c6j9A0E);
                                C56522SCd c56522SCdA01 = HVB.A01(c6j9A0E);
                                if ((c56522SCdA01 == null || c56522SCdA01.A0M(C56522SCd.class, 1199916693, 2026062967) == null) && !(HVB.A05(c6j9A0E) && zA1X)) {
                                    C41667JlQ c41667JlQ = (C41667JlQ) C273418w.A0D(videoControlPlugin.A07);
                                    Integer num2 = C0RG.A0N;
                                    Integer num3 = C0RG.A0C;
                                    int iA02 = anonymousClass899.A02(playerOrigin, str22);
                                    synchronized (c41667JlQ) {
                                        C24750yX.A0J(num2, num3);
                                        if (iA02 == 0) {
                                            c41667JlQ.A00(c6i3, num2, num3, str22);
                                        }
                                    }
                                } else {
                                    c0m4.get();
                                    C1BN.A0A();
                                    if (C18N.A1X(C1CO.A08(), 36312174669468182L)) {
                                        C41667JlQ c41667JlQ2 = (C41667JlQ) C273418w.A0D(videoControlPlugin.A07);
                                        Integer num4 = C0RG.A0N;
                                        Integer num5 = C0RG.A0C;
                                        anonymousClass899.A02(playerOrigin, str22);
                                        c41667JlQ2.A00(c6i3, num4, num5, str22);
                                    }
                                }
                                C0DX.A0B(i, iA05);
                                return;
                            }
                            int iA022 = anonymousClass899.A02(playerOrigin, str22);
                            C167327sI c167327sIA04 = ((C131276Fw) videoControlPlugin.A06.A00.get()).A07(playerOrigin, str22).A04();
                            if (c167327sIA04 == null || !c167327sIA04.A1Q()) {
                                C1070450z c1070450z = (C1070450z) C28231Dh.A01(AbstractC93734aB.A0B(videoControlPlugin), 147526);
                                c1070450z.A01();
                                C273418w.A0D(c1070450z.A01);
                                "256002347743983".equals("1442593136019356");
                            }
                            c6ju = new C6JU(EnumC105054wK.A2g, iA022);
                        }
                        c6ic.A0A(c6ju);
                        C39134Ih6.A00(EnumC39801Iv8.A05, c6ic);
                        num = C0RG.A01;
                    }
                    VideoControlPlugin.A00(videoControlPlugin, num);
                    i = -1152622155;
                    C0DX.A0B(i, iA05);
                    return;
                } catch (Throwable th) {
                    VideoControlPlugin.A00(videoControlPlugin, num);
                    throw th;
                }
            case 64:
                iA05 = C0DX.A05(-984488366);
                VideoControlPlugin videoControlPlugin2 = (VideoControlPlugin) this.A00;
                C6IC c6ic2 = ((AbstractC36482HUz) videoControlPlugin2).A06;
                if (c6ic2 != null) {
                    C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(videoControlPlugin2.A04), "video_player_control_pause_tap");
                    if (c62112rgA0A2.isSampled()) {
                        c62112rgA0A2.A7f("event", "pause_tap");
                        c62112rgA0A2.A7f("video_plugin_session_id", "");
                        C6I3 c6i32 = videoControlPlugin2.A0M;
                        c62112rgA0A2.A7f("surface", c6i32 != null ? c6i32.value : "");
                        c62112rgA0A2.A7f("ui_signature", "nimbus");
                        String str24 = ((AbstractC36482HUz) videoControlPlugin2).A0A;
                        c62112rgA0A2.A7f(TraceFieldType.VideoId, str24 != null ? str24 : "");
                        PlayerOrigin playerOrigin2 = ((AbstractC36482HUz) videoControlPlugin2).A03;
                        c62112rgA0A2.A7f("player_origin", playerOrigin2 != null ? playerOrigin2.A00 : "");
                        PlayerOrigin playerOrigin3 = ((AbstractC36482HUz) videoControlPlugin2).A03;
                        if (playerOrigin3 == null || (str5 = playerOrigin3.A01) == null) {
                            str5 = "";
                        }
                        c62112rgA0A2.A7f("player_suborigin", str5);
                        c62112rgA0A2.Beo();
                    }
                    videoControlPlugin2.A01.setVisibility(8);
                    AbstractC36448HTg.A02(EnumC105054wK.A2g, c6ic2);
                }
                i = 802453156;
                C0DX.A0B(i, iA05);
                return;
            case 65:
                iA05 = C0DX.A05(-190218932);
                ((C42019Jtv) this.A00).A07();
                i = -773239534;
                C0DX.A0B(i, iA05);
                return;
            case 66:
                iA05 = C0DX.A05(-1427485782);
                SplitFieldCodeInputView splitFieldCodeInputView = (SplitFieldCodeInputView) this.A00;
                ((View) splitFieldCodeInputView.A0A.get(splitFieldCodeInputView.A00)).requestFocus();
                splitFieldCodeInputView.A05.showSoftInput((View) splitFieldCodeInputView.A0A.get(splitFieldCodeInputView.A00), 0);
                i = 1493020750;
                C0DX.A0B(i, iA05);
                return;
            case 67:
                iA05 = C0DX.A05(-59949299);
                SplitFieldCodeInputView splitFieldCodeInputView2 = (SplitFieldCodeInputView) this.A00;
                splitFieldCodeInputView2.A02();
                Context context3 = splitFieldCodeInputView2.getContext();
                Object systemService2 = context3.getSystemService("clipboard");
                AnonymousClass066.A00(systemService2);
                ClipData primaryClip = ((ClipboardManager) systemService2).getPrimaryClip();
                if (primaryClip != null && primaryClip.getItemCount() > 0) {
                    charSequenceCoerceToText = primaryClip.getItemAt(0).coerceToText(context3);
                    if (charSequenceCoerceToText != null) {
                    }
                    popupWindow = splitFieldCodeInputView2.A06;
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                    }
                    i = -1136393340;
                    C0DX.A0B(i, iA05);
                    return;
                }
                charSequenceCoerceToText = "";
                int i5 = 0;
                for (int i6 = 0; i6 < charSequenceCoerceToText.length() && i5 < splitFieldCodeInputView2.A02; i6++) {
                    char cCharAt = charSequenceCoerceToText.charAt(i6);
                    if (cCharAt >= '0' && cCharAt <= '9') {
                        ((TextView) splitFieldCodeInputView2.A0A.get(i5)).setText(String.valueOf(cCharAt));
                        i5++;
                    }
                }
                popupWindow = splitFieldCodeInputView2.A06;
                if (popupWindow != null) {
                }
                i = -1136393340;
                C0DX.A0B(i, iA05);
                return;
            case 68:
                iA05 = C0DX.A05(1524362394);
                OV0 ov0 = ((C42691KHj) this.A00).A00;
                if (ov0 != null) {
                    ov0.onBackPressed();
                }
                i = 1173973552;
                C0DX.A0B(i, iA05);
                return;
            case 69:
                iA05 = C0DX.A05(-260906144);
                ((C49Y) ((ZeroE2ETestActivity) this.A00).A0D.get()).Cur(new Intent("com.facebook.zero.ACTION_ZERO_REFRESH_TOKEN").putExtra("zero_token_request_reason", "debug"));
                i = 1684120377;
                C0DX.A0B(i, iA05);
                return;
            case 70:
                iA05 = C0DX.A05(1107225278);
                AbstractC36435HSq.A13(((ZeroE2ETestActivity) this.A00).A0P).A0E("e2e_test");
                i = 1489535296;
                C0DX.A0B(i, iA05);
                return;
            case 71:
                iA05 = C0DX.A05(-434974558);
                ((C1079655a) ((ZeroE2ETestActivity) this.A00).A0N.get()).A03(C0RG.A0C);
                i = -740940154;
                C0DX.A0B(i, iA05);
                return;
            case 72:
                iA05 = C0DX.A05(-40503068);
                AutoMessengerNuxActivity autoMessengerNuxActivity = (AutoMessengerNuxActivity) this.A00;
                QuickPerformanceLogger quickPerformanceLogger = autoMessengerNuxActivity.A05;
                quickPerformanceLogger.markerEnd(238951010, autoMessengerNuxActivity.A07.get(), (short) 2);
                quickPerformanceLogger.markerStart(238947189);
                autoMessengerNuxActivity.finish();
                i = 1660295652;
                C0DX.A0B(i, iA05);
                return;
            case 73:
                iA05 = C0DX.A05(-649311661);
                FragmentActivity activity5 = ((Fragment) this.A00).getActivity();
                Preconditions.checkNotNull(activity5);
                AbstractC41925Jrq.A03(activity5);
                i = -888944917;
                C0DX.A0B(i, iA05);
                return;
            case 74:
                iA05 = C0DX.A05(1544435492);
                ((FbFragmentActivity) this.A00).finish();
                i = 16339855;
                C0DX.A0B(i, iA05);
                return;
            case 75:
                iA05 = C0DX.A05(-550377354);
                ZeroMessengerOptInPreferenceActivity zeroMessengerOptInPreferenceActivity = (ZeroMessengerOptInPreferenceActivity) this.A00;
                Intent intentA0E = C18N.A0E(zeroMessengerOptInPreferenceActivity, ZeroMessengerOptinActivity.class);
                C0M4 c0m42 = zeroMessengerOptInPreferenceActivity.A04.A00;
                QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m42);
                AtomicInteger atomicInteger = zeroMessengerOptInPreferenceActivity.A06;
                quickPerformanceLoggerA0W.markerStart(238958692, atomicInteger.get());
                C18N.A0W(c0m42).markerPoint(238958692, atomicInteger.get(), "SETTINGS");
                intentA0E.putExtra("extra_feature_qpl_instance_key", atomicInteger.toString());
                boolean zA1B = ZeroMessengerOptInPreferenceActivity.A1B(zeroMessengerOptInPreferenceActivity);
                String strA004 = AbstractC165597oP.A00(103);
                if (!zA1B) {
                    if (ZeroMessengerOptInPreferenceActivity.A1C(zeroMessengerOptInPreferenceActivity)) {
                        strA00 = C18M.A00(242);
                        intentA0E.putExtra("extra_feature", strA00);
                        strA002 = "semi_free_messenger_nux";
                    }
                    C18N.A0W(c0m42).markerPoint(238956477, atomicInteger.get(), "start_optin_activity");
                    AbstractC10200Or.A09(zeroMessengerOptInPreferenceActivity, intentA0E);
                    zeroMessengerOptInPreferenceActivity.finish();
                    i = -879182877;
                    C0DX.A0B(i, iA05);
                    return;
                }
                strA00 = C18M.A00(190);
                intentA0E.putExtra("extra_feature", strA00);
                strA002 = C18M.A00(189);
                intentA0E.putExtra("disable_nux_feature", strA002);
                C18N.A0W(c0m42).markerAnnotate(238958692, atomicInteger.get(), strA004, strA00);
                C18N.A0W(c0m42).markerPoint(238956477, atomicInteger.get(), "start_optin_activity");
                AbstractC10200Or.A09(zeroMessengerOptInPreferenceActivity, intentA0E);
                zeroMessengerOptInPreferenceActivity.finish();
                i = -879182877;
                C0DX.A0B(i, iA05);
                return;
            case 76:
                iA05 = C0DX.A05(904024064);
                ((C09Z) this.A00).A0z();
                i = 815131511;
                C0DX.A0B(i, iA05);
                return;
            case 77:
                iA05 = C0DX.A05(-1991552004);
                ZeroMessengerNuxActivity zeroMessengerNuxActivity = (ZeroMessengerNuxActivity) this.A00;
                QuickPerformanceLogger quickPerformanceLogger2 = zeroMessengerNuxActivity.A0E;
                quickPerformanceLogger2.markerEnd(238947887, zeroMessengerNuxActivity.A0G.get(), (short) 2);
                quickPerformanceLogger2.markerStart(238949807);
                zeroMessengerNuxActivity.finish();
                i = 704374628;
                C0DX.A0B(i, iA05);
                return;
            case 78:
                iA05 = C0DX.A05(81505024);
                Intent intentA0C = AbstractC93734aB.A0C();
                ZeroOptinInterstitialActivity zeroOptinInterstitialActivity = (ZeroOptinInterstitialActivity) this.A00;
                intentA0C.setData(zeroOptinInterstitialActivity.A00);
                intentA0C.setFlags(335544320);
                AbstractC10200Or.A02(zeroOptinInterstitialActivity.getApplicationContext(), intentA0C);
                i = -894365921;
                C0DX.A0B(i, iA05);
                return;
            case 79:
                iA05 = C0DX.A05(1838905663);
                ((ZeroOptinInterstitialActivity) this.A00).A3G();
                i = 631387276;
                C0DX.A0B(i, iA05);
                return;
            case 80:
                iA05 = C0DX.A05(1820092674);
                DialtoneOptinInterstitialActivityNew dialtoneOptinInterstitialActivityNew = (DialtoneOptinInterstitialActivityNew) this.A00;
                Intent intentA0C2 = AbstractC93734aB.A0C();
                AbstractC36436HSr.A12(intentA0C2, ((AbstractC41912Jrb) dialtoneOptinInterstitialActivityNew.A04).A05);
                intentA0C2.setFlags(335544320);
                AbstractC10200Or.A02(dialtoneOptinInterstitialActivityNew.getApplicationContext(), intentA0C2);
                i = -1514782123;
                C0DX.A0B(i, iA05);
                return;
            case 81:
                iA05 = C0DX.A05(-2022201787);
                ((ZeroOptinInterstitialActivityBase) this.A00).A3I();
                i = -1163341587;
                C0DX.A0B(i, iA05);
                return;
            case 82:
                iA05 = C0DX.A05(-438577615);
                ((ZeroOptinInterstitialActivityBase) this.A00).A3J();
                i = -216450553;
                C0DX.A0B(i, iA05);
                return;
            case 83:
                iA05 = C0DX.A05(1566770704);
                Context context4 = (Context) this.A00;
                Intent intentA0E2 = C18N.A0E(context4.getApplicationContext(), NativeTermsAndConditionsActivity.class);
                intentA0E2.setFlags(268435456);
                AbstractC10200Or.A09(context4.getApplicationContext(), intentA0E2);
                i = 894480157;
                C0DX.A0B(i, iA05);
                return;
            case 84:
                iA05 = C0DX.A05(-1324503076);
                ((ZeroOptinInterstitialActivity) this.A00).A3G();
                i = 621414962;
                C0DX.A0B(i, iA05);
                return;
            case 85:
                iA05 = C0DX.A05(-974448592);
                Context context5 = (Context) this.A00;
                Intent intentA0E3 = C18N.A0E(context5.getApplicationContext(), NativeTermsAndConditionsActivity.class);
                intentA0E3.setFlags(268435456);
                AbstractC10200Or.A09(context5.getApplicationContext(), intentA0E3);
                i = 712827471;
                C0DX.A0B(i, iA05);
                return;
            case 86:
                iA05 = C0DX.A05(1944437580);
                ((ZeroOptinInterstitialActivityBase) this.A00).A3I();
                i = 1760400445;
                C0DX.A0B(i, iA05);
                return;
            case 87:
                iA05 = C0DX.A05(414444054);
                ((ZeroOptinInterstitialActivityBase) this.A00).A3J();
                i = 1436335414;
                C0DX.A0B(i, iA05);
                return;
            case 88:
                iA05 = C0DX.A05(-626465883);
                NativeOptinInterstitialActivity.A1A((NativeOptinInterstitialActivity) this.A00);
                i = 1371814670;
                C0DX.A0B(i, iA05);
                return;
            case 89:
                iA05 = C0DX.A05(-406144071);
                NativeOptinInterstitialActivity nativeOptinInterstitialActivity = (NativeOptinInterstitialActivity) this.A00;
                NativeOptinInterstitialActivity.A1B(nativeOptinInterstitialActivity);
                C5H9 c5h9 = (C5H9) ECG.A0t(nativeOptinInterstitialActivity.A07);
                nativeOptinInterstitialActivity.A2g();
                CarrierAndSimMccMnc carrierAndSimMccMncA00 = ((C57422hk) ECG.A0t(nativeOptinInterstitialActivity.A09)).A00();
                C0M4 c0m43 = nativeOptinInterstitialActivity.A09;
                Preconditions.checkNotNull(c0m43);
                ZeroOptinParams zeroOptinParams = new ZeroOptinParams(carrierAndSimMccMncA00, AbstractC36438HSt.A0v(c0m43));
                zeroOptinParams.A00 = "";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C5H9.A01(RequestPriority.INTERACTIVE, c5h9, zeroOptinParams, KJX.A01(nativeOptinInterstitialActivity, 37), C18M.A00(619), true);
                i = -855840738;
                C0DX.A0B(i, iA05);
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                iA05 = C0DX.A05(-1548046000);
                Intent intentA0C3 = AbstractC93734aB.A0C();
                KVV kvv = (KVV) this.A00;
                AbstractC36436HSr.A12(intentA0C3, kvv.A01.A04.trim());
                intentA0C3.setFlags(335544320);
                AbstractC10200Or.A0B(kvv.A00.getApplicationContext(), intentA0C3);
                i = -1446248411;
                C0DX.A0B(i, iA05);
                return;
            case 91:
                iA05 = C0DX.A05(1381488505);
                Intent intentA0C4 = AbstractC93734aB.A0C();
                KVV kvv2 = (KVV) this.A00;
                AbstractC36436HSr.A12(intentA0C4, kvv2.A01.A02.trim());
                intentA0C4.setFlags(335544320);
                AbstractC10200Or.A0B(kvv2.A00.getApplicationContext(), intentA0C4);
                i = 746014209;
                C0DX.A0B(i, iA05);
                return;
            case 92:
                iA05 = C0DX.A05(1423970199);
                ((FbFragmentActivity) this.A00).onBackPressed();
                i = -1557911679;
                C0DX.A0B(i, iA05);
                return;
            case 93:
                iA05 = C0DX.A05(-22028473);
                ((ZeroOptinInterstitialActivity) this.A00).A3G();
                i = -1504080368;
                C0DX.A0B(i, iA05);
                return;
            case 94:
                iA05 = C0DX.A05(114842478);
                ((ZeroOptinInterstitialActivity) this.A00).A3H(null);
                i = -178659364;
                C0DX.A0B(i, iA05);
                return;
            case 95:
                iA05 = C0DX.A05(-733316273);
                for (C41704Jm7 c41704Jm7 : ((C37331Hnt) this.A00).A04) {
                    synchronized (c41704Jm7) {
                        Dialog dialog = c41704Jm7.A00;
                        if (dialog != null) {
                            dialog.dismiss();
                            c41704Jm7.A00 = null;
                        }
                    }
                }
                i = 1865114061;
                C0DX.A0B(i, iA05);
                return;
            case 96:
                iA05 = C0DX.A05(-424676008);
                DialogC36869Hee dialogC36869Hee = (DialogC36869Hee) this.A00;
                if (dialogC36869Hee.A04 && dialogC36869Hee.isShowing()) {
                    if (!dialogC36869Hee.A06) {
                        TypedArray typedArrayObtainStyledAttributes = dialogC36869Hee.getContext().obtainStyledAttributes(new int[]{android.R.attr.windowCloseOnTouchOutside});
                        dialogC36869Hee.A05 = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        dialogC36869Hee.A06 = true;
                    }
                    if (dialogC36869Hee.A05) {
                        dialogC36869Hee.cancel();
                    }
                }
                i = 1023873509;
                C0DX.A0B(i, iA05);
                return;
            case 97:
                iA05 = C0DX.A05(134926967);
                C39312Imk c39312Imk = (C39312Imk) this.A00;
                Integer num6 = c39312Imk.A08;
                Integer num7 = C0RG.A01;
                Integer num8 = C0RG.A00;
                if (num6 == num7) {
                    c39312Imk.A01(num8);
                } else if (num6 == num8) {
                    c39312Imk.A01(num7);
                }
                i = -445778941;
                C0DX.A0B(i, iA05);
                return;
            case 98:
                iA05 = C0DX.A05(-1213519491);
                C37434Hqa c37434Hqa = (C37434Hqa) this.A00;
                Iterator it = c37434Hqa.A0E.iterator();
                while (it.hasNext()) {
                    ((InterfaceC44363KvR) it.next()).CLK(((SingleDateSelector) c37434Hqa.A03).A00);
                }
                c37434Hqa.A0z();
                i = -559590563;
                C0DX.A0B(i, iA05);
                return;
            case 99:
                iA05 = C0DX.A05(-1930682199);
                C37434Hqa c37434Hqa2 = (C37434Hqa) this.A00;
                Iterator it2 = c37434Hqa2.A0D.iterator();
                while (it2.hasNext()) {
                    ((View.OnClickListener) it2.next()).onClick(view);
                }
                c37434Hqa2.A0z();
                i = 412960016;
                C0DX.A0B(i, iA05);
                return;
            case 100:
                iA05 = C0DX.A05(1840070864);
                C37434Hqa c37434Hqa3 = (C37434Hqa) this.A00;
                c37434Hqa3.A02.setEnabled(AnonymousClass001.A1S(((SingleDateSelector) c37434Hqa3.A03).A00));
                c37434Hqa3.A04.toggle();
                CheckableImageButton checkableImageButton = c37434Hqa3.A04;
                c37434Hqa3.A04.setContentDescription(checkableImageButton.getContext().getString(checkableImageButton.isChecked() ? 2132028764 : 2132028766));
                C37434Hqa.A06(c37434Hqa3);
                i = 1733520911;
                C0DX.A0B(i, iA05);
                return;
            case 101:
                iA05 = C0DX.A05(635363267);
                TextInputLayout textInputLayout = ((JSG) this.A00).A02;
                Editable text2 = textInputLayout.A0V.getText();
                if (text2 != null) {
                    text2.clear();
                }
                TextInputLayout.A0D(textInputLayout.A0N, textInputLayout.A1B, textInputLayout);
                i = 1181448994;
                C0DX.A0B(i, iA05);
                return;
            case 102:
                iA05 = C0DX.A05(-1403866275);
                C39325Imz c39325Imz = (C39325Imz) this.A00;
                C39325Imz.A01((AutoCompleteTextView) ((JSG) c39325Imz).A02.A0V, c39325Imz);
                i = 952026145;
                C0DX.A0B(i, iA05);
                return;
            case 103:
                iA05 = C0DX.A05(1300436255);
                TextInputLayout textInputLayout2 = ((JSG) this.A00).A02;
                EditText editText2 = textInputLayout2.A0V;
                if (editText2 == null) {
                    i = -1411341293;
                } else {
                    int selectionEnd = editText2.getSelectionEnd();
                    EditText editText3 = textInputLayout2.A0V;
                    editText2.setTransformationMethod((editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) ? PasswordTransformationMethod.getInstance() : null);
                    if (selectionEnd >= 0) {
                        editText2.setSelection(selectionEnd);
                    }
                    TextInputLayout.A0D(textInputLayout2.A0N, textInputLayout2.A1B, textInputLayout2);
                    i = -1856941630;
                }
                C0DX.A0B(i, iA05);
                return;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                iA05 = C0DX.A05(-881369581);
                Function0 function0 = ((C41626Jkh) this.A00).A06;
                if (function0 != null) {
                    function0.invoke();
                }
                i = -426655445;
                C0DX.A0B(i, iA05);
                return;
            case 105:
                iA05 = C0DX.A05(1819868593);
                ((JRA) this.A00).A01.invoke();
                i = 1170522983;
                C0DX.A0B(i, iA05);
                return;
            default:
                iA05 = C0DX.A05(-986857492);
                ((Fragment) this.A00).requireActivity().onBackPressed();
                i = 717252255;
                C0DX.A0B(i, iA05);
                return;
        }
    }
}
