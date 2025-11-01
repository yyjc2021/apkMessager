package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.gallery.CircularCanvasCropOverlayView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.gallery.ImageOverlayCropView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.profile.UgcBotCreationProfileBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.voice.VoicePreviewPlayer;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.crop.CanvasOverlayCropOverlayView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.resources.p103ui.FbTextView;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.aistudio.immersivethread.view.NetworkImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dm0 */
/* loaded from: classes6.dex */
public final class C29038Dm0 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1458$t;
    public int A00;
    public Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29038Dm0(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1458$t = i;
        this.A02 = obj;
    }

    public static void A00(Object obj, Object obj2, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C29038Dm0(obj, obj2, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        Object obj3;
        Object obj4;
        int i2;
        Object obj5;
        Object obj6;
        int i3;
        switch (this.f1458$t) {
            case 0:
                obj2 = this.A02;
                i = 0;
                C29038Dm0 c29038Dm0 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm0.A01 = obj;
                return c29038Dm0;
            case 1:
                obj2 = this.A02;
                i = 1;
                C29038Dm0 c29038Dm02 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm02.A01 = obj;
                return c29038Dm02;
            case 2:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 2;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 3:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 3;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 4:
                obj2 = this.A02;
                i = 4;
                C29038Dm0 c29038Dm022 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm022.A01 = obj;
                return c29038Dm022;
            case 5:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 5;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 6:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 6;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 7:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 7;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 8:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 8;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 9:
                obj2 = this.A02;
                i = 9;
                C29038Dm0 c29038Dm0222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm0222.A01 = obj;
                return c29038Dm0222;
            case 10:
                obj2 = this.A02;
                i = 10;
                C29038Dm0 c29038Dm02222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm02222.A01 = obj;
                return c29038Dm02222;
            case 11:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 11;
                return new C29038Dm0(obj3, obj4, interfaceC09350Kg, i2);
            case 12:
                obj2 = this.A02;
                i = 12;
                C29038Dm0 c29038Dm022222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm022222.A01 = obj;
                return c29038Dm022222;
            case 13:
                obj2 = this.A02;
                i = 13;
                C29038Dm0 c29038Dm0222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm0222222.A01 = obj;
                return c29038Dm0222222;
            case 14:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 14;
                return new C29038Dm0(obj3, obj4, interfaceC09350Kg, i2);
            case 15:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 15;
                return new C29038Dm0(obj3, obj4, interfaceC09350Kg, i2);
            case 16:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 16;
                return new C29038Dm0(obj3, obj4, interfaceC09350Kg, i2);
            case 17:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 17;
                return new C29038Dm0(obj3, obj4, interfaceC09350Kg, i2);
            case 18:
                obj2 = this.A02;
                i = 18;
                C29038Dm0 c29038Dm02222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm02222222.A01 = obj;
                return c29038Dm02222222;
            case 19:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 19;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 20:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 20;
                return new C29038Dm0(obj3, obj4, interfaceC09350Kg, i2);
            case 21:
                obj2 = this.A02;
                i = 21;
                C29038Dm0 c29038Dm022222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm022222222.A01 = obj;
                return c29038Dm022222222;
            case 22:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 22;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 23:
                obj2 = this.A02;
                i = 23;
                C29038Dm0 c29038Dm0222222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm0222222222.A01 = obj;
                return c29038Dm0222222222;
            case 24:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 24;
                return new C29038Dm0(obj3, obj4, interfaceC09350Kg, i2);
            case 25:
                obj2 = this.A02;
                i = 25;
                C29038Dm0 c29038Dm02222222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm02222222222.A01 = obj;
                return c29038Dm02222222222;
            case 26:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 26;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 27:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 27;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 28:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 28;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 29:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 29;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 30:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 30;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 31:
                obj2 = this.A02;
                i = 31;
                C29038Dm0 c29038Dm022222222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm022222222222.A01 = obj;
                return c29038Dm022222222222;
            case 32:
                obj2 = this.A02;
                i = 32;
                C29038Dm0 c29038Dm0222222222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm0222222222222.A01 = obj;
                return c29038Dm0222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj2 = this.A02;
                i = 33;
                C29038Dm0 c29038Dm02222222222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm02222222222222.A01 = obj;
                return c29038Dm02222222222222;
            case 34:
                obj2 = this.A02;
                i = 34;
                C29038Dm0 c29038Dm022222222222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm022222222222222.A01 = obj;
                return c29038Dm022222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 35;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 36:
                obj2 = this.A02;
                i = 36;
                C29038Dm0 c29038Dm0222222222222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm0222222222222222.A01 = obj;
                return c29038Dm0222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A02;
                i = 37;
                C29038Dm0 c29038Dm02222222222222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm02222222222222222.A01 = obj;
                return c29038Dm02222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A02;
                i = 38;
                C29038Dm0 c29038Dm022222222222222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm022222222222222222.A01 = obj;
                return c29038Dm022222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 39;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj2 = this.A02;
                i = 40;
                C29038Dm0 c29038Dm0222222222222222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm0222222222222222222.A01 = obj;
                return c29038Dm0222222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 41;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj2 = this.A02;
                i = 42;
                C29038Dm0 c29038Dm02222222222222222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm02222222222222222222.A01 = obj;
                return c29038Dm02222222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 43;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 44:
                obj2 = this.A02;
                i = 44;
                C29038Dm0 c29038Dm022222222222222222222 = new C29038Dm0(obj2, interfaceC09350Kg, i);
                c29038Dm022222222222222222222.A01 = obj;
                return c29038Dm022222222222222222222;
            case 45:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 45;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 46:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 46;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case 47:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 47;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 48;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
            default:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 49;
                return new C29038Dm0(obj6, obj5, interfaceC09350Kg, i3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29038Dm0) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1121:0x0fa4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:765:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:774:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x0400 A[PHI: r3
      0x0400: PHI (r3v54 boolean) = (r3v51 boolean), (r3v55 boolean) binds: [B:775:0x03fe, B:773:0x03fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:781:0x0432 A[PHI: r3
      0x0432: PHI (r3v52 boolean) = (r3v51 boolean), (r3v54 boolean), (r3v54 boolean) binds: [B:775:0x03fe, B:777:0x0402, B:779:0x0406] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:937:0x08d5  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        Object objRepeatOnLifecycle;
        int i;
        InterfaceC17500kW interfaceC17500kWA01;
        Object obj2;
        InterfaceC09350Kg interfaceC09350Kg;
        int i2;
        int i3;
        Fragment fragment;
        Lifecycle.State state;
        Object obj3;
        InterfaceC09350Kg interfaceC09350Kg2;
        int i4;
        Function2 c29038Dm0;
        Object value;
        E6D e6d;
        InterfaceC21908AcS interfaceC21908AcS;
        String str;
        boolean z;
        boolean z2;
        int i5;
        boolean z3;
        boolean z4;
        String str2;
        boolean z5;
        boolean z6;
        C81093pf c81093pf;
        String str3;
        int i6;
        C81093pf c81093pf2;
        Integer num;
        Object value2;
        E6D e6d2;
        List listA01;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        String str4;
        boolean z11;
        boolean z12;
        C81093pf c81093pf3;
        Integer num2;
        ThreadKey threadKey;
        Object value3;
        List listA012;
        int i7;
        BRU bru;
        InterfaceC21908AcS interfaceC21908AcS2;
        String str5;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        String str6;
        boolean z17;
        boolean z18;
        ThreadKey threadKey2;
        Object value4;
        List list;
        BRU bru2;
        InterfaceC21908AcS interfaceC21908AcS3;
        String str7;
        boolean z19;
        boolean z20;
        int i8;
        boolean z21;
        boolean z22;
        String str8;
        boolean z23;
        boolean z24;
        Object value5;
        E6D e6d3;
        List listA013;
        boolean z25;
        boolean z26;
        int i9;
        boolean z27;
        boolean z28;
        String str9;
        boolean z29;
        boolean z30;
        Object value6;
        E6D e6d4;
        InterfaceC21908AcS interfaceC21908AcS4;
        String str10;
        boolean z31;
        boolean z32;
        int i10;
        boolean z33;
        boolean z34;
        String str11;
        boolean z35;
        boolean z36;
        C22454Alu c22454Alu;
        C0D c0d;
        int i11;
        Integer num3;
        Function2 c22938AuA;
        C75 c75;
        Object value7;
        int i12;
        String str12;
        EZI eziA02;
        Object obj4;
        C0WC c0wc;
        Object value8;
        C22456Alw c22456AlwA00;
        BTM btm;
        BTM btm2;
        Object value9;
        BSa bSa;
        String str13;
        String str14;
        String str15;
        String str16;
        boolean z37;
        String str17;
        Object value10;
        BSa bSa2;
        Object value11;
        C23960BSx c23960BSx;
        BSQ bsq;
        List list2;
        List list3;
        Object value12;
        BSa bSa3;
        LithoView lithoView;
        C24717BkI c24717BkI;
        boolean z38;
        C194979Hm c194979Hm;
        C0WC c0wc2;
        EnumC25884CIe enumC25884CIe;
        Long l;
        EnumC25989CMj enumC25989CMj;
        Uri uriA04;
        Uri uriA042;
        C22456Alw c22456Alw;
        Integer num4;
        Object objA02 = obj;
        switch (this.f1458$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                if (this.A01 instanceof C23890BPr) {
                    B5S b5s = (B5S) this.A02;
                    B5S.A01(b5s, AbstractC22362AkN.A0z(b5s), AbstractC93744aC.A0k(AbstractC93744aC.A05(b5s), 2132022295));
                }
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(objA02);
                    c22454Alu = (C22454Alu) this.A01;
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c22454Alu = (C22454Alu) this.A01;
                    C0AX.A01(objA02);
                }
                while (c22454Alu.A08) {
                    AbstractC22360AkL.A1G(((B5J) this.A02).A06);
                    this.A01 = c22454Alu;
                    this.A00 = 1;
                    if (AbstractC22357AkI.A0l(this) == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                B5Q b5q = (B5Q) this.A02;
                interfaceC17500kWA01 = AbstractC22353AkE.A0Z(b5q.A08).A0b;
                c29038Dm0 = C22389Akp.A06(b5q, this.A01, null, 46);
                this.A00 = 1;
                objRepeatOnLifecycle = C0B1.A00(this, c29038Dm0, interfaceC17500kWA01);
                if (objRepeatOnLifecycle == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                i3 = 1;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                fragment = (Fragment) this.A02;
                state = Lifecycle.State.CREATED;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 2;
                c22938AuA = new C29038Dm0(obj3, fragment, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22938AuA, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 4:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                E66 e66 = (E66) this.A01;
                if (e66 != null) {
                    B5Q b5q2 = (B5Q) this.A02;
                    if (e66 instanceof BUo) {
                        AbstractC22356AkH.A1H(b5q2);
                        BUo bUo = (BUo) e66;
                        if (bUo != null) {
                            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(b5q2.A01);
                            Context contextRequireContext = b5q2.requireContext();
                            C0K4 c0k4 = b5q2.A07;
                            C27847D9o c27847D9o = new C27847D9o(contextRequireContext, AbstractC22352AkD.A09(b5q2), AbstractC165607oQ.A0C(c0k4), interfaceC875145mA00);
                            String str18 = C1CL.A02(AbstractC165607oQ.A0C(c0k4)).mUserId;
                            if (str18 != null) {
                                Activity activityA1Q = b5q2.A1Q();
                                if (activityA1Q != null) {
                                    activityA1Q.finish();
                                }
                                C27847D9o.A02(c27847D9o, ThreadKey.A0K(Long.parseLong(bUo.A00), Long.parseLong(str18)));
                                DA3 da3A0X = AbstractC22358AkJ.A0X(b5q2.A05);
                                C0K4 c0k42 = b5q2.A08;
                                da3A0X.A05(AiBotCreationViewModel.A01(c0k42), AiBotCreationViewModel.A08(c0k42), AiBotCreationViewModel.A06(c0k42), AiBotCreationViewModel.A07(c0k42));
                            }
                        }
                        num4 = C0RG.A00;
                    } else if (e66.equals(C28052DJx.A00)) {
                        String strA0t = C18N.A0t(b5q2.requireContext(), 2132018363);
                        C34820Gfu c34820GfuA0D = b5q2.A00;
                        if (c34820GfuA0D == null) {
                            c34820GfuA0D = AbstractC22363AkO.A0D(b5q2, strA0t);
                            b5q2.A00 = c34820GfuA0D;
                        }
                        c34820GfuA0D.ABM();
                    } else {
                        if (!(e66 instanceof BUp)) {
                            throw C18N.A16();
                        }
                        B5Q.A01(b5q2, AbstractC22362AkN.A0z(b5q2), ((BUp) e66).A00);
                        AbstractC22356AkH.A1H(b5q2);
                        num4 = C0RG.A01;
                    }
                    C24750yX.A0G(num4, 0);
                    AbstractC26261CaW.A00(num4, 400898017);
                }
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                B5Q b5q3 = (B5Q) this.A02;
                interfaceC17500kWA01 = AbstractC22353AkE.A0Z(b5q3.A08).A0a;
                c29038Dm0 = C22389Akp.A06(b5q3, this.A01, null, 47);
                this.A00 = 1;
                objRepeatOnLifecycle = C0B1.A00(this, c29038Dm0, interfaceC17500kWA01);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                i3 = 1;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                fragment = (Fragment) this.A02;
                state = Lifecycle.State.STARTED;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 5;
                c22938AuA = new C29038Dm0(obj3, fragment, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22938AuA, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 7:
                c0ay = C0AY.A02;
                int i18 = this.A00;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                B5Q b5q4 = (B5Q) this.A02;
                interfaceC17500kWA01 = AbstractC22353AkE.A0Z(b5q4.A08).A0S;
                c29038Dm0 = C22389Akp.A06(b5q4, this.A01, null, 48);
                this.A00 = 1;
                objRepeatOnLifecycle = C0B1.A00(this, c29038Dm0, interfaceC17500kWA01);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 8:
                c0ay = C0AY.A02;
                int i19 = this.A00;
                i3 = 1;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                fragment = (Fragment) this.A02;
                state = Lifecycle.State.STARTED;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 7;
                c22938AuA = new C29038Dm0(obj3, fragment, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22938AuA, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 9:
                C0AY c0ay2 = C0AY.A02;
                int i20 = this.A00;
                if (i20 == 0) {
                    C0AX.A01(objA02);
                    c22456Alw = (C22456Alw) this.A01;
                } else {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c22456Alw = (C22456Alw) this.A01;
                    C0AX.A01(objA02);
                }
                do {
                    if (c22456Alw != null && !c22456Alw.A0T) {
                        return C0Es.A00;
                    }
                    AbstractC22360AkL.A1G(((B5Q) this.A02).A06);
                    this.A01 = c22456Alw;
                    this.A00 = 1;
                } while (AbstractC22357AkI.A0l(this) != c0ay2);
                return c0ay2;
            case 10:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                BSd bSd = (BSd) this.A01;
                String str19 = bSd.A06;
                if (str19 == null || (uriA04 = C0C4.A04(str19)) == null) {
                    uriA04 = Uri.EMPTY;
                }
                String str20 = bSd.A04;
                if (str20 == null || (uriA042 = C0C4.A04(str20)) == null) {
                    uriA042 = Uri.EMPTY;
                }
                if (C24750yX.areEqual(uriA04, Uri.EMPTY)) {
                    uriA04 = uriA042;
                }
                B5Z b5z = (B5Z) this.A02;
                C24750yX.A0F(uriA04);
                b5z.A09 = (CanvasOverlayCropOverlayView) AbstractC22352AkD.A07(b5z, R.id._name_removed__res_0x7f0b1664);
                b5z.A05 = (CircularCanvasCropOverlayView) AbstractC22352AkD.A07(b5z, R.id._name_removed__res_0x7f0b1662);
                ImageOverlayCropView imageOverlayCropView = (ImageOverlayCropView) AbstractC22352AkD.A07(b5z, R.id._name_removed__res_0x7f0b1663);
                b5z.A06 = imageOverlayCropView;
                if (imageOverlayCropView != null) {
                    imageOverlayCropView.A04 = new C26746Cit(b5z);
                }
                View viewA07 = AbstractC22352AkD.A07(b5z, R.id._name_removed__res_0x7f0b0a29);
                b5z.A03 = viewA07;
                viewA07.setOnClickListener(DFG.A00(b5z, 12));
                View viewA072 = AbstractC22352AkD.A07(b5z, R.id._name_removed__res_0x7f0b12fb);
                b5z.A04 = viewA072;
                viewA072.setOnClickListener(DFG.A00(b5z, 13));
                b5z.A0C = (FbTextView) AbstractC22352AkD.A07(b5z, R.id._name_removed__res_0x7f0b01e7);
                View viewA073 = AbstractC22352AkD.A07(b5z, R.id._name_removed__res_0x7f0b0436);
                String strA00 = AbstractC165597oP.A00(102);
                C24750yX.A0K(viewA073, strA00);
                b5z.A0A = (FbButton) viewA073;
                View viewA074 = AbstractC22352AkD.A07(b5z, R.id._name_removed__res_0x7f0b01cf);
                C24750yX.A0K(viewA074, strA00);
                b5z.A0B = (FbButton) viewA074;
                FbButton fbButton = b5z.A0A;
                if (fbButton != null) {
                    fbButton.setOnClickListener(DFI.A01(uriA04, b5z, 3));
                }
                FbButton fbButton2 = b5z.A0B;
                if (fbButton2 != null) {
                    fbButton2.setOnClickListener(DFI.A01(uriA04, b5z, 4));
                }
                ImageOverlayCropView imageOverlayCropView2 = b5z.A06;
                if (imageOverlayCropView2 != null) {
                    imageOverlayCropView2.A01(uriA04, B5Z.A0Q, C0RG.A00);
                }
                B5Z.A04(b5z, C0RG.A00);
                DA3 da3A0X2 = AbstractC22358AkJ.A0X(b5z.A0L);
                C0K4 c0k43 = b5z.A0P;
                C2ON c2onA01 = AiBotCreationViewModel.A01(c0k43);
                String strA08 = AiBotCreationViewModel.A08(c0k43);
                String strA07 = AiBotCreationViewModel.A07(c0k43);
                C24750yX.A0G(strA07, 2);
                C62112rg c62112rgA02 = DA3.A02(da3A0X2);
                if (c62112rgA02.isSampled()) {
                    AbstractC22363AkO.A17(c2onA01, c62112rgA02, strA07, "image_crop_tab_shown", strA08);
                }
                return C0Es.A00;
            case 11:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                CPB cpb = (CPB) this.A01;
                if (!(cpb instanceof C0A)) {
                    if (!(cpb instanceof C0B)) {
                        throw C18N.A16();
                    }
                    C23103AxA c23103AxA = (C23103AxA) this.A02;
                    C5TO c5to = c23103AxA.A05;
                    if (c5to != null && (l = c5to.A04) != null && (enumC25989CMj = ((C0B) cpb).A00) == EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED && c5to.A00 != enumC25989CMj) {
                        FbUserSession fbUserSession = c23103AxA.A01;
                        long jLongValue = l.longValue();
                        C24750yX.A0G(fbUserSession, 0);
                        ((CBL) C1C7.A05(fbUserSession, 82479)).A00(AnonymousClass001.A0K(), jLongValue);
                    }
                    if (((C0B) ((CPB) this.A01)).A00 == EnumC25989CMj.ELIGIBLE_FOR_PARODY_PENDING_ACKNOWLEDGEMENT && C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(c23103AxA.A02), c23103AxA.A01), 72340890082416762L)) {
                        c0wc2 = c23103AxA.A06;
                        enumC25884CIe = EnumC25884CIe.A03;
                    } else {
                        c0wc2 = c23103AxA.A06;
                        enumC25884CIe = EnumC25884CIe.A02;
                    }
                    AbstractC22356AkH.A1U(c0wc2, enumC25884CIe);
                } else if (((C0A) cpb).A00 == C0RG.A0C) {
                    ((C23103AxA) this.A02).A09 = true;
                }
                return C0Es.A00;
            case 12:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                C22456Alw c22456Alw2 = (C22456Alw) this.A01;
                UgcBotCreationProfileBottomSheetFragment ugcBotCreationProfileBottomSheetFragment = (UgcBotCreationProfileBottomSheetFragment) this.A02;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                LithoView lithoView2 = ugcBotCreationProfileBottomSheetFragment.A00;
                if (lithoView2 != null) {
                    FbUserSession fbUserSession2 = ugcBotCreationProfileBottomSheetFragment.fbUserSession;
                    MigColorScheme migColorSchemeA1U = ugcBotCreationProfileBottomSheetFragment.A1U();
                    if (c22456Alw2 == null || (c194979Hm = c22456Alw2.A00) == null) {
                        z38 = false;
                        C29967E3i c29967E3iA00 = C29967E3i.A00(ugcBotCreationProfileBottomSheetFragment, 28);
                        C29682Dwb c29682DwbA01 = C29682Dwb.A01(ugcBotCreationProfileBottomSheetFragment, 24);
                        C18P.A1I(fbUserSession2, migColorSchemeA1U);
                        C24461BgA c24461BgA = new C24461BgA();
                        c24461BgA.A00 = fbUserSession2;
                        c24461BgA.A01 = migColorSchemeA1U;
                        c24461BgA.A04 = z38;
                        c24461BgA.A03 = c29967E3iA00;
                        c24461BgA.A02 = c29682DwbA01;
                        c24717BkI = c24461BgA;
                        lithoView = lithoView2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A11(c24717BkI);
                    } else {
                        z38 = true;
                        if (!c194979Hm.A01) {
                        }
                        C29967E3i c29967E3iA002 = C29967E3i.A00(ugcBotCreationProfileBottomSheetFragment, 28);
                        C29682Dwb c29682DwbA012 = C29682Dwb.A01(ugcBotCreationProfileBottomSheetFragment, 24);
                        C18P.A1I(fbUserSession2, migColorSchemeA1U);
                        C24461BgA c24461BgA2 = new C24461BgA();
                        c24461BgA2.A00 = fbUserSession2;
                        c24461BgA2.A01 = migColorSchemeA1U;
                        c24461BgA2.A04 = z38;
                        c24461BgA2.A03 = c29967E3iA002;
                        c24461BgA2.A02 = c29682DwbA012;
                        c24717BkI = c24461BgA2;
                        lithoView = lithoView2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A11(c24717BkI);
                    }
                }
                return C0Es.A00;
            case 13:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                BQF bqf = (BQF) this.A01;
                B58 b58 = (B58) this.A02;
                LithoView lithoView3 = b58.A01;
                if (lithoView3 != null) {
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b58.A02);
                    FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b58.A03);
                    C22456Alw c22456Alw3 = bqf.A00;
                    if (c22456Alw3 != null) {
                        boolean z39 = true;
                        if (!c22456Alw3.A0K) {
                            z39 = false;
                            if (c22456Alw3 != null) {
                                boolean z40 = c22456Alw3.A0M && c22456Alw3.A0O;
                                C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(b58, 14);
                                C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(b58, 21);
                                C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(b58, 22);
                                C18P.A1I(migColorSchemeA0o, fbUserSessionA0C);
                                C24665BjS c24665BjS = new C24665BjS();
                                c24665BjS.A01 = migColorSchemeA0o;
                                c24665BjS.A00 = fbUserSessionA0C;
                                c24665BjS.A06 = z39;
                                c24665BjS.A05 = z40;
                                c24665BjS.A04 = c22433AlXA0v;
                                c24665BjS.A02 = c22615AoZA0w;
                                c24665BjS.A03 = c22615AoZA0w2;
                                c24717BkI = c24665BjS;
                                lithoView = lithoView3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A11(c24717BkI);
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 14:
            case 15:
            case 16:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                obj4 = this.A01;
                c0wc = ((AiBotCreationViewModel) this.A02).A0Q;
                c0wc.D60(obj4);
                return C0Es.A00;
            case 17:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                obj4 = this.A01;
                c0wc = ((AiBotCreationViewModel) this.A02).A0S;
                c0wc.D60(obj4);
                return C0Es.A00;
            case 18:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                List<BSQ> list4 = (List) this.A01;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (BSQ bsq2 : list4) {
                    arrayListA0t.add(new BSQ(bsq2.A04, bsq2.A00, bsq2.A02, bsq2.A03, bsq2.A01, 3));
                }
                C0WC c0wc3 = ((AiBotCreationViewModel) this.A02).A0O;
                while (!c0wc3.AH4(c0wc3.getValue(), new C22571Anq((List) arrayListA0t, 6))) {
                }
                return C0Es.A00;
            case 19:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                i12 = 2;
                if (i21 != 0) {
                    if (i21 == 1) {
                        C0AX.A01(objA02);
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) this.A02;
                C26186CWx c26186CWx = aiBotCreationViewModel.A08;
                Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel);
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A01;
                this.A00 = 1;
                objA02 = AbstractC07350Aj.A02(C17700kr.A00, AbstractC22356AkH.A13(lifecycleOwner), new C07400Ar(C22389Akp.A06(c26186CWx, contextA00, null, 49)), C07320Ag.A01);
                interfaceC17500kWA01 = (InterfaceC17500kW) objA02;
                c29038Dm0 = new C29038Dm0(this.A02, null, 18);
                this.A00 = i12;
                objRepeatOnLifecycle = C0B1.A00(this, c29038Dm0, interfaceC17500kWA01);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 20:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                C23936BRn c23936BRn = (C23936BRn) this.A01;
                C0WC c0wc4 = ((AiBotCreationViewModel) this.A02).A0M;
                do {
                    value12 = c0wc4.getValue();
                    bSa3 = (BSa) value12;
                } while (!c0wc4.AH4(value12, new BSa(bSa3.A01, bSa3.A05, c23936BRn.A05, bSa3.A00, c23936BRn.A03, c23936BRn.A04, bSa3.A04, bSa3.A08, c23936BRn.A02, c23936BRn.A07)));
                return C0Es.A00;
            case 21:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                C23936BRn c23936BRn2 = (C23936BRn) this.A01;
                AiBotCreationViewModel aiBotCreationViewModel2 = (AiBotCreationViewModel) this.A02;
                C0WC c0wc5 = aiBotCreationViewModel2.A0N;
                do {
                    value9 = c0wc5.getValue();
                    bSa = (BSa) value9;
                    str13 = c23936BRn2.A01;
                    str14 = c23936BRn2.A05;
                    str15 = c23936BRn2.A03;
                    str16 = c23936BRn2.A04;
                    z37 = c23936BRn2.A07;
                    str17 = c23936BRn2.A02;
                } while (!c0wc5.AH4(value9, new BSa(str13, bSa.A05, str14, bSa.A00, str15, str16, bSa.A04, bSa.A08, str17, z37)));
                C0WC c0wc6 = aiBotCreationViewModel2.A0W;
                do {
                    value10 = c0wc6.getValue();
                    bSa2 = (BSa) value10;
                } while (!c0wc6.AH4(value10, new BSa(str13, bSa2.A05, str14, bSa2.A00, str15, str16, bSa2.A04, bSa2.A08, str17, z37)));
                C0WC c0wc7 = aiBotCreationViewModel2.A0P;
                do {
                    value11 = c0wc7.getValue();
                    c23960BSx = (C23960BSx) value11;
                    bsq = c23936BRn2.A00;
                    List list5 = c23936BRn2.A06;
                    list2 = list5;
                    list3 = list5;
                    if (list5 == null) {
                        list3 = C17700kr.A00;
                    }
                    if (list2 == null) {
                        list2 = C17700kr.A00;
                    }
                } while (!c0wc7.AH4(value11, C23960BSx.A00(bsq, c23960BSx.A00, str13, null, c23960BSx.A05, str17, list3, list2, c23960BSx.A08, c23960BSx.A09, z37)));
                return C0Es.A00;
            case 22:
                C0AY c0ay3 = C0AY.A02;
                int i22 = this.A00;
                if (i22 == 0) {
                    C0AX.A01(objA02);
                    AiBotCreationViewModel aiBotCreationViewModel3 = (AiBotCreationViewModel) this.A02;
                    VoicePreviewPlayer voicePreviewPlayer = aiBotCreationViewModel3.A0A;
                    BSQ bsq3 = (BSQ) this.A01;
                    String str21 = ((C23960BSx) aiBotCreationViewModel3.A0P.getValue()).A02;
                    if (str21 == null) {
                        str21 = "";
                    }
                    this.A00 = 1;
                    if (voicePreviewPlayer.A00(bsq3, str21, this) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                }
                AiBotCreationViewModel aiBotCreationViewModel4 = (AiBotCreationViewModel) this.A02;
                if (C24750yX.areEqual(((C23960BSx) aiBotCreationViewModel4.A0P.getValue()).A00, this.A01)) {
                    AiBotCreationViewModel.A0C(aiBotCreationViewModel4);
                }
                return C0Es.A00;
            case 23:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                C23935BRm c23935BRm = (C23935BRm) this.A01;
                C0WC c0wc8 = ((AiBotCreationViewModel) this.A02).A0G;
                do {
                    value8 = c0wc8.getValue();
                    C22456Alw c22456Alw4 = (C22456Alw) value8;
                    c22456AlwA00 = null;
                    list = null;
                    List list6 = null;
                    if (c22456Alw4 != null) {
                        String str22 = c23935BRm.A01;
                        String str23 = c23935BRm.A05;
                        String str24 = c23935BRm.A04;
                        String str25 = c23935BRm.A02;
                        C22456Alw c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc8);
                        BTM btm3 = new BTM(str22, str25, (c22456AlwA0Y == null || (btm2 = c22456AlwA0Y.A05) == null) ? null : (List) btm2.A00);
                        C22456Alw c22456AlwA0Y2 = AbstractC22353AkE.A0Y(c0wc8);
                        if (c22456AlwA0Y2 != null && (btm = c22456AlwA0Y2.A05) != null) {
                            list6 = (List) btm.A00;
                        }
                        BTM btm4 = new BTM(str22, str25, list6);
                        String str26 = c23935BRm.A06;
                        C22381Akh c22381Akh = c23935BRm.A00;
                        EnumC25983CMd enumC25983CMd = (EnumC25983CMd) c22381Akh.A06;
                        Map map = (Map) c22381Akh.A01;
                        String strA04 = AiBotCreationViewModel.A04(enumC25983CMd, map);
                        if (strA04 == null) {
                            strA04 = "";
                        }
                        c22456AlwA00 = C22456Alw.A00(null, null, c22381Akh, new C22454Alu(strA04, (String) null, (List) c22381Akh.A00, (List) null, (List) null, (List) null, (List) null, map, 504), btm3, btm4, c22456Alw4, str22, str22, str23, str24, str24, str26, str26, c23935BRm.A03, null, null, -100352, 1, c23935BRm.A07, false, false, false, false, false, false);
                    }
                } while (!c0wc8.AH4(value8, c22456AlwA00));
                return C0Es.A00;
            case 24:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                obj4 = this.A01;
                c0wc = ((AiBotCreationViewModel) this.A02).A0a;
                c0wc.D60(obj4);
                return C0Es.A00;
            case 25:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                obj4 = this.A01;
                if (obj4 instanceof C23890BPr) {
                    c0wc = ((AiBotCreationViewModel) this.A02).A0T;
                    c0wc.D60(obj4);
                }
                return C0Es.A00;
            case 26:
                c0ay = C0AY.A02;
                int i23 = this.A00;
                i12 = 2;
                if (i23 != 0) {
                    if (i23 == 1) {
                        C0AX.A01(objA02);
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                AiBotCreationViewModel aiBotCreationViewModel5 = (AiBotCreationViewModel) this.A02;
                C22456Alw c22456AlwA03 = AiBotCreationViewModel.A03(aiBotCreationViewModel5);
                if (c22456AlwA03 == null || (str12 = c22456AlwA03.A0G) == null || (eziA02 = AiBotCreationViewModel.A02(EnumC25960CLg.A02, aiBotCreationViewModel5, str12)) == null) {
                    C0WC c0wc9 = aiBotCreationViewModel5.A0T;
                    String strA0t2 = C18N.A0t(aiBotCreationViewModel5.A00.getApplicationContext(), 2132018469);
                    C23890BPr c23890BPr = new C23890BPr();
                    c23890BPr.A00 = strA0t2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22352AkD.A1W(c0wc9, null, c23890BPr);
                    return C0Es.A00;
                }
                C26186CWx c26186CWx2 = aiBotCreationViewModel5.A08;
                Context contextA002 = AiBotCreationViewModel.A00(aiBotCreationViewModel5);
                LifecycleOwner lifecycleOwner2 = (LifecycleOwner) this.A01;
                this.A00 = 1;
                objA02 = AbstractC07350Aj.A02(null, AbstractC22356AkH.A13(lifecycleOwner2), new C07400Ar(C22561Ang.A00(contextA002, c26186CWx2, eziA02, null, 15)), C07320Ag.A01);
                interfaceC17500kWA01 = (InterfaceC17500kW) objA02;
                c29038Dm0 = new C29038Dm0(this.A02, null, 25);
                this.A00 = i12;
                objRepeatOnLifecycle = C0B1.A00(this, c29038Dm0, interfaceC17500kWA01);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 27:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                C0WC c0wc10 = ((AiBotCreationViewModel) this.A02).A0L;
                P1K p1k = (P1K) this.A01;
                do {
                    value7 = c0wc10.getValue();
                } while (!c0wc10.AH4(value7, BSd.A00(null, p1k, null, (BSd) value7, null, null, null, null, null, null, null, null, null, null, 7679)));
                return C0Es.A00;
            case 28:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                i = 1;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                C23341B4m c23341B4m = (C23341B4m) this.A02;
                interfaceC17500kWA01 = C23341B4m.A04(c23341B4m).A0D;
                obj2 = this.A01;
                interfaceC09350Kg = null;
                i2 = 3;
                c75 = c23341B4m;
                c29038Dm0 = new C22938AuA(obj2, c75, interfaceC09350Kg, i2);
                this.A00 = i;
                objRepeatOnLifecycle = C0B1.A00(this, c29038Dm0, interfaceC17500kWA01);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 29:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                C23330B3z c23330B3z = (C23330B3z) this.A02;
                InterfaceC17500kW interfaceC17500kW = ((C23143Axu) c23330B3z.A0J.getValue()).A0C;
                C22376Akc c22376Akc = new C22376Akc(this.A01, c23330B3z, 6);
                this.A00 = 1;
                objRepeatOnLifecycle = interfaceC17500kW.collect(c22376Akc, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 30:
                c0ay = C0AY.A02;
                int i26 = this.A00;
                i3 = 1;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                fragment = (Fragment) this.A02;
                state = Lifecycle.State.STARTED;
                c22938AuA = new C22938AuA(this.A01, fragment, null, 4);
                this.A00 = i3;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22938AuA, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 31:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                BQS bqs = (BQS) this.A01;
                B6C b6c = (B6C) this.A02;
                NetworkImageView networkImageView = b6c.backgroundImageView;
                if (networkImageView != null) {
                    E6B e6b = bqs.A00;
                    if (e6b == COB.A03) {
                        i11 = 8;
                    } else if (e6b == COB.A02) {
                        String str27 = bqs.A05;
                        C23924BRb c23924BRb = bqs.A01;
                        i11 = 0;
                        if (c23924BRb != null && (num3 = c23924BRb.A0C) != null) {
                            int iIntValue = num3.intValue();
                            if (str27 == null || str27.length() == 0) {
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setColor(iIntValue);
                                networkImageView.setForeground(gradientDrawable);
                                networkImageView.setVisibility(0);
                                C81093pf c81093pfA0O = AbstractC22357AkI.A0O(b6c.qplLogger$delegate);
                                c81093pfA0O.A03 = true;
                                c81093pfA0O.A0D("no_image_available");
                                C81093pf.A01(c81093pfA0O);
                            } else {
                                Resources resourcesA05 = AbstractC93744aC.A05(b6c);
                                C24750yX.A0C(resourcesA05);
                                int iA03 = C0CS.A03(resourcesA05, 105.0f);
                                Resources resourcesA052 = AbstractC93744aC.A05(b6c);
                                C24750yX.A0C(resourcesA052);
                                int iA032 = C0CS.A03(resourcesA052, 250.0f);
                                Resources resourcesA053 = AbstractC93744aC.A05(b6c);
                                C24750yX.A0C(resourcesA053);
                                int iA033 = C0CS.A03(resourcesA053, 300.0f);
                                GradientDrawable gradientDrawable2 = new GradientDrawable();
                                gradientDrawable2.setColor(iIntValue);
                                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                                LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable2, new GradientDrawable(orientation, new int[]{iIntValue, 0}), new GradientDrawable(orientation, new int[]{0, 1711276032})});
                                layerDrawable.setLayerInset(0, 0, 0, 0, 0);
                                layerDrawable.setLayerHeight(0, iA03);
                                layerDrawable.setLayerGravity(0, 80);
                                layerDrawable.setLayerInset(1, 0, 0, 0, iA03);
                                layerDrawable.setLayerHeight(1, iA032);
                                layerDrawable.setLayerGravity(1, 80);
                                layerDrawable.setLayerInset(2, 0, 0, 0, 0);
                                layerDrawable.setLayerHeight(2, iA033);
                                networkImageView.setForeground(layerDrawable);
                                if (str27.length() != 0) {
                                }
                            }
                        } else if (str27 != null) {
                            if (str27.length() != 0) {
                                AbstractC22357AkI.A0O(b6c.qplLogger$delegate).A0D("image_load_start");
                                networkImageView.A02 = C29967E3i.A00(b6c, 34);
                                networkImageView.A03 = new HT6(b6c, 9);
                                networkImageView.A02(str27);
                            }
                        }
                        return C0Es.A00;
                    }
                    networkImageView.setVisibility(i11);
                }
                LithoView lithoView4 = b6c.headerView;
                if (lithoView4 != null && (c0d = b6c.headerDelegate) != null) {
                    boolean z41 = bqs.A08;
                    MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(z41 ? b6c.darkColorScheme$delegate : b6c.colorScheme$delegate);
                    FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(b6c.fbUserSession$delegate);
                    boolean z42 = bqs.A04.A0Q;
                    boolean z43 = !z41;
                    C23924BRb c23924BRb2 = bqs.A01;
                    E6B e6b2 = bqs.A00;
                    C2ON c2on = (C2ON) b6c.entryPoint$delegate.getValue();
                    C18P.A1I(fbUserSessionA0C2, migColorSchemeA0o2);
                    AbstractC22360AkL.A1Q(e6b2, c2on);
                    C24717BkI c24717BkI2 = new C24717BkI();
                    c24717BkI2.A01 = fbUserSessionA0C2;
                    c24717BkI2.A05 = migColorSchemeA0o2;
                    c24717BkI2.A06 = z42;
                    c24717BkI2.A07 = z43;
                    c24717BkI2.A04 = c23924BRb2;
                    c24717BkI2.A03 = c0d;
                    c24717BkI2.A02 = e6b2;
                    c24717BkI2.A00 = c2on;
                    c24717BkI = c24717BkI2;
                    lithoView = lithoView4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A11(c24717BkI);
                }
                return C0Es.A00;
            case 32:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                E6B e6b3 = (E6B) this.A01;
                B6C b6c2 = (B6C) this.A02;
                View view = b6c2.mView;
                if (view != null) {
                    view.post(new RunnableC28695DfI(b6c2, e6b3));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                C4D0 c4d0 = (C4D0) this.A01;
                Object obj5 = this.A02;
                C29037Dlz.A01(obj5, c4d0, 16);
                C29037Dlz.A01(obj5, c4d0, 17);
                C29037Dlz.A01(obj5, c4d0, 18);
                C29037Dlz.A01(obj5, c4d0, 19);
                return C0Es.A00;
            case 34:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                C4D0 c4d02 = (C4D0) this.A01;
                Object obj6 = this.A02;
                C29037Dlz.A01(obj6, c4d02, 22);
                C29037Dlz.A01(obj6, c4d02, 23);
                C29037Dlz.A01(obj6, c4d02, 24);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) C273418w.A0D(((C23156Ay8) this.A02).A04);
                String strA0g = C18O.A0g(((C23924BRb) this.A01).A0B);
                this.A00 = 1;
                AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = aiBotImmersiveRepository.A05;
                Context context = FbInjector.A02;
                C24750yX.A0C(context);
                if (aiBotImmersivePreviewFetchService.A08(context, aiBotImmersiveRepository.A00, strA0g, this) != c0ay) {
                    objRepeatOnLifecycle = C0Es.A00;
                    if (objRepeatOnLifecycle == c0ay) {
                    }
                    return C0Es.A00;
                }
                return c0ay;
            case 36:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                C4D0 c4d03 = (C4D0) this.A01;
                Object obj7 = this.A02;
                C29037Dlz.A01(obj7, c4d03, 29);
                C29037Dlz.A01(obj7, c4d03, 30);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                BTP btp = (BTP) this.A01;
                List list7 = (List) btp.A00;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list7);
                Iterator it = list7.iterator();
                while (it.hasNext()) {
                    C23109AxG.A02(arrayListA1R, it);
                }
                BRU bru3 = (BRU) AbstractC12100Xa.A0V(arrayListA1R);
                C0WC c0wc11 = ((C23109AxG) this.A02).A0D;
                do {
                    value6 = c0wc11.getValue();
                    C23938BRp c23938BRp = (C23938BRp) value6;
                    e6d4 = (E6D) btp.A01;
                    interfaceC21908AcS4 = c23938BRp.A03;
                    str10 = c23938BRp.A05;
                    z31 = c23938BRp.A0C;
                    z32 = c23938BRp.A09;
                    i10 = c23938BRp.A00;
                    z33 = c23938BRp.A0A;
                    z34 = c23938BRp.A08;
                    str11 = c23938BRp.A04;
                    z35 = c23938BRp.A0B;
                    z36 = c23938BRp.A07;
                    C24750yX.A0G(e6d4, 0);
                } while (!c0wc11.AH4(value6, new C23938BRp(e6d4, bru3, interfaceC21908AcS4, str10, str11, arrayListA1R, i10, z31, z32, z33, z34, z35, z36)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                BTP btp2 = (BTP) this.A01;
                List list8 = (List) btp2.A00;
                ArrayList arrayListA1R2 = AnonymousClass177.A1R(list8);
                Iterator it2 = list8.iterator();
                while (it2.hasNext()) {
                    C23109AxG.A02(arrayListA1R2, it2);
                }
                BRU bru4 = (BRU) AbstractC12100Xa.A0V(arrayListA1R2);
                C23109AxG c23109AxG = (C23109AxG) this.A02;
                C0WC c0wc12 = c23109AxG.A0D;
                do {
                    value5 = c0wc12.getValue();
                    C23938BRp c23938BRp2 = (C23938BRp) value5;
                    e6d3 = (E6D) btp2.A01;
                    listA013 = C23109AxG.A01(c23109AxG, arrayListA1R2);
                    z25 = c23938BRp2.A0C;
                    z26 = c23938BRp2.A09;
                    i9 = c23938BRp2.A00;
                    z27 = c23938BRp2.A0A;
                    z28 = c23938BRp2.A08;
                    str9 = c23938BRp2.A04;
                    z29 = c23938BRp2.A0B;
                    z30 = c23938BRp2.A07;
                    C24750yX.A0G(e6d3, 0);
                } while (!c0wc12.AH4(value5, new C23938BRp(e6d3, bru4, null, null, str9, listA013, i9, z25, z26, z27, z28, z29, z30)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                C23109AxG c23109AxG2 = (C23109AxG) this.A02;
                C27840D9e c27840D9e = c23109AxG2.A05;
                Context contextA08 = AbstractC22353AkE.A08(c23109AxG2.A00);
                LifecycleOwner lifecycleOwner3 = (LifecycleOwner) this.A01;
                C24750yX.A0G(lifecycleOwner3, 1);
                interfaceC17500kWA01 = BTP.A01(AbstractC22356AkH.A13(lifecycleOwner3), new C07400Ar(new C22938AuA(contextA08, c27840D9e, null, 7)));
                c29038Dm0 = new C29038Dm0(c23109AxG2, null, 38);
                this.A00 = 1;
                objRepeatOnLifecycle = C0B1.A00(this, c29038Dm0, interfaceC17500kWA01);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                BTP btp3 = (BTP) this.A01;
                List list9 = (List) btp3.A00;
                ArrayList arrayListA1R3 = AnonymousClass177.A1R(list9);
                Iterator it3 = list9.iterator();
                while (it3.hasNext()) {
                    C23109AxG.A02(arrayListA1R3, it3);
                }
                C23109AxG c23109AxG3 = (C23109AxG) this.A02;
                C0WC c0wc13 = c23109AxG3.A0D;
                int iA05 = AnonymousClass001.A05(((C23938BRp) c0wc13.getValue()).A06);
                E6D e6d5 = (E6D) btp3.A01;
                if (C24750yX.areEqual(e6d5, DKE.A00)) {
                    do {
                        value4 = c0wc13.getValue();
                        C23938BRp c23938BRp3 = (C23938BRp) value4;
                        list = c23938BRp3.A06;
                        bru2 = c23938BRp3.A02;
                        interfaceC21908AcS3 = c23938BRp3.A03;
                        str7 = c23938BRp3.A05;
                        z19 = c23938BRp3.A0C;
                        z20 = c23938BRp3.A09;
                        i8 = c23938BRp3.A00;
                        z21 = c23938BRp3.A0A;
                        z22 = c23938BRp3.A08;
                        str8 = c23938BRp3.A04;
                        z23 = c23938BRp3.A0B;
                        z24 = c23938BRp3.A07;
                        C24750yX.A0I(e6d5, list);
                    } while (!c0wc13.AH4(value4, new C23938BRp(e6d5, bru2, interfaceC21908AcS3, str7, str8, list, i8, z19, z20, z21, z22, z23, z24)));
                    c81093pf = c23109AxG3.A04;
                    str3 = "loading";
                    i6 = 283782262;
                    AbstractC22354AkF.A1R(c81093pf, str3, i6);
                    return C0Es.A00;
                }
                do {
                    value3 = c0wc13.getValue();
                    C23938BRp c23938BRp4 = (C23938BRp) value3;
                    listA012 = C23109AxG.A01(c23109AxG3, arrayListA1R3);
                    int size = arrayListA1R3.size();
                    i7 = c23938BRp4.A00;
                    bru = size > i7 ? (BRU) arrayListA1R3.get(i7) : c23938BRp4.A02;
                    interfaceC21908AcS2 = c23938BRp4.A03;
                    str5 = c23938BRp4.A05;
                    z13 = c23938BRp4.A0C;
                    z14 = c23938BRp4.A09;
                    z15 = c23938BRp4.A0A;
                    z16 = c23938BRp4.A08;
                    str6 = c23938BRp4.A04;
                    z17 = c23938BRp4.A0B;
                    z18 = c23938BRp4.A07;
                    C24750yX.A0G(e6d5, 0);
                } while (!c0wc13.AH4(value3, new C23938BRp(e6d5, bru, interfaceC21908AcS2, str5, str6, listA012, i7, z13, z14, z15, z16, z17, z18)));
                if (e6d5.equals(DKD.A00)) {
                    c23109AxG3.A04.A07();
                } else if (e6d5.equals(DKI.A00)) {
                    C81093pf c81093pf4 = c23109AxG3.A04;
                    BRU bru5 = (BRU) AbstractC12100Xa.A0V(arrayListA1R3);
                    String strValueOf = String.valueOf((bru5 == null || (threadKey2 = bru5.A07) == null) ? null : AbstractC22352AkD.A0l(threadKey2.A02));
                    int iA052 = AbstractC22353AkE.A05(arrayListA1R3, iA05);
                    C81093pf.A06(c81093pf4, "first_ai_bot_id", strValueOf, 283782262);
                    C81093pf.A06(c81093pf4, "number_of_new_bots_fetched", String.valueOf(iA052), 283782262);
                    AbstractC22354AkF.A1R(c81093pf4, "graphql_query_success", 283782262);
                    C81093pf.A02(c81093pf4, C0RG.A00, 283782262);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c0ay = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                C23109AxG c23109AxG4 = (C23109AxG) this.A02;
                C27840D9e c27840D9e2 = c23109AxG4.A05;
                Context contextA082 = AbstractC22353AkE.A08(c23109AxG4.A00);
                LifecycleOwner lifecycleOwner4 = (LifecycleOwner) this.A01;
                C24750yX.A0G(lifecycleOwner4, 1);
                interfaceC17500kWA01 = AbstractC07350Aj.A02(new BTP(DKE.A00, (List) null, 6), AbstractC22356AkH.A13(lifecycleOwner4), new C07400Ar(new C22938AuA(contextA082, c27840D9e2, null, 6)), C07320Ag.A01);
                c29038Dm0 = new C29038Dm0(c23109AxG4, null, 40);
                this.A00 = 1;
                objRepeatOnLifecycle = C0B1.A00(this, c29038Dm0, interfaceC17500kWA01);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                BTP btp4 = (BTP) this.A01;
                List list10 = (List) btp4.A00;
                ArrayList arrayListA1R4 = AnonymousClass177.A1R(list10);
                Iterator it4 = list10.iterator();
                while (it4.hasNext()) {
                    C23109AxG.A02(arrayListA1R4, it4);
                }
                BRU bru6 = (BRU) AbstractC12100Xa.A0V(arrayListA1R4);
                C23109AxG c23109AxG5 = (C23109AxG) this.A02;
                C0WC c0wc14 = c23109AxG5.A0D;
                do {
                    value2 = c0wc14.getValue();
                    C23938BRp c23938BRp5 = (C23938BRp) value2;
                    e6d2 = (E6D) btp4.A01;
                    listA01 = C23109AxG.A01(c23109AxG5, arrayListA1R4);
                    z7 = c23938BRp5.A0C;
                    z8 = c23938BRp5.A09;
                    z9 = c23938BRp5.A0A;
                    z10 = c23938BRp5.A08;
                    str4 = c23938BRp5.A04;
                    z11 = c23938BRp5.A0B;
                    z12 = c23938BRp5.A07;
                    C24750yX.A0G(e6d2, 0);
                } while (!c0wc14.AH4(value2, new C23938BRp(e6d2, bru6, null, null, str4, listA01, 0, z7, z8, z9, z10, z11, z12)));
                Long lA0l = null;
                if (e6d2.equals(DKD.A00)) {
                    c81093pf3 = c23109AxG5.A04;
                    c81093pf3.A0C("immersive_tab_refresh_failure");
                    num2 = C0RG.A01;
                } else {
                    if (!e6d2.equals(DKI.A00)) {
                        if (e6d2.equals(DKH.A00)) {
                            c81093pf = c23109AxG5.A04;
                            c81093pf.A0C("immersive_tab_refresh_start");
                            str3 = "loading";
                            i6 = 283774054;
                            AbstractC22354AkF.A1R(c81093pf, str3, i6);
                        }
                        return C0Es.A00;
                    }
                    c81093pf3 = c23109AxG5.A04;
                    c81093pf3.A0C("immersive_tab_refresh_success");
                    num2 = C0RG.A00;
                }
                if (bru6 != null && (threadKey = bru6.A07) != null) {
                    lA0l = AbstractC22352AkD.A0l(threadKey.A02);
                }
                String strValueOf2 = String.valueOf(lA0l);
                String string = c23109AxG5.A07.toString();
                C24750yX.A0G(num2, 0);
                C24750yX.A0H(strValueOf2, 1, string);
                C81093pf.A06(c81093pf3, AbstractC76793hO.A00(226), string, 283774054);
                C81093pf.A06(c81093pf3, "first_ai_bot_id", strValueOf2, 283774054);
                C81093pf.A02(c81093pf3, num2, 283774054);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0ay = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                C23109AxG c23109AxG6 = (C23109AxG) this.A02;
                C27840D9e c27840D9e3 = c23109AxG6.A05;
                Context contextA083 = AbstractC22353AkE.A08(c23109AxG6.A00);
                LifecycleOwner lifecycleOwner5 = (LifecycleOwner) this.A01;
                C24750yX.A0G(lifecycleOwner5, 1);
                interfaceC17500kWA01 = AbstractC07350Aj.A02(new BTP(DKH.A00, (List) null, 6), AbstractC22356AkH.A13(lifecycleOwner5), new C07400Ar(new C22938AuA(contextA083, c27840D9e3, null, 8)), C07320Ag.A01);
                c29038Dm0 = new C29038Dm0(c23109AxG6, null, 42);
                this.A00 = 1;
                objRepeatOnLifecycle = C0B1.A00(this, c29038Dm0, interfaceC17500kWA01);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 44:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                BTP btp5 = (BTP) this.A01;
                List list11 = (List) btp5.A00;
                ArrayList arrayListA1R5 = AnonymousClass177.A1R(list11);
                Iterator it5 = list11.iterator();
                while (it5.hasNext()) {
                    C23109AxG.A02(arrayListA1R5, it5);
                }
                BRU bru7 = (BRU) AbstractC12100Xa.A0V(arrayListA1R5);
                C23109AxG c23109AxG7 = (C23109AxG) this.A02;
                C0WC c0wc15 = c23109AxG7.A0D;
                do {
                    value = c0wc15.getValue();
                    C23938BRp c23938BRp6 = (C23938BRp) value;
                    e6d = (E6D) btp5.A01;
                    interfaceC21908AcS = c23938BRp6.A03;
                    str = c23938BRp6.A05;
                    z = c23938BRp6.A0C;
                    z2 = c23938BRp6.A09;
                    i5 = c23938BRp6.A00;
                    z3 = c23938BRp6.A0A;
                    z4 = c23938BRp6.A08;
                    str2 = c23938BRp6.A04;
                    z5 = c23938BRp6.A0B;
                    z6 = c23938BRp6.A07;
                    C24750yX.A0G(e6d, 0);
                } while (!c0wc15.AH4(value, new C23938BRp(e6d, bru7, interfaceC21908AcS, str, str2, arrayListA1R5, i5, z, z2, z3, z4, z5, z6)));
                if (e6d.equals(DKD.A00)) {
                    c81093pf2 = c23109AxG7.A04;
                    num = C0RG.A01;
                } else {
                    if (!e6d.equals(DKI.A00)) {
                        if (e6d.equals(DKE.A00)) {
                            c81093pf = c23109AxG7.A04;
                            str3 = "loading";
                            i6 = 283783986;
                            AbstractC22354AkF.A1R(c81093pf, str3, i6);
                        }
                        return C0Es.A00;
                    }
                    c81093pf2 = c23109AxG7.A04;
                    num = C0RG.A00;
                }
                C24750yX.A0G(num, 0);
                C81093pf.A02(c81093pf2, num, 283783986);
                return C0Es.A00;
            case 45:
                c0ay = C0AY.A02;
                int i31 = this.A00;
                if (i31 != 0) {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                C23109AxG c23109AxG8 = (C23109AxG) this.A02;
                C27840D9e c27840D9e4 = c23109AxG8.A05;
                Context context2 = c23109AxG8.A01;
                LifecycleOwner lifecycleOwner6 = (LifecycleOwner) this.A01;
                boolean zA1X = AbstractC165627oS.A1X(1, context2, lifecycleOwner6);
                String str28 = c27840D9e4.A06;
                C24750yX.A0H(lifecycleOwner6, 1, str28);
                AnonymousClass189 anonymousClass189A0c = AbstractC22355AkG.A0c(new C29037Dlz(c27840D9e4, null, 34), new AnonymousClass189((Function2) new C29037Dlz(c27840D9e4, null, 33), (InterfaceC17500kW) BTP.A01(AbstractC22356AkH.A13(lifecycleOwner6), new C07400Ar(new C29030Dls(c27840D9e4, context2, str28, null, 1, zA1X))), 1));
                if (c27840D9e4.A06.length() > 0) {
                    interfaceC17500kWA01 = BTP.A01(AbstractC22356AkH.A13(lifecycleOwner6), anonymousClass189A0c);
                    c29038Dm0 = new C29038Dm0(c23109AxG8, null, 44);
                    this.A00 = 1;
                    objRepeatOnLifecycle = C0B1.A00(this, c29038Dm0, interfaceC17500kWA01);
                    if (objRepeatOnLifecycle == c0ay) {
                    }
                }
                return C0Es.A00;
            case 46:
                c0ay = C0AY.A02;
                int i32 = this.A00;
                i = 1;
                if (i32 != 0) {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                C75 c752 = (C75) this.A02;
                interfaceC17500kWA01 = ((C23108AxF) c752.A08.getValue()).A09;
                obj2 = this.A01;
                interfaceC09350Kg = null;
                i2 = 10;
                c75 = c752;
                c29038Dm0 = new C22938AuA(obj2, c75, interfaceC09350Kg, i2);
                this.A00 = i;
                objRepeatOnLifecycle = C0B1.A00(this, c29038Dm0, interfaceC17500kWA01);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 47:
                c0ay = C0AY.A02;
                int i33 = this.A00;
                i3 = 1;
                if (i33 != 0) {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                fragment = (Fragment) this.A02;
                state = Lifecycle.State.CREATED;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 46;
                c22938AuA = new C29038Dm0(obj3, fragment, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22938AuA, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay = C0AY.A02;
                int i34 = this.A00;
                i = 1;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                C75 c753 = (C75) this.A02;
                interfaceC17500kWA01 = ((C23108AxF) c753.A08.getValue()).A08;
                obj2 = this.A01;
                interfaceC09350Kg = null;
                i2 = 11;
                c75 = c753;
                c29038Dm0 = new C22938AuA(obj2, c75, interfaceC09350Kg, i2);
                this.A00 = i;
                objRepeatOnLifecycle = C0B1.A00(this, c29038Dm0, interfaceC17500kWA01);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 49:
                c0ay = C0AY.A02;
                int i35 = this.A00;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                Fragment fragment2 = (Fragment) this.A02;
                Lifecycle.State state2 = Lifecycle.State.CREATED;
                C29038Dm0 c29038Dm02 = new C29038Dm0(this.A01, fragment2, null, 48);
                this.A00 = 1;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment2, state2, c29038Dm02, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29038Dm0(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1458$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }
}
