package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.emoji.composerwithtext.EmojiPickerBottomSheet;
import com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapViewerOverflowMenuFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.orca.R;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.TextInputTouchedEvent;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Apq */
/* loaded from: classes6.dex */
public final class C22690Apq extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1003$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22690Apq(Object obj, int i) {
        super(1);
        this.f1003$t = i;
        this.A00 = obj;
    }

    public static C49332Fj A00(Object obj, int i) {
        return new C49332Fj(new C22690Apq(obj, i));
    }

    public static C22690Apq A01(Object obj, int i) {
        return new C22690Apq(obj, i);
    }

    private final void A02(C170877yM c170877yM) throws NumberFormatException {
        Function0 function0;
        View viewFindViewById;
        C24750yX.A0G(c170877yM, 0);
        ComposerEvent composerEventA01 = c170877yM.A01();
        CW0 cw0 = (CW0) this.A00;
        AbstractC167517se.A02(cw0.A07, composerEventA01);
        if (composerEventA01 instanceof C74n) {
            C27844D9j c27844D9j = cw0.A06;
            String str = cw0.A08;
            long j = Long.parseLong(str);
            C24750yX.A0G(str, 3);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C27844D9j.A01(EnumC26020CNu.REPLY_BUTTON, CNa.QUICKSNAP_VIEWER, EnumC26021CNv.QUICKSNAP_REPLY_BAR, EnumC26015CNp.BUTTON, c27844D9j, j);
            MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = cw0.A05.A00;
            C93834aM c93834aM = (C93834aM) AbstractC165617oR.A0l(msgrQuicksnapViewerFragment, 67082);
            View view = msgrQuicksnapViewerFragment.mView;
            if ((view != null && (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b14b7)) != null) || (viewFindViewById = msgrQuicksnapViewerFragment.mView) != null) {
                c93834aM.A02(viewFindViewById, null, AbstractC165627oS.A0o(msgrQuicksnapViewerFragment.A0D), AbstractC22354AkF.A0x(msgrQuicksnapViewerFragment, 2132031353), -1);
            }
        }
        if (!(composerEventA01 instanceof TextInputTouchedEvent) || (function0 = cw0.A09) == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0452  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NumberFormatException {
        C49412Fr c49412FrA0g;
        Object[] objArrA1a;
        int i;
        Context contextA08;
        String str;
        C48c c48cA0A;
        C62112rg c62112rgA0A;
        Function0 function0;
        C25060Bpp c25060Bpp;
        Function1 function1;
        Object objValueOf;
        C27484Cvt c27484CvtA0P;
        Object obj2;
        C0WF c0wf;
        ECS ecs;
        switch (this.f1003$t) {
            case 0:
                C24630Bit c24630Bit = (C24630Bit) this.A00;
                function1 = c24630Bit.A03;
                objValueOf = c24630Bit.A01;
                function1.invoke(objValueOf);
                return C0Es.A00;
            case 1:
                c27484CvtA0P = AbstractC22355AkG.A0P(obj);
                function1 = ((C24530BhH) this.A00).A04;
                objValueOf = c27484CvtA0P.A00();
                function1.invoke(objValueOf);
                return C0Es.A00;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null) {
                    return C17700kr.A00;
                }
                C066307b c066307bA14 = AbstractC22359AkK.A14(ecs);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = c066307bA14.iterator();
                while (it.hasNext()) {
                    String strA16 = AbstractC93734aB.A16(ecs, AbstractC22352AkD.A03(it), 0);
                    if (strA16 != null) {
                        arrayListA0t.add(strA16);
                    }
                }
                return arrayListA0t;
            case 3:
                function0 = ((C25024BpF) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 4:
                C25108Bqb c25108Bqb = (C25108Bqb) this.A00;
                int i2 = C25108Bqb.A0A;
                function0 = c25108Bqb.A07;
                function0.invoke();
                return C0Es.A00;
            case 5:
            case 6:
                ((C25164BrV) this.A00).A01.CU7();
                return C0Es.A00;
            case 7:
            case 12:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 8:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                C27311CsR c27311CsR = ((C25008Boz) this.A00).A02;
                Ls1.A05(c4b5A0F.A00(), c27311CsR.A01, c27311CsR.A03, c27311CsR.A04);
                return C0Es.A00;
            case 9:
            case 11:
            case 14:
            case 15:
            default:
                C25133Br0 c25133Br0 = (C25133Br0) this.A00;
                long j = C25133Br0.A0D;
                return c25133Br0.A05.A0C.getValue();
            case 10:
                C25133Br0 c25133Br02 = (C25133Br0) this.A00;
                long j2 = C25133Br0.A0D;
                c0wf = c25133Br02.A05.A0B;
                return c0wf.getValue();
            case 13:
                C25133Br0 c25133Br03 = (C25133Br0) this.A00;
                long j3 = C25133Br0.A0D;
                c0wf = c25133Br03.A05.A0A;
                return c0wf.getValue();
            case 16:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                objArrA1a = AbstractC22352AkD.A1a();
                i = 21;
                obj2 = this.A00;
                c49412FrA0g.A02(C22595AoE.A00(obj2, i), objArrA1a);
                return C0Es.A00;
            case 17:
                function0 = ((C24631Biu) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case 18:
                C2KK c2kk = (C2KK) obj;
                C24750yX.A0G(c2kk, 0);
                float f = c2kk.A01;
                TNG tng = (TNG) this.A00;
                if (f >= 70.0f) {
                    tng.A01();
                } else {
                    tng.A02();
                }
                return C0Es.A00;
            case 19:
                C24750yX.A0G(obj, 0);
                C24845BmM c24845BmM = (C24845BmM) this.A00;
                c24845BmM.A0D.invoke(c24845BmM.A06.A04, obj);
                return C0Es.A00;
            case 20:
                function0 = ((C24408BfJ) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 21:
                A02((C170877yM) obj);
                return C0Es.A00;
            case 22:
                return this.A00;
            case 23:
                C27542Cx3 c27542Cx3 = ((C24411BfM) this.A00).A02;
                if (c27542Cx3 != null) {
                    c27542Cx3.A00();
                }
                return C0Es.A00;
            case 24:
                CHG chg = MigBottomSheetDialogFragment.A00;
                MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) this.A00;
                C0X0 c0x0A0C = AbstractC22355AkG.A0C(msgrQuicksnapViewerFragment);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(msgrQuicksnapViewerFragment.A0E);
                C26983Cml c26983Cml = msgrQuicksnapViewerFragment.A0N;
                C24750yX.A0G(migColorSchemeA0o, 1);
                if (c0x0A0C.A0a("MsgrQuicksnapViewerOverflowMenuFragment") == null) {
                    MsgrQuicksnapViewerOverflowMenuFragment msgrQuicksnapViewerOverflowMenuFragment = new MsgrQuicksnapViewerOverflowMenuFragment();
                    msgrQuicksnapViewerOverflowMenuFragment.overrideColorScheme = migColorSchemeA0o;
                    msgrQuicksnapViewerOverflowMenuFragment.A00 = c26983Cml;
                    msgrQuicksnapViewerOverflowMenuFragment.A0x(c0x0A0C, "MsgrQuicksnapViewerOverflowMenuFragment");
                }
                return C0Es.A00;
            case 25:
                c27484CvtA0P = AbstractC22355AkG.A0P(obj);
                function1 = ((C24632Biv) this.A00).A05;
                objValueOf = c27484CvtA0P.A00();
                function1.invoke(objValueOf);
                return C0Es.A00;
            case 26:
                ((C2JG) this.A00).A04(obj);
                return C0Es.A00;
            case 27:
                c27484CvtA0P = AbstractC22355AkG.A0P(obj);
                function1 = ((C24535BhM) this.A00).A04;
                objValueOf = c27484CvtA0P.A00();
                function1.invoke(objValueOf);
                return C0Es.A00;
            case 28:
                C123565ri c123565ri = (C123565ri) obj;
                C24750yX.A0G(c123565ri, 0);
                function1 = ((C24535BhM) this.A00).A03;
                objValueOf = Boolean.valueOf(c123565ri.A01);
                function1.invoke(objValueOf);
                return C0Es.A00;
            case 29:
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C29295DqK c29295DqK = C29295DqK.A00;
                Bundle bundleA0C = AbstractC22356AkH.A0C(c29295DqK, 1);
                bundleA0C.putString("selected_emoji", null);
                EmojiPickerBottomSheet emojiPickerBottomSheet = new EmojiPickerBottomSheet();
                emojiPickerBottomSheet.setArguments(bundleA0C);
                emojiPickerBottomSheet.A01 = c29295DqK;
                Fragment fragment = (Fragment) this.A00;
                emojiPickerBottomSheet.A00 = new DMC(emojiPickerBottomSheet, fragment, 1);
                emojiPickerBottomSheet.A0x(fragment.getChildFragmentManager(), "magic_words_emoji_picker_fragment_tag");
                return C0Es.A00;
            case 30:
                Fragment fragment2 = (Fragment) this.A00;
                AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new C22411AlB(fragment2, null, 4), AbstractC22355AkG.A0D(fragment2), 2);
                return C0Es.A00;
            case 31:
                function0 = ((C24269Bd4) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 32:
                function0 = ((C195839Le) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c25060Bpp = (C25060Bpp) this.A00;
                long j4 = C25060Bpp.A07;
                function1 = c25060Bpp.A06;
                objValueOf = c25060Bpp.A03;
                function1.invoke(objValueOf);
                return C0Es.A00;
            case 34:
                c25060Bpp = (C25060Bpp) this.A00;
                long j5 = C25060Bpp.A07;
                function1 = c25060Bpp.A05;
                objValueOf = c25060Bpp.A03;
                function1.invoke(objValueOf);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                function0 = ((C24635Biy) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 36:
                C6FA c6fa = (C6FA) obj;
                C24750yX.A0G(c6fa, 0);
                C124915uM c124915uM = (C124915uM) this.A00;
                c124915uM.A04 = c6fa;
                C22388Ako.A04(c6fa, c124915uM, 116);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C25094BqN c25094BqN = (C25094BqN) this.A00;
                long j6 = C25094BqN.A0B;
                C124925uN c124925uN = c25094BqN.A05;
                String str2 = c25094BqN.A07.BD2().A02;
                int i3 = c25094BqN.A01;
                AbstractC29061Hl.A06(c124925uN.A00, 67461);
                if (C18N.A1X(C1CO.A03(), 72341792024567503L)) {
                    str2 = null;
                }
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "messenger_reels_recap_impression_event");
                if (c62112rgA0A2.isSampled()) {
                    c62112rgA0A2.A0B();
                    C23312B1s c23312B1s = new C23312B1s();
                    AbstractC22360AkL.A14(C2KN.A0R, c23312B1s);
                    c62112rgA0A2.A7h(c23312B1s, "surface");
                    C23313B1t c23313B1t = new C23313B1t();
                    AbstractC22352AkD.A1A(C2KS.A0p, c23313B1t);
                    C18O.A10(new C23315B1v(), c23313B1t, str2 != null ? C18O.A0c(str2) : null);
                    C23314B1u c23314B1u = new C23314B1u();
                    AbstractC22359AkK.A1F(c23314B1u, i3);
                    AbstractC22360AkL.A15(c23313B1t, c23314B1u, c62112rgA0A2, "ranking");
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C25025BpG c25025BpG = (C25025BpG) this.A00;
                C124935uO c124935uO = (C124935uO) AbstractC29061Hl.A06(c25025BpG.A00, 82738);
                if (C18N.A1X(AbstractC165617oR.A0Q(c124935uO.A03), 72341792024305356L)) {
                    if (C124935uO.A00(c124935uO) != 0) {
                        String str3 = ((FbUserSessionImpl) c124935uO.A00).A00;
                        c48cA0A = C273418w.A0A(c124935uO.A02);
                        c48cA0A.CkB(C28061Ce.A01.A03(C124935uO.A04, str3), 0L);
                    }
                    int size = c25025BpG.A05.size();
                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_reels_recap_impression_event");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A0B();
                        C23312B1s c23312B1s2 = new C23312B1s();
                        AbstractC22360AkL.A14(C2KN.A0R, c23312B1s2);
                        c62112rgA0A.A7h(c23312B1s2, "surface");
                        C23313B1t c23313B1t2 = new C23313B1t();
                        AbstractC22352AkD.A1A(C2KS.A0q, c23313B1t2);
                        c23313B1t2.A06("num_items", C18N.A0l(size));
                        c62112rgA0A.A7h(c23313B1t2, "target");
                        c62112rgA0A.Beo();
                    }
                    return C0Es.A00;
                }
                long jA00 = C273418w.A00(c124935uO.A01);
                String str4 = ((FbUserSessionImpl) c124935uO.A00).A00;
                c48cA0A = C273418w.A0A(c124935uO.A02);
                c48cA0A.CkB(C28061Ce.A01.A03(C124935uO.A04, str4), jA00);
                c48cA0A.commit();
                int size2 = c25025BpG.A05.size();
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_reels_recap_impression_event");
                if (c62112rgA0A.isSampled()) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                contextA08 = AbstractC22355AkG.A08(this.A00);
                str = "Close clicked";
                AbstractC165607oQ.A1G(contextA08, str, 0);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C112665Pu c112665PuA0M = AbstractC22355AkG.A0M(obj);
                return Boolean.valueOf(((DFQ) this.A00).onTouch(c112665PuA0M.A01(), c112665PuA0M.A00()));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC22352AkD.A1U(this.A00, obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C24750yX.A0G(obj, 0);
                ((EAZ) this.A00).AG2().A00(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                contextA08 = ((C28192DPq) this.A00).A00;
                str = "Like Clicked";
                AbstractC165607oQ.A1G(contextA08, str, 0);
                return C0Es.A00;
            case 44:
                C28194DPs c28194DPs = (C28194DPs) this.A00;
                C26995Cmx c26995Cmx = c28194DPs.A02;
                Context context = c28194DPs.A00;
                C23923BRa c23923BRa = c28194DPs.A01;
                C24750yX.A0I(context, c23923BRa);
                C24750yX.A0G(c26995Cmx.A00.A04.getValue(), 0);
                GDE gde = (GDE) C28231Dh.A01(context, 99999);
                C5VS c5vsA00 = C5VS.A00();
                c5vsA00.A07(C5VO.A0I);
                C9HK c9hk = c23923BRa.A02;
                String str5 = c9hk.A05;
                if (str5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c5vsA00.A0G = AbstractC93734aB.A0F(str5);
                String str6 = c9hk.A04;
                if (str6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c5vsA00.A0F = C0C4.A04(str6);
                c5vsA00.A08 = c9hk.A01;
                c5vsA00.A0U = new MediaUploadResult(c23923BRa.A03);
                gde.A03(context, NavigationTrigger.A00(C51R.A3z, C52N.A00(C0RG.A0g)), AbstractC93734aB.A0p(c5vsA00), false);
                return C0Es.A00;
            case 45:
                contextA08 = ((C28193DPr) this.A00).A00;
                str = "Three Dot Clicked";
                AbstractC165607oQ.A1G(contextA08, str, 0);
                return C0Es.A00;
            case 46:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C25277Bte c25277Bte = (C25277Bte) this.A00;
                objArrA1a = new Object[]{c25277Bte.A03.A03()};
                i = 29;
                obj2 = c25277Bte;
                c49412FrA0g.A02(C22595AoE.A00(obj2, i), objArrA1a);
                return C0Es.A00;
            case 47:
                C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
                E5B e5b = new C072509z() { // from class: X.E5B
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj3) {
                        return Boolean.valueOf(((C189438w9) obj3).A00());
                    }
                };
                C22595AoE c22595AoEA00 = C22595AoE.A00(this.A00, 30);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 22036730);
                try {
                    C28343DVm c28343DVm = new C28343DVm(c22595AoEA00, 1);
                    List list = (List) AbstractC165637oT.A0u(C189438w9.class, c189608wUA0T.A03);
                    C07260Aa.A04(e5b, 1);
                    list.add(e5b);
                    C06A c06a = c189608wUA0T.A05;
                    C07260Aa.A04(e5b, 1);
                    c06a.put(e5b, c28343DVm);
                    C02M.A00(979051772);
                    return C0Es.A00;
                } catch (Throwable th) {
                    C02M.A00(1092926585);
                    throw th;
                }
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C8GI c8gi = (C8GI) this.A00;
                C8KV c8kvA06 = C8GI.A06(c8gi);
                if (zA1U) {
                    boolean z = C8R2.A0B(AbstractC165637oT.A0i(((AbstractC191338zW) c8gi).A00));
                    c8kvA06.A0P = z;
                    c8gi.A0a(new C8KW(c8kvA06));
                }
                return C0Es.A00;
            case 49:
                return AbstractC50172Iv.A03(AnonymousClass001.A01(obj) / 2.0f, 0, AbstractC165627oS.A0o(((C189968xA) this.A00).A05).B7N());
        }
    }
}
