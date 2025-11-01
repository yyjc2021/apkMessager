package com.facebook.messaging.reactions;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.endtoend.EndToEnd;
import com.facebook.litho.LithoView;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.FastMessageReactionsPanelView;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.messaging.reactions.plugins.reactionsactionsdrawer.contextmenu.ReactionsContextMenuPresenter;
import com.facebook.messaging.reactions.plugins.reactionsactionsdrawer.themed.ThemedReactionsActionDrawerPresenter;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.base.Functions$ConstantFunction;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AC9;
import p000X.AO7;
import p000X.AOH;
import p000X.AbstractC07540Bh;
import p000X.AbstractC144326od;
import p000X.AbstractC165597oP;
import p000X.AbstractC182408iA;
import p000X.AbstractC22351AkC;
import p000X.AbstractC272018e;
import p000X.AbstractC31971Xk;
import p000X.AbstractC40721qH;
import p000X.AbstractC48312Ay;
import p000X.AbstractC56223RyW;
import p000X.AbstractC93734aB;
import p000X.AbstractRunnableC48392Bg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.AnonymousClass177;
import p000X.BS0;
import p000X.C02P;
import p000X.C0AH;
import p000X.C0CS;
import p000X.C0CT;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0QJ;
import p000X.C0RG;
import p000X.C113465Tw;
import p000X.C120275lg;
import p000X.C135306Wa;
import p000X.C141476jd;
import p000X.C159187dE;
import p000X.C169507w4;
import p000X.C177528Vl;
import p000X.C177538Vm;
import p000X.C179038bH;
import p000X.C181488gO;
import p000X.C184108lM;
import p000X.C186188pa;
import p000X.C187688sL;
import p000X.C187998sv;
import p000X.C18960nH;
import p000X.C189828wt;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C190778yY;
import p000X.C199569bw;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C1E6;
import p000X.C1FJ;
import p000X.C1GB;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C200509el;
import p000X.C205899pk;
import p000X.C205909pl;
import p000X.C205929pn;
import p000X.C24750yX;
import p000X.C26729Cic;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C27299CsE;
import p000X.C273418w;
import p000X.C27503CwI;
import p000X.C28231Dh;
import p000X.C2A9;
import p000X.C2AA;
import p000X.C2CD;
import p000X.C30299EHe;
import p000X.C41681s6;
import p000X.C43411vV;
import p000X.C45761zk;
import p000X.C479929i;
import p000X.C4E6;
import p000X.C57238SjP;
import p000X.C5ET;
import p000X.C6T7;
import p000X.C7a1;
import p000X.C84583wT;
import p000X.C865641e;
import p000X.C8Uv;
import p000X.C8VR;
import p000X.C8r4;
import p000X.C90W;
import p000X.C93774aF;
import p000X.C93814aK;
import p000X.C9OH;
import p000X.C9Uo;
import p000X.C9ZB;
import p000X.CRU;
import p000X.DialogC39086Ifx;
import p000X.EAI;
import p000X.EnumC34131dQ;
import p000X.Ff2;
import p000X.HTL;
import p000X.InterfaceC162357ib;
import p000X.InterfaceC164457mD;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC21950Ad9;
import p000X.InterfaceC22277Aix;
import p000X.InterfaceC22346Ak7;
import p000X.TA8;
import p000X.TLP;
import p000X.TWN;
import p000X.ViewOnTouchListenerC190798ya;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public class MessageReactionsOverlayFragment extends AbstractC48312Ay implements EAI, CallerContextable {
    public static Capabilities A0e;
    public static final CallerContext A0f = CallerContext.A06(MessageReactionsOverlayFragment.class);
    public int A00;
    public FbUserSession A01;
    public InterfaceC187048r6 A02;
    public InterfaceC21950Ad9 A03;
    public MenuDialogParams A04;
    public Message A05;
    public ThreadSummary A06;
    public InterfaceC164457mD A07;
    public MessageReactionsOverlayView A08;
    public C8VR A09;
    public ReactionsSet A0A;
    public C199569bw A0B;
    public C181488gO A0C;
    public Boolean A0D;
    public Boolean A0E;
    public Integer A0F;
    public boolean A0G;
    public C93814aK A0H;
    public InterfaceC162357ib A0I;
    public Ff2 A0J;
    public C179038bH A0K;
    public boolean A0L;
    public boolean A0M;
    public float[] A0N;
    public int[] A0O;
    public C2CD[] A0P;
    public final C0M4 A0Q = new C271918d(this, 49365);
    public final C0M4 A0U = new C271918d(this, 131404);
    public final C0M4 A0Z = C271818c.A00(68152);
    public final C0M4 A0b = C271818c.A00(147959);
    public final C0M4 A0R = C271918d.A00(65947);
    public final C0M4 A0V = C271918d.A00(115226);
    public final C0M4 A0S = C271918d.A00(147748);
    public final C0M4 A0T = C271918d.A00(68347);
    public final C0M4 A0W = C271818c.A00(68226);
    public final C0M4 A0c = C271918d.A00(65538);
    public final C0M4 A0d = C271918d.A00(148141);
    public final C0M4 A0X = C271818c.A00(67853);
    public final C0M4 A0Y = C271818c.A00(83163);
    public final C0M4 A0a = C271818c.A00(66011);

    public MessageReactionsOverlayFragment() {
        Boolean boolA0g = C18N.A0g();
        this.A0D = boolA0g;
        this.A0E = boolA0g;
        this.A00 = -1;
        this.A0O = new int[2];
        this.A0A = new ReactionsSet();
    }

    public static /* synthetic */ WindowInsets A06(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return WindowInsets.CONSUMED;
    }

    public static MessageReactionsOverlayFragment A08(VideoAttachmentData videoAttachmentData, InterfaceC187048r6 interfaceC187048r6, MenuDialogParams menuDialogParams, ThreadSummary threadSummary, C181488gO c181488gO, Capabilities capabilities, Integer num, float[] fArr, int[] iArr, boolean z) {
        ArrayList<? extends Parcelable> arrayListA0u;
        String str;
        Uri uri;
        A0e = capabilities;
        if (videoAttachmentData != null) {
            arrayListA0u = AnonymousClass001.A0u(2);
            MediaResource mediaResource = videoAttachmentData.A0I;
            if (mediaResource != null && (uri = mediaResource.A0F) != null) {
                arrayListA0u.add(uri);
            }
            Uri uri2 = videoAttachmentData.A0F;
            if (uri2 != null) {
                arrayListA0u.add(uri2);
            }
            if (videoAttachmentData.A0J == null && arrayListA0u.isEmpty()) {
                throw AnonymousClass001.A0L("Attempting to open the reactions overlay for a video with no thumbnail uri data.");
            }
        } else {
            arrayListA0u = null;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("message", c181488gO.A03);
        bundleA0G.putIntArray("message_location", iArr);
        if (arrayListA0u != null) {
            bundleA0G.putParcelableArrayList("video_data", arrayListA0u);
        }
        if (menuDialogParams != null) {
            bundleA0G.putParcelable("menu_params", menuDialogParams);
        }
        bundleA0G.putFloatArray("x_position", fArr);
        bundleA0G.putBoolean("should_hide_active_content", z);
        switch (num.intValue()) {
            case 0:
                str = "SHOW_BOTH_REACTION_PANEL_AND_ACTION_MENU";
                break;
            case 1:
                str = "SHOW_REACTION_PANEL_ONLY";
                break;
            case 2:
                str = "SHOW_ACTION_MENU_ONLY";
                break;
            default:
                str = "SHOW_CUSTOM_REACTION_VIEW_ONLY";
                break;
        }
        bundleA0G.putString("show_option", str);
        MessageReactionsOverlayFragment messageReactionsOverlayFragment = new MessageReactionsOverlayFragment();
        messageReactionsOverlayFragment.setArguments(bundleA0G);
        messageReactionsOverlayFragment.A02 = interfaceC187048r6;
        messageReactionsOverlayFragment.A06 = threadSummary;
        return messageReactionsOverlayFragment;
    }

    public static void A09(MessageReactionsOverlayFragment messageReactionsOverlayFragment) {
        MigColorScheme migColorSchemeB0P;
        Dialog dialog = messageReactionsOverlayFragment.mDialog;
        if (dialog == null || dialog.getWindow() == null) {
            return;
        }
        Window window = messageReactionsOverlayFragment.mDialog.getWindow();
        Context context = messageReactionsOverlayFragment.getContext();
        if (AbstractC31971Xk.A00(context) || AbstractC40721qH.A00(context)) {
            AbstractC272018e.A05(49152);
            C43411vV.A02(window, 0);
            return;
        }
        InterfaceC187048r6 interfaceC187048r6 = messageReactionsOverlayFragment.A02;
        if (interfaceC187048r6 == null || (migColorSchemeB0P = interfaceC187048r6.B0P()) == null) {
            return;
        }
        AbstractC272018e.A05(67372);
        int iA00 = C84583wT.A00(migColorSchemeB0P, messageReactionsOverlayFragment.A02.BIk());
        int iAlR = migColorSchemeB0P.AlR();
        AbstractC272018e.A05(49152);
        if (messageReactionsOverlayFragment.A0M) {
            iAlR = iA00;
        }
        C93774aF.A01(window, iA00, iAlR);
    }

    public static void A0A(MessageReactionsOverlayFragment messageReactionsOverlayFragment, String str, String str2) {
        Message message = messageReactionsOverlayFragment.A05;
        ParticipantInfo participantInfo = message != null ? message.A0L : null;
        C8VR c8vr = messageReactionsOverlayFragment.A09;
        if (message == null || participantInfo == null || c8vr == null) {
            return;
        }
        String str3 = participantInfo.A0G.f3830id;
        ThreadSummary threadSummary = messageReactionsOverlayFragment.A06;
        c8vr.A01(message, threadSummary != null ? Integer.valueOf(threadSummary.A1B.size()) : null, str, str2, null, null, str3);
    }

    public static void A0B(MessageReactionsOverlayFragment messageReactionsOverlayFragment, boolean z) {
        ViewPropertyAnimator duration;
        TWN twn;
        InterfaceC164457mD interfaceC164457mD = messageReactionsOverlayFragment.A07;
        if (interfaceC164457mD != null) {
            interfaceC164457mD.C1E();
        }
        MessageReactionsOverlayView messageReactionsOverlayView = messageReactionsOverlayFragment.A08;
        if (messageReactionsOverlayView == null || !z) {
            messageReactionsOverlayFragment.A10();
            return;
        }
        C189828wt c189828wt = new C189828wt(messageReactionsOverlayFragment, 0);
        for (C9Uo c9Uo : messageReactionsOverlayView.A06.A0k) {
            c9Uo.A0E = false;
        }
        if (messageReactionsOverlayView.A00 == null) {
            c189828wt.onAnimationCancel(ValueAnimator.ofInt(new int[0]));
            return;
        }
        C57238SjP c57238SjP = messageReactionsOverlayView.A08;
        if (c57238SjP != null) {
            long j = messageReactionsOverlayView.A0C ? 50L : 300L;
            TLP tlp = c57238SjP.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tlp.A06;
            c1ye.A05("messaging.reactions.reactionsactionsdrawer.ReactionsActionsDrawerPresenterSpec", "hide");
            try {
                try {
                    try {
                        if (TLP.A01(tlp)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC56223RyW.A00(38), "hide");
                            ThemedReactionsActionDrawerPresenter themedReactionsActionDrawerPresenter = tlp.A09;
                            LithoView lithoView = themedReactionsActionDrawerPresenter.A02;
                            if (lithoView != null) {
                                duration = lithoView.animate().translationY(lithoView.getHeight()).setDuration(j);
                                twn = new TWN(1, c189828wt, lithoView, themedReactionsActionDrawerPresenter);
                                duration.setListener(twn);
                            }
                            C18P.A18(c1ye);
                        } else if (TLP.A00(tlp)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC56223RyW.A00(37), "hide");
                            ReactionsContextMenuPresenter reactionsContextMenuPresenter = tlp.A08;
                            LithoView lithoView2 = reactionsContextMenuPresenter.A03;
                            if (lithoView2 != null) {
                                duration = lithoView2.animate().alpha(0.0f).setDuration(j);
                                twn = new TWN(0, c189828wt, lithoView2, reactionsContextMenuPresenter);
                                duration.setListener(twn);
                            }
                            C18P.A18(c1ye);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } finally {
                c1ye.A00();
            }
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        DialogC39086Ifx dialogC39086Ifx = new DialogC39086Ifx(getContext(), this, A0w());
        C5ET.A00(dialogC39086Ifx);
        Window window = dialogC39086Ifx.getWindow();
        AnonymousClass066.A00(window);
        window.setGravity(119);
        window.setLayout(-1, -1);
        return dialogC39086Ifx;
    }

    @Override // p000X.EAI
    public void AOq() {
        if (this.A0F == C0RG.A0N) {
            A0B(this, true);
        }
    }

    @Override // p000X.EAI
    public void BjY() {
        MessageReactionsOverlayView messageReactionsOverlayView = this.A08;
        if (messageReactionsOverlayView != null) {
            FastMessageReactionsPanelView fastMessageReactionsPanelView = messageReactionsOverlayView.A06;
            C0M4 c0m4 = fastMessageReactionsPanelView.A0J;
            AnonymousClass066.A00(c0m4);
            ((InterfaceC22346Ak7) c0m4.get()).B8q(new C187998sv(fastMessageReactionsPanelView, 0));
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        A0B(this, true);
        return true;
    }

    @Override // p000X.EAI
    public void Ckd(Integer num, String str, String str2, Map map) {
        Message message;
        ListenableFuture listenableFutureA01;
        if (this.A07 == null || (message = this.A05) == null || message.A1f == null) {
            return;
        }
        if (getContext() == null) {
            listenableFutureA01 = new C120275lg(new C1FJ(C18N.A0g()));
        } else {
            ThreadKey threadKey = this.A05.A0V;
            UserKey userKeyA0R = ThreadKey.A0R(threadKey);
            ListenableFuture listenableFutureA012 = userKeyA0R == null ? C1FJ.A01 : ((C30299EHe) AbstractC272018e.A07(requireContext(), 66697)).A01(userKeyA0R);
            Executor executor = (Executor) C272118f.A01(16449);
            C4E6 c4e6A03 = C4E6.A03(listenableFutureA012);
            Functions$ConstantFunction functions$ConstantFunction = new Functions$ConstantFunction();
            functions$ConstantFunction.value = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            listenableFutureA01 = C2AA.A01(new AO7(this, num, str, str2, map), C2AA.A02(new C190778yY(threadKey, this, 2), AbstractRunnableC48392Bg.A00(functions$ConstantFunction, c4e6A03, Throwable.class, executor), executor));
        }
        C1E6.A0D(new AOH(str, this, 3), listenableFutureA01);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Integer num;
        int iA02 = C0DX.A02(-219356664);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA05 = ((C19p) this.A0a.get()).A05(this);
        this.A01 = fbUserSessionA05;
        this.A0J = (Ff2) C1C7.A04(fbUserSessionA05, 100165);
        this.A0K = (C179038bH) C1C7.A04(this.A01, 115225);
        this.A09 = (C8VR) C1C7.A04(this.A01, 163904);
        A0q(2, C01942._name_removed__res_0x7f1f021f);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || bundle2.isEmpty()) {
            C18960nH.A0G("MessageReactionsOverlayFragment", "MessageReactionsOverlayFragment was instantiated without required arguments.");
            A10();
        } else {
            Message message = (Message) bundle2.getParcelable("message");
            this.A05 = message;
            this.A0D = Boolean.valueOf(AbstractC182408iA.A07(message));
            this.A0E = Boolean.valueOf(AbstractC182408iA.A0B(this.A05));
            this.A0O = bundle2.getIntArray("message_location");
            if (bundle2.containsKey("video_data")) {
                ArrayList parcelableArrayList = bundle2.getParcelableArrayList("video_data");
                AnonymousClass066.A00(parcelableArrayList);
                this.A0P = new C2CD[parcelableArrayList.size()];
                for (int i = 0; i < parcelableArrayList.size(); i++) {
                    this.A0P[i] = C2CD.A00((Uri) parcelableArrayList.get(i));
                }
            }
            if (bundle2.containsKey("menu_params")) {
                this.A04 = (MenuDialogParams) bundle2.getParcelable("menu_params");
            }
            this.A0N = bundle2.getFloatArray("x_position");
            this.A0L = bundle2.getBoolean("should_hide_active_content");
            C179038bH c179038bH = this.A0K;
            if (c179038bH != null) {
                Message message2 = this.A05;
                AnonymousClass066.A00(message2);
                Capabilities capabilities = A0e;
                ThreadSummary threadSummary = this.A06;
                C24750yX.A0G(message2, 1);
                this.A0A = new C177528Vl(threadSummary, capabilities, message2.A0l, message2.A00().A01).BOB(c179038bH.A00);
            }
            String string = bundle2.getString("show_option");
            AnonymousClass066.A00(string);
            if (string.equals("SHOW_BOTH_REACTION_PANEL_AND_ACTION_MENU")) {
                num = C0RG.A00;
            } else if (string.equals("SHOW_REACTION_PANEL_ONLY")) {
                num = C0RG.A01;
            } else if (string.equals("SHOW_ACTION_MENU_ONLY")) {
                num = C0RG.A0C;
            } else {
                if (!string.equals("SHOW_CUSTOM_REACTION_VIEW_ONLY")) {
                    throw AnonymousClass001.A0L(string);
                }
                num = C0RG.A0N;
            }
            this.A0F = num;
        }
        C0DX.A08(2080737831, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-837983388);
        if (this.A02 == null) {
            A0z();
        }
        C93814aK c93814aKA00 = ((C186188pa) this.A0c.get()).A00(getContext());
        this.A0H = c93814aKA00;
        c93814aKA00.A02();
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0406, viewGroup, false);
        C0DX.A08(1725858105, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        InterfaceC162357ib interfaceC162357ib;
        int iA02 = C0DX.A02(-1296059312);
        super.onDestroy();
        C93814aK c93814aK = this.A0H;
        if (c93814aK != null) {
            c93814aK.A05(-1);
        }
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        if (interfaceC187048r6 != null && (interfaceC162357ib = this.A0I) != null) {
            interfaceC187048r6.Cot(interfaceC162357ib);
            this.A0I = null;
        }
        C0DX.A08(-25912789, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (!this.A0G && this.A00 == -1 && this.A0F != C0RG.A0C) {
            A0A(this, null, "exit_reaction_tray");
        }
        InterfaceC164457mD interfaceC164457mD = this.A07;
        if (interfaceC164457mD != null) {
            interfaceC164457mD.C0c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1746171064);
        super.onPause();
        InterfaceC164457mD interfaceC164457mD = this.A07;
        if (interfaceC164457mD != null) {
            interfaceC164457mD.CX0();
        }
        MessageReactionsOverlayView messageReactionsOverlayView = this.A08;
        if (messageReactionsOverlayView != null) {
            for (C9Uo c9Uo : messageReactionsOverlayView.A06.A0k) {
                c9Uo.A0E = false;
            }
        }
        C0DX.A08(-787166554, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-457655482);
        super.onResume();
        MessageReactionsOverlayView messageReactionsOverlayView = this.A08;
        if (messageReactionsOverlayView != null) {
            FastMessageReactionsPanelView fastMessageReactionsPanelView = messageReactionsOverlayView.A06;
            for (C9Uo c9Uo : fastMessageReactionsPanelView.A0k) {
                if (!c9Uo.A0E && !fastMessageReactionsPanelView.A0g) {
                    c9Uo.A0E = true;
                }
            }
        }
        C0DX.A08(-1450609921, iA02);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:234:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x05e1 A[Catch: Exception -> 0x0615, all -> 0x0617, TryCatch #3 {Exception -> 0x0615, blocks: (B:313:0x04d8, B:315:0x04f9, B:317:0x04fd, B:319:0x0501, B:320:0x0508, B:321:0x0529, B:325:0x0543, B:327:0x0552, B:329:0x0556, B:330:0x055e, B:332:0x0564, B:334:0x0570, B:335:0x0574, B:337:0x059d, B:339:0x05a3, B:341:0x05ac, B:343:0x05b0, B:344:0x05b2, B:346:0x05b8, B:347:0x05ba, B:349:0x05e6, B:348:0x05e1), top: B:413:0x04ca, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x06e2  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException, ClassNotFoundException {
        C27503CwI c27503CwI;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean zA0C;
        boolean z3;
        final ParticipantInfo participantInfo;
        FbUserSession fbUserSession;
        Integer num;
        LithoView lithoViewA03;
        C1GB c479929i;
        long j;
        ImmutableList immutableList;
        Resources resources;
        int i5;
        ThreadSummary threadSummary;
        Message message;
        C2A9 c2a9A04;
        super.onViewCreated(view, bundle);
        view.setContentDescription(getString(2132029937));
        ParticipantInfo participantInfo2 = null;
        C0AH.A0E(view, C0QJ.A08, null, getString(2132029936));
        view.setOnClickListener(new C8r4(this, 25));
        if (Build.VERSION.SDK_INT >= 35 && getContext().getApplicationInfo().targetSdkVersion >= 35) {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.7bR
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    return MessageReactionsOverlayFragment.A06(view2, windowInsets);
                }
            });
        }
        AC9 ac9 = new AC9(this, 0);
        Context contextRequireContext = requireContext();
        ThreadSummary threadSummary2 = this.A06;
        C26729Cic c26729Cic = (C26729Cic) C1Y5.A00("com_facebook_messaging_reactions_plugins_interfaces_trayactionbutton_ReactionsTrayActionButtonInterfaceSpec", "TrayActionButton", new Object[]{contextRequireContext, threadSummary2 != null ? Integer.valueOf(threadSummary2.A1B.size()) : null});
        CRU cru = new CRU();
        cru.A00 = c26729Cic;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C27299CsE c27299CsE = c26729Cic.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c27299CsE.A02;
        c1ye.A05("messaging.reactions.trayactionbutton.ReactionsTrayActionButtonInterfaceSpec", "shouldShow");
        try {
            if (C27299CsE.A00(c27299CsE)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04(AbstractC22351AkC.A00(605), "shouldShow");
                C18P.A18(c1ye);
                c1ye.A00();
                c27503CwI = new C27503CwI(this, cru);
            } else {
                c1ye.A00();
                c27503CwI = null;
            }
            Ff2 ff2 = this.A0J;
            if (ff2 == null || EndToEnd.isRunningEndToEndTest()) {
                z = false;
            } else {
                Object objA0D = C273418w.A0D(ff2.A03);
                z = true;
                if (objA0D == C02P.A0X) {
                }
            }
            int iIntValue = (((C169507w4) this.A0Z.get()).A00() ? C0RG.A0C : z ? C0RG.A00 : C0RG.A01).intValue();
            int i6 = C01882._name_removed__res_0x7f190043;
            if (iIntValue != 0) {
                i = 2132344901;
                i2 = C01882._name_removed__res_0x7f19002c;
                i3 = C01882._name_removed__res_0x7f19004d;
                i4 = C01882._name_removed__res_0x7f190037;
                if (iIntValue != 1) {
                    i6 = C01882._name_removed__res_0x7f190039;
                    i = C01882._name_removed__res_0x7f19000b;
                    i2 = C01882._name_removed__res_0x7f19000d;
                    i3 = C01882._name_removed__res_0x7f19000e;
                    i4 = C01882._name_removed__res_0x7f19001b;
                }
            } else {
                i = C01882._name_removed__res_0x7f190061;
                i2 = C01882._name_removed__res_0x7f190037;
                i3 = C01882._name_removed__res_0x7f19001b;
                i4 = C01882._name_removed__res_0x7f190058;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Integer num2 = this.A0F;
            Integer num3 = C0RG.A0C;
            if (num2 == num3 || num2 == C0RG.A0N || !((message = this.A05) == null || (c2a9A04 = message.A04()) == null || c2a9A04 != C2A9.A0M)) {
                z2 = true;
            } else {
                C141476jd c141476jd = (C141476jd) this.A0T.get();
                FbUserSession fbUserSession2 = this.A01;
                AnonymousClass066.A00(fbUserSession2);
                C24750yX.A0G(fbUserSession2, 0);
                if (!C18N.A1X(C273418w.A09(c141476jd.A00), 36325987282672508L) || !C141476jd.A00(fbUserSession2, c141476jd)) {
                    z2 = false;
                    if (this.A0E.booleanValue()) {
                    }
                }
            }
            C0M4 c0m4 = this.A0b;
            if (c0m4.get() != null) {
                c0m4.get();
                FbUserSession fbUserSession3 = this.A01;
                AnonymousClass066.A00(fbUserSession3);
                if (C18N.A1X(C1CO.A0B(fbUserSession3, 0), 36322246364515065L)) {
                    c0m4.get();
                    FbUserSession fbUserSession4 = this.A01;
                    AnonymousClass066.A00(fbUserSession4);
                    C24750yX.A0G(fbUserSession4, 0);
                    zA0C = C1CO.A0C(36322246364515065L);
                } else {
                    zA0C = false;
                }
            }
            this.A0M = zA0C;
            C181488gO c181488gO = this.A0C;
            if (c181488gO != null) {
                z3 = c181488gO.A0a;
            }
            MessageReactionsOverlayView messageReactionsOverlayView = (MessageReactionsOverlayView) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b1057);
            this.A08 = messageReactionsOverlayView;
            messageReactionsOverlayView.A09 = ac9;
            messageReactionsOverlayView.A07 = c27503CwI;
            final FbUserSession fbUserSession5 = this.A01;
            AnonymousClass066.A00(fbUserSession5);
            ReactionsSet reactionsSet = this.A0A;
            float[] fArr = this.A0N;
            InterfaceC187048r6 interfaceC187048r6 = this.A02;
            boolean z4 = !z2;
            boolean z5 = this.A0M;
            Capabilities capabilities = A0e;
            ThreadSummary threadSummary3 = this.A06;
            Message message2 = this.A05;
            AnonymousClass066.A00(message2);
            ThreadKey threadKey = message2.A0V;
            messageReactionsOverlayView.A0D = fArr;
            messageReactionsOverlayView.A06.A0U = reactionsSet;
            messageReactionsOverlayView.A05.A02(interfaceC187048r6);
            messageReactionsOverlayView.A0A = capabilities;
            messageReactionsOverlayView.A0C = z5;
            messageReactionsOverlayView.A0B = z3;
            final FastMessageReactionsPanelView fastMessageReactionsPanelView = messageReactionsOverlayView.A06;
            InterfaceC187048r6 interfaceC187048r62 = messageReactionsOverlayView.A05.A00;
            C27503CwI c27503CwI2 = messageReactionsOverlayView.A07;
            fastMessageReactionsPanelView.A0H = fbUserSession5;
            fastMessageReactionsPanelView.A0W = (C184108lM) AbstractC272018e.A05(115226);
            fastMessageReactionsPanelView.A0c = (Executor) C272118f.A01(16398);
            fastMessageReactionsPanelView.A0I = (HTL) AbstractC272018e.A05(597);
            fastMessageReactionsPanelView.A0Z = (C113465Tw) AbstractC272018e.A05(49282);
            fastMessageReactionsPanelView.A0T = (C205929pn) AbstractC272018e.A05(163905);
            fastMessageReactionsPanelView.A0J = AbstractC93734aB.A0L(fbUserSession5, 66588);
            fastMessageReactionsPanelView.A0K = C271818c.A00(16710);
            fastMessageReactionsPanelView.A0O = (C8Uv) AbstractC272018e.A05(66523);
            fastMessageReactionsPanelView.A0X = (C135306Wa) AbstractC272018e.A05(68314);
            Context context = fastMessageReactionsPanelView.getContext();
            fastMessageReactionsPanelView.A0V = (C200509el) C28231Dh.A01(context, 115227);
            fastMessageReactionsPanelView.A0R = (Ff2) C1C7.A04(fbUserSession5, 100165);
            fastMessageReactionsPanelView.A0a = capabilities;
            fastMessageReactionsPanelView.A0N = threadSummary3;
            fastMessageReactionsPanelView.A0M = threadKey;
            fastMessageReactionsPanelView.A0P = c27503CwI2;
            if (z4) {
                fastMessageReactionsPanelView.A0o.A0C(AbstractC165597oP.A00(217));
            }
            fastMessageReactionsPanelView.A0h = true;
            Resources resources2 = fastMessageReactionsPanelView.getResources();
            fastMessageReactionsPanelView.A05 = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19011a);
            fastMessageReactionsPanelView.A07 = resources2.getDimensionPixelSize(i6) + fastMessageReactionsPanelView.A05;
            fastMessageReactionsPanelView.A06 = resources2.getDimensionPixelSize(i);
            fastMessageReactionsPanelView.A0A = resources2.getDimensionPixelSize(i2);
            fastMessageReactionsPanelView.A08 = resources2.getDimensionPixelSize(i3);
            fastMessageReactionsPanelView.A09 = resources2.getDimensionPixelSize(i4);
            fastMessageReactionsPanelView.A02 = resources2.getDimensionPixelSize(2132344837);
            fastMessageReactionsPanelView.A00 = resources2.getDimensionPixelSize(2132344832);
            fastMessageReactionsPanelView.A0b = resources2.getString(2132033756);
            fastMessageReactionsPanelView.A0B = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f190092);
            fastMessageReactionsPanelView.A04 = resources2.getDimensionPixelSize(2132344832);
            fastMessageReactionsPanelView.A03 = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
            HTL htl = fastMessageReactionsPanelView.A0I;
            C865641e c865641eA02 = C865641e.A02(50.0d, 3.0d);
            C865641e c865641eA022 = C865641e.A02(60.0d, 3.0d);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0F(htl);
            try {
                C159187dE c159187dE = new C159187dE();
                c159187dE.A05 = new CopyOnWriteArrayList();
                c159187dE.A06 = new CopyOnWriteArrayList();
                c159187dE.A00 = -1;
                c159187dE.A01 = fbUserSession5;
                c159187dE.A04 = (C113465Tw) AbstractC272018e.A05(49282);
                c159187dE.A03 = c865641eA02;
                c159187dE.A02 = c865641eA022;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                fastMessageReactionsPanelView.A0Y = c159187dE;
                C8Uv c8Uv = fastMessageReactionsPanelView.A0O;
                int iAeB = ((C135306Wa) c8Uv.A00.get()).A02(interfaceC187048r62).AeB();
                Drawable drawable = c8Uv.A01.getDrawable(C01903.message_reactions_panel_background_shadowless);
                drawable.setColorFilter(iAeB, PorterDuff.Mode.SRC_IN);
                fastMessageReactionsPanelView.A0D = drawable;
                MigColorScheme migColorSchemeA00 = (interfaceC187048r62 == null || interfaceC187048r62.B0P() == null) ? LightColorScheme.A00() : interfaceC187048r62.B0P();
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                shapeDrawable.getPaint().setColor(migColorSchemeA00.BCk());
                C0M4 c0m42 = fastMessageReactionsPanelView.A0K;
                AnonymousClass066.A00(c0m42);
                Drawable drawableA0A = ((C45761zk) c0m42.get()).A0A(EnumC34131dQ.A5n, migColorSchemeA00.B7P());
                int iA00 = C0CS.A00(context, 4.0f);
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, drawableA0A});
                layerDrawable.setLayerInset(1, iA00, iA00, iA00, iA00);
                fastMessageReactionsPanelView.A0E = layerDrawable;
                C6T7 c6t7 = new C6T7(new C187688sL(fastMessageReactionsPanelView, 0), null);
                fastMessageReactionsPanelView.A0L = c6t7;
                c6t7.A02(interfaceC187048r62);
                fastMessageReactionsPanelView.setWillNotDraw(false);
                fastMessageReactionsPanelView.animate().setDuration(100L).alpha(1.0f).translationY(0.0f);
                if (!C177538Vm.A00((C177538Vm) fastMessageReactionsPanelView.A0m.get(), fastMessageReactionsPanelView.A0N, fastMessageReactionsPanelView.A0a) || FastMessageReactionsPanelView.A04(fbUserSession5, fastMessageReactionsPanelView) || FastMessageReactionsPanelView.A05(fastMessageReactionsPanelView)) {
                    C0M4 c0m43 = fastMessageReactionsPanelView.A0J;
                    AnonymousClass066.A00(c0m43);
                    ((InterfaceC22346Ak7) c0m43.get()).B8q(new InterfaceC22277Aix() { // from class: X.ALU
                        @Override // p000X.InterfaceC22277Aix
                        public final void CO1(List list) {
                            FastMessageReactionsPanelView fastMessageReactionsPanelView2 = fastMessageReactionsPanelView;
                            FastMessageReactionsPanelView.A00(fbUserSession5, fastMessageReactionsPanelView2, (Reaction[]) list.toArray(new Reaction[0]));
                            FastMessageReactionsPanelView.A02(fastMessageReactionsPanelView2);
                        }
                    });
                } else {
                    C0M4 c0m44 = fastMessageReactionsPanelView.A0J;
                    AnonymousClass066.A00(c0m44);
                    FastMessageReactionsPanelView.A00(fbUserSession5, fastMessageReactionsPanelView, (Reaction[]) ((InterfaceC22346Ak7) c0m44.get()).AjH().toArray(new Reaction[0]));
                    FastMessageReactionsPanelView.A02(fastMessageReactionsPanelView);
                }
                fastMessageReactionsPanelView.setContentDescription(context.getString(2132031398));
                boolean zA00 = AbstractC40721qH.A00(context);
                fastMessageReactionsPanelView.A0d = zA00;
                if (zA00 && fastMessageReactionsPanelView.A0j == null) {
                    fastMessageReactionsPanelView.A0j = new float[2];
                }
                fastMessageReactionsPanelView.setOnTouchListener(new ViewOnTouchListenerC190798ya(fbUserSession5, fastMessageReactionsPanelView, 1));
                messageReactionsOverlayView.A06.A0Q = new C205899pk(messageReactionsOverlayView);
                MessageReactionsOverlayView messageReactionsOverlayView2 = this.A08;
                if (messageReactionsOverlayView2 != null && (num = this.A0F) != C0RG.A01 && num != C0RG.A0N && !this.A0E.booleanValue()) {
                    FbUserSession fbUserSession6 = this.A01;
                    AnonymousClass066.A00(fbUserSession6);
                    MenuDialogParams menuDialogParams = this.A04;
                    ThreadSummary threadSummary4 = this.A06;
                    Boolean bool = this.A0D;
                    this.A0S.get();
                    TA8 ta8 = (TA8) C1Y5.A00("com_facebook_messaging_reactions_plugins_interfaces_reactionsactionsdrawer_ReactionsActionsDrawerPresenterSpec", C18M.A00(StringTreeSet.OFFSET_BASE_ENCODING), new Object[]{messageReactionsOverlayView2.getContext(), fbUserSession6, menuDialogParams, threadSummary4, Boolean.valueOf(bool.booleanValue()), 3, new C205909pl(messageReactionsOverlayView2)});
                    C57238SjP c57238SjP = new C57238SjP();
                    c57238SjP.A00 = ta8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    messageReactionsOverlayView2.A08 = c57238SjP;
                    InterfaceC187048r6 interfaceC187048r63 = messageReactionsOverlayView2.A05.A00;
                    TLP tlp = ta8.A00;
                    atomicIntegerA15.getAndIncrement();
                    C1YE c1ye2 = tlp.A06;
                    c1ye2.A05("messaging.reactions.reactionsactionsdrawer.ReactionsActionsDrawerPresenterSpec", "attachToContainer");
                    try {
                        try {
                            try {
                                if (TLP.A01(tlp)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye2.A04(AbstractC56223RyW.A00(38), "attachToContainer");
                                    ThemedReactionsActionDrawerPresenter themedReactionsActionDrawerPresenter = tlp.A09;
                                    Context context2 = themedReactionsActionDrawerPresenter.A00;
                                    C41681s6 c41681s6A00 = AbstractC144326od.A00(context2);
                                    AbstractC272018e.A05(68485);
                                    FbUserSession fbUserSession7 = themedReactionsActionDrawerPresenter.A01;
                                    if (C18N.A1V(C1DO.A07, C1CO.A0B(fbUserSession7, 0), 36316448161016948L) && (threadSummary = themedReactionsActionDrawerPresenter.A04) != null && threadSummary.A2L) {
                                        resources = context2.getResources();
                                        i5 = C01882._name_removed__res_0x7f190052;
                                    } else {
                                        resources = context2.getResources();
                                        i5 = C01882._name_removed__res_0x7f19001c;
                                    }
                                    int dimensionPixelSize = resources.getDimensionPixelSize(i5);
                                    lithoViewA03 = LithoView.A03(ThemedReactionsActionDrawerPresenter.A00(fbUserSession7, interfaceC187048r63, themedReactionsActionDrawerPresenter), c41681s6A00);
                                    lithoViewA03.setLayoutParams(new FrameLayout.LayoutParams(-1, dimensionPixelSize, 81));
                                    lithoViewA03.setTranslationY(dimensionPixelSize);
                                    messageReactionsOverlayView2.addView(lithoViewA03);
                                    themedReactionsActionDrawerPresenter.A02 = lithoViewA03;
                                    j = c1ye2.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                    messageReactionsOverlayView2.A00 = lithoViewA03;
                                    if (!messageReactionsOverlayView2.A0C) {
                                        messageReactionsOverlayView2.A08.A00(300L);
                                    }
                                } else if (TLP.A00(tlp)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye2.A04(AbstractC56223RyW.A00(37), "attachToContainer");
                                    ReactionsContextMenuPresenter reactionsContextMenuPresenter = tlp.A08;
                                    C41681s6 c41681s6A002 = AbstractC144326od.A00(reactionsContextMenuPresenter.A01);
                                    FbUserSession fbUserSession8 = reactionsContextMenuPresenter.A02;
                                    MenuDialogParams menuDialogParams2 = reactionsContextMenuPresenter.A04;
                                    if (menuDialogParams2 == null || (immutableList = menuDialogParams2.A01) == null) {
                                        c479929i = new C479929i();
                                        lithoViewA03 = LithoView.A03(c479929i, c41681s6A002);
                                        lithoViewA03.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
                                        lithoViewA03.setAlpha(0.0f);
                                        messageReactionsOverlayView2.addView(lithoViewA03);
                                        reactionsContextMenuPresenter.A03 = lithoViewA03;
                                        j = c1ye2.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                        messageReactionsOverlayView2.A00 = lithoViewA03;
                                        if (!messageReactionsOverlayView2.A0C) {
                                        }
                                    } else {
                                        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                                        Iterator<E> it = immutableList.iterator();
                                        while (it.hasNext()) {
                                            MenuDialogItem menuDialogItem = (MenuDialogItem) it.next();
                                            int i7 = menuDialogItem.A03;
                                            CharSequence charSequence = menuDialogItem.A05;
                                            arrayListA1R.add(new BS0((C9ZB) null, Integer.valueOf(i7), (Integer) null, Integer.valueOf(menuDialogItem.A01), (String) null, charSequence != null ? charSequence.toString() : null, new C90W(8, menuDialogItem, reactionsContextMenuPresenter), 41));
                                        }
                                        if (!arrayListA1R.isEmpty()) {
                                            Context contextA00 = C41681s6.A00(c41681s6A002);
                                            int i8 = 4;
                                            if (!reactionsContextMenuPresenter.A07) {
                                                ThreadSummary threadSummary5 = reactionsContextMenuPresenter.A05;
                                                if (!C7a1.A01(fbUserSession8, threadSummary5 != null ? threadSummary5.A0i : null)) {
                                                    i8 = reactionsContextMenuPresenter.A00;
                                                }
                                            }
                                            C24750yX.A0G(fbUserSession8, 0);
                                            c479929i = new C9OH(fbUserSession8, null, (MigColorScheme) new C271918d(contextA00, 66203).get(), null, null, arrayListA1R, i8);
                                        }
                                        lithoViewA03 = LithoView.A03(c479929i, c41681s6A002);
                                        lithoViewA03.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
                                        lithoViewA03.setAlpha(0.0f);
                                        messageReactionsOverlayView2.addView(lithoViewA03);
                                        reactionsContextMenuPresenter.A03 = lithoViewA03;
                                        j = c1ye2.A00;
                                        if (Systrace.A0F(j)) {
                                        }
                                        messageReactionsOverlayView2.A00 = lithoViewA03;
                                        if (!messageReactionsOverlayView2.A0C) {
                                        }
                                    }
                                } else {
                                    c1ye2.A00();
                                    lithoViewA03 = null;
                                    messageReactionsOverlayView2.A00 = lithoViewA03;
                                    if (!messageReactionsOverlayView2.A0C) {
                                    }
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye2);
                            throw th;
                        }
                    } finally {
                        c1ye2.A00();
                    }
                }
                MessageReactionsOverlayView messageReactionsOverlayView3 = this.A08;
                int[] iArr = this.A0O;
                C2CD[] c2cdArr = this.A0P;
                messageReactionsOverlayView3.A0E.set(iArr[0], iArr[1]);
                messageReactionsOverlayView3.A02 = c2cdArr == null ? messageReactionsOverlayView3.A03 : messageReactionsOverlayView3.A04;
                if (this.A0L) {
                    ImageView imageView = this.A08.A02;
                    AnonymousClass066.A00(imageView);
                    imageView.setVisibility(8);
                }
                MessageReactionsOverlayView messageReactionsOverlayView4 = this.A08;
                if (messageReactionsOverlayView4 != null && z2) {
                    messageReactionsOverlayView4.A01.setVisibility(8);
                    messageReactionsOverlayView4.A06.A0i = false;
                }
                Integer num4 = this.A0F;
                Integer num5 = C0RG.A0N;
                if (num4 == num5 && c27503CwI != null) {
                    c27503CwI.A00(this.A0A);
                }
                Integer num6 = this.A0F;
                if (num6 != num3 && num6 != num5) {
                    if (c27503CwI != null) {
                        this.A0d.get();
                        C1BN.A0A();
                        final boolean z6 = C18N.A1X(C1CO.A08(), 36315438841472779L);
                        final Message message3 = this.A05;
                        if (message3 != null) {
                            ParticipantInfo participantInfo3 = message3.A0L;
                            participantInfo2 = participantInfo3;
                            participantInfo = participantInfo3;
                        } else {
                            participantInfo = null;
                        }
                        final C8VR c8vr = this.A09;
                        if (message3 != null && participantInfo2 != null && c8vr != null && (fbUserSession = this.A01) != null) {
                            InterfaceC22346Ak7 interfaceC22346Ak7 = (InterfaceC22346Ak7) C1C7.A04(fbUserSession, 66588);
                            final List listAjH = interfaceC22346Ak7.AjH();
                            interfaceC22346Ak7.B8q(new InterfaceC22277Aix() { // from class: X.ALW
                                @Override // p000X.InterfaceC22277Aix
                                public final void CO1(List list) {
                                    boolean z7;
                                    HashMap mapA0w;
                                    MessageReactionsOverlayFragment messageReactionsOverlayFragment = this;
                                    List list2 = listAjH;
                                    C8VR c8vr2 = c8vr;
                                    Message message4 = message3;
                                    ParticipantInfo participantInfo4 = participantInfo;
                                    boolean z8 = z6;
                                    Iterator it2 = list.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z7 = false;
                                            break;
                                        } else if (!list2.contains(it2.next())) {
                                            z7 = true;
                                            break;
                                        }
                                    }
                                    String str = participantInfo4.A0G.f3830id;
                                    ThreadSummary threadSummary6 = messageReactionsOverlayFragment.A06;
                                    Integer numValueOf = threadSummary6 != null ? Integer.valueOf(threadSummary6.A1B.size()) : null;
                                    if (z8) {
                                        mapA0w = AnonymousClass001.A0w();
                                        mapA0w.put("is_overreact_shown", ConstantsKt.CAMERA_ID_BACK);
                                    } else {
                                        mapA0w = null;
                                    }
                                    c8vr2.A00(message4, Boolean.valueOf(z7), numValueOf, "reaction_tray", "enter_reaction_tray", null, null, str, mapA0w);
                                }
                            });
                        }
                    }
                }
                InterfaceC187048r6 interfaceC187048r64 = this.A02;
                if (interfaceC187048r64 != null) {
                    C187688sL c187688sL = new C187688sL(this, 1);
                    this.A0I = c187688sL;
                    interfaceC187048r64.A6K(c187688sL);
                    A09(this);
                }
            } catch (Throwable th2) {
                AbstractC272018e.A0D();
                throw th2;
            }
        } catch (Throwable th3) {
            c1ye.A00();
            throw th3;
        }
    }
}
