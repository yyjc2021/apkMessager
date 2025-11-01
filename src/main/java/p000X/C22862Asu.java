package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.RecentTabsActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayActiveNowListBottomsheetFragment;
import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayPogsGridBottomsheetFragment;
import com.facebook.messaging.settings.mesettings.surface.MessengerMePreferenceActivity;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.composer.aibot.event.UgcImmersiveThreadScrollStateChangedEvent;
import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyLoggingEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Asu */
/* loaded from: classes6.dex */
public final class C22862Asu extends AbstractC89334Eq {

    /* renamed from: $t */
    public final int f1020$t;
    public final Object A00;

    public C22862Asu(Object obj, int i) {
        this.f1020$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:285:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x03ac A[PHI: r3 r5 r7 r8 r9 r10 r11
      0x03ac: PHI (r3v4 long) = (r3v3 long), (r3v6 long) binds: [B:361:0x0391, B:350:0x035d] A[DONT_GENERATE, DONT_INLINE]
      0x03ac: PHI (r5v2 long) = (r5v1 long), (r5v4 long) binds: [B:361:0x0391, B:350:0x035d] A[DONT_GENERATE, DONT_INLINE]
      0x03ac: PHI (r7v2 java.lang.Integer) = (r7v1 java.lang.Integer), (r7v4 java.lang.Integer) binds: [B:361:0x0391, B:350:0x035d] A[DONT_GENERATE, DONT_INLINE]
      0x03ac: PHI (r8v3 java.lang.Integer) = (r8v2 java.lang.Integer), (r8v5 java.lang.Integer) binds: [B:361:0x0391, B:350:0x035d] A[DONT_GENERATE, DONT_INLINE]
      0x03ac: PHI (r9v2 com.facebook.auth.usersession.FbUserSession) = (r9v1 com.facebook.auth.usersession.FbUserSession), (r9v4 com.facebook.auth.usersession.FbUserSession) binds: [B:361:0x0391, B:350:0x035d] A[DONT_GENERATE, DONT_INLINE]
      0x03ac: PHI (r10v1 X.2QP) = (r10v0 X.2QP), (r10v3 X.2QP) binds: [B:361:0x0391, B:350:0x035d] A[DONT_GENERATE, DONT_INLINE]
      0x03ac: PHI (r11v1 java.lang.Integer) = (r11v0 java.lang.Integer), (r11v3 java.lang.Integer) binds: [B:361:0x0391, B:350:0x035d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:424:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AbstractC89334Eq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(RecyclerView recyclerView, int i) {
        C9OX c9ox;
        EBF ebf;
        Integer num;
        LinearLayoutManager linearLayoutManager;
        long jA1r;
        long jA1t;
        C2QP c2qp;
        FbUserSession fbUserSession;
        Integer num2;
        Integer num3;
        int size;
        LinearLayoutManager linearLayoutManager2;
        C23116AxS c23116AxS;
        String str;
        C44C c44cA0n;
        C81093pf c81093pfA0O;
        BRU bru;
        InterfaceC164137le interfaceC164137le;
        ThreadKey threadKey;
        Object value;
        List list;
        E6D e6d;
        InterfaceC21908AcS interfaceC21908AcS;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str3;
        boolean z5;
        boolean z6;
        Object value2;
        List list2;
        BRU bru2;
        InterfaceC21908AcS interfaceC21908AcS2;
        String str4;
        boolean z7;
        boolean z8;
        int i2;
        boolean z9;
        boolean z10;
        String str5;
        boolean z11;
        boolean z12;
        ThreadKey threadKey2;
        LinearLayoutManager linearLayoutManager3;
        C26157CUn c26157CUnA01;
        EnumC25958CLe enumC25958CLe;
        String str6;
        switch (this.f1020$t) {
            case 0:
                if (i == 1) {
                    AbstractC22359AkK.A1A(recyclerView, (InputMethodManager) ((C118825ig) this.A00).A00.getSystemService("input_method"));
                    return;
                }
                return;
            case 1:
            case 2:
            case 5:
            case 6:
            case 14:
            default:
                return;
            case 3:
                C24750yX.A0G(recyclerView, 0);
                C23341B4m c23341B4m = (C23341B4m) this.A00;
                Long lValueOf = null;
                ((C4C8) C273418w.A0D(c23341B4m.A0T)).CoP();
                str = "composerContext";
                if (i != 0) {
                    if (i == 1) {
                        if (c23341B4m.A08 != null && c23341B4m.A0I != null && AbstractC22357AkI.A0P(c23341B4m.A0R).A1F(AbstractC165607oQ.A0C(c23341B4m.A0i))) {
                            C137236bs c137236bs = c23341B4m.A0I;
                            if (c137236bs != null) {
                                UgcImmersiveThreadScrollStateChangedEvent ugcImmersiveThreadScrollStateChangedEvent = new UgcImmersiveThreadScrollStateChangedEvent();
                                ugcImmersiveThreadScrollStateChangedEvent.A00 = true;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                AbstractC167517se.A02(c137236bs, ugcImmersiveThreadScrollStateChangedEvent);
                            }
                        }
                        c23341B4m.A0J = true;
                        C81093pf c81093pfA0O2 = AbstractC22357AkI.A0O(c23341B4m.A0Z);
                        String string = C23341B4m.A05(c23341B4m).toString();
                        BRU bru3 = C23109AxG.A00(c23341B4m).A02;
                        if (bru3 != null && (threadKey2 = bru3.A07) != null) {
                            lValueOf = Long.valueOf(threadKey2.A02);
                        }
                        c81093pfA0O2.A0F(string, String.valueOf(lValueOf));
                        InterfaceC164137le interfaceC164137le2 = c23341B4m.A07;
                        if (interfaceC164137le2 != null) {
                            interfaceC164137le2.enable();
                            return;
                        }
                        return;
                    }
                    return;
                }
                C51553OvL c51553OvL = c23341B4m.A04;
                if (c51553OvL == null) {
                    str = "snapHelper";
                } else {
                    View viewA07 = c51553OvL.A07(recyclerView.A0K);
                    if (viewA07 == null) {
                        return;
                    }
                    if (c23341B4m.A08 == null || c23341B4m.A0I == null || !AbstractC22357AkI.A0P(c23341B4m.A0R).A1F(AbstractC165607oQ.A0C(c23341B4m.A0i))) {
                        AbstractC22357AkI.A0O(c23341B4m.A0Z).A0C("user_left_surface");
                        AbstractC22357AkI.A0O(c23341B4m.A0Z).A09(C0RG.A0C);
                        c44cA0n = recyclerView.A0n(viewA07);
                        int iA05 = RecyclerView.A05(viewA07);
                        if (c44cA0n instanceof ViewOnClickListenerC23216Az8) {
                            ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8 = (ViewOnClickListenerC23216Az8) c44cA0n;
                            CZL czl = viewOnClickListenerC23216Az8.A08;
                            if (czl == null) {
                                str = "embeddedThreadViewCreator";
                            } else {
                                czl.A00();
                                BRU bru4 = viewOnClickListenerC23216Az8.A07;
                                if (bru4 == null) {
                                    str = "currentPreviewItemViewState";
                                } else {
                                    int i3 = C23109AxG.A00(c23341B4m).A00;
                                    BRU bru5 = C23109AxG.A00(c23341B4m).A02;
                                    String str7 = bru5 != null ? bru5.A0B : null;
                                    String str8 = bru4.A0B;
                                    BRU bru6 = C23109AxG.A00(c23341B4m).A02;
                                    String str9 = bru6 != null ? bru6.A08 : null;
                                    String str10 = bru4.A08;
                                    if (c23341B4m.A0J) {
                                        AbstractC22357AkI.A0N(c23341B4m.A0Y).A07(C23341B4m.A01(c23341B4m), Integer.valueOf(i3), Integer.valueOf(iA05), 0, 0, str7, str8, str9, str10, C27840D9e.A02(c23341B4m), false, false, false);
                                        c23341B4m.A0J = false;
                                    }
                                    C0WC c0wc = C23341B4m.A04(c23341B4m).A0D;
                                    do {
                                        value = c0wc.getValue();
                                        C23938BRp c23938BRp = (C23938BRp) value;
                                        list = c23938BRp.A06;
                                        e6d = c23938BRp.A01;
                                        interfaceC21908AcS = c23938BRp.A03;
                                        str2 = c23938BRp.A05;
                                        z = c23938BRp.A0C;
                                        z2 = c23938BRp.A09;
                                        z3 = c23938BRp.A0A;
                                        z4 = c23938BRp.A08;
                                        str3 = c23938BRp.A04;
                                        z5 = c23938BRp.A0B;
                                        z6 = c23938BRp.A07;
                                        C24750yX.A0G(e6d, 0);
                                        C24750yX.A0G(list, 1);
                                    } while (!c0wc.AH4(value, new C23938BRp(e6d, bru4, interfaceC21908AcS, str2, str3, list, iA05, z, z2, z3, z4, z5, z6)));
                                    C23109AxG c23109AxGA04 = C23341B4m.A04(c23341B4m);
                                    int size2 = ((C23938BRp) c23109AxGA04.A0D.getValue()).A06.size();
                                    C273418w.A0G(c23109AxGA04.A03);
                                    if (iA05 >= size2 - C18N.A08(AbstractC93734aB.A0o(c23109AxGA04.A02, 0), 72621686459401015L)) {
                                        E6D e6d2 = ((C23938BRp) c23109AxGA04.A0D.getValue()).A01;
                                        DKE dke = DKE.A00;
                                        if (!C24750yX.areEqual(e6d2, dke)) {
                                            C23109AxG c23109AxGA042 = C23341B4m.A04(c23341B4m);
                                            LifecycleOwner viewLifecycleOwner = c23341B4m.getViewLifecycleOwner();
                                            BTP btp = c23109AxGA042.A05.A04;
                                            if (btp != null && btp.A02 != null) {
                                                C81093pf c81093pf = c23109AxGA042.A04;
                                                String strName = c23109AxGA042.A07.name();
                                                C273418w.A0G(c23109AxGA042.A03);
                                                c81093pf.A0J(strName, C34781ei.A0X(c23109AxGA042.A02));
                                                C0WC c0wc2 = c23109AxGA042.A0D;
                                                do {
                                                    value2 = c0wc2.getValue();
                                                    C23938BRp c23938BRp2 = (C23938BRp) value2;
                                                    list2 = c23938BRp2.A06;
                                                    bru2 = c23938BRp2.A02;
                                                    interfaceC21908AcS2 = c23938BRp2.A03;
                                                    str4 = c23938BRp2.A05;
                                                    z7 = c23938BRp2.A0C;
                                                    z8 = c23938BRp2.A09;
                                                    i2 = c23938BRp2.A00;
                                                    z9 = c23938BRp2.A0A;
                                                    z10 = c23938BRp2.A08;
                                                    str5 = c23938BRp2.A04;
                                                    z11 = c23938BRp2.A0B;
                                                    z12 = c23938BRp2.A07;
                                                    C24750yX.A0G(dke, 0);
                                                    C24750yX.A0G(list2, 1);
                                                } while (!c0wc2.AH4(value2, new C23938BRp(dke, bru2, interfaceC21908AcS2, str4, str5, list2, i2, z7, z8, z9, z10, z11, z12)));
                                                C29038Dm0.A00(viewLifecycleOwner, c23109AxGA042, ViewModelKt.getViewModelScope(c23109AxGA042), 41);
                                            }
                                        }
                                    }
                                    if (iA05 > 0) {
                                        C06F c06fAQD = c23341B4m.A0Q.AQD();
                                        c06fAQD.A0C(C18O.A0k(AbstractC22361AkM.A0a(c23341B4m), 72903161438666978L), true);
                                        c06fAQD.A05();
                                        C51553OvL c51553OvL2 = c23341B4m.A04;
                                        if (c51553OvL2 != null) {
                                            c51553OvL2.A04(c23341B4m.A05);
                                        }
                                        str = "snapHelper";
                                    }
                                }
                            }
                        }
                        AbstractC12100Xa.A0a(C23109AxG.A00(c23341B4m).A06, iA05 + 1);
                        c81093pfA0O = AbstractC22357AkI.A0O(c23341B4m.A0Z);
                        bru = C23109AxG.A00(c23341B4m).A02;
                        if (bru != null && (threadKey = bru.A07) != null) {
                            lValueOf = Long.valueOf(threadKey.A02);
                        }
                        String strValueOf = String.valueOf(lValueOf);
                        C24750yX.A0G(strValueOf, 0);
                        if (C81093pf.A00(c81093pfA0O).isMarkerOn(283782661, false)) {
                            C81093pf.A06(c81093pfA0O, "end_scroll_ai_bot_id", strValueOf, 283782661);
                            C81093pf.A04(c81093pfA0O, strValueOf);
                        }
                        interfaceC164137le = c23341B4m.A07;
                        if (interfaceC164137le == null) {
                            interfaceC164137le.disable();
                            return;
                        }
                        return;
                    }
                    C137236bs c137236bs2 = c23341B4m.A0I;
                    if (c137236bs2 != null) {
                        UgcImmersiveThreadScrollStateChangedEvent ugcImmersiveThreadScrollStateChangedEvent2 = new UgcImmersiveThreadScrollStateChangedEvent();
                        ugcImmersiveThreadScrollStateChangedEvent2.A00 = false;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC167517se.A02(c137236bs2, ugcImmersiveThreadScrollStateChangedEvent2);
                        AbstractC22357AkI.A0O(c23341B4m.A0Z).A0C("user_left_surface");
                        AbstractC22357AkI.A0O(c23341B4m.A0Z).A09(C0RG.A0C);
                        c44cA0n = recyclerView.A0n(viewA07);
                        int iA052 = RecyclerView.A05(viewA07);
                        if (c44cA0n instanceof ViewOnClickListenerC23216Az8) {
                        }
                        AbstractC12100Xa.A0a(C23109AxG.A00(c23341B4m).A06, iA052 + 1);
                        c81093pfA0O = AbstractC22357AkI.A0O(c23341B4m.A0Z);
                        bru = C23109AxG.A00(c23341B4m).A02;
                        if (bru != null) {
                            lValueOf = Long.valueOf(threadKey.A02);
                        }
                        String strValueOf2 = String.valueOf(lValueOf);
                        C24750yX.A0G(strValueOf2, 0);
                        if (C81093pf.A00(c81093pfA0O).isMarkerOn(283782661, false)) {
                        }
                        interfaceC164137le = c23341B4m.A07;
                        if (interfaceC164137le == null) {
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 4:
                if (i != 0 || (c23116AxS = ((C23338B4i) this.A00).A09) == null) {
                    return;
                }
                c23116AxS.A02();
                return;
            case 7:
                C24750yX.A0G(recyclerView, 0);
                if (i == 0) {
                    AbstractC882949k abstractC882949k = recyclerView.A0K;
                    num = null;
                    if (!(abstractC882949k instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) abstractC882949k) == null) {
                        return;
                    }
                    jA1r = linearLayoutManager.A1r();
                    jA1t = linearLayoutManager.A1t();
                    InboxTrayActiveNowListBottomsheetFragment inboxTrayActiveNowListBottomsheetFragment = (InboxTrayActiveNowListBottomsheetFragment) this.A00;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    c2qp = inboxTrayActiveNowListBottomsheetFragment.A02;
                    if (c2qp != null) {
                        fbUserSession = inboxTrayActiveNowListBottomsheetFragment.fbUserSession;
                        num2 = C0RG.A00;
                        num3 = C0RG.A01;
                        List list3 = inboxTrayActiveNowListBottomsheetFragment.A03;
                        size = list3 != null ? list3.size() : 0;
                        c2qp.A0B(fbUserSession, new AnonymousClass348(num2, num3, Integer.valueOf(size), num), Long.valueOf(jA1r), Long.valueOf(jA1t));
                        return;
                    }
                    return;
                }
                return;
            case 8:
                C24750yX.A0G(recyclerView, 0);
                if (i == 0) {
                    AbstractC882949k abstractC882949k2 = recyclerView.A0K;
                    num = null;
                    if (!(abstractC882949k2 instanceof LinearLayoutManager) || (linearLayoutManager2 = (LinearLayoutManager) abstractC882949k2) == null) {
                        return;
                    }
                    jA1r = linearLayoutManager2.A1r();
                    jA1t = linearLayoutManager2.A1t();
                    InboxTrayPogsGridBottomsheetFragment inboxTrayPogsGridBottomsheetFragment = (InboxTrayPogsGridBottomsheetFragment) this.A00;
                    C27408CuV c27408CuV = InboxTrayPogsGridBottomsheetFragment.A05;
                    c2qp = inboxTrayPogsGridBottomsheetFragment.A03;
                    if (c2qp != null) {
                        fbUserSession = inboxTrayPogsGridBottomsheetFragment.fbUserSession;
                        num2 = C0RG.A00;
                        num3 = C0RG.A01;
                        Map map = inboxTrayPogsGridBottomsheetFragment.A04;
                        if (map != null) {
                            size = map.size();
                        }
                        c2qp.A0B(fbUserSession, new AnonymousClass348(num2, num3, Integer.valueOf(size), num), Long.valueOf(jA1r), Long.valueOf(jA1t));
                        return;
                    }
                    return;
                }
                return;
            case 9:
                if (i == 1) {
                    C23064AwU c23064AwU = (C23064AwU) this.A00;
                    float f = NestedScrollView.A0T;
                    C26945Cm9 c26945Cm9 = c23064AwU.A07;
                    if (c26945Cm9 != null) {
                        C25694C4p c25694C4p = c26945Cm9.A00;
                        C273418w.A0G(c25694C4p.A02);
                        if (C18N.A1X(C1CO.A0A(c25694C4p.A01), 36321052383593667L)) {
                            ((AbstractC142366lK) c25694C4p).A06.ARc(DeactivatePluginsAndSoftInputEvent.A03);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                C24750yX.A0G(recyclerView, 0);
                if (i == 1) {
                    AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A00;
                    ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                    abstractC22421AlL.A0g.ARc(RequestHideSoftInput.A03);
                    return;
                }
                return;
            case 11:
                C24750yX.A0G(recyclerView, 0);
                if (i != 1 || (ebf = (c9ox = (C9OX) this.A00).A05) == null) {
                    return;
                }
                c9ox.A09.invoke(C24750yX.A07(new QuickReplyLoggingEvent(ebf, "tray_item_slide")));
                return;
            case 12:
                C24750yX.A0G(recyclerView, 0);
                if (i == 0) {
                    recyclerView.A0z(((C23180AyY) this.A00).A00);
                    return;
                }
                return;
            case 13:
                C24750yX.A0G(recyclerView, 0);
                ((C25049Bpe) this.A00).A01.A01(false);
                return;
            case 15:
                C24750yX.A0G(recyclerView, 0);
                if (recyclerView.canScrollVertically(1) || i != 0) {
                    return;
                }
                C24698Bjz c24698Bjz = (C24698Bjz) this.A00;
                if (c24698Bjz.A03.A05 == C0RG.A00) {
                    C78 c78 = (C78) c24698Bjz.A02;
                    C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(c78.A04);
                    SharedAlbumArgs sharedAlbumArgs = c78.A07;
                    ThreadKey threadKey3 = sharedAlbumArgs.A01;
                    boolean z13 = c78.A0F;
                    long j = sharedAlbumArgs.A00;
                    C24750yX.A0G(threadKey3, 0);
                    C22470AmA.A04(z13 ? EnumC26024CNy.ALBUM_VIEWER_SELECT : EnumC26024CNy.ALBUM_VIEWER_GRID, threadKey3, c22470AmAA0Y, "scroll", "album_viewer", j);
                    CVi cVi = c78.A0A;
                    FbUserSession fbUserSession2 = c78.A02;
                    C24750yX.A0G(fbUserSession2, 0);
                    C27367CtX c27367CtX = cVi.A07;
                    C27367CtX.A00(fbUserSession2, c27367CtX.A06, c27367CtX);
                    return;
                }
                return;
            case 16:
                C24750yX.A0G(recyclerView, 0);
                if (i == 0) {
                    B68 b68 = (B68) this.A00;
                    C273418w.A0G(b68.A0F);
                    AbstractC882949k abstractC882949k3 = recyclerView.A0K;
                    if (!(abstractC882949k3 instanceof LinearLayoutManager) || (linearLayoutManager3 = (LinearLayoutManager) abstractC882949k3) == null || linearLayoutManager3.A0V() + linearLayoutManager3.A1r() < linearLayoutManager3.A0W() || (c26157CUnA01 = B68.A01(b68)) == null || (enumC25958CLe = c26157CUnA01.A03) == null || (str6 = enumC25958CLe.finderKey) == null) {
                        return;
                    }
                    CRW crw = b68.A07;
                    if (crw != null) {
                        crw.A00.A00.BeJ(str6);
                        return;
                    } else {
                        str = "tabContentInterface";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                }
                return;
            case 17:
                ((TH3) this.A00).A02(i);
                return;
            case 18:
                if (i == 1) {
                    ((C25114Bqh) this.A00).A05.C6U(false);
                    return;
                }
                return;
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        C273418w c273418w;
        AbstractC882949k abstractC882949k;
        RecyclerView recyclerView2;
        int iAbs;
        switch (this.f1020$t) {
            case 1:
                if (i != 0) {
                    ((C22872At4) this.A00).A04 += i;
                }
                if (i2 != 0) {
                    ((C22872At4) this.A00).A05 += i2;
                    return;
                }
                return;
            case 2:
                RecyclerView recyclerView3 = ((RecentTabsActivity) this.A00).A00;
                if (recyclerView3 == null) {
                    C24750yX.A0O("tabsGrid");
                    throw C0RU.createAndThrow();
                }
                C10280Oz c10280Oz = new C10280Oz(recyclerView3);
                while (c10280Oz.hasNext()) {
                    C2Tf.A00(null, c10280Oz.next());
                }
                return;
            case 3:
            case 4:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            default:
                return;
            case 5:
                C24750yX.A0G(recyclerView, 0);
                B6A b6a = (B6A) this.A00;
                ImmutableList immutableList = B6A.A0Z;
                c273418w = b6a.A0P;
                break;
            case 6:
                C33931d2 c33931d2 = ((B4V) this.A00).A0C;
                if (c33931d2 != null) {
                    c33931d2.A00();
                    return;
                }
                return;
            case 9:
                C24750yX.A0G(recyclerView, 0);
                int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                C23064AwU c23064AwU = (C23064AwU) this.A00;
                float f = NestedScrollView.A0T;
                if (iComputeVerticalScrollOffset > 150) {
                    c23064AwU.A0A.setVisibility(8);
                    return;
                } else {
                    if (c23064AwU.A08.A00()) {
                        return;
                    }
                    c23064AwU.A0A.setVisibility(0);
                    return;
                }
            case 12:
                C24750yX.A0G(recyclerView, 0);
                if (recyclerView.A0g() != 0) {
                    C23180AyY c23180AyY = (C23180AyY) this.A00;
                    if (c23180AyY.getItemCount() == 0 || (abstractC882949k = recyclerView.A0K) == null) {
                        return;
                    }
                    int width = recyclerView.getWidth() / 2;
                    int iA0V = abstractC882949k.A0V();
                    int i3 = Integer.MAX_VALUE;
                    int iA04 = -1;
                    for (int i4 = 0; i4 < iA0V; i4++) {
                        View viewA0g = abstractC882949k.A0g(i4);
                        if (viewA0g != null && (iAbs = Math.abs(((viewA0g.getLeft() + viewA0g.getRight()) / 2) - width)) < i3) {
                            iA04 = RecyclerView.A04(viewA0g);
                            i3 = iAbs;
                        }
                    }
                    if (iA04 == c23180AyY.A00 || iA04 < 0 || iA04 >= c23180AyY.getItemCount()) {
                        return;
                    }
                    if (c23180AyY.A00 != -1 && (recyclerView2 = c23180AyY.A01) != null) {
                        recyclerView2.performHapticFeedback(0);
                    }
                    c23180AyY.A00 = iA04;
                    Function2 function2 = c23180AyY.A04;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(iA04), AbstractC93744aC.A0g(((AbstractC56454S8e) c23180AyY).A00.A02, iA04));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                boolean z = !AbstractC22354AkF.A1Z(recyclerView);
                C30605EVv c30605EVv = (C30605EVv) this.A00;
                if (z != c30605EVv.A0B) {
                    c30605EVv.A0B = z;
                    C26998CnA c26998CnA = c30605EVv.A08;
                    if (c26998CnA != null) {
                        MessengerMePreferenceActivity messengerMePreferenceActivity = c26998CnA.A00;
                        boolean z2 = !messengerMePreferenceActivity.A04.A0B;
                        ViewGroup viewGroup = messengerMePreferenceActivity.A00;
                        if (viewGroup != null) {
                            AbstractC57732iG.A00(viewGroup, z2 ? AbstractC26532CfG.A00(MessengerMePreferenceActivity.A0B) : 0);
                        }
                    }
                    AbstractC89334Eq abstractC89334Eq = c30605EVv.A01;
                    if (abstractC89334Eq != null) {
                        abstractC89334Eq.A07(recyclerView, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                C24750yX.A0G(recyclerView, 0);
                B68 b68 = (B68) this.A00;
                B68.A08(b68, !AbstractC22354AkF.A1Z(recyclerView));
                c273418w = b68.A0F;
                break;
            case 17:
                ((TH3) this.A00).A01(i2);
                return;
        }
        C273418w.A0G(c273418w);
    }
}
