package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* renamed from: X.ELn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30404ELn implements InterfaceC44461Kx3 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Spannable A01;
    public final /* synthetic */ C0X0 A02;
    public final /* synthetic */ InterfaceC22116Afy A03;
    public final /* synthetic */ C6TE A04;
    public final /* synthetic */ C181488gO A05;
    public final /* synthetic */ C135486Wt A06;

    public C30404ELn(Context context, Spannable spannable, C0X0 c0x0, InterfaceC22116Afy interfaceC22116Afy, C6TE c6te, C181488gO c181488gO, C135486Wt c135486Wt) {
        this.A04 = c6te;
        this.A05 = c181488gO;
        this.A02 = c0x0;
        this.A03 = interfaceC22116Afy;
        this.A00 = context;
        this.A06 = c135486Wt;
        this.A01 = spannable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v14, types: [X.0A7] */
    /* JADX WARN: Type inference failed for: r1v17, types: [com.facebook.messaging.model.threadkey.ThreadKey, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.4C1, com.facebook.messaging.dialog.MenuDialogFragment] */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.view.View] */
    @Override // p000X.InterfaceC44461Kx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bup(final ClickableSpan clickableSpan, View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Rect rect;
        View view2;
        ?? A0F = clickableSpan instanceof C177598Vx;
        try {
            if (A0F != 0) {
                C6TE c6te = this.A04;
                C181488gO c181488gO = this.A05;
                InterfaceC163867lB interfaceC163867lB = C6TE.A0G;
                final Message message = c181488gO.A03;
                A0F = message.A0V;
                if (A0F == 0 || !C2TH.A07(c181488gO.A05)) {
                    final GKU gku = (GKU) C28231Dh.A01(c6te.A00, 101250);
                    final FbUserSession fbUserSession = c6te.A01;
                    InterfaceC22116Afy interfaceC22116Afy = this.A03;
                    final Context context = this.A00;
                    final C0X0 c0x0 = this.A02;
                    C135486Wt c135486Wt = this.A06;
                    String str = ((C177598Vx) clickableSpan).A00;
                    final Spannable spannable = this.A01;
                    ReqContext reqContextA04 = C03H.A04("MessageTextLinkHandler", 0);
                    try {
                        ThreadSummary threadSummary = c181488gO.A05;
                        EnumC93794aH enumC93794aH = (threadSummary == null || !C2TH.A04(threadSummary)) ? EnumC93794aH.A13 : EnumC93794aH.A14;
                        User userA00 = ECH.A0f(fbUserSession).A00(ThreadKey.A0R(A0F));
                        if (userA00 != null && userA00.A0D()) {
                            gku.A08.get();
                            C18O.A1L(fbUserSession, 0, str);
                            InterfaceC12540aG interfaceC12540aGA00 = AbstractC187008qz.A00();
                            String strA00 = C18M.A00(1660);
                            C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aGA00, strA00);
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A7f(AbstractC44809L6o.A00(55), str);
                                c62112rgA0A.A7f("page_id", userA00.A17);
                                c62112rgA0A.A7f(TraceFieldType.AdhocEventName, strA00);
                                c62112rgA0A.A7f("message_id", message.A1f);
                                ParticipantInfo participantInfo = message.A0L;
                                c62112rgA0A.A7f("sender_id", participantInfo != null ? participantInfo.A0G.f3830id : null);
                                c62112rgA0A.Beo();
                            }
                        }
                        ((C5w7) gku.A0A.get()).A0K(context, fbUserSession, message, EnumC125845w6.A0Y.toString());
                        final Uri uriA02 = C0C4.A02(new C83953vD(C18N.A0I(gku.A04), "SecureUriParser"), str);
                        if (uriA02 == null) {
                            if (reqContextA04 == null) {
                                return false;
                            }
                            reqContextA04.close();
                            return false;
                        }
                        EnumC32458FLa enumC32458FLaA00 = EnumC32458FLa.A00.A00(uriA02);
                        Share shareA01 = C2A7.A01(message);
                        if (shareA01 != null && Objects.equal(str, shareA01.A0C) && interfaceC22116Afy != null) {
                            interfaceC22116Afy.CUA(shareA01);
                        } else if (!((C140926iV) gku.A07.get()).A0O(context, uriA02)) {
                            gku.A03.get();
                            if (enumC32458FLaA00 == EnumC32458FLa.A0C) {
                                final C138236df c138236df = (C138236df) C1C7.A04(fbUserSession, 67155);
                                c138236df.A03(EnumC125845w6.A0C, message);
                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                if (mobileConfigUnsafeContext.Ac4(36321391666021903L)) {
                                    boolean zAc4 = mobileConfigUnsafeContext.Ac4(36321391666087440L);
                                    final EnumC93794aH enumC93794aH2 = enumC93794aH;
                                    HO4 ho4 = new HO4() { // from class: X.GuK
                                        @Override // p000X.HO4
                                        public final void CEi(Integer num) throws NumberFormatException {
                                            CharSequence charSequenceA00;
                                            GKU gku2 = gku;
                                            C138236df c138236df2 = c138236df;
                                            Message message2 = message;
                                            FbUserSession fbUserSession2 = fbUserSession;
                                            Uri uri = uriA02;
                                            Context context2 = context;
                                            EnumC93794aH enumC93794aH3 = enumC93794aH2;
                                            ClickableSpan clickableSpan2 = clickableSpan;
                                            Spanned spanned = spannable;
                                            AbstractC33406Fp6 abstractC33406Fp6 = AbstractC33406Fp6.$redex_init_class;
                                            int iIntValue = num.intValue();
                                            if (iIntValue == 1) {
                                                c138236df2.A03(EnumC125845w6.A05, message2);
                                                GKU.A01(context2, uri, fbUserSession2, message2, gku2, enumC93794aH3, null);
                                                return;
                                            }
                                            if (iIntValue == 4) {
                                                CharSequence charSequenceA002 = GKU.A00(spanned, clickableSpan2);
                                                ClipboardManager clipboardManager = (ClipboardManager) context2.getSystemService("clipboard");
                                                if (clipboardManager == null || charSequenceA002 == null) {
                                                    return;
                                                }
                                                c138236df2.A03(EnumC125845w6.A06, message2);
                                                clipboardManager.setPrimaryClip(ClipData.newPlainText("Link", charSequenceA002));
                                                return;
                                            }
                                            if (iIntValue != 2 || (charSequenceA00 = GKU.A00(spanned, clickableSpan2)) == null) {
                                                return;
                                            }
                                            String strA0k = AbstractC10760Rg.A0k(AbstractC165597oP.A00(558), ((A2L) gku2.A05.get()).A02(charSequenceA00.toString()), "?app=messenger&source_surface=6");
                                            PackageManager packageManager = context2.getPackageManager();
                                            gku2.A06.get();
                                            if (C111455Kn.A05(packageManager, "com.whatsapp")) {
                                                Uri uri2 = Uri.parse(strA0k);
                                                if (uri2 != null) {
                                                    Intent intentA0C = AbstractC93734aB.A0C();
                                                    intentA0C.setData(uri2);
                                                    c138236df2.A03(EnumC125845w6.A0K, message2);
                                                    intentA0C.setPackage("com.whatsapp");
                                                    AbstractC10200Or.A08(context2, intentA0C);
                                                    return;
                                                }
                                                return;
                                            }
                                            C0M4 c0m4 = gku2.A06;
                                            C111455Kn c111455Kn = (C111455Kn) c0m4.get();
                                            if (c111455Kn.A08() && c111455Kn.A09()) {
                                                c138236df2.A03(EnumC125845w6.A0K, message2);
                                                C111455Kn.A04(context2, (C111455Kn) c0m4.get(), "com.whatsapp", MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME, "msgr_thread_pn", null);
                                                return;
                                            }
                                            Uri uri3 = Uri.parse(strA0k);
                                            if (uri3 != null) {
                                                Intent intentA0C2 = AbstractC93734aB.A0C();
                                                intentA0C2.setData(uri3);
                                                c138236df2.A03(EnumC125845w6.A0K, message2);
                                                AbstractC10200Or.A0B(context2, intentA0C2);
                                            }
                                        }
                                    };
                                    C32677FVq c32677FVq = new C32677FVq();
                                    c32677FVq.A01 = zAc4;
                                    c32677FVq.A00 = ho4;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C24750yX.A0G(fbUserSession, 0);
                                    AbstractC272018e.A07(context, 66203);
                                    PopupWindow popupWindow = new PopupWindow();
                                    C35556GuJ c35556GuJ = new C35556GuJ(popupWindow, c32677FVq);
                                    C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                                    boolean z = c32677FVq.A01;
                                    C25153BrK c25153BrK = new C25153BrK();
                                    c25153BrK.A00 = fbUserSession;
                                    c25153BrK.A02 = z;
                                    c25153BrK.A01 = c35556GuJ;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    popupWindow.setContentView(LithoView.A03(c25153BrK, c41681s6A0L));
                                    popupWindow.setHeight(-2);
                                    popupWindow.setWidth(-2);
                                    popupWindow.setOutsideTouchable(true);
                                    popupWindow.setFocusable(true);
                                    popupWindow.setElevation(20.0f);
                                    popupWindow.getContentView().setOutlineProvider(ViewOutlineProvider.BOUNDS);
                                    int[] iArr = {1, 0};
                                    view.getLocationOnScreen(iArr);
                                    int iApplyDimension = (int) TypedValue.applyDimension(1, 2.0f, C18O.A08(context));
                                    int iApplyDimension2 = ((int) TypedValue.applyDimension(1, c32677FVq.A01 ? 198 : 154, C18O.A08(context))) + iApplyDimension;
                                    int iApplyDimension3 = (int) TypedValue.applyDimension(1, 250.0f, C18O.A08(context));
                                    Rect rect2 = new Rect();
                                    view.getRootView().getWindowVisibleDisplayFrame(rect2);
                                    int i = iArr[1];
                                    boolean zA1W = AbstractC22357AkI.A1W(i - rect2.top, iApplyDimension2);
                                    int height = i + view.getHeight() + iApplyDimension2;
                                    int i2 = rect2.bottom;
                                    boolean zA1W2 = AbstractC165627oS.A1W(height, i2);
                                    boolean zA1W3 = AbstractC165627oS.A1W(iArr[0] + iApplyDimension3, rect2.right);
                                    boolean zA1W4 = AbstractC165627oS.A1W(iArr[1], (i2 - rect2.top) / 2);
                                    int width = zA1W3 ? (-iApplyDimension3) + view.getWidth() : 0;
                                    if (zA1W && zA1W2) {
                                        popupWindow.setOverlapAnchor(true);
                                    } else {
                                        if ((zA1W4 && !zA1W) || zA1W2) {
                                            popupWindow.showAsDropDown(view, width, (-view.getHeight()) - iApplyDimension2, 80);
                                        }
                                        c138236df.A03(EnumC125845w6.A0D, message);
                                    }
                                    popupWindow.showAsDropDown(view, width, iApplyDimension);
                                    c138236df.A03(EnumC125845w6.A0D, message);
                                } else if (view instanceof TextView) {
                                    TextView textView = (TextView) view;
                                    Spanned spanned = (Spanned) textView.getText();
                                    int spanStart = spanned.getSpanStart(clickableSpan);
                                    int spanEnd = spanned.getSpanEnd(clickableSpan);
                                    if (spanStart < 0 || spanEnd < 0) {
                                        rect = null;
                                    } else {
                                        Layout layout = textView.getLayout();
                                        int lineForOffset = layout.getLineForOffset(spanStart);
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                                        rect = new Rect();
                                        layout.getLineBounds(lineForOffset, rect);
                                        rect.left = (int) (rect.left + textView.getCompoundPaddingLeft() + primaryHorizontal);
                                        rect.right = textView.getCompoundPaddingLeft() + ((int) primaryHorizontal2);
                                        rect.top += textView.getCompoundPaddingTop();
                                        rect.bottom += textView.getCompoundPaddingTop();
                                    }
                                    if (interfaceC22116Afy == null || rect == null) {
                                        view2 = null;
                                    } else {
                                        ?? CLt = interfaceC22116Afy.CLt(rect, textView);
                                        view2 = CLt;
                                        if (CLt != 0) {
                                            textView = CLt;
                                            view2 = CLt;
                                        }
                                    }
                                    EOX eox = new EOX(context, textView);
                                    eox.A02().inflate(R.menu._name_removed__res_0x7f0f000f, eox.A04);
                                    eox.A01 = new C34536Gb9(context, uriA02, spannable, clickableSpan, c0x0, fbUserSession, message, gku, c181488gO, c135486Wt, enumC93794aH);
                                    ((JY9) eox).A00 = new C34530Gb2(view2, gku);
                                    eox.A01();
                                } else {
                                    gku.A02(context, spannable, clickableSpan, c0x0, fbUserSession, c181488gO, c135486Wt, enumC93794aH, str);
                                }
                            } else {
                                GKU.A01(context, uriA02, fbUserSession, message, gku, enumC93794aH, threadSummary == null ? null : threadSummary.A1s);
                            }
                        }
                        if (reqContextA04 != null) {
                            reqContextA04.close();
                            return true;
                        }
                    } catch (Throwable th) {
                        if (reqContextA04 == null) {
                            throw th;
                        }
                        reqContextA04.close();
                        throw th;
                    }
                } else {
                    C8YU c8yu = c181488gO.A04;
                    if (!c8yu.A02(AbstractC165597oP.A00(27))) {
                        Preconditions.checkNotNull(A0F);
                        c6te.A03.get();
                        C118315hS.A08(1, 2, A0F.A04);
                        c6te.A02.get();
                        C157627aL.A00(this.A02, A0F, c8yu.A01("thread_entrypoint", ""));
                    }
                }
            } else {
                if (!(clickableSpan instanceof EOD)) {
                    return false;
                }
                C6TE c6te2 = this.A04;
                InterfaceC163867lB interfaceC163867lB2 = C6TE.A0G;
                GKU gku2 = (GKU) C28231Dh.A01(c6te2.A00, 101250);
                FbUserSession fbUserSession2 = c6te2.A01;
                Message message2 = this.A05.A03;
                Context context2 = this.A00;
                String str2 = ((EOD) clickableSpan).A00;
                C0X0 c0x02 = this.A02;
                C33947Fyg c33947Fyg = new C33947Fyg(this);
                A0F = "MessageTextLinkHandler";
                ReqContext reqContextA042 = C03H.A04("MessageTextLinkHandler", 0);
                try {
                    C272118f.A01(68000);
                    ((C138236df) C1C7.A04(fbUserSession2, 67155)).A03(EnumC125845w6.A08, message2);
                    ((C35261ff) C272118f.A01(16661)).A01("mention_clicked");
                    User userA0f = ECI.A0f(ECH.A0f(fbUserSession2), str2);
                    if (userA0f != null) {
                        C1518378o c1518378o = new C1518378o();
                        c1518378o.A02 = AbstractC22353AkE.A0z(userA0f);
                        GSX gsxA01 = GSX.A01();
                        gsxA01.A02 = 10;
                        C1518378o.A00(gsxA01, c1518378o, 2132025646);
                        if (!gku2.A0B.booleanValue() && !userA0f.A2E) {
                            GSX gsxA012 = GSX.A01();
                            gsxA012.A02 = 11;
                            C1518378o.A00(gsxA012, c1518378o, 2132025647);
                        }
                        c1518378o.A04 = true;
                        ?? A06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
                        A06.A02 = new C35105Gkf(context2, c0x02, fbUserSession2, message2, ECI.A0P(fbUserSession2, Long.parseLong(str2)), gku2, c33947Fyg, (C8VI) AbstractC272018e.A07(gku2.A00, 65790), userA0f);
                        A0F = ECF.A0F(c0x02);
                        A06.A1G(A0F, AbstractC93724aA.A00(399), true);
                    }
                    if (reqContextA042 != null) {
                        reqContextA042.close();
                        return true;
                    }
                } catch (Throwable th2) {
                    if (reqContextA042 == null) {
                        throw th2;
                    }
                    reqContextA042.close();
                    throw th2;
                }
            }
            return true;
        } catch (Throwable th3) {
            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(A0F, th3);
            throw A0F;
        }
    }

    @Override // p000X.InterfaceC44461Kx3
    public boolean CDS(C66H c66h) {
        if (!(c66h instanceof C177598Vx)) {
            return false;
        }
        C6TE c6te = this.A04;
        C181488gO c181488gO = this.A05;
        InterfaceC163867lB interfaceC163867lB = C6TE.A0G;
        ThreadKey threadKey = c181488gO.A03.A0V;
        if (threadKey != null && C2TH.A07(c181488gO.A05)) {
            C8YU c8yu = c181488gO.A04;
            if (!c8yu.A02(AbstractC165597oP.A00(27))) {
                Preconditions.checkNotNull(threadKey);
                c6te.A03.get();
                C118315hS.A08(6, 2, threadKey.A04);
                c6te.A02.get();
                C157627aL.A00(this.A02, threadKey, c8yu.A01("thread_entrypoint", ""));
                return true;
            }
        }
        GKU gku = (GKU) C28231Dh.A01(c6te.A00, 101250);
        FbUserSession fbUserSession = c6te.A01;
        return gku.A02(this.A00, this.A01, c66h, this.A02, fbUserSession, c181488gO, this.A06, EnumC93794aH.A13, ((C177598Vx) c66h).A00);
    }
}
