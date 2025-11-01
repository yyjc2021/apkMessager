package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsBotFilterBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsTimeFilterBottomSheetFragment;
import com.facebook.messaging.aibot.digest.p023ui.MetaAiDigestFragment;
import com.facebook.messaging.aibot.rpg.ScenesRPGInfoLoader;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AlY */
/* loaded from: classes6.dex */
public final class C22434AlY extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f907$t;
    public int A00;
    public Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22434AlY(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f907$t = i;
        this.A02 = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        int i2;
        Object obj5;
        Object obj6;
        int i3;
        switch (this.f907$t) {
            case 0:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 0;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 1:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 1;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 2:
                obj4 = this.A02;
                i2 = 2;
                C22434AlY c22434AlY = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY.A01 = obj;
                return c22434AlY;
            case 3:
                obj4 = this.A02;
                i2 = 3;
                C22434AlY c22434AlY2 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY2.A01 = obj;
                return c22434AlY2;
            case 4:
                obj4 = this.A02;
                i2 = 4;
                C22434AlY c22434AlY22 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY22.A01 = obj;
                return c22434AlY22;
            case 5:
                obj4 = this.A02;
                i2 = 5;
                C22434AlY c22434AlY222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY222.A01 = obj;
                return c22434AlY222;
            case 6:
                obj4 = this.A02;
                i2 = 6;
                C22434AlY c22434AlY2222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY2222.A01 = obj;
                return c22434AlY2222;
            case 7:
                obj4 = this.A02;
                i2 = 7;
                C22434AlY c22434AlY22222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY22222.A01 = obj;
                return c22434AlY22222;
            case 8:
                obj4 = this.A02;
                i2 = 8;
                C22434AlY c22434AlY222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY222222.A01 = obj;
                return c22434AlY222222;
            case 9:
                obj4 = this.A02;
                i2 = 9;
                C22434AlY c22434AlY2222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY2222222.A01 = obj;
                return c22434AlY2222222;
            case 10:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 10;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 11:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 11;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 12:
                obj4 = this.A02;
                i2 = 12;
                C22434AlY c22434AlY22222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY22222222.A01 = obj;
                return c22434AlY22222222;
            case 13:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 13;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 14:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 14;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 15:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 15;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 16:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 16;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 17:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 17;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 18:
                obj4 = this.A02;
                i2 = 18;
                C22434AlY c22434AlY222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY222222222.A01 = obj;
                return c22434AlY222222222;
            case 19:
                obj4 = this.A02;
                i2 = 19;
                C22434AlY c22434AlY2222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY2222222222.A01 = obj;
                return c22434AlY2222222222;
            case 20:
                obj4 = this.A02;
                i2 = 20;
                C22434AlY c22434AlY22222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY22222222222.A01 = obj;
                return c22434AlY22222222222;
            case 21:
                obj4 = this.A02;
                i2 = 21;
                C22434AlY c22434AlY222222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY222222222222.A01 = obj;
                return c22434AlY222222222222;
            case 22:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 22;
                return new C22434AlY(obj5, obj6, interfaceC09350Kg, i3);
            case 23:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 23;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 24:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 24;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 25:
                obj4 = this.A02;
                i2 = 25;
                C22434AlY c22434AlY2222222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY2222222222222.A01 = obj;
                return c22434AlY2222222222222;
            case 26:
                obj4 = this.A02;
                i2 = 26;
                C22434AlY c22434AlY22222222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY22222222222222.A01 = obj;
                return c22434AlY22222222222222;
            case 27:
                obj4 = this.A02;
                i2 = 27;
                C22434AlY c22434AlY222222222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY222222222222222.A01 = obj;
                return c22434AlY222222222222222;
            case 28:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 28;
                return new C22434AlY(obj5, obj6, interfaceC09350Kg, i3);
            case 29:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 29;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 30:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 30;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 31:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 31;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 32:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 32;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 33;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 34:
                obj4 = this.A02;
                i2 = 34;
                C22434AlY c22434AlY2222222222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY2222222222222222.A01 = obj;
                return c22434AlY2222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj4 = this.A02;
                i2 = 35;
                C22434AlY c22434AlY22222222222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY22222222222222222.A01 = obj;
                return c22434AlY22222222222222222;
            case 36:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 36;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 37;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 38;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj4 = this.A02;
                i2 = 39;
                C22434AlY c22434AlY222222222222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY222222222222222222.A01 = obj;
                return c22434AlY222222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj4 = this.A02;
                i2 = 40;
                C22434AlY c22434AlY2222222222222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY2222222222222222222.A01 = obj;
                return c22434AlY2222222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 41;
                return new C22434AlY(obj5, obj6, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj4 = this.A02;
                i2 = 42;
                C22434AlY c22434AlY22222222222222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY22222222222222222222.A01 = obj;
                return c22434AlY22222222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 43;
                return new C22434AlY(obj5, obj6, interfaceC09350Kg, i3);
            case 44:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 44;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            case 45:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 45;
                return new C22434AlY(obj5, obj6, interfaceC09350Kg, i3);
            case 46:
                obj4 = this.A02;
                i2 = 46;
                C22434AlY c22434AlY222222222222222222222 = new C22434AlY(obj4, interfaceC09350Kg, i2);
                c22434AlY222222222222222222222.A01 = obj;
                return c22434AlY222222222222222222222;
            case 47:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 47;
                return new C22434AlY(obj5, obj6, interfaceC09350Kg, i3);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 48;
                return new C22434AlY(obj3, obj2, interfaceC09350Kg, i);
            default:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 49;
                return new C22434AlY(obj5, obj6, interfaceC09350Kg, i3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22434AlY) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1057:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:1262:0x0deb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:751:0x01fd A[PHI: r7
      0x01fd: PHI (r7v48 java.util.List) = (r7v45 java.util.List), (r7v50 java.util.List) binds: [B:750:0x01fb, B:748:0x01f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:755:0x0207 A[PHI: r7
      0x0207: PHI (r7v46 java.util.List) = (r7v45 java.util.List), (r7v48 java.util.List), (r7v48 java.util.List) binds: [B:750:0x01fb, B:752:0x01ff, B:754:0x0205] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:776:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:863:0x04e9  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay;
        int i;
        Lifecycle lifecycle;
        Lifecycle.State state;
        Object obj2;
        InterfaceC09350Kg interfaceC09350Kg;
        int i2;
        DAV davA0e;
        int i3;
        InterfaceC17500kW interfaceC17500kW;
        Object obj3;
        InterfaceC09350Kg interfaceC09350Kg2;
        int i4;
        Object objA00;
        Object c25860CHg;
        String strA00;
        String strA0Z;
        Object value;
        BTG btg;
        ArrayList arrayListA0t;
        TreeJNI treeJNIA0L;
        C4D0 c4d0;
        Object obj4;
        int i5;
        int i6;
        Fragment fragment;
        Lifecycle.State state2;
        Object obj5;
        InterfaceC09350Kg interfaceC09350Kg3;
        int i7;
        TreeJNI treeJNIA0L2;
        C34820Gfu c34820Gfu;
        C34820Gfu c34820GfuA0D;
        LithoView lithoView;
        C1GB c24938Bnr;
        List list;
        C22454Alu c22454Alu;
        String strA0t;
        Context contextRequireContext;
        int i8;
        String str;
        C43021uj c43021uj;
        Object objA03 = obj;
        switch (this.f907$t) {
            case 0:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                i3 = 1;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                C75 c75 = (C75) this.A02;
                interfaceC17500kW = ((C23108AxF) c75.A08.getValue()).A0A;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 12;
                c43021uj = c75;
                C22938AuA c22938AuA = new C22938AuA(obj3, c43021uj, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c22938AuA, interfaceC17500kW);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                i6 = 1;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                fragment = (Fragment) this.A02;
                state2 = Lifecycle.State.CREATED;
                obj5 = this.A01;
                interfaceC09350Kg3 = null;
                i7 = 0;
                C22434AlY c22434AlY = new C22434AlY(obj5, fragment, interfaceC09350Kg3, i7);
                this.A00 = i6;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state2, c22434AlY, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                BTS bts = (BTS) this.A01;
                if (bts != null) {
                    UgcInsightsBotFilterBottomSheetFragment ugcInsightsBotFilterBottomSheetFragment = (UgcInsightsBotFilterBottomSheetFragment) this.A02;
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    lithoView = ugcInsightsBotFilterBottomSheetFragment.A01;
                    if (lithoView != null) {
                        FbUserSession fbUserSession = ugcInsightsBotFilterBottomSheetFragment.fbUserSession;
                        MigColorScheme migColorScheme = ugcInsightsBotFilterBottomSheetFragment.A02;
                        if (migColorScheme != null) {
                            c24938Bnr = new C25155BrM(fbUserSession, bts, migColorScheme, AbstractC22352AkD.A0v(ugcInsightsBotFilterBottomSheetFragment, 18));
                            lithoView.A11(c24938Bnr);
                        }
                        AbstractC22352AkD.A15();
                        throw C0RU.createAndThrow();
                    }
                }
                return C0Es.A00;
            case 3:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                EnumC25998CMs enumC25998CMs = (EnumC25998CMs) this.A01;
                UgcInsightsTimeFilterBottomSheetFragment ugcInsightsTimeFilterBottomSheetFragment = (UgcInsightsTimeFilterBottomSheetFragment) this.A02;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                lithoView = ugcInsightsTimeFilterBottomSheetFragment.A01;
                if (lithoView != null) {
                    FbUserSession fbUserSession2 = ugcInsightsTimeFilterBottomSheetFragment.fbUserSession;
                    MigColorScheme migColorScheme2 = ugcInsightsTimeFilterBottomSheetFragment.A02;
                    if (migColorScheme2 != null) {
                        c24938Bnr = new C25156BrN(fbUserSession2, enumC25998CMs, migColorScheme2, AbstractC22352AkD.A0v(ugcInsightsTimeFilterBottomSheetFragment, 19));
                        lithoView.A11(c24938Bnr);
                    }
                    AbstractC22352AkD.A15();
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 4:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                E6A e6a = (E6A) this.A01;
                if (e6a != null) {
                    B5V b5v = (B5V) this.A02;
                    C22456Alw c22456AlwA03 = AiBotCreationViewModel.A03(AbstractC22353AkE.A0Z(b5v.A06));
                    Long lA0l = (c22456AlwA03 == null || (str = c22456AlwA03.A0A) == null) ? null : AbstractC22352AkD.A0l(Long.parseLong(str));
                    if (e6a.equals(DK7.A00)) {
                        C34820Gfu c34820Gfu2 = b5v.A00;
                        if (c34820Gfu2 != null) {
                            c34820Gfu2.DDQ();
                        }
                        AbstractC27651CzM abstractC27651CzM = b5v.A02;
                        if (abstractC27651CzM != null) {
                            abstractC27651CzM.A0A();
                        }
                        if (lA0l != null) {
                            long jLongValue = lA0l.longValue();
                            AbstractC27651CzM abstractC27651CzM2 = b5v.A02;
                            if (abstractC27651CzM2 != null) {
                                abstractC27651CzM2.A0E(jLongValue);
                            }
                        }
                    } else if (e6a.equals(DK4.A00)) {
                        View view = b5v.mView;
                        if (view != null) {
                            AbstractC22363AkO.A10(view);
                        }
                        String strA0t2 = C18N.A0t(b5v.requireContext(), 2132018480);
                        c34820GfuA0D = b5v.A00;
                        if (c34820GfuA0D == null) {
                            c34820GfuA0D = AbstractC22363AkO.A0D(b5v, strA0t2);
                            b5v.A00 = c34820GfuA0D;
                        }
                        c34820GfuA0D.ABM();
                    } else {
                        if (e6a instanceof BUt) {
                            B5V.A01(b5v, C18N.A0t(b5v.requireContext(), 2132018348), ((BUt) e6a).A00, false);
                        } else {
                            if (e6a instanceof DK6) {
                                strA0t = C18N.A0t(b5v.requireContext(), 2132018348);
                                contextRequireContext = b5v.requireContext();
                                i8 = 2132023812;
                            } else {
                                if (!(e6a instanceof DK5)) {
                                    throw C18N.A16();
                                }
                                strA0t = C18N.A0t(b5v.requireContext(), 2132018348);
                                contextRequireContext = b5v.requireContext();
                                i8 = 2132023811;
                            }
                            B5V.A01(b5v, strA0t, C18N.A0t(contextRequireContext, i8), true);
                        }
                        c34820Gfu = b5v.A00;
                        if (c34820Gfu != null) {
                            c34820Gfu.DDQ();
                        }
                    }
                }
                return C0Es.A00;
            case 5:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                BQF bqf = (BQF) this.A01;
                B5D b5d = (B5D) this.A02;
                lithoView = b5d.A00;
                if (lithoView != null) {
                    FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b5d.A03);
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b5d.A02);
                    AbstractC27651CzM abstractC27651CzM3 = b5d.A01;
                    if (abstractC27651CzM3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C22456Alw c22456Alw = bqf.A00;
                    if (c22456Alw == null || (c22454Alu = c22456Alw.A04) == null || (list = (List) c22454Alu.A05) == null) {
                        List list2 = C17700kr.A00;
                        if (c22456Alw != null) {
                            C22454Alu c22454Alu2 = c22456Alw.A04;
                            if (c22454Alu2 == null || (list = (List) c22454Alu2.A03) == null) {
                                list = C17700kr.A00;
                            }
                            c24938Bnr = new C24984Bob(fbUserSessionA0C, abstractC27651CzM3, migColorSchemeA0o, list2, list);
                            lithoView.A11(c24938Bnr);
                        }
                    }
                }
                return C0Es.A00;
            case 6:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                BQF bqf2 = (BQF) this.A01;
                C23356B5c c23356B5c = (C23356B5c) this.A02;
                lithoView = c23356B5c.A00;
                if (lithoView != null) {
                    C0K4 c0k4 = c23356B5c.A05;
                    FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c0k4);
                    MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(c23356B5c.A02);
                    C2ON c2onA01 = C23356B5c.A01(c23356B5c);
                    C2ON c2on = C2ON.A0o;
                    boolean zA1W = C18O.A1W(c2onA01, c2on);
                    C29683Dwc c29683DwcA01 = C29683Dwc.A01(c23356B5c, 25);
                    C28261DSh c28261DShA00 = C28261DSh.A00(c23356B5c, 22);
                    Context contextRequireContext2 = c23356B5c.requireContext();
                    C2ON c2onA012 = C23356B5c.A01(c23356B5c);
                    C22456Alw c22456Alw2 = bqf2.A00;
                    String str2 = c22456Alw2 != null ? c22456Alw2.A0B : null;
                    String string = (c2onA012 != c2on || str2 == null) ? contextRequireContext2.getString(2132026130) : C18O.A0f(contextRequireContext2, str2, 2132026277);
                    C24750yX.A0C(string);
                    Integer numA0k = AbstractC22352AkD.A0k(2132022455);
                    BSa bSa = bqf2.A01;
                    List listA1H = AbstractC16250gj.A1H(new C51286OpT(EnumC34131dQ.A3x, 2132031091, 2132031090), new C51286OpT(EnumC34131dQ.A6d, 2132031086, 2132031085), new C51286OpT(EnumC34131dQ.A3y, 2132031088, 2132031087));
                    if (c22456Alw2 != null) {
                        boolean z = c22456Alw2.A0M;
                        C143036mS c143036mS = (C143036mS) c23356B5c.A04.getValue();
                        FbUserSession fbUserSessionA0C3 = AbstractC165607oQ.A0C(c0k4);
                        Context contextRequireContext3 = c23356B5c.requireContext();
                        int i11 = C23356B5c.A01(c23356B5c) == c2on ? 2132026131 : 2132022456;
                        C24750yX.A0G(fbUserSessionA0C3, 0);
                        String strA0t3 = C18N.A0t(contextRequireContext3, 2132022454);
                        String strA0t4 = C18N.A0t(contextRequireContext3, 2132022453);
                        String strA0s = AbstractC165617oR.A0s(contextRequireContext3, strA0t3, strA0t4, i11);
                        C24750yX.A0C(strA0s);
                        C0DK c0dkA0D = AbstractC22361AkM.A0D(contextRequireContext3, strA0s);
                        AbstractC30254EFd abstractC30254EFdA08 = C143036mS.A08(contextRequireContext3, fbUserSessionA0C3, c143036mS, null, "https://www.facebook.com/terms/");
                        AbstractC30254EFd abstractC30254EFdA082 = C143036mS.A08(contextRequireContext3, fbUserSessionA0C3, c143036mS, null, "https://www.facebook.com/privacy/policy/");
                        c0dkA0D.A06(abstractC30254EFdA08, strA0t3, strA0t3, 33);
                        c0dkA0D.A06(abstractC30254EFdA082, strA0t4, strA0t4, 33);
                        C23958BSv c23958BSv = new C23958BSv(c0dkA0D.A00(), bSa, numA0k, string, listA1H, z);
                        C29Y c29y = C29X.A02;
                        c24938Bnr = new C25041BpW(fbUserSessionA0C2, c23958BSv, AbstractC22360AkL.A0V(null, C29962E3d.A00(c23356B5c, 12)), migColorSchemeA0o2, c28261DShA00, c29683DwcA01, zA1W);
                        lithoView.A11(c24938Bnr);
                    }
                }
                return C0Es.A00;
            case 7:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                E67 e67 = (E67) this.A01;
                if (e67 != null) {
                    if (e67.equals(C28054DJz.A00)) {
                        B5G b5g = (B5G) this.A02;
                        C273418w.A0G(b5g.A02);
                        C0K4 c0k42 = b5g.A05;
                        if (C18N.A1X(C1CO.A05(AbstractC165607oQ.A0C(c0k42)), 72341650291498391L)) {
                            AbstractC27651CzM abstractC27651CzM4 = b5g.A01;
                            if (abstractC27651CzM4 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            String string2 = b5g.requireArguments().getString("UgcProfileCreationLoadingFragment.persona_id");
                            if (string2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            Bundle bundle = b5g.mArguments;
                            Serializable serializable = bundle != null ? bundle.getSerializable("UgcProfileCreationLoadingFragment.entry_point") : null;
                            Serializable serializable2 = serializable instanceof C2ON ? serializable : null;
                            C0C c0c = (C0C) abstractC27651CzM4;
                            if (c0c.A0B != null) {
                                InterfaceC875145m interfaceC875145m = c0c.A04;
                                C24750yX.A0G(interfaceC875145m, 0);
                                B5U b5u = new B5U();
                                Bundle bundleA0G = C18N.A0G();
                                bundleA0G.putString("UgcVisualStyleSelectionFragment.persona_id", string2);
                                bundleA0G.putSerializable("UgcVisualStyleSelectionFragment.entry_point", serializable2);
                                b5u.setArguments(bundleA0G);
                                AbstractC22352AkD.A18(b5u, interfaceC875145m, B5U.__redex_internal_original_name);
                            }
                        } else {
                            C0X0 c0x0 = b5g.mFragmentManager;
                            if (c0x0.A0T() > 0) {
                                c0x0.A0w(((C0A7) c0x0.A0d(0)).A07, false);
                            }
                            if (b5g.getActivity() != null) {
                                FbUserSession fbUserSessionA0C4 = AbstractC165607oQ.A0C(c0k42);
                                C22456Alw c22456AlwA032 = AiBotCreationViewModel.A03(AbstractC22353AkE.A0Z(b5g.A06));
                                String str3 = c22456AlwA032 != null ? c22456AlwA032.A0I : null;
                                c0k42.getValue();
                                AbstractC26265Caa.A00(b5g.requireContext(), fbUserSessionA0C4, str3);
                            }
                        }
                    } else if (e67.equals(C28053DJy.A00)) {
                        B5G b5g2 = (B5G) this.A02;
                        lithoView = b5g2.A00;
                        if (lithoView != null) {
                            c24938Bnr = new C24938Bnr(AbstractC165607oQ.A0C(b5g2.A05), (BSa) AbstractC22353AkE.A0Z(b5g2.A06).A0N.getValue(), AbstractC165627oS.A0o(b5g2.A03), C28261DSh.A00(b5g2, 23));
                            lithoView.A11(c24938Bnr);
                        }
                    } else {
                        if (!(e67 instanceof BUq)) {
                            throw C18N.A16();
                        }
                        B5G b5g3 = (B5G) this.A02;
                        String str4 = ((BUq) e67).A00;
                        Context context = b5g3.getContext();
                        if (context == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Resources resources = context.getResources();
                        C93784aG c93784aG = b5g3.A04;
                        Context context2 = b5g3.getContext();
                        if (context2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C23061AwO c23061AwOA04 = c93784aG.A04(context2);
                        c23061AwOA04.A0J(str4);
                        AbstractC22355AkG.A14(resources, c23061AwOA04, 2132018348);
                        c23061AwOA04.A04();
                        c23061AwOA04.A0F(new DDF(b5g3, 15), resources.getString(2132018346));
                        c23061AwOA04.A06(new DBP(b5g3, 0));
                        AbstractC22355AkG.A17(c23061AwOA04);
                    }
                }
                return C0Es.A00;
            case 8:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                E6A e6a2 = (E6A) this.A01;
                if (e6a2 != null) {
                    B5U b5u2 = (B5U) this.A02;
                    if (e6a2.equals(DK7.A00)) {
                        C34820Gfu c34820Gfu3 = b5u2.A00;
                        if (c34820Gfu3 != null) {
                            c34820Gfu3.DDQ();
                        }
                        B5U.A01(b5u2);
                    } else if (e6a2.equals(DK4.A00)) {
                        String strA0t5 = C18N.A0t(b5u2.requireContext(), 2132018480);
                        c34820GfuA0D = b5u2.A00;
                        if (c34820GfuA0D == null) {
                            c34820GfuA0D = AbstractC22363AkO.A0D(b5u2, strA0t5);
                            b5u2.A00 = c34820GfuA0D;
                        }
                        if (c34820GfuA0D != null) {
                            c34820GfuA0D.ABM();
                        }
                    } else if (e6a2 instanceof BUt) {
                        B5U.A02(b5u2, AbstractC22362AkN.A0z(b5u2), ((BUt) e6a2).A00);
                        c34820Gfu = b5u2.A00;
                        if (c34820Gfu != null) {
                        }
                    }
                }
                return C0Es.A00;
            case 9:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                E69 e69 = (E69) this.A01;
                if (e69 != null) {
                    B5U b5u3 = (B5U) this.A02;
                    if (e69 instanceof BUs) {
                        C34820Gfu c34820Gfu4 = b5u3.A00;
                        if (c34820Gfu4 != null) {
                            c34820Gfu4.DDQ();
                        }
                        AbstractC22353AkE.A0Z(b5u3.A06).A0U.D60(null);
                        AbstractC27651CzM abstractC27651CzM5 = b5u3.A02;
                        if (abstractC27651CzM5 != null) {
                            BUs bUs = (BUs) e69;
                            BPz bPz = bUs.A00;
                            String str5 = bUs.A01;
                            C0C c0c2 = (C0C) abstractC27651CzM5;
                            C18O.A1K(bPz, 0, str5);
                            C0C.A06(c0c2, bPz.A00, bPz.A02, bPz.A01, str5, C22602AoL.A01(c0c2, 15), false);
                        }
                    } else {
                        if (e69.equals(DK3.A00)) {
                            String strA0t6 = C18N.A0t(b5u3.requireContext(), 2132018355);
                            C34820Gfu c34820GfuA0D2 = b5u3.A00;
                            if (c34820GfuA0D2 == null) {
                                c34820GfuA0D2 = AbstractC22363AkO.A0D(b5u3, strA0t6);
                                b5u3.A00 = c34820GfuA0D2;
                            }
                            if (c34820GfuA0D2 != null) {
                                c34820GfuA0D2.ABM();
                            }
                        } else {
                            if (!e69.equals(DK2.A00)) {
                                throw C18N.A16();
                            }
                            B5U.A02(b5u3, AbstractC93744aC.A0k(AbstractC93744aC.A05(b5u3), 2132018354), AbstractC93744aC.A0k(AbstractC93744aC.A05(b5u3), 2132018353));
                            C34820Gfu c34820Gfu5 = b5u3.A00;
                            if (c34820Gfu5 != null) {
                                c34820Gfu5.DDQ();
                            }
                        }
                        AbstractC22353AkE.A0Z(b5u3.A06).A0U.D60(null);
                    }
                }
                return C0Es.A00;
            case 10:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                i3 = 1;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                C23357B5d c23357B5d = (C23357B5d) this.A02;
                interfaceC17500kW = ((C23086Awr) c23357B5d.A0C.getValue()).A05;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 13;
                c43021uj = c23357B5d;
                C22938AuA c22938AuA2 = new C22938AuA(obj3, c43021uj, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c22938AuA2, interfaceC17500kW);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                i6 = 1;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                fragment = (Fragment) this.A02;
                state2 = Lifecycle.State.CREATED;
                obj5 = this.A01;
                interfaceC09350Kg3 = null;
                i7 = 10;
                C22434AlY c22434AlY2 = new C22434AlY(obj5, fragment, interfaceC09350Kg3, i7);
                this.A00 = i6;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state2, c22434AlY2, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 12:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                Object obj6 = this.A01;
                CJH cjh = CJH.A02;
                if (obj6 == cjh) {
                    while (!AbstractC22355AkG.A1a(cjh, ((C23086Awr) ((C23357B5d) this.A02).A0C.getValue()).A02)) {
                    }
                }
                return C0Es.A00;
            case 13:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                i3 = 1;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                C23357B5d c23357B5d2 = (C23357B5d) this.A02;
                interfaceC17500kW = AbstractC22353AkE.A0Z(c23357B5d2.A0A).A0h;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 14;
                c43021uj = c23357B5d2;
                C22938AuA c22938AuA22 = new C22938AuA(obj3, c43021uj, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c22938AuA22, interfaceC17500kW);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 14:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                i6 = 1;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                fragment = (Fragment) this.A02;
                state2 = Lifecycle.State.CREATED;
                obj5 = this.A01;
                interfaceC09350Kg3 = null;
                i7 = 13;
                C22434AlY c22434AlY22 = new C22434AlY(obj5, fragment, interfaceC09350Kg3, i7);
                this.A00 = i6;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state2, c22434AlY22, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 15:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                i3 = 1;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                C23357B5d c23357B5d3 = (C23357B5d) this.A02;
                interfaceC17500kW = AbstractC22353AkE.A0Z(c23357B5d3.A0A).A0Q;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 15;
                c43021uj = c23357B5d3;
                C22938AuA c22938AuA222 = new C22938AuA(obj3, c43021uj, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c22938AuA222, interfaceC17500kW);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 16:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                i6 = 1;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                fragment = (Fragment) this.A02;
                state2 = Lifecycle.State.CREATED;
                obj5 = this.A01;
                interfaceC09350Kg3 = null;
                i7 = 15;
                C22434AlY c22434AlY222 = new C22434AlY(obj5, fragment, interfaceC09350Kg3, i7);
                this.A00 = i6;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state2, c22434AlY222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 17:
                C0AY c0ay2 = C0AY.A02;
                int i18 = this.A00;
                if (i18 == 0) {
                    C0AX.A01(objA03);
                    long j = C23138Axp.A07;
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, j) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                C23138Axp c23138Axp = (C23138Axp) this.A02;
                long j2 = C23138Axp.A07;
                C0WC c0wc = c23138Axp.A05;
                c0wc.D60(C46119Lqo.A00((C46119Lqo) c0wc.getValue(), null, null, null, null, null, AbstractC061104s.A01(((CZ0) this.A01).A01, (Set) ((C46119Lqo) c0wc.getValue()).A02), 31));
                return C0Es.A00;
            case 18:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                C03R c03r = (C03R) this.A01;
                ((C27633Cz0) this.A02).A03.invoke(c03r.first, c03r.second);
                return C0Es.A00;
            case 19:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                E6J e6j = (E6J) this.A01;
                MetaAiDigestFragment metaAiDigestFragment = (MetaAiDigestFragment) this.A02;
                MetaAiDigestFragment.A0A(metaAiDigestFragment, e6j instanceof DKQ);
                boolean z2 = e6j instanceof DKP;
                strA00 = AbstractC165597oP.A00(356);
                if (!z2 && !(e6j instanceof DKQ)) {
                    if (e6j instanceof BV4) {
                        List list3 = ((BV4) e6j).A00;
                        list3.size();
                        CG5 cg5 = metaAiDigestFragment.A00;
                        if (cg5 == null) {
                            C24750yX.A0O("adapter");
                            throw C0RU.createAndThrow();
                        }
                        List list4 = cg5.A01;
                        list4.clear();
                        list4.addAll(list3);
                        cg5.A06();
                        if (!list3.isEmpty()) {
                            MetaAiDigestFragment.A09(metaAiDigestFragment, 0, list3.size());
                        }
                    } else {
                        if (!(e6j instanceof BV3)) {
                            throw C18N.A16();
                        }
                        strA0Z = AbstractC10760Rg.A0Z("Error in digest retrieval: ", ((BV3) e6j).A00);
                        C18960nH.A0E(strA00, strA0Z);
                    }
                }
                return C0Es.A00;
            case 20:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                C4D0 c4d02 = (C4D0) this.A01;
                Object obj7 = this.A02;
                C22436Ala.A03(obj7, c4d02, 11);
                C22436Ala.A03(obj7, c4d02, 12);
                return C0Es.A00;
            case 21:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                c4d0 = (C4D0) this.A01;
                obj4 = this.A02;
                i5 = 14;
                C22436Ala.A03(obj4, c4d0, i5);
                return C0Es.A00;
            case 22:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                HT4 ht4 = (HT4) this.A01;
                if (ht4 == null || (treeJNIA0L2 = ht4.A0L(-1563440934, C23461B9e.class, -404752446)) == null) {
                    return null;
                }
                AbstractC22357AkI.A0Q(((C28432DaP) this.A02).A02).A0H(treeJNIA0L2.getBooleanValue(-298948817));
                return C0Es.A00;
            case 23:
                C0AY c0ay3 = C0AY.A02;
                int i19 = this.A00;
                if (i19 == 0) {
                    C0AX.A01(objA03);
                    C6Z c6z = (C6Z) this.A02;
                    C0WF c0wf = ((C23137Axo) c6z.A05.getValue()).A05;
                    C22376Akc c22376Akc = new C22376Akc(this.A01, c6z, 13);
                    this.A00 = 1;
                    if (c0wf.collect(c22376Akc, this) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case 24:
                c0ay = C0AY.A02;
                int i20 = this.A00;
                i6 = 1;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                fragment = (Fragment) this.A02;
                state2 = Lifecycle.State.CREATED;
                obj5 = this.A01;
                interfaceC09350Kg3 = null;
                i7 = 23;
                C22434AlY c22434AlY2222 = new C22434AlY(obj5, fragment, interfaceC09350Kg3, i7);
                this.A00 = i6;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state2, c22434AlY2222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 25:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                c4d0 = (C4D0) this.A01;
                obj4 = this.A02;
                i5 = 25;
                C22436Ala.A03(obj4, c4d0, i5);
                return C0Es.A00;
            case 26:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                c4d0 = (C4D0) this.A01;
                obj4 = this.A02;
                i5 = 27;
                C22436Ala.A03(obj4, c4d0, i5);
                return C0Es.A00;
            case 27:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                c4d0 = (C4D0) this.A01;
                obj4 = this.A02;
                i5 = 29;
                C22436Ala.A03(obj4, c4d0, i5);
                return C0Es.A00;
            case 28:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                HT4 ht42 = (HT4) this.A01;
                boolean z3 = false;
                if (ht42 != null && (treeJNIA0L = ht42.A0L(-92020863, B9X.class, 1305391942)) != null && treeJNIA0L.getBooleanValue(-1244194300)) {
                    z3 = true;
                }
                if (!z3) {
                    C18960nH.A0E("MemuSettingFragmentViewModel", "deleting MEmu profile was not completely successful");
                }
                C23098Ax4.A00((C23098Ax4) this.A02, null, U5H.A01, !z3, true);
                return C0Es.A00;
            case 29:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                C23098Ax4 c23098Ax4 = (C23098Ax4) this.A02;
                C0WC c0wc2 = c23098Ax4.A06;
                Set set = (Set) this.A01;
                do {
                    value = c0wc2.getValue();
                    btg = (BTG) value;
                    List list5 = (List) btg.A00;
                    arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj8 : list5) {
                        AbstractC22358AkJ.A1W(((C23944BRv) obj8).A01, obj8, arrayListA0t, set);
                    }
                } while (!c0wc2.AH4(value, BTG.A00(TSj.A00(arrayListA0t), btg.A02, btg.A03, false, btg.A01)));
                c23098Ax4.A01();
                return C0Es.A00;
            case 30:
                C0AY c0ay4 = C0AY.A02;
                int i21 = this.A00;
                if (i21 == 0) {
                    C0AX.A01(objA03);
                    CSB csb = (CSB) ((C23098Ax4) this.A02).A04.getValue();
                    List list6 = (List) this.A01;
                    this.A00 = 1;
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                    FbUserSession fbUserSession3 = csb.A01;
                    c58472jeA0H.A0A("user_id", ((FbUserSessionImpl) fbUserSession3).A02);
                    c58472jeA0H.A0B("photo_ids", list6);
                    graphQlQueryParamSetA0U.A01(c58472jeA0H, "data");
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(B9W.class, "DeleteMEmuProfilePhotos", null, null, "fbandroid", 128679080, 0, 3711848541L, 3711848541L, false, true));
                    C24750yX.A0G(fbUserSession3, 0);
                    objA03 = C28018DIp.A00(c99824lLA02, AbstractC99564kv.A00(csb.A00, fbUserSession3, C0RG.A0C), AbstractC22360AkL.A0w(this), 7);
                    if (objA03 == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i21 != 1) {
                        if (i21 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA03);
                        c25860CHg = new C25860CHg(C0Es.A00);
                        if (!(c25860CHg instanceof C25860CHg)) {
                            if (!(c25860CHg instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            strA00 = "MemuSettingFragmentViewModel";
                            strA0Z = "Failed to delete extended capture images";
                            C18960nH.A0E(strA00, strA0Z);
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA03);
                }
                c25860CHg = (JGU) objA03;
                Object obj9 = this.A02;
                if (!(c25860CHg instanceof C25860CHg)) {
                    if (!(c25860CHg instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    if (!(c25860CHg instanceof C25860CHg)) {
                    }
                    return C0Es.A00;
                }
                Set setA0x = AbstractC12100Xa.A0x((Iterable) ((C25860CHg) c25860CHg).A00);
                AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                C22434AlY c22434AlY3 = new C22434AlY(setA0x, obj9, null, 29);
                this.A00 = 2;
                if (AbstractC42681u7.A00(this, abstractC63382trA00, c22434AlY3) == c0ay4) {
                    return c0ay4;
                }
                c25860CHg = new C25860CHg(C0Es.A00);
                if (!(c25860CHg instanceof C25860CHg)) {
                }
                return C0Es.A00;
            case 31:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                ((Function1) this.A02).invoke(this.A01);
                return C0Es.A00;
            case 32:
                C0AY c0ay5 = C0AY.A02;
                int i22 = this.A00;
                if (i22 == 0) {
                    C0AX.A01(objA03);
                    B4A b4a = (B4A) this.A02;
                    ScenesRPGInfoLoader scenesRPGInfoLoader = (ScenesRPGInfoLoader) C273418w.A0D(b4a.A02);
                    Number number = (Number) b4a.A06.getValue();
                    if (number == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String strValueOf = String.valueOf(number.longValue());
                    this.A00 = 1;
                    objA03 = scenesRPGInfoLoader.A02(strValueOf, this);
                    if (objA03 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                if (AnonymousClass001.A1U(objA03)) {
                    AbstractC22360AkL.A11((Fragment) this.A02);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C0AY c0ay6 = C0AY.A02;
                int i23 = this.A00;
                if (i23 == 0) {
                    C0AX.A01(objA03);
                    B4A b4a2 = (B4A) this.A02;
                    EnumC25904CJc enumC25904CJc = (EnumC25904CJc) b4a2.A07.getValue();
                    this.A00 = 1;
                    C34801ek c34801ek = (C34801ek) C272118f.A01(66034);
                    int iOrdinal = enumC25904CJc.ordinal();
                    if (iOrdinal == 0) {
                        ScenesRPGInfoLoader scenesRPGInfoLoader2 = (ScenesRPGInfoLoader) C273418w.A0D(b4a2.A02);
                        b4a2.requireContext();
                        objA03 = scenesRPGInfoLoader2.A03(this, AbstractC22358AkJ.A0C(b4a2.A04));
                    } else {
                        if (iOrdinal != 1 && iOrdinal != 2) {
                            throw C18N.A16();
                        }
                        AnonymousClass473 anonymousClass473 = (AnonymousClass473) b4a2.A05.getValue();
                        C0K4 c0k43 = b4a2.A04;
                        boolean zA05 = c34801ek.A05(anonymousClass473, String.valueOf(AbstractC22358AkJ.A0C(c0k43)));
                        ScenesRPGInfoLoader scenesRPGInfoLoader3 = (ScenesRPGInfoLoader) C273418w.A0D(b4a2.A02);
                        if (zA05) {
                            b4a2.requireContext();
                            objA03 = scenesRPGInfoLoader3.A00(enumC25904CJc, this, AbstractC22358AkJ.A0C(c0k43));
                        } else {
                            b4a2.requireContext();
                            Number number2 = (Number) b4a2.A06.getValue();
                            if (number2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            objA03 = scenesRPGInfoLoader3.A01(String.valueOf(number2.longValue()), this);
                        }
                    }
                    if (objA03 == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                ((LithoView) this.A01).A10(B4A.A01((C23951BSo) objA03, (B4A) this.A02));
                return C0Es.A00;
            case 34:
                C0AY c0ay7 = C0AY.A02;
                int i24 = this.A00;
                if (i24 == 0) {
                    C0AX.A01(objA03);
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A01;
                    C43021uj c43021uj2 = (C43021uj) this.A02;
                    Function0 function0 = c43021uj2.A01;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    Function0 function02 = c43021uj2.A02;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    if (metaAiRsysSdkRealTimeSession != null) {
                        InterfaceC12090Wz interfaceC12090Wz = (InterfaceC12090Wz) metaAiRsysSdkRealTimeSession.A0D.getValue();
                        C22376Akc c22376Akc2 = new C22376Akc(metaAiRsysSdkRealTimeSession, c43021uj2, 14);
                        this.A00 = 1;
                        if (interfaceC12090Wz.collect(c22376Akc2, this) == c0ay7) {
                            return c0ay7;
                        }
                    }
                    return C0Es.A00;
                }
                if (i24 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1 && i25 == 2) {
                        C0AX.A01(objA03);
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                Object obj10 = this.A01;
                AbstractC63382tr abstractC63382trA002 = AbstractC43031uk.A00();
                Object obj11 = this.A02;
                if (obj10 == null) {
                    C22436Ala c22436Ala = new C22436Ala(obj11, null, 35);
                    this.A00 = 1;
                    objA00 = AbstractC42681u7.A00(this, abstractC63382trA002, c22436Ala);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C22436Ala c22436Ala2 = new C22436Ala(obj11, null, 36);
                this.A00 = 2;
                if (AbstractC42681u7.A00(this, abstractC63382trA002, c22436Ala2) == c0ay) {
                    return c0ay;
                }
                C43021uj c43021uj3 = (C43021uj) this.A02;
                C0BC c0bcA01 = C0BB.A01(new C29055DmI(2, null), c43021uj3.A0P, c43021uj3.A0b);
                C22412AlC c22412AlCA00 = C22412AlC.A00(c43021uj3, 29);
                this.A00 = 3;
                objA00 = c0bcA01.collect(c22412AlCA00, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 36:
                c0ay = C0AY.A02;
                int i26 = this.A00;
                i3 = 1;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                C43021uj c43021uj4 = (C43021uj) this.A02;
                interfaceC17500kW = c43021uj4.A0P;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 22;
                c43021uj = c43021uj4;
                C22938AuA c22938AuA2222 = new C22938AuA(obj3, c43021uj, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c22938AuA2222, interfaceC17500kW);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                C43021uj c43021uj5 = (C43021uj) this.A02;
                InterfaceC17500kW interfaceC17500kWA01 = AbstractC07440Ax.A01(c43021uj5.A0D);
                C29039Dm1 c29039Dm1 = new C29039Dm1((InterfaceC30159EAt) this.A01, c43021uj5, null);
                this.A00 = 1;
                objA00 = C0B1.A00(this, c29039Dm1, interfaceC17500kWA01);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay = C0AY.A02;
                int i28 = this.A00;
                i3 = 1;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                C43021uj c43021uj6 = (C43021uj) this.A02;
                interfaceC17500kW = c43021uj6.A0Y;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 24;
                c43021uj = c43021uj6;
                C22938AuA c22938AuA22222 = new C22938AuA(obj3, c43021uj, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c22938AuA22222, interfaceC17500kW);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = (MetaAiRsysSdkRealTimeSession) this.A01;
                if (metaAiRsysSdkRealTimeSession2 != null) {
                    C0WF c0wf2 = AbstractC22355AkG.A0h(metaAiRsysSdkRealTimeSession2).A08;
                    Fragment fragment2 = (Fragment) this.A02;
                    C0B1.A03(LifecycleOwnerKt.getLifecycleScope(fragment2), new AnonymousClass189((Function2) new C22436Ala(fragment2, null, 38), (InterfaceC17500kW) c0wf2, 4));
                    C0B1.A03(LifecycleOwnerKt.getLifecycleScope(fragment2), new AnonymousClass189((Function2) new C22436Ala(fragment2, null, 39), (InterfaceC17500kW) ((C27333Csr) metaAiRsysSdkRealTimeSession2.A0H.getValue()).A02, 4));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                C4D0 c4d03 = (C4D0) this.A01;
                C23332B4b c23332B4b = (C23332B4b) this.A02;
                C273418w.A0G(c23332B4b.A02);
                if (C18N.A1X(C1CO.A0A(c23332B4b.A08.getValue()), 36323964352418843L)) {
                    C22436Ala.A03(c23332B4b, c4d03, 37);
                }
                C22436Ala.A03(c23332B4b, c4d03, 40);
                C22436Ala.A03(c23332B4b, c4d03, 41);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c0ay = C0AY.A02;
                int i29 = this.A00;
                i = 1;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                lifecycle = ((LifecycleOwner) this.A01).getLifecycle();
                state = Lifecycle.State.STARTED;
                obj2 = this.A02;
                interfaceC09350Kg = null;
                i2 = 2;
                C22429AlT c22429AlT = new C22429AlT(obj2, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c22429AlT, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C0AY c0ay8 = C0AY.A02;
                int i30 = this.A00;
                if (i30 == 0) {
                    C0AX.A01(objA03);
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession3 = (MetaAiRsysSdkRealTimeSession) this.A01;
                    if (metaAiRsysSdkRealTimeSession3 == null) {
                        C28358DWb c28358DWb = (C28358DWb) this.A02;
                        int i31 = C28358DWb.A0c;
                        davA0e = AbstractC22356AkH.A0d(c28358DWb);
                        davA0e.A05(null);
                        return C0Es.A00;
                    }
                    InterfaceC12090Wz interfaceC12090Wz2 = (InterfaceC12090Wz) metaAiRsysSdkRealTimeSession3.A0D.getValue();
                    C22412AlC c22412AlCA002 = C22412AlC.A00(this.A02, 37);
                    this.A00 = 1;
                    if (interfaceC12090Wz2.collect(c22412AlCA002, this) == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0ay = C0AY.A02;
                int i32 = this.A00;
                i = 1;
                if (i32 != 0) {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                lifecycle = ((LifecycleOwner) this.A01).getLifecycle();
                state = Lifecycle.State.STARTED;
                obj2 = this.A02;
                interfaceC09350Kg = null;
                i2 = 3;
                C22429AlT c22429AlT2 = new C22429AlT(obj2, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c22429AlT2, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 44:
                C0AY c0ay9 = C0AY.A02;
                int i33 = this.A00;
                if (i33 == 0) {
                    C0AX.A01(objA03);
                    C28358DWb c28358DWb2 = (C28358DWb) this.A02;
                    int i34 = C28358DWb.A0c;
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = AbstractC22361AkM.A0f(c28358DWb2.A04).Ahw();
                    if (metaAiRsysSdkRealTimeSessionAhw != null) {
                        this.A00 = 1;
                        if (metaAiRsysSdkRealTimeSessionAhw.A00(null, this) == c0ay9) {
                            return c0ay9;
                        }
                    }
                } else {
                    if (i33 != 1) {
                        if (i33 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA03);
                        C28358DWb.A02((BT1) this.A01, (C28358DWb) this.A02);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA03);
                }
                this.A00 = 2;
                if (AbstractC22357AkI.A0m(this) == c0ay9) {
                    return c0ay9;
                }
                C28358DWb.A02((BT1) this.A01, (C28358DWb) this.A02);
                return C0Es.A00;
            case 45:
                c0ay = C0AY.A02;
                int i35 = this.A00;
                i = 1;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                lifecycle = ((LifecycleOwner) this.A01).getLifecycle();
                state = Lifecycle.State.STARTED;
                obj2 = this.A02;
                interfaceC09350Kg = null;
                i2 = 4;
                C22429AlT c22429AlT22 = new C22429AlT(obj2, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c22429AlT22, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 46:
                C0AY c0ay10 = C0AY.A02;
                int i36 = this.A00;
                if (i36 == 0) {
                    C0AX.A01(objA03);
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession4 = (MetaAiRsysSdkRealTimeSession) this.A01;
                    if (metaAiRsysSdkRealTimeSession4 == null) {
                        DWZ dwz = (DWZ) this.A02;
                        int i37 = DWZ.A0Z;
                        davA0e = AbstractC22356AkH.A0e(dwz);
                        davA0e.A05(null);
                        return C0Es.A00;
                    }
                    InterfaceC12090Wz interfaceC12090Wz3 = (InterfaceC12090Wz) metaAiRsysSdkRealTimeSession4.A0D.getValue();
                    C22412AlC c22412AlCA003 = C22412AlC.A00(this.A02, 39);
                    this.A00 = 1;
                    if (interfaceC12090Wz3.collect(c22412AlCA003, this) == c0ay10) {
                        return c0ay10;
                    }
                } else {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case 47:
                c0ay = C0AY.A02;
                int i38 = this.A00;
                i = 1;
                if (i38 != 0) {
                    if (i38 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                lifecycle = ((LifecycleOwner) this.A01).getLifecycle();
                state = Lifecycle.State.STARTED;
                obj2 = this.A02;
                interfaceC09350Kg = null;
                i2 = 5;
                C22429AlT c22429AlT222 = new C22429AlT(obj2, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c22429AlT222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                C80113nm c80113nm = (C80113nm) this.A01;
                int i39 = DWZ.A0Z;
                AbstractC22363AkO.A1S(c80113nm);
                ((DWZ) this.A02).DAn(false);
                return C0Es.A00;
            default:
                c0ay = C0AY.A02;
                int i40 = this.A00;
                i = 1;
                if (i40 != 0) {
                    if (i40 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                lifecycle = ((LifecycleOwner) this.A01).getLifecycle();
                state = Lifecycle.State.STARTED;
                obj2 = this.A02;
                interfaceC09350Kg = null;
                i2 = 13;
                C22429AlT c22429AlT2222 = new C22429AlT(obj2, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c22429AlT2222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22434AlY(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f907$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }
}
