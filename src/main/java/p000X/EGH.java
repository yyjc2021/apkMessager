package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class EGH extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1653$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public EGH(Object obj, int i) {
        super(0);
        this.f1653$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new EGH(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x017c  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        ImageView.ScaleType scaleType;
        Integer numValueOf;
        int iBIn;
        LayerDrawable layerDrawableA01;
        LayerDrawable layerDrawableA012;
        Function1 function1;
        int iValueOf;
        int i;
        int i2;
        int i3;
        boolean z;
        LayerDrawable layerDrawableA04;
        LayerDrawable layerDrawableA07;
        LayerDrawable layerDrawableA042;
        int i4;
        int i5;
        Function1 function12;
        Integer numValueOf2;
        int iBIn2;
        Integer numValueOf3;
        int iBIn3;
        View view;
        String str;
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        boolean z2;
        C176178Kg c176178Kg;
        Runnable runnableC21509APl;
        Function0 function0;
        G8P g8p;
        Integer num;
        switch (this.f1653$t) {
            case 0:
                C189968xA c189968xA = (C189968xA) this.A00;
                C30389EKx c30389EKxA01 = C189968xA.A01(c189968xA);
                Context context = c189968xA.A00;
                Resources resourcesA0F = C18N.A0F(context);
                boolean zA00 = C189968xA.A00(c189968xA).A00();
                scaleType = null;
                MigColorScheme migColorSchemeA01 = C30389EKx.A01(c30389EKxA01);
                if (zA00) {
                    numValueOf = Integer.valueOf(migColorSchemeA01.Abg());
                    iBIn = C30389EKx.A01(c30389EKxA01).AYk();
                } else {
                    numValueOf = Integer.valueOf(migColorSchemeA01.AYk());
                    iBIn = C30389EKx.A01(c30389EKxA01).BIn();
                }
                Integer numValueOf4 = Integer.valueOf(iBIn);
                int iIntValue = numValueOf.intValue();
                int iIntValue2 = numValueOf4.intValue();
                C45761zk c45761zkA0D = AbstractC165617oR.A0D(c30389EKxA01.A02);
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A17;
                layerDrawableA01 = AbstractC36567HYw.A01(c45761zkA0D.A0A(enumC34131dQ, iIntValue), AbstractC36567HYw.A00(resourcesA0F, iIntValue2));
                C30389EKx c30389EKxA012 = C189968xA.A01(c189968xA);
                Resources resourcesA0F2 = C18N.A0F(context);
                C189968xA.A00(c189968xA).A00();
                layerDrawableA012 = AbstractC36567HYw.A01(AbstractC165617oR.A0D(c30389EKxA012.A02).A0A(enumC34131dQ, C30389EKx.A01(c30389EKxA012).Ak7()), AbstractC36567HYw.A00(resourcesA0F2, C30389EKx.A01(c30389EKxA012).BIn()));
                function1 = C36232HKi.A00;
                iValueOf = 2132031934;
                i = R.id._name_removed__res_0x7f0b037c;
                i2 = 2132031920;
                return new C56309S0b(layerDrawableA01, layerDrawableA012, scaleType, iValueOf, iValueOf, function1, i, i2);
            case 1:
                C189968xA c189968xA2 = (C189968xA) this.A00;
                C30389EKx c30389EKxA013 = C189968xA.A01(c189968xA2);
                Context context2 = c189968xA2.A00;
                scaleType = null;
                layerDrawableA01 = c30389EKxA013.A04(C18N.A0F(context2), false);
                layerDrawableA012 = C189968xA.A01(c189968xA2).A04(C18N.A0F(context2), true);
                i3 = 2132031936;
                function1 = C36233HKj.A00;
                iValueOf = Integer.valueOf(i3);
                i = R.id._name_removed__res_0x7f0b037c;
                i2 = 2132031931;
                return new C56309S0b(layerDrawableA01, layerDrawableA012, scaleType, iValueOf, iValueOf, function1, i, i2);
            case 2:
                C189968xA c189968xA3 = (C189968xA) this.A00;
                C30389EKx c30389EKxA014 = C189968xA.A01(c189968xA3);
                Context context3 = c189968xA3.A00;
                Resources resources = context3.getResources();
                C24750yX.A0C(resources);
                z = false;
                layerDrawableA04 = c30389EKxA014.A04(resources, false);
                C30389EKx c30389EKxA015 = C189968xA.A01(c189968xA3);
                Resources resources2 = context3.getResources();
                C24750yX.A0C(resources2);
                layerDrawableA07 = c30389EKxA015.A07(resources2, C189968xA.A00(c189968xA3).A00(), false);
                C30389EKx c30389EKxA016 = C189968xA.A01(c189968xA3);
                Resources resources3 = context3.getResources();
                C24750yX.A0C(resources3);
                layerDrawableA042 = c30389EKxA016.A04(resources3, true);
                i4 = 2132031935;
                i5 = 2132031938;
                function12 = ELM.A00;
                Integer numValueOf5 = Integer.valueOf(i4);
                return new S1N(layerDrawableA04, layerDrawableA042, layerDrawableA07, null, numValueOf5, Integer.valueOf(i5), numValueOf5, function12, R.id._name_removed__res_0x7f0b037c, 2132031931, z, z);
            case 3:
                C189968xA c189968xA4 = (C189968xA) this.A00;
                C30389EKx c30389EKxA017 = C189968xA.A01(c189968xA4);
                Context context4 = c189968xA4.A00;
                scaleType = null;
                layerDrawableA01 = c30389EKxA017.A06(C18N.A0F(context4), false);
                layerDrawableA012 = C189968xA.A01(c189968xA4).A06(C18N.A0F(context4), true);
                function1 = C36234HKk.A00;
                iValueOf = 2132031937;
                i = R.id._name_removed__res_0x7f0b037c;
                i2 = 2132031925;
                return new C56309S0b(layerDrawableA01, layerDrawableA012, scaleType, iValueOf, iValueOf, function1, i, i2);
            case 4:
                C189968xA c189968xA5 = (C189968xA) this.A00;
                C30389EKx c30389EKxA018 = C189968xA.A01(c189968xA5);
                Context context5 = c189968xA5.A00;
                scaleType = null;
                layerDrawableA01 = c30389EKxA018.A07(C18N.A0F(context5), C189968xA.A00(c189968xA5).A00(), false);
                layerDrawableA012 = C189968xA.A01(c189968xA5).A07(C18N.A0F(context5), C189968xA.A00(c189968xA5).A00(), true);
                i3 = 2132031940;
                function1 = C36235HKl.A00;
                iValueOf = Integer.valueOf(i3);
                i = R.id._name_removed__res_0x7f0b037c;
                i2 = 2132031931;
                return new C56309S0b(layerDrawableA01, layerDrawableA012, scaleType, iValueOf, iValueOf, function1, i, i2);
            case 5:
                C189968xA c189968xA6 = (C189968xA) this.A00;
                C30389EKx c30389EKxA019 = C189968xA.A01(c189968xA6);
                Context context6 = c189968xA6.A00;
                z = false;
                layerDrawableA04 = c30389EKxA019.A06(C18N.A0F(context6), false);
                layerDrawableA07 = C189968xA.A01(c189968xA6).A07(C18N.A0F(context6), C189968xA.A00(c189968xA6).A00(), false);
                layerDrawableA042 = C189968xA.A01(c189968xA6).A06(C18N.A0F(context6), true);
                i4 = 2132031939;
                i5 = 2132031938;
                function12 = C36236HKm.A00;
                Integer numValueOf52 = Integer.valueOf(i4);
                return new S1N(layerDrawableA04, layerDrawableA042, layerDrawableA07, null, numValueOf52, Integer.valueOf(i5), numValueOf52, function12, R.id._name_removed__res_0x7f0b037c, 2132031931, z, z);
            case 6:
                C189968xA c189968xA7 = (C189968xA) this.A00;
                C189968xA.A01(c189968xA7);
                Resources resources4 = c189968xA7.A00.getResources();
                C24750yX.A0C(resources4);
                boolean zA01 = C189968xA.A00(c189968xA7).A01();
                int i6 = C01903.halo_end_call_red_btm_circular;
                if (zA01) {
                    i6 = C01903.halo_end_call_red_btm_circular_active_control;
                }
                C36562HYp c36562HYp = new C36562HYp(i6, 0);
                C36562HYp c36562HYp2 = new C36562HYp(C01903.phone_end_18dp, 0);
                Drawable drawableA03 = AbstractC36561HYo.A03(resources4, null, c36562HYp, c36562HYp, c36562HYp, c36562HYp, c36562HYp2, c36562HYp2, c36562HYp2, c36562HYp2, android.R.attr.state_selected, true, false, false, false);
                return new C56309S0b(drawableA03, drawableA03, null, 2132031922, 2132031922, EL2.A00, R.id._name_removed__res_0x7f0b037e, 2132031922);
            case 7:
                C189968xA c189968xA8 = (C189968xA) this.A00;
                C30389EKx c30389EKxA0110 = C189968xA.A01(c189968xA8);
                Context context7 = c189968xA8.A00;
                Resources resources5 = context7.getResources();
                C24750yX.A0C(resources5);
                C0M4 c0m4 = c189968xA8.A04.A00;
                c0m4.get();
                EnumC34131dQ enumC34131dQ2 = C189668wa.A00() ? EnumC34131dQ.A6k : EnumC34131dQ.A5i;
                LayerDrawable layerDrawableA013 = AbstractC36567HYw.A01(AbstractC165617oR.A0D(c30389EKxA0110.A02).A0A(enumC34131dQ2, C30389EKx.A01(c30389EKxA0110).AYk()), AbstractC36567HYw.A00(resources5, C30389EKx.A01(c30389EKxA0110).BIn()));
                C30389EKx c30389EKxA0111 = C189968xA.A01(c189968xA8);
                Resources resources6 = context7.getResources();
                C24750yX.A0C(resources6);
                c0m4.get();
                return new C56309S0b(layerDrawableA013, AbstractC36567HYw.A01(AbstractC165617oR.A0D(c30389EKxA0111.A02).A0A(C189668wa.A00() ? EnumC34131dQ.A6k : EnumC34131dQ.A5i, C30389EKx.A01(c30389EKxA0111).Ak7()), AbstractC36567HYw.A00(resources6, C30389EKx.A01(c30389EKxA0111).BIn())), null, 2132031941, 2132031941, ELE.A00, R.id._name_removed__res_0x7f0b037f, 2132031924);
            case 8:
                C189968xA c189968xA9 = (C189968xA) this.A00;
                C30389EKx c30389EKxA0112 = C189968xA.A01(c189968xA9);
                Context context8 = c189968xA9.A00;
                Resources resources7 = context8.getResources();
                C24750yX.A0C(resources7);
                int iAYk = C30389EKx.A01(c30389EKxA0112).AYk();
                GradientDrawable gradientDrawableA00 = AbstractC36567HYw.A00(resources7, C30389EKx.A01(c30389EKxA0112).BIn());
                C45761zk c45761zkA0D2 = AbstractC165617oR.A0D(c30389EKxA0112.A02);
                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A55;
                LayerDrawable layerDrawableA014 = AbstractC36567HYw.A01(c45761zkA0D2.A0A(enumC34131dQ3, iAYk), gradientDrawableA00);
                C30389EKx c30389EKxA0113 = C189968xA.A01(c189968xA9);
                Resources resources8 = context8.getResources();
                C24750yX.A0C(resources8);
                boolean zA002 = C189968xA.A00(c189968xA9).A00();
                MigColorScheme migColorSchemeA012 = C30389EKx.A01(c30389EKxA0113);
                if (zA002) {
                    numValueOf2 = Integer.valueOf(migColorSchemeA012.Ajl());
                    iBIn2 = C30389EKx.A01(c30389EKxA0113).AYk();
                } else {
                    numValueOf2 = Integer.valueOf(migColorSchemeA012.AYk());
                    iBIn2 = C30389EKx.A01(c30389EKxA0113).BIn();
                }
                Integer numValueOf6 = Integer.valueOf(iBIn2);
                LayerDrawable layerDrawableA015 = AbstractC36567HYw.A01(AbstractC165617oR.A0D(c30389EKxA0113.A02).A0B(EnumC34131dQ.A57, EnumC45771zl.SIZE_32, numValueOf2.intValue()), AbstractC36567HYw.A00(resources8, numValueOf6.intValue()));
                C30389EKx c30389EKxA0114 = C189968xA.A01(c189968xA9);
                Resources resources9 = context8.getResources();
                C24750yX.A0C(resources9);
                return new S1N(layerDrawableA014, AbstractC36567HYw.A01(AbstractC165617oR.A0D(c30389EKxA0114.A02).A0A(enumC34131dQ3, C30389EKx.A01(c30389EKxA0114).Ak7()), AbstractC36567HYw.A00(resources9, C30389EKx.A01(c30389EKxA0114).BIn())), layerDrawableA015, null, 2132028969, 2132028970, 2132031958, ELD.A00, R.id._name_removed__res_0x7f0b0380, 2132031927, true, true);
            case 9:
                C189968xA c189968xA10 = (C189968xA) this.A00;
                C30389EKx c30389EKxA0115 = C189968xA.A01(c189968xA10);
                Context context9 = c189968xA10.A00;
                return new S1N(c30389EKxA0115.A05(C18N.A0F(context9), false), C189968xA.A01(c189968xA10).A05(C18N.A0F(context9), true), C189968xA.A01(c189968xA10).A05(C18N.A0F(context9), false), null, 2132032433, 2132032434, 2132032432, C36237HKn.A00, R.id._name_removed__res_0x7f0b0384, 2132031923, false, false);
            case 10:
                C189968xA c189968xA11 = (C189968xA) this.A00;
                C30389EKx c30389EKxA0116 = C189968xA.A01(c189968xA11);
                Context context10 = c189968xA11.A00;
                scaleType = null;
                layerDrawableA01 = c30389EKxA0116.A05(C18N.A0F(context10), false);
                layerDrawableA012 = C189968xA.A01(c189968xA11).A05(C18N.A0F(context10), true);
                function1 = C36238HKo.A00;
                iValueOf = 2132032432;
                i = R.id._name_removed__res_0x7f0b0384;
                i2 = 2132031923;
                return new C56309S0b(layerDrawableA01, layerDrawableA012, scaleType, iValueOf, iValueOf, function1, i, i2);
            case 11:
                C189968xA c189968xA12 = (C189968xA) this.A00;
                C30389EKx c30389EKxA0117 = C189968xA.A01(c189968xA12);
                Context context11 = c189968xA12.A00;
                Resources resources10 = context11.getResources();
                C24750yX.A0C(resources10);
                boolean zA003 = C189968xA.A00(c189968xA12).A00();
                MigColorScheme migColorSchemeA013 = C30389EKx.A01(c30389EKxA0117);
                if (zA003) {
                    numValueOf3 = Integer.valueOf(migColorSchemeA013.Abg());
                    iBIn3 = C30389EKx.A01(c30389EKxA0117).AYk();
                } else {
                    numValueOf3 = Integer.valueOf(migColorSchemeA013.AYk());
                    iBIn3 = C30389EKx.A01(c30389EKxA0117).BIn();
                }
                Integer numValueOf7 = Integer.valueOf(iBIn3);
                int iIntValue3 = numValueOf3.intValue();
                int iIntValue4 = numValueOf7.intValue();
                C45761zk c45761zkA0D3 = AbstractC165617oR.A0D(c30389EKxA0117.A02);
                EnumC34131dQ enumC34131dQ4 = EnumC34131dQ.A1U;
                LayerDrawable layerDrawableA016 = AbstractC36567HYw.A01(c45761zkA0D3.A0A(enumC34131dQ4, iIntValue3), AbstractC36567HYw.A00(resources10, iIntValue4));
                C30389EKx c30389EKxA0118 = C189968xA.A01(c189968xA12);
                Resources resources11 = context11.getResources();
                C24750yX.A0C(resources11);
                LayerDrawable layerDrawableA017 = AbstractC36567HYw.A01(AbstractC165617oR.A0D(c30389EKxA0118.A02).A0B(EnumC34131dQ.A1V, EnumC45771zl.SIZE_32, C30389EKx.A01(c30389EKxA0118).AYk()), AbstractC36567HYw.A00(resources11, C30389EKx.A01(c30389EKxA0118).BIn()));
                C30389EKx c30389EKxA0119 = C189968xA.A01(c189968xA12);
                Resources resources12 = context11.getResources();
                C24750yX.A0C(resources12);
                C189968xA.A00(c189968xA12).A00();
                return new S1N(layerDrawableA016, AbstractC36567HYw.A01(AbstractC165617oR.A0D(c30389EKxA0119.A02).A0A(enumC34131dQ4, C30389EKx.A01(c30389EKxA0119).Ak7()), AbstractC36567HYw.A00(resources12, C30389EKx.A01(c30389EKxA0119).BIn())), layerDrawableA017, null, 2132031945, 2132031944, 2132031962, EL9.A00, R.id._name_removed__res_0x7f0b0385, 2132031932, false, true);
            case 12:
                c176178Kg = (C176178Kg) this.A00;
                runnableC21509APl = new RunnableC21509APl(c176178Kg);
                C176178Kg.A02(c176178Kg, runnableC21509APl);
                return C0Es.A00;
            case 13:
                c176178Kg = (C176178Kg) this.A00;
                runnableC21509APl = new RunnableC35987HAh(c176178Kg);
                C176178Kg.A02(c176178Kg, runnableC21509APl);
                return C0Es.A00;
            case 14:
                c176178Kg = (C176178Kg) this.A00;
                runnableC21509APl = new RunnableC35988HAi(c176178Kg);
                C176178Kg.A02(c176178Kg, runnableC21509APl);
                return C0Es.A00;
            case 15:
                C189978xB c189978xB = (C189978xB) this.A00;
                return new C59147TjB(c189978xB.A04, c189978xB.A05);
            case 16:
                C189978xB c189978xB2 = (C189978xB) this.A00;
                return new C59149TjD(c189978xB2.A04, c189978xB2.A05, false);
            case 17:
                C189978xB c189978xB3 = (C189978xB) this.A00;
                return new C59149TjD(c189978xB3.A04, c189978xB3.A05, true);
            case 18:
                C189978xB c189978xB4 = (C189978xB) this.A00;
                return new S0Z(c189978xB4.A04, c189978xB4.A05);
            case 19:
                C189978xB c189978xB5 = (C189978xB) this.A00;
                return new C59148TjC(c189978xB5.A04, c189978xB5.A05);
            case 20:
                AbstractC272018e.A05(164111);
                C8J1.A01(null);
                AbstractC175878It.A01(null, "DrawerPrimaryControls");
                throw AnonymousClass001.A0R("getContext");
            case 21:
                view = null;
                str = "DrawerSecondaryControls";
                return AbstractC175878It.A01(view, str);
            case 22:
                AbstractC272018e.A05(164112);
                C8J1.A01(null);
                throw AnonymousClass001.A0R("fbUserSession$delegate");
            case 23:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36324870589601747L;
                return C18P.A0b(interfaceC90164IoA08, j);
            case 24:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36324870589667284L;
                return C18P.A0b(interfaceC90164IoA08, j);
            case 25:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36324870589536210L;
                return C18P.A0b(interfaceC90164IoA08, j);
            case 26:
                Ff3 ff3 = (Ff3) this.A00;
                if (C18P.A1Z(ff3.A03) || C18P.A1Z(ff3.A01)) {
                    z2 = true;
                } else {
                    z2 = false;
                    if (C18P.A1Z(ff3.A02)) {
                    }
                }
                return Boolean.valueOf(z2);
            case 27:
                view = (View) this.A00;
                str = "AddParticipantsView";
                return AbstractC175878It.A01(view, str);
            case 28:
                ((C24852BmT) this.A00).A05.A0d(false);
                return C0Es.A00;
            case 29:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 30:
                g8p = ((C25026BpH) this.A00).A02;
                num = C0RG.A1O;
                g8p.A00(num);
                return C0Es.A00;
            case 31:
                g8p = ((C25026BpH) this.A00).A02;
                num = C0RG.A07;
                g8p.A00(num);
                return C0Es.A00;
            case 32:
                ((F3F) this.A00).A0d(null, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                F32.A0B((F32) this.A00);
                return C0Es.A00;
            case 34:
                AbstractC272018e.A05(147918);
                F32 f32 = (F32) this.A00;
                return new C209079wl(f32.A01, f32.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC272018e.A05(98832);
                F32 f322 = (F32) this.A00;
                return new GAE(f322.A01, f322.A00);
            case 36:
                view = (View) this.A00;
                str = "HaloDetailsView";
                return AbstractC175878It.A01(view, str);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                function0 = ((C24890Bn5) this.A00).A01.A04;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AbstractC272018e.A05(147962);
                View view2 = (View) this.A00;
                return new C5W(AbstractC175878It.A01(view2, "HaloScreenSharingView"), view2.getContext());
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C5Z.A03((C5Z) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                view = (View) this.A00;
                str = "IgMediaSharePickerView";
                return AbstractC175878It.A01(view, str);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC272018e.A05(82477);
                C25244Bsx c25244Bsx = (C25244Bsx) this.A00;
                return new C5X((FbUserSession) c25244Bsx.A01.getValue(), c25244Bsx.getContext());
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C25208BsL c25208BsL = (C25208BsL) this.A00;
                C0X0 c0x0 = c25208BsL.A01;
                if (c0x0 != null) {
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    AbstractC26587CgC.A00(c0x0, new DYS(c25208BsL, 2));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            default:
                String str2 = ((C22572Anr) this.A00).A06;
                if (str2 != null) {
                    return str2;
                }
                C24750yX.A0O("creationSessionId");
                throw C0RU.createAndThrow();
            case 45:
                return AbstractC79973nY.A02(C8J1.A01((View) this.A00));
            case 46:
                return ((FbUserSessionImpl) ((C9AI) this.A00).A01).A00;
            case 47:
                ((C8r3) ((C2JG) this.A00).A00()).A0X();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC272018e.A05(100576);
                F33 f33 = (F33) this.A00;
                return new F3B(f33.A04, f33.A00);
            case 49:
                AbstractC272018e.A05(100577);
                return new C35271GpE(((F33) this.A00).A04, FbInjector.A00());
        }
    }
}
