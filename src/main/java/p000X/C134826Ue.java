package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.facebook.messaging.reactions.MessageReactionsOverlayView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.threadview.adminmessage.AdminMessageReactionsConfig;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6Ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134826Ue extends C79Z implements InterfaceC21990Adn, InterfaceC162607j0 {
    public InterfaceC164457mD A00;
    public MessageReactionsOverlayFragment A01;
    public Runnable A02;
    public final FbUserSession A03;
    public final InterfaceC141096ir A06;
    public final InterfaceC162527is A07;
    public final InterfaceC165037nE A08;
    public final EAJ A09;
    public final InterfaceC162557iv A0A;
    public final InterfaceC164967n3 A0B;
    public final InterfaceC1519378y A0C;
    public final InterfaceC12750aj A0D;
    public final Context A0E;
    public final InterfaceC163717ku A0G;
    public final InterfaceC12750aj A0H;
    public final C273418w A04 = C273518x.A00(65727);
    public final C273418w A05 = C273518x.A00(16424);
    public final C2A7 A0F = (C2A7) C272118f.A01(16759);

    public C134826Ue(Context context, FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC141096ir interfaceC141096ir, InterfaceC162527is interfaceC162527is, InterfaceC165037nE interfaceC165037nE, EAJ eaj, InterfaceC162557iv interfaceC162557iv, InterfaceC163717ku interfaceC163717ku, InterfaceC164967n3 interfaceC164967n3, InterfaceC1519378y interfaceC1519378y) {
        this.A0E = context;
        this.A0B = interfaceC164967n3;
        this.A08 = interfaceC165037nE;
        this.A09 = eaj;
        this.A0G = interfaceC163717ku;
        this.A07 = interfaceC162527is;
        this.A06 = interfaceC141096ir;
        this.A0C = interfaceC1519378y;
        this.A0A = interfaceC162557iv;
        this.A03 = fbUserSession;
        this.A0D = new C187298rX(context, 31);
        this.A0H = new C187298rX(context, 32);
        interfaceC163697ks.Cm5(this);
    }

    @Override // p000X.InterfaceC21990Adn
    public void AVa(MotionEvent motionEvent) {
        MessageReactionsOverlayView messageReactionsOverlayView;
        MessageReactionsOverlayFragment messageReactionsOverlayFragment = this.A01;
        if (messageReactionsOverlayFragment == null || (messageReactionsOverlayView = messageReactionsOverlayFragment.A08) == null) {
            return;
        }
        messageReactionsOverlayView.A06.dispatchTouchEvent(motionEvent);
    }

    @Override // p000X.InterfaceC162607j0
    public boolean Bjd(Parcelable parcelable, View view, MenuDialogParams menuDialogParams, C181488gO c181488gO, Capabilities capabilities, Integer num, float[] fArr) {
        View view2;
        C142326lE c142326lEBOM;
        boolean z;
        boolean z2;
        VideoAttachmentData videoAttachmentData;
        C82663sU c82663sU;
        ImmutableList immutableList;
        MenuDialogParams menuDialogParams2 = menuDialogParams;
        C24750yX.A0G(num, 5);
        if (menuDialogParams != null && (immutableList = menuDialogParams2.A01) != null) {
            immutableList.size();
        }
        if (view == null) {
            Object obj = null;
            ViewGroup viewGroupAzX = this.A0B.AzX();
            if (viewGroupAzX != null) {
                int childCount = viewGroupAzX.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    KeyEvent.Callback childAt = viewGroupAzX.getChildAt(i);
                    if ((childAt instanceof InterfaceC44107KrD) && (childAt instanceof InterfaceC162927jc)) {
                        InterfaceC162927jc interfaceC162927jc = (InterfaceC162927jc) childAt;
                        if (c181488gO.equals(interfaceC162927jc.AiX())) {
                            obj = (InterfaceC44107KrD) interfaceC162927jc;
                            break;
                        }
                    }
                    i++;
                }
            }
            view2 = (View) obj;
        } else {
            view2 = view;
        }
        if (view2 instanceof C142326lE) {
            c142326lEBOM = (C142326lE) view2;
        } else {
            InterfaceC165037nE interfaceC165037nE = this.A08;
            Message message = c181488gO.A03;
            C24750yX.A0B(message);
            c142326lEBOM = interfaceC165037nE.BOM(message);
        }
        InterfaceC164967n3 interfaceC164967n3 = this.A0B;
        C6TO c6toAzF = interfaceC164967n3.AzF();
        if (c6toAzF != null) {
            Message message2 = c181488gO.A03;
            c6toAzF.A00 = message2 == null ? C6CV.A02 : new C6CV(message2.A1f, message2.A1q);
        }
        InterfaceC165037nE interfaceC165037nE2 = this.A08;
        InterfaceC1519378y interfaceC1519378y = this.A0C;
        interfaceC165037nE2.DIP(interfaceC1519378y.BBL(), null);
        if (parcelable == null || !(parcelable instanceof AdminMessageReactionsConfig)) {
            z = false;
        } else {
            AdminMessageReactionsConfig adminMessageReactionsConfig = (AdminMessageReactionsConfig) parcelable;
            z = adminMessageReactionsConfig.A01;
            menuDialogParams2 = adminMessageReactionsConfig.A00;
        }
        if (view2 != null) {
            if (!(parcelable instanceof VideoAttachmentData) || c142326lEBOM == null) {
                videoAttachmentData = null;
            } else {
                EnumC105054wK enumC105054wK = EnumC105054wK.A0T;
                C138126dU c138126dU = c142326lEBOM.A02;
                if (c138126dU != null) {
                    c138126dU.A0Y(enumC105054wK);
                }
                videoAttachmentData = (VideoAttachmentData) parcelable;
            }
            try {
                int[] iArr = new int[2];
                if (view2 instanceof InterfaceC44107KrD) {
                    IYO iyo = (IYO) ((InterfaceC44107KrD) view2);
                    int[] iArr2 = new int[2];
                    View view3 = iyo.A03;
                    if (view3 != null) {
                        view3.getLocationOnScreen(iArr2);
                    }
                    int height = iArr2[1] - (iyo.A04.getHeight() - iyo.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000d));
                    iArr2[1] = height;
                    Integer numValueOf = Integer.valueOf(iArr2[0]);
                    Integer numValueOf2 = Integer.valueOf(height);
                    C24750yX.A0B(numValueOf);
                    iArr[0] = numValueOf.intValue();
                    C24750yX.A0B(numValueOf2);
                    iArr[1] = height;
                } else if (c142326lEBOM != null) {
                    C138126dU c138126dU2 = c142326lEBOM.A02;
                    if (c138126dU2 == null) {
                        c82663sU = new C82663sU(0, 0);
                    } else {
                        int[] iArr3 = new int[2];
                        c138126dU2.getLocationOnScreen(iArr3);
                        Rect rect = new Rect();
                        c138126dU2.getWindowVisibleDisplayFrame(rect);
                        iArr3[0] = iArr3[0] - rect.left;
                        int i2 = iArr3[1] - rect.top;
                        iArr3[1] = i2;
                        c82663sU = new C82663sU(Integer.valueOf(iArr3[0]), Integer.valueOf(i2));
                    }
                    Object obj2 = c82663sU.A00;
                    C24750yX.A0B(obj2);
                    iArr[0] = AnonymousClass001.A01(obj2);
                    Object obj3 = c82663sU.A01;
                    C24750yX.A0B(obj3);
                    iArr[1] = AnonymousClass001.A01(obj3);
                } else {
                    view2.getLocationOnScreen(iArr);
                }
                this.A01 = MessageReactionsOverlayFragment.A08(videoAttachmentData, this.A09.BJM(), menuDialogParams2, InterfaceC1519378y.A00(interfaceC1519378y), c181488gO, capabilities, num, fArr, iArr, z);
                z2 = true;
            } catch (IllegalArgumentException e) {
                C18960nH.A0J("ReactionsListenerImpl", "Error showing reactions panel", e);
                return false;
            }
        } else {
            this.A0D.get();
            if (!c181488gO.equals(null)) {
                C273418w.A06(this.A04).DBI("ReactionsListenerImpl", "failed to find the Visible Message Item View");
                return false;
            }
            z2 = true;
            this.A01 = MessageReactionsOverlayFragment.A08(null, this.A09.BJM(), menuDialogParams2, InterfaceC1519378y.A00(interfaceC1519378y), c181488gO, capabilities, num, fArr, new int[]{0, 0}, false);
        }
        this.A0A.DCX(z2);
        InterfaceC12750aj interfaceC12750aj = this.A0H;
        boolean z3 = ((C131596Hk) interfaceC12750aj.get()).A04;
        FbUserSession fbUserSession = this.A03;
        boolean zA1X = C18N.A1X(C1CO.A08(), 36319373031390499L);
        if (!zA1X && z3) {
            interfaceC164967n3.A8m(((C131596Hk) interfaceC12750aj.get()).A00);
            interfaceC165037nE2.DIP(interfaceC1519378y.BBL(), null);
        }
        this.A00 = new C21214ACv(view2, this, c181488gO, num, z3, zA1X);
        MessageReactionsOverlayFragment messageReactionsOverlayFragment = this.A01;
        C24750yX.A0K(messageReactionsOverlayFragment, "null cannot be cast to non-null type com.facebook.messaging.reactions.MessageReactionsOverlayFragment");
        messageReactionsOverlayFragment.A0C = c181488gO;
        C0X0 childFragmentManager = this.A0G.getChildFragmentManager();
        if (childFragmentManager.A0a("reactions_overlay") == null) {
            C0A7 c0a7 = new C0A7(childFragmentManager);
            if (zA1X) {
                c0a7.A0S(messageReactionsOverlayFragment, "reactions_overlay", R.id._name_removed__res_0x7f0b0df6);
                c0a7.A06();
            } else {
                messageReactionsOverlayFragment.A1G(c0a7, "reactions_overlay", z2);
            }
            C138236df c138236df = (C138236df) AbstractC29061Hl.A06(fbUserSession, 67155);
            Message message3 = c181488gO.A03;
            C24750yX.A0B(message3);
            C138236df.A00(C83W.LONG_CLICK, EnumC125845w6.A0A, null, message3, c138236df);
            if (view2 != null) {
                Context contextA0B = AbstractC93734aB.A0B(view2);
                ThreadSummary threadSummary = c181488gO.A05;
                if (threadSummary != null) {
                    ThreadKey threadKey = threadSummary.A0i;
                    if (threadKey.A17()) {
                        C22724AqU c22724AqU = (C22724AqU) AbstractC272018e.A05(83048);
                        ThreadKey threadKey2 = threadSummary.A0g;
                        String strValueOf = threadKey2 != null ? String.valueOf(Long.valueOf(threadKey2.A0w())) : null;
                        String strValueOf2 = String.valueOf(threadSummary.A06);
                        String strValueOf3 = String.valueOf(threadKey.A04);
                        ParticipantInfo participantInfo = message3.A0L;
                        c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, strValueOf2, strValueOf3, participantInfo != null ? participantInfo.A0G.f3830id : null, "messages_sent", "thread_view", "render_long_press_options", null, null, AbstractC26305CbE.A00(contextA0B, fbUserSession, threadSummary)));
                    }
                }
            }
            if (view != null) {
                view.performHapticFeedback(3);
            }
        }
        return z2;
    }
}
