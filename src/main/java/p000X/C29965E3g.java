package p000X;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.ViewModelKt;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.common.bitmaps.BitmapExtKt;
import com.facebook.messaging.memories.model.MemoryListItemModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.modularsync.models.MessengerMessageModel;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.composer.fragment.MusicPostSelectionBottomSheetFragment;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.messaging.montage.data.creation.repository.MessengerStoryCreationRepositoryImpl;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3g */
/* loaded from: classes6.dex */
public final class C29965E3g extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1557$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29965E3g(Object obj, int i) {
        super(1);
        this.f1557$t = i;
        this.A00 = obj;
    }

    public static C29965E3g A00(Object obj, int i) {
        return new C29965E3g(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x07d0  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0839  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v79, types: [X.C6j] */
    /* JADX WARN: Type inference failed for: r1v82, types: [X.09Z] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NumberFormatException {
        BRG brg;
        ArrayList arrayListA0t;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        ?? A0y;
        HT4 ht4A0J3;
        boolean z;
        String strA0m;
        String strA0t;
        String strA0o;
        String strA0n;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        HT4 ht4A0N;
        HT4 ht4A0J6;
        HT4 ht4A0J7;
        HT4 ht4A0N2;
        boolean zOnTouchEvent;
        C2D2 c2d2;
        Bitmap bitmapA0D;
        CU1 cu1;
        C2M9 c2m9;
        String str;
        String str2;
        Function0 function0;
        Object value;
        Object value2;
        Object value3;
        C22379Akf c22379Akf;
        BTP btp;
        Object value4;
        Object value5;
        C22381Akh c22381Akh;
        Object value6;
        String str3;
        C89744Gn c89744GnA0B;
        C25707C6e c25707C6e;
        MusicPostSelectionBottomSheetFragment musicPostSelectionBottomSheetFragment;
        D9D d9d;
        switch (this.f1557$t) {
            case 0:
                C6FA c6fa = (C6FA) obj;
                C24750yX.A0G(c6fa, 0);
                C25713C6k c25713C6k = (C25713C6k) this.A00;
                c25713C6k.A05 = c6fa;
                C22388Ako.A04(c6fa, c25713C6k, 85);
                return C0Es.A00;
            case 1:
                C25710C6h.A01((C25710C6h) this.A00, AbstractC22355AkG.A0x(obj));
                return C0Es.A00;
            case 2:
                C208549vb c208549vb = (C208549vb) obj;
                C24750yX.A0G(c208549vb, 0);
                C33F c33f = (C33F) this.A00;
                zOnTouchEvent = c33f.A02.CEa(c208549vb.A00(), c33f.A01, null);
                return Boolean.valueOf(zOnTouchEvent);
            case 3:
                MemoryListItemModel memoryListItemModel = (MemoryListItemModel) obj;
                C24750yX.A0G(memoryListItemModel, 0);
                C26924Cln c26924Cln = ((C24612Bib) this.A00).A02;
                C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
                C23376B5x c23376B5x = c26924Cln.A00;
                C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(c23376B5x, c93784aGA0l);
                AbstractC22354AkF.A12(c23376B5x.requireContext(), c23061AwOA0V, 2132025519);
                c23061AwOA0V.A0J(memoryListItemModel.A05);
                c23061AwOA0V.A04();
                c23061AwOA0V.A0G(DialogInterfaceOnClickListenerC27908DCw.A00, c23376B5x.requireContext().getString(2132025518));
                AbstractC22355AkG.A17(c23061AwOA0V);
                return C0Es.A00;
            case 4:
                MemoryListItemModel memoryListItemModel2 = (MemoryListItemModel) obj;
                C24750yX.A0G(memoryListItemModel2, 0);
                C23376B5x c23376B5x2 = ((C24612Bib) this.A00).A02.A00;
                if (c23376B5x2.A00 == null) {
                    str3 = "fbUserSession";
                } else {
                    String str4 = memoryListItemModel2.A06;
                    long j = memoryListItemModel2.A00;
                    InterfaceC875145m interfaceC875145m = c23376B5x2.A01;
                    if (interfaceC875145m != null) {
                        AbstractC26442CdZ.A00(interfaceC875145m, str4, j, 5L);
                        return C0Es.A00;
                    }
                    str3 = "contentViewManager";
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 5:
                C25165BrW c25165BrW = (C25165BrW) this.A00;
                c25165BrW.A02.invoke(c25165BrW.A00);
                return C0Es.A00;
            case 6:
                MotionEvent motionEventA00 = AbstractC22355AkG.A0M(obj).A00();
                ViewPager viewPager = ((B4S) this.A00).A00;
                if (viewPager == null) {
                    return null;
                }
                zOnTouchEvent = viewPager.onTouchEvent(motionEventA00);
                return Boolean.valueOf(zOnTouchEvent);
            case 7:
                d9d = ((C24383Beu) this.A00).A02;
                d9d.A02();
                return C0Es.A00;
            case 8:
                function0 = ((C24680Bjh) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
            case 9:
                AbstractC1072652a.A01(((C24680Bjh) this.A00).A01);
                zOnTouchEvent = true;
                return Boolean.valueOf(zOnTouchEvent);
            case 10:
                function0 = ((C24681Bji) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case 11:
                C24750yX.A0G(obj, 0);
                c89744GnA0B = (C89744Gn) this.A00;
                c89744GnA0B.A00(obj);
                return C0Es.A00;
            case 12:
                AbstractC22355AkG.A1P((C2JG) this.A00, AbstractC22353AkE.A1Z(AbstractC93744aC.A0r(AbstractC22355AkG.A0P(obj).A00())));
                return C0Es.A00;
            case 13:
            case 14:
            case 24:
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 15:
                d9d = ((C24508Bgv) this.A00).A02;
                d9d.A02();
                return C0Es.A00;
            case 16:
                View view = ((D9D) this.A00).A01;
                str3 = "view";
                if (view != null) {
                    AbstractC22363AkO.A0y(view);
                    return C0Es.A00;
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 17:
                C40311pR c40311pR = (C40311pR) this.A00;
                C40311pR.A0I(c40311pR, C40311pR.A01(c40311pR).A03(c40311pR.A09));
                return C0Es.A00;
            case 18:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C40311pR c40311pR2 = (C40311pR) this.A00;
                boolean z2 = !zA1U;
                C40311pR.A01(c40311pR2).A02(c40311pR2.A09, z2);
                c40311pR2.A0x(z2);
                return C0Es.A00;
            case 19:
                musicPostSelectionBottomSheetFragment = (C09Z) this.A00;
                musicPostSelectionBottomSheetFragment.A0z();
                return C0Es.A00;
            case 20:
                ?? r1 = (C25712C6j) this.A00;
                r1.A04 = (List) obj;
                c25707C6e = r1;
                c25707C6e.A1d();
                return C0Es.A00;
            case 21:
                C25707C6e c25707C6e2 = (C25707C6e) this.A00;
                c25707C6e2.A08 = (List) obj;
                c25707C6e = c25707C6e2;
                c25707C6e.A1d();
                return C0Es.A00;
            case 22:
                C25707C6e c25707C6e3 = (C25707C6e) this.A00;
                c25707C6e3.A07 = (List) obj;
                c25707C6e = c25707C6e3;
                c25707C6e.A1d();
                return C0Es.A00;
            case 23:
                C25707C6e c25707C6e4 = (C25707C6e) this.A00;
                c25707C6e4.A00 = ((Number) obj).intValue();
                c25707C6e = c25707C6e4;
                c25707C6e.A1d();
                return C0Es.A00;
            case 25:
                AbstractC22352AkD.A1V(this.A00, obj);
                return C0Es.A00;
            case 26:
                C59252Tkv c59252Tkv = (C59252Tkv) obj;
                C24750yX.A0G(c59252Tkv, 0);
                C24750yX.A0K(c59252Tkv.A01, "null cannot be cast to non-null type com.facebook.xapp.mdcore.intf.MDCoreAddMessageDelta<com.facebook.messaging.modularsync.models.MessengerMessageModel>");
                return C0Es.A00;
            case 27:
                throw AnonymousClass001.A0R("getMessageDelta");
            case 28:
                throw AnonymousClass001.A0R("getMessageDelta");
            case 29:
                throw AnonymousClass001.A0R("getMessageDelta");
            case 30:
                AbstractC187648sH abstractC187648sH = (AbstractC187648sH) obj;
                C24750yX.A0G(abstractC187648sH, 0);
                SeF seF = (SeF) this.A00;
                if (abstractC187648sH.A0B(C18M.A00(149)).hashCode() != 2051341524) {
                    str = "MessengerUQPPNewMessageDeltaApplicatorBuilder";
                    str2 = "Failed to cast delta to SlideUQPPNewMessage";
                } else {
                    JSONObject jSONObjectOptJSONObject = abstractC187648sH.A00.optJSONObject("message");
                    AbstractC187648sH abstractC187648sH2 = null;
                    if (jSONObjectOptJSONObject != null) {
                        try {
                            abstractC187648sH2 = (AbstractC187648sH) C23380B6b.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                            AbstractC187648sH.A02 = e;
                        }
                    }
                    if (abstractC187648sH2 != null) {
                        try {
                            String strA0B = abstractC187648sH2.A0B("offline_threading_id");
                            C47R[] c47rArr = MessengerMessageModel.A06;
                            String strA0B2 = abstractC187648sH2.A0B("message_id");
                            String strA0B3 = abstractC187648sH2.A0B("thread_key");
                            String strA00 = AbstractC93724aA.A00(201);
                            String strA0B4 = abstractC187648sH2.A0B(strA00);
                            String strA0A = abstractC187648sH2.A0A("text_body");
                            if (strA0A == null) {
                                strA0A = "";
                            }
                            long j2 = Long.parseLong(abstractC187648sH2.A0B("timestamp_ms"));
                            C17700kr c17700kr = C17700kr.A00;
                            C24750yX.A0G(c17700kr, 6);
                            MessengerMessageModel messengerMessageModel = new MessengerMessageModel();
                            messengerMessageModel.A01 = strA0B2;
                            messengerMessageModel.A04 = strA0B3;
                            messengerMessageModel.A02 = strA0B4;
                            messengerMessageModel.A03 = strA0A;
                            messengerMessageModel.A00 = j2;
                            messengerMessageModel.A05 = c17700kr;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            long j3 = Long.parseLong(abstractC187648sH.A0B(AbstractC50862Ofx.A00(49)));
                            String strA0B5 = abstractC187648sH2.A0B("thread_key");
                            String strA0B6 = abstractC187648sH2.A0B("message_id");
                            String strA0B7 = abstractC187648sH2.A0B(strA00);
                            long j4 = Long.parseLong(abstractC187648sH2.A0B("timestamp_ms"));
                            BWD bwd = new BWD();
                            bwd.A00 = j3;
                            bwd.A06 = strA0B5;
                            bwd.A02 = messengerMessageModel;
                            bwd.A03 = strA0B6;
                            bwd.A05 = strA0B7;
                            bwd.A04 = strA0B;
                            bwd.A01 = j4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            TE9 te9 = seF.A00;
                            C24750yX.A0G(te9, 2);
                            C59252Tkv c59252Tkv2 = new C59252Tkv();
                            c59252Tkv2.A01 = bwd;
                            c59252Tkv2.A00 = te9;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return new C56636SMt(c59252Tkv2);
                        } catch (Exception e2) {
                            return AbstractC22358AkJ.A0q(AbstractC10760Rg.A1C("Failed to build new message delta applicator: ", e2), "MessengerUQPPNewMessageDeltaApplicatorBuilder");
                        }
                    }
                    str = "MessengerUQPPNewMessageDeltaApplicatorBuilder";
                    str2 = "MESSAGE_IS_NULL";
                }
                return AbstractC22358AkJ.A0q(str2, str);
            case 31:
                C24750yX.A0G(obj, 0);
                c89744GnA0B = ((C41681s6) this.A00).A0B(C31999ExL.class, "MontageArchiveNullStateViewComponent");
                c89744GnA0B.A00(obj);
                return C0Es.A00;
            case 32:
                MusicPostSelectionBottomSheetFragment musicPostSelectionBottomSheetFragment2 = ((C24912BnR) this.A00).A01.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                Runnable runnable = musicPostSelectionBottomSheetFragment2.A05;
                if (runnable == null) {
                    str3 = "changeMusicAction";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                runnable.run();
                musicPostSelectionBottomSheetFragment = musicPostSelectionBottomSheetFragment2;
                musicPostSelectionBottomSheetFragment.A0z();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                MusicPostSelectionBottomSheetFragment musicPostSelectionBottomSheetFragment3 = ((C24912BnR) this.A00).A01.A00;
                musicPostSelectionBottomSheetFragment3.A0z();
                function0 = musicPostSelectionBottomSheetFragment3.A06;
                if (function0 == null) {
                    C42041JuR c42041JuR = musicPostSelectionBottomSheetFragment3.A03;
                    if (c42041JuR != null) {
                        AbstractC26450Cdh.A00(musicPostSelectionBottomSheetFragment3.mFragmentManager, c42041JuR, musicPostSelectionBottomSheetFragment3.A04, musicPostSelectionBottomSheetFragment3.A07, musicPostSelectionBottomSheetFragment3.A01, musicPostSelectionBottomSheetFragment3.A00);
                    }
                    str3 = "mediaEditingController";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                function0.invoke();
                return C0Es.A00;
            case 34:
                MusicPostSelectionBottomSheetFragment musicPostSelectionBottomSheetFragment4 = ((C24912BnR) this.A00).A01.A00;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                C42041JuR c42041JuR2 = musicPostSelectionBottomSheetFragment4.A03;
                if (c42041JuR2 != null) {
                    c42041JuR2.A0d();
                    musicPostSelectionBottomSheetFragment = musicPostSelectionBottomSheetFragment4;
                    musicPostSelectionBottomSheetFragment.A0z();
                    return C0Es.A00;
                }
                str3 = "mediaEditingController";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC26204CYl abstractC26204CYl = ((C24112BaX) this.A00).A01;
                if (abstractC26204CYl instanceof C25687C4h) {
                    C0WC c0wc = ((C25687C4h) abstractC26204CYl).A02.A0L;
                    do {
                        value6 = c0wc.getValue();
                    } while (!c0wc.AH4(value6, C22379Akf.A01(null, null, null, null, (C22379Akf) value6, null, C0RG.A00, null, null, 2046, false, false)));
                }
                return C0Es.A00;
            case 36:
                JLE jle = (JLE) obj;
                C24750yX.A0G(jle, 0);
                if (jle.A00) {
                    AbstractC26204CYl abstractC26204CYl2 = ((C25120Bqn) this.A00).A00;
                    if (abstractC26204CYl2 instanceof C4g) {
                        C23104AxB c23104AxB = ((C4g) abstractC26204CYl2).A01;
                        C0WC c0wc2 = c23104AxB.A0A;
                        if (((C22381Akh) c0wc2.getValue()).A05 == C0RG.A0C) {
                            C22685Apl c22685Apl = (C22685Apl) ((C22381Akh) c0wc2.getValue()).A04;
                            BTP btp2 = c22685Apl != null ? (BTP) c22685Apl.A02 : null;
                            C0WC c0wc3 = c23104AxB.A0A;
                            do {
                                value4 = c0wc3.getValue();
                            } while (!c0wc3.AH4(value4, C22381Akh.A01(null, null, null, (C22381Akh) value4, C0RG.A00, null, null, 510, false)));
                            if (btp2 != null) {
                                do {
                                    value5 = c0wc3.getValue();
                                    c22381Akh = (C22381Akh) value5;
                                } while (!c0wc3.AH4(value5, C22381Akh.A01(null, null, C23958BSv.A00((BTR) btp2.A01, (C23958BSv) c22381Akh.A00, null, btp2.A02, 124, false), c22381Akh, null, null, null, 495, false)));
                            }
                        }
                    } else {
                        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = ((C25687C4h) abstractC26204CYl2).A02;
                        C0WC c0wc4 = magicModBackdropFragmentViewModel.A0L;
                        if (((C22379Akf) c0wc4.getValue()).A06 == C0RG.A0N) {
                            C22685Apl c22685Apl2 = ((C22379Akf) c0wc4.getValue()).A01;
                            String str5 = (c22685Apl2 == null || (btp = (BTP) c22685Apl2.A02) == null) ? null : btp.A02;
                            C0WC c0wc5 = magicModBackdropFragmentViewModel.A0L;
                            do {
                                value2 = c0wc5.getValue();
                            } while (!c0wc5.AH4(value2, C22379Akf.A01(null, null, null, null, (C22379Akf) value2, null, C0RG.A01, null, null, 2046, false, false)));
                            if (str5 != null) {
                                do {
                                    value3 = c0wc5.getValue();
                                    c22379Akf = (C22379Akf) value3;
                                } while (!c0wc5.AH4(value3, C22379Akf.A01(null, null, null, C23958BSv.A00(null, c22379Akf.A04, null, str5, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, false), c22379Akf, null, null, null, null, 2015, false, false)));
                            }
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C0WC c0wc6 = ((C24683Bjk) this.A00).A02.A02.A0L;
                do {
                    value = c0wc6.getValue();
                } while (!c0wc6.AH4(value, C22379Akf.A01(null, null, null, null, (C22379Akf) value, new BSY(null, EnumC25921CJt.A05, EnumC25901CIz.A03, AbstractC165607oQ.A1B(), false, false, false, false, false), null, null, null, 2031, false, false)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C24683Bjk c24683Bjk = (C24683Bjk) this.A00;
                if (c24683Bjk.A06) {
                    c24683Bjk.A02.A01();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C25057Bpm c25057Bpm = (C25057Bpm) this.A00;
                if (c25057Bpm.A06 || c112665Pu.A00().getActionMasked() != 0) {
                    zOnTouchEvent = false;
                    return Boolean.valueOf(zOnTouchEvent);
                }
                C25687C4h c25687C4h = c25057Bpm.A04;
                FbUserSession fbUserSession = c25057Bpm.A01;
                MotionEvent motionEventA002 = c112665Pu.A00();
                View viewA01 = c112665Pu.A01();
                C24750yX.A0G(fbUserSession, 0);
                if (!c25687C4h.A04 || ((C22379Akf) c25687C4h.A02.A0M.getValue()).A05.A02 == EnumC25901CIz.A03) {
                    MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel2 = c25687C4h.A02;
                    boolean zA1X = C18N.A1X(MagicModBackdropFragmentViewModel.A00(magicModBackdropFragmentViewModel2), 36324170510194015L);
                    Object value7 = ((C27784D4a) C273418w.A0D(magicModBackdropFragmentViewModel2.A0B)).A05.getValue();
                    if (zA1X) {
                        C2D2 c2d22 = (C2D2) value7;
                        if (c2d22 != null && c2d22.A0A()) {
                            AbstractC42681u7.A02(null, null, new C22378Ake(AbstractC22357AkI.A0C(c2d22), new PointF((motionEventA002.getX() / viewA01.getWidth()) * r7.getWidth(), (motionEventA002.getY() / viewA01.getHeight()) * r7.getHeight()), magicModBackdropFragmentViewModel2, (InterfaceC09350Kg) null, 25), ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel2), 3);
                        }
                    } else if (value7 != null && (c2d2 = (C2D2) ((C27364CtT) C273418w.A0D(magicModBackdropFragmentViewModel2.A07)).A08.getValue()) != null && (bitmapA0D = AbstractC22353AkE.A0D(c2d2)) != null) {
                        PointF pointF = new PointF(motionEventA002.getX() / viewA01.getWidth(), motionEventA002.getY() / viewA01.getHeight());
                        int i = BitmapExtKt.A00;
                        int iGreen = Color.green(bitmapA0D.getPixel(AbstractC066207a.A02((int) (pointF.x * bitmapA0D.getWidth()), 0, bitmapA0D.getWidth() - 1), AbstractC066207a.A02((int) (pointF.y * bitmapA0D.getHeight()), 0, bitmapA0D.getHeight() - 1)));
                        C0WC c0wc7 = magicModBackdropFragmentViewModel2.A0L;
                        Set set = ((C22379Akf) c0wc7.getValue()).A05.A03;
                        Integer numValueOf = Integer.valueOf(iGreen);
                        boolean zContains = set.contains(numValueOf);
                        Set set2 = ((C22379Akf) c0wc7.getValue()).A05.A03;
                        if (zContains) {
                            set2.remove(numValueOf);
                        } else {
                            set2.add(numValueOf);
                        }
                        AbstractC42681u7.A02(null, null, new C29049DmB(value7, (InterfaceC09350Kg) null, magicModBackdropFragmentViewModel2, bitmapA0D, 1), ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel2), 3);
                    }
                    KDA kda = c25687C4h.A01;
                    if (kda != null && (c2m9 = (cu1 = kda.A0O).A01) != null) {
                        C131586Hi c131586Hi = (C131586Hi) C273418w.A0D(cu1.A00);
                        String str6 = cu1.A03;
                        Integer num = C0RG.A0C;
                        c131586Hi.A02(c2m9, num, num, JEY.A00(cu1.A02), str6);
                    }
                }
                zOnTouchEvent = true;
                return Boolean.valueOf(zOnTouchEvent);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                function0 = ((C24946Bnz) this.A00).A00;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                function0 = ((C24946Bnz) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C41975Jt3 c41975Jt3 = ((C4e) this.A00).A05.A00.A09;
                C42349K4c.A07(new KCW(c41975Jt3), c41975Jt3.A00, C0RG.A0u);
                zOnTouchEvent = true;
                return Boolean.valueOf(zOnTouchEvent);
            case 44:
                ((C4e) this.A00).A05.A00.A09.A06();
                zOnTouchEvent = true;
                return Boolean.valueOf(zOnTouchEvent);
            case 45:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C42349K4c c42349K4c = ((C4e) this.A00).A05.A00.A09.A00;
                CallerContext callerContext = C42349K4c.A1j;
                KD9 kd9 = c42349K4c.A1L.A0Q;
                CanvasEditorView canvasEditorView = kd9.A0L;
                FbUserSession fbUserSession2 = kd9.A08;
                C27326Csj c27326Csj = canvasEditorView.A09;
                if (c27326Csj != null) {
                    C24750yX.A0G(fbUserSession2, 0);
                    BSN bsn = c27326Csj.A01;
                    bsn.A01 = zA1U2;
                    List listA00 = C27326Csj.A00(c27326Csj);
                    JWW jww = c27326Csj.A02;
                    if (jww != null) {
                        jww.A00((BTS) listA00.get(bsn.A00));
                    }
                    ((LithoView) c27326Csj.A04.A01()).A11(new C24944Bnx(fbUserSession2, c27326Csj.A03, listA00, C22660ApM.A00(listA00, c27326Csj, 3)));
                }
                return C0Es.A00;
            case 46:
                brg = (BRG) obj;
                C24750yX.A0G(brg, 0);
                List<BTM> list = brg.A06;
                Set set3 = (Set) this.A00;
                arrayListA0t = AnonymousClass177.A1S(list);
                for (BTM btm : list) {
                    List<BT0> list2 = (List) btm.A00;
                    ArrayList arrayListA1S = AnonymousClass177.A1S(list2);
                    for (BT0 bt0 : list2) {
                        if (set3.contains(bt0.A00)) {
                            String str7 = bt0.A00;
                            C24750yX.A0G(str7, 0);
                            bt0 = new BT0(str7, true, 4);
                        }
                        arrayListA1S.add(bt0);
                    }
                    String str8 = btm.A02;
                    String str9 = btm.A03;
                    String str10 = btm.A01;
                    C24750yX.A0G(str8, 0);
                    C18P.A1I(str9, str10);
                    arrayListA0t.add(new BTM(str8, str9, str10, arrayListA1S));
                }
                return BRG.A00(brg, arrayListA0t);
            case 47:
                HT4 ht4 = (HT4) obj;
                C24750yX.A0G(ht4, 0);
                C273418w.A0G(((MessengerStoryCreationRepositoryImpl) this.A00).A03);
                HT4 ht4A0J8 = C18N.A0J(ht4, C23639BGa.class, 1224972166, 1235891420);
                if (ht4A0J8 != null && (ht4A0N2 = AbstractC22360AkL.A0N(ht4A0J8, BGX.class, 100526016, 624942036)) != null) {
                    ht4A0J = C18N.A0J(ht4A0N2, BGW.class, 109770997, -1618283102);
                    if (ht4A0J != null) {
                        ht4A0J2 = C18N.A0J(ht4A0J, BGU.class, -2034953805, 565082559);
                        ImmutableList immutableListA0c = ht4A0J.A0c(1116370649, BGR.class, 555710280);
                        A0y = AbstractC22356AkH.A0y(immutableListA0c);
                        Iterator it = immutableListA0c.iterator();
                        while (it.hasNext()) {
                            String strA0m2 = AbstractC93734aB.A0V(it).A0m();
                            if (strA0m2 != null) {
                                A0y.add(strA0m2);
                            }
                        }
                    }
                    ht4A0J3 = C18N.A0J(ht4, C23639BGa.class, 1224972166, 1235891420);
                    if (ht4A0J3 == null) {
                        z = false;
                    } else {
                        HT4 ht4A0F = AbstractC165607oQ.A0F(ht4A0J3, BGZ.class, 1575161928);
                        String strA0v = (ht4A0F == null || (ht4A0J7 = C18N.A0J(ht4A0F, BGY.class, -374028873, -119096101)) == null) ? null : ht4A0J7.A0v(GraphQLStringDefUtil.A00(), "GraphQLAllowsMentionStoryReshareState", 1878747573);
                        if (strA0v != null && strA0v.equals("ALLOW") && (ht4A0N = AbstractC22360AkL.A0N(ht4A0J3, BGX.class, 100526016, 624942036)) != null && (ht4A0J6 = C18N.A0J(ht4A0N, BGW.class, 109770997, -1618283102)) != null) {
                            ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J6, BGV.class, -913391059, -1293173653);
                            if (!(immutableListA0x instanceof Collection) || !immutableListA0x.isEmpty()) {
                                Iterator it2 = immutableListA0x.iterator();
                                while (it2.hasNext()) {
                                    if (C24750yX.areEqual(((TreeJNI) it2.next()).getTypeName(), ECE.A00(386))) {
                                        z = false;
                                    }
                                }
                            }
                            z = true;
                        }
                    }
                    strA0m = (ht4A0J2 != null || (ht4A0J5 = C18N.A0J(ht4A0J2, BGS.class, -1378203158, -1063719477)) == null) ? null : ht4A0J5.A0m();
                    if (strA0m == null) {
                        strA0m = "";
                    }
                    if (A0y == 0) {
                        A0y = C17700kr.A00;
                    }
                    if (ht4A0J2 != null || (strA0t = ht4A0J2.A0t(-1155188896)) == null) {
                        strA0t = "";
                    }
                    if (ht4A0J != null || (strA0o = ht4A0J.A0o()) == null) {
                        strA0o = "";
                    }
                    if (ht4A0J2 != null || (ht4A0J4 = C18N.A0J(ht4A0J2, BGT.class, -459057630, 729963308)) == null || (strA0n = ht4A0J4.A0n()) == null) {
                        strA0n = "";
                    }
                    return new C23959BSw(ht4A0J != null ? (C23659BGu) AbstractC165607oQ.A0H(ht4A0J, C23659BGu.class, -384758334, 480198697) : null, strA0m, strA0t, strA0o, strA0n, (List) A0y, z);
                }
                ht4A0J = null;
                ht4A0J2 = null;
                A0y = 0;
                ht4A0J3 = C18N.A0J(ht4, C23639BGa.class, 1224972166, 1235891420);
                if (ht4A0J3 == null) {
                }
                if (ht4A0J2 != null) {
                }
                if (strA0m == null) {
                }
                if (A0y == 0) {
                }
                if (ht4A0J2 != null) {
                    strA0t = "";
                }
                if (ht4A0J != null) {
                    strA0o = "";
                }
                if (ht4A0J2 != null) {
                    strA0n = "";
                }
                return new C23959BSw(ht4A0J != null ? (C23659BGu) AbstractC165607oQ.A0H(ht4A0J, C23659BGu.class, -384758334, 480198697) : null, strA0m, strA0t, strA0o, strA0n, (List) A0y, z);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                brg = (BRG) obj;
                C24750yX.A0G(brg, 0);
                List list3 = brg.A06;
                C23954BSr c23954BSr = (C23954BSr) this.A00;
                arrayListA0t = AnonymousClass001.A0t();
                for (Object obj2 : list3) {
                    AbstractC22358AkJ.A1V(((BTM) obj2).A02, ((FbUserSessionImpl) ((FbUserSession) c23954BSr.A04)).A00, obj2, arrayListA0t);
                }
                return BRG.A00(brg, arrayListA0t);
            case 49:
                C31962EwS c31962EwS = (C31962EwS) this.A00;
                String strA0t2 = c31962EwS.A00.A0t(-1562235024);
                if (strA0t2 != null) {
                    C27501CwE c27501CwE = c31962EwS.A01;
                    Intent intentA04 = ((C122035or) C272118f.A01(98402)).A04(ThreadKey.A07(Long.parseLong(strA0t2)));
                    C070909i c070909iA0M = C18O.A0M();
                    MontageViewerFragment montageViewerFragment = c27501CwE.A01;
                    AbstractC22353AkE.A18(intentA04, montageViewerFragment, c070909iA0M);
                    MontageViewerFragment.A0g(montageViewerFragment, true);
                }
                return C0Es.A00;
        }
    }
}
