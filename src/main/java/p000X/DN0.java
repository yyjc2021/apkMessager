package p000X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DN0 implements InterfaceC878747m {

    /* renamed from: $t */
    public final int f1251$t;
    public final Object A00;

    public DN0(Object obj, int i) {
        this.f1251$t = i;
        this.A00 = obj;
    }

    public static void A00(C62082rd c62082rd, int i) {
        AbstractC35081fI.A00(c62082rd, new DN0(c62082rd, i));
    }

    @Override // p000X.InterfaceC878747m
    public void C6m() {
        String str;
        ThreadKey threadKey;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f1251$t) {
            case 0:
                C23341B4m c23341B4m = (C23341B4m) this.A00;
                if (AbstractC26268Cad.A00(C23341B4m.A01(c23341B4m))) {
                    ViewGroup viewGroup = c23341B4m.A01;
                    if (viewGroup != null) {
                        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                        if ((layoutParams instanceof LinearLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.bottomMargin = 0;
                            ((ViewGroup.LayoutParams) marginLayoutParams).height = 0;
                            ViewGroup viewGroup2 = c23341B4m.A01;
                            if (viewGroup2 != null) {
                                viewGroup2.setLayoutParams(marginLayoutParams);
                            }
                        }
                    }
                    ((C0Js) C273418w.A0D(C23341B4m.A04(c23341B4m).A05.A02)).now();
                    return;
                }
                AbstractC22357AkI.A0O(c23341B4m.A0Z).A0C("user_left_surface");
                C81093pf c81093pfA0O = AbstractC22357AkI.A0O(c23341B4m.A0Z);
                Integer num = C0RG.A0C;
                c81093pfA0O.A09(num);
                if (C23341B4m.A04(c23341B4m).A0E) {
                    AbstractC22357AkI.A0O(c23341B4m.A0Z).A0D("user_left_surface");
                    AbstractC22357AkI.A0O(c23341B4m.A0Z).A0A(num);
                }
                C23109AxG c23109AxGA04 = C23341B4m.A04(c23341B4m);
                BRU bru = ((C23938BRp) c23109AxGA04.A0D.getValue()).A02;
                if (bru == null || (threadKey = bru.A07) == null || !threadKey.A14()) {
                    return;
                }
                C27840D9e c27840D9e = c23109AxGA04.A05;
                Context context = c23109AxGA04.A01;
                String strA0g = C18O.A0g(threadKey);
                C24750yX.A0G(context, 0);
                c27840D9e.A05.A0D(c27840D9e.A00, strA0g);
                return;
            case 1:
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModelA0Q = AbstractC22356AkH.A0Q((B4l) this.A00);
                AiBotImmersivePreviewTabViewModel.A02(aiBotImmersivePreviewTabViewModelA0Q, false);
                C29037Dlz.A01(aiBotImmersivePreviewTabViewModelA0Q, ViewModelKt.getViewModelScope(aiBotImmersivePreviewTabViewModelA0Q), 32);
                return;
            case 2:
            case 5:
            default:
                return;
            case 3:
                C35101fK c35101fK = ((C23378B5z) this.A00).A09;
                c35101fK.A02 = false;
                C35101fK.A01(c35101fK);
                return;
            case 4:
                ((B4V) this.A00).A0J.Bki(C0RG.A01);
                AbstractC122415pY.A00 = null;
                return;
            case 6:
                C113365Tm c113365Tm = (C113365Tm) AbstractC272018e.A05(82123);
                FbUserSession fbUserSession = ((B49) this.A00).A00;
                if (fbUserSession != null) {
                    C273418w.A0G(c113365Tm.A02);
                    if (C113375Tn.A03(fbUserSession) && C18N.A1X(C273418w.A09(c113365Tm.A00), 36314927744427114L)) {
                        C18N.A1I(C273418w.A0A(c113365Tm.A01), C28061Ce.A01.A03(AbstractC113395Tp.A01, ((FbUserSessionImpl) fbUserSession).A00), true);
                    }
                    C18N.A1I(C273418w.A0A(c113365Tm.A01), C28061Ce.A01.A03(AbstractC113395Tp.A04, ((FbUserSessionImpl) fbUserSession).A00), true);
                    return;
                }
                str = "fbUserSession";
                break;
            case 7:
                C27286Cs0 c27286Cs0 = ((C23368B5o) this.A00).A05;
                if (c27286Cs0 != null) {
                    InterfaceC140006gt interfaceC140006gt = c27286Cs0.A00;
                    if (interfaceC140006gt == null) {
                        C18960nH.A0F("PeopleTabTTRCLogger", "Cannot mark left surface: No active trace");
                        return;
                    } else {
                        interfaceC140006gt.Bdj("fragment_hidden");
                        c27286Cs0.A01 = false;
                        return;
                    }
                }
                str = "peopleTabTTRCLogger";
                break;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC878747m
    public void C6q() {
        String str;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WindowManager windowManager;
        Display defaultDisplay;
        View view;
        switch (this.f1251$t) {
            case 0:
                C23341B4m c23341B4m = (C23341B4m) this.A00;
                if (AbstractC26268Cad.A00(C23341B4m.A01(c23341B4m))) {
                    ViewGroup viewGroup = c23341B4m.A01;
                    if (viewGroup != null) {
                        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                        if ((layoutParams instanceof LinearLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.bottomMargin = -AbstractC22356AkH.A01(AbstractC22357AkI.A0I(c23341B4m), AbstractC22356AkH.A06());
                            DisplayMetrics displayMetrics = new DisplayMetrics();
                            FragmentActivity activity = c23341B4m.getActivity();
                            if (activity != null && (windowManager = activity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                                defaultDisplay.getMetrics(displayMetrics);
                            }
                            ((ViewGroup.LayoutParams) marginLayoutParams).height = displayMetrics.heightPixels - marginLayoutParams.bottomMargin;
                            ViewGroup viewGroup2 = c23341B4m.A01;
                            if (viewGroup2 != null) {
                                viewGroup2.setLayoutParams(marginLayoutParams);
                            }
                        }
                    }
                    C23341B4m.A04(c23341B4m);
                    if (!C23109AxG.A00(c23341B4m).A06.isEmpty()) {
                        AbstractC22357AkI.A0O(c23341B4m.A0Z).A09(C0RG.A00);
                    }
                }
                C23109AxG c23109AxGA04 = C23341B4m.A04(c23341B4m);
                LifecycleOwner viewLifecycleOwner = c23341B4m.getViewLifecycleOwner();
                if (c23109AxGA04.A0E) {
                    C29038Dm0.A00(viewLifecycleOwner, c23109AxGA04, ViewModelKt.getViewModelScope(c23109AxGA04), 45);
                    return;
                }
                return;
            case 1:
                AiBotImmersivePreviewTabViewModel.A02(AbstractC22356AkH.A0Q((B4l) this.A00), true);
                return;
            case 2:
                CVQ cvq = ((C25719C6q) this.A00).A02;
                if (cvq != null) {
                    ((C2XI) C273418w.A0D(cvq.A02)).A00(cvq.A05);
                    return;
                } else {
                    str = "contactCardPreferenceManager";
                    break;
                }
            case 3:
                C35101fK c35101fK = ((C23378B5z) this.A00).A09;
                c35101fK.A02 = true;
                C35101fK.A01(c35101fK);
                return;
            case 4:
                B4V b4v = (B4V) this.A00;
                b4v.A0J.Bki(C0RG.A00);
                C23148Ay0 c23148Ay0 = (C23148Ay0) b4v.A0K.getValue();
                Long lValueOf = Long.valueOf(((JewelDataProvider) C273418w.A0D(c23148Ay0.A01)).A07());
                Long lA0l = C18N.A0l(AbstractC22352AkD.A02(((AnonymousClass533) C273418w.A0D(c23148Ay0.A02)).A03.getValue()));
                C1NF c1nf = (C1NF) C273418w.A03(AbstractC122415pY.A01);
                C1OD c1od = C1OD.A02;
                C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "messenger_jewel_notification_event");
                if (c62112rgA00.isSampled()) {
                    C122425pZ c122425pZ = new C122425pZ();
                    AbstractC22360AkL.A14(C2KN.A0F, c122425pZ);
                    C122435pa c122435paA0A = AbstractC22362AkN.A0A(c122425pZ, lValueOf);
                    C122455pc c122455pc = new C122455pc();
                    AbstractC22352AkD.A1A(C2KS.A0O, c122455pc);
                    c122455pc.A02(c122435paA0A, "badging");
                    c122455pc.A06("num_items", lA0l);
                    AbstractC22362AkN.A1F(c122425pZ, c122455pc, c62112rgA00);
                }
                C27786D4d c27786D4d = b4v.A06;
                if (c27786D4d != null) {
                    if (c27786D4d.A01()) {
                        C62112rg c62112rgA002 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), c1od, C18M.A00(1629));
                        if (c62112rgA002.isSampled()) {
                            c62112rgA002.A0B();
                            B0G b0g = new B0G();
                            AbstractC22360AkL.A14(C2KN.A0F, b0g);
                            b0g.A01(EnumC131656Hr.A0C, "entry_point");
                            c62112rgA002.A7h(b0g, "surface");
                            B0I b0i = new B0I();
                            b0i.A01(C2KS.A0O, "type");
                            B0H b0h = new B0H();
                            b0h.A01(C39J.A0H, "type");
                            AbstractC22360AkL.A15(b0i, b0h, c62112rgA002, "banner");
                        }
                    }
                    if (AbstractC122415pY.A00 == null) {
                        AbstractC122415pY.A00 = C18O.A0e();
                        return;
                    }
                    return;
                }
                str = "jewelPushNotificationUpsellBannerController";
                break;
            case 5:
                DAN dan = ((C25715C6m) this.A00).A01;
                if (dan != null) {
                    dan.A0D.A00.A00.Bh9();
                    return;
                } else {
                    str = "privacySettingsListItemsCreator";
                    break;
                }
            case 6:
                return;
            case 7:
                ((C23106AxD) ((C23368B5o) this.A00).A0D.getValue()).A02();
                return;
            case 8:
                CXT cxt = ((C23374B5v) this.A00).A03;
                if (cxt != null) {
                    cxt.A00();
                    return;
                }
                return;
            default:
                AbstractC25831CFz abstractC25831CFz = (AbstractC25831CFz) this.A00;
                abstractC25831CFz.A02 = (MigColorScheme) AbstractC165617oR.A0l(abstractC25831CFz, 66203);
                abstractC25831CFz.A1d();
                FbUserSession fbUserSession = abstractC25831CFz.A00;
                AnonymousClass066.A00(fbUserSession);
                if (!C18N.A1X(C1CO.A0A(fbUserSession), 36324419617969706L) || (view = abstractC25831CFz.mView) == null) {
                    return;
                }
                AbstractC1072652a.A01(view);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
