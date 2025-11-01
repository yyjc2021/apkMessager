package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.rtc.incall.impl.expression.ExpressionListControl;
import com.facebook.messaging.rtc.incall.impl.expression.sidebar.SidebarView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01925;
import com.facebook.resources.p103ui.FbProgressBar;
import com.facebook.rsys.reactions.gen.EmojiReactionsModel;
import com.facebook.rsys.reactions.gen.EmojiReactionsParticipantModel;
import com.mapbox.mapboxsdk.C0424R;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8rF */
/* loaded from: classes5.dex */
public final class C187138rF extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f473$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C187138rF(Object obj, int i) {
        super(0);
        this.f473$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C187138rF(obj, i));
    }

    public static C03b A01(Object obj, int i) {
        return AnonymousClass016.A01(new C187138rF(obj, i));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws ExecutionException, InterruptedException, TimeoutException {
        View view;
        String strA00;
        C197379Rk c197379Rk;
        Handler handlerA0I;
        Runnable aq5;
        InterfaceC22109Afr interfaceC22109Afr;
        EmojiReactionsParticipantModel emojiReactionsParticipantModelA00;
        switch (this.f473$t) {
            case 0:
                AbstractC272018e.A05(100578);
                return new C9RT(((F33) this.A00).A04, FbInjector.A00());
            case 1:
                AbstractC272018e.A05(100576);
                F34 f34 = (F34) this.A00;
                return new F3B(f34.A03, f34.A00);
            case 2:
                AbstractC272018e.A05(100578);
                F34 f342 = (F34) this.A00;
                return new C9RT(f342.A03, f342.A00);
            case 3:
                try {
                    Object obj = ((AD4) this.A00).A03.A00.get(10L, TimeUnit.MILLISECONDS);
                    if (obj != null) {
                        return obj;
                    }
                    throw AnonymousClass001.A0O();
                } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                    Uri uri = Uri.EMPTY;
                    C24750yX.A0F(uri);
                    return uri;
                }
            case 4:
                A2B a2b = (A2B) this.A00;
                C21053A0f c21053A0f = (C21053A0f) C273418w.A0D(a2b.A04);
                FbUserSession fbUserSession = a2b.A00;
                C24750yX.A0G(fbUserSession, 0);
                return new AD4(new C207979u1(fbUserSession, c21053A0f, C01925.messenger_rtc_avatar_backgrounds_darkgrey_thumb, 2132026305, 0, -4L));
            case 5:
                view = (View) this.A00;
                strA00 = AbstractC36434HSp.A00(194);
                return AbstractC175878It.A01(view, strA00);
            case 6:
                ((C25191Brw) this.A00).A03.A0b();
                return C0Es.A00;
            case 7:
                Fragment fragment = (Fragment) this.A00;
                FbUserSession fbUserSessionA02 = AbstractC175878It.A02(fragment, C1921293r.__redex_internal_original_name);
                fragment.requireContext();
                return new C1921193q(fbUserSessionA02);
            case 8:
                return new C190518y8(this.A00, 1);
            case 9:
                final C1921193q c1921193q = (C1921193q) this.A00;
                return new InterfaceC21970AdT() { // from class: X.93u
                    @Override // p000X.InterfaceC21970AdT
                    public void CZf() {
                        C1921193q c1921193q2 = c1921193q;
                        AbstractC165617oR.A0M(c1921193q2.A06).A01();
                        C1921193q.A00(c1921193q2);
                    }
                };
            case 10:
                AbstractC272018e.A05(69257);
                View view2 = (View) this.A00;
                return C209949yp.A00(view2.getContext(), AbstractC175878It.A01(view2, "DominantSpeakerModeParticipantContainer"), C8J1.A01(view2));
            case 11:
                AbstractC272018e.A05(69258);
                View view3 = (View) this.A00;
                return C209959yq.A00(view3.getContext(), AbstractC175878It.A01(view3, "DominantSpeakerParticipantsView"), C8J1.A01(view3));
            case 12:
                AbstractC272018e.A05(147956);
                View view4 = (View) this.A00;
                return new P1p(AbstractC175878It.A01(view4, "PickerList"), view4.getContext());
            case 13:
                C190388xs c190388xs = (C190388xs) this.A00;
                EmojiReactionsModel emojiReactionsModel = c190388xs.A01;
                if ((emojiReactionsModel == null || (emojiReactionsParticipantModelA00 = C190388xs.A00(emojiReactionsModel, c190388xs.A02)) == null || (emojiReactionsParticipantModelA00.emojiExpiryTime * 1000) - C273418w.A00(c190388xs.A03) <= 0) && (interfaceC22109Afr = c190388xs.A00) != null) {
                    interfaceC22109Afr.BSC();
                }
                return C0Es.A00;
            case 14:
            case 15:
            default:
                C208889wJ c208889wJ = ((C193629Bu) this.A00).A05;
                if (c208889wJ != null) {
                    c208889wJ.A00();
                }
                return C0Es.A00;
            case 16:
                return this.A00;
            case 17:
                return ((Function0) this.A00).invoke();
            case 18:
                return ((ViewModelStoreOwner) AbstractC165607oQ.A14(this.A00)).getViewModelStore();
            case 19:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle == null) {
                    throw AnonymousClass001.A0P("args == null in RootCallFragment");
                }
                String string = bundle.getString("localCallId");
                if (string != null) {
                    return string;
                }
                throw AnonymousClass001.A0P("LOCAL_CALL_ID not present in arguments");
            case 20:
                ((C201229gi) this.A00).A00();
                return C0Es.A00;
            case 21:
                C201229gi c201229gi = (C201229gi) this.A00;
                ((C176398Lm) C273418w.A0D(c201229gi.A03)).A08(((C8o0) C273418w.A0D(c201229gi.A05)).A0E, new C187138rF(c201229gi, 20));
                return C0Es.A00;
            case 22:
                C201229gi c201229gi2 = (C201229gi) this.A00;
                C187138rF c187138rF = new C187138rF(c201229gi2, 21);
                ((C176398Lm) C273418w.A0D(c201229gi2.A03)).A06();
                A5t.A00("VOICE_PROMPT_COMPLETE");
                c201229gi2.A09.invoke();
                c187138rF.invoke();
                return C0Es.A00;
            case 23:
                C201229gi c201229gi3 = (C201229gi) this.A00;
                AYI ayi = AYI.A00;
                ((C176398Lm) C273418w.A0D(c201229gi3.A03)).A06();
                A5t.A00("VOICE_PROMPT_COMPLETE");
                c201229gi3.A09.invoke();
                ayi.invoke();
                if (c201229gi3.A0A) {
                    c201229gi3.A06.A02(false);
                }
                return C0Es.A00;
            case 24:
                C21077A1o c21077A1o = (C21077A1o) this.A00;
                return new A2I(c21077A1o.A01, C21077A1o.A00(c21077A1o), c21077A1o.A08, true);
            case 25:
                view = (View) this.A00;
                strA00 = "ExpressionListControl";
                return AbstractC175878It.A01(view, strA00);
            case 26:
                AbstractC272018e.A05(164152);
                ExpressionListControl expressionListControl = (ExpressionListControl) this.A00;
                return new C8Kn(AbstractC165607oQ.A0C(expressionListControl.A07), expressionListControl.A00);
            case 27:
                view = (View) this.A00;
                strA00 = "ExpressionListHeader";
                return AbstractC175878It.A01(view, strA00);
            case 28:
                Integer numA00 = ((AbstractC200809ft) this.A00).A00();
                return Integer.valueOf(C18Q.A03(numA00, AbstractC203059k8.A00(numA00)));
            case 29:
                C176158Ke c176158Ke = (C176158Ke) this.A00;
                handlerA0I = AbstractC93754aD.A0I(c176158Ke.A0L);
                aq5 = new AQ4(c176158Ke);
                handlerA0I.post(aq5);
                return C0Es.A00;
            case 30:
                C176158Ke c176158Ke2 = (C176158Ke) this.A00;
                handlerA0I = AbstractC93754aD.A0I(c176158Ke2.A0L);
                aq5 = new AQ5(c176158Ke2);
                handlerA0I.post(aq5);
                return C0Es.A00;
            case 31:
                return new C207909tq((C197389Rl) this.A00);
            case 32:
                SidebarView sidebarView = (SidebarView) this.A00;
                Drawable drawableA0A = AbstractC165617oR.A0D(sidebarView.A0L).A0A(EnumC34131dQ.A2J, ((MigColorScheme) sidebarView.A0H.get()).BOc());
                C24750yX.A0F(drawableA0A);
                return drawableA0A;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC272018e.A05(69259);
                SidebarView sidebarView2 = (SidebarView) this.A00;
                return C209979ys.A00(sidebarView2.A0E, sidebarView2.A0F, C8J1.A01(sidebarView2));
            case 34:
                SidebarView sidebarView3 = (SidebarView) this.A00;
                FbProgressBar fbProgressBar = sidebarView3.A09;
                if (fbProgressBar != null) {
                    fbProgressBar.setVisibility(8);
                    FbProgressBar fbProgressBar2 = sidebarView3.A09;
                    if (fbProgressBar2 != null) {
                        fbProgressBar2.setProgress(0);
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O("avatarThumbnailLoader");
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C1927997q c1927997q = (C1927997q) this.A00;
                return AbstractC29061Hl.A06(((C19p) C273418w.A0D(c1927997q.A05)).A05(c1927997q), 66841);
            case 36:
                C1927997q c1927997q2 = (C1927997q) this.A00;
                return AbstractC29061Hl.A06(((C19p) C273418w.A0D(c1927997q2.A05)).A05(c1927997q2), 67478);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return AbstractC165617oR.A0l((Fragment) this.A00, 66204);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AbstractC272018e.A05(163858);
                Fragment fragment2 = (Fragment) this.A00;
                return new C176148Kd(fragment2.requireContext(), AbstractC175878It.A02(fragment2, C1927997q.__redex_internal_original_name), C8J1.A02(fragment2));
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                view = (View) this.A00;
                strA00 = "RtcMediaGridParticipantsView";
                return AbstractC175878It.A01(view, strA00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c197379Rk = (C197379Rk) this.A00;
                C197379Rk.A00(c197379Rk, AbstractC165637oT.A0k(c197379Rk.A0F));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c197379Rk = (C197379Rk) this.A00;
                c197379Rk.A0M = false;
                C197379Rk.A00(c197379Rk, AbstractC165637oT.A0k(c197379Rk.A0F));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (C18N.A1X(C1CO.A08(), 36324398143198756L)) {
                    return C18N.A10();
                }
                return null;
            case 44:
                return Integer.valueOf(((C176258Ku) this.A00).A00.getColor(C01872._name_removed__res_0x7f18004a));
            case 45:
                AbstractC272018e.A05(164154);
                View view5 = (View) this.A00;
                return new C176258Ku(AbstractC175878It.A01(view5, "CallBackgroundView"), view5.getContext());
            case 46:
                view = (View) this.A00;
                strA00 = "EndedCallButtonsView";
                return AbstractC175878It.A01(view, strA00);
            case 47:
                AbstractC272018e.A05(164101);
                View view6 = (View) this.A00;
                return new C197289Rb(AbstractC175878It.A01(view6, "StatsOverlayView"), view6.getContext());
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                view = (View) this.A00;
                strA00 = "AudioParticipantScreenSharingPipView";
                return AbstractC175878It.A01(view, strA00);
            case 49:
                AbstractC272018e.A05(164102);
                C197619To c197619To = (C197619To) this.A00;
                return new C176118Ka(c197619To.getContext(), AbstractC165607oQ.A0C(c197619To.A0B), C8J1.A01(c197619To));
        }
    }
}
