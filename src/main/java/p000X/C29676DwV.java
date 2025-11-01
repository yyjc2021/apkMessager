package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.aibot.psi.event.OnPSIQueryResultShared;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DwV */
/* loaded from: classes6.dex */
public final class C29676DwV extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1506$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29676DwV(int i, Object obj, Object obj2) {
        super(0);
        this.f1506$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static C29676DwV A00(Object obj, Object obj2, int i) {
        return new C29676DwV(i, obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        LifecycleCoroutineScope lifecycleScope;
        Object obj;
        int i;
        Long l;
        C45401z8 c45401z8A0Q;
        String strA00;
        int i2;
        C27641CzB c27641CzB;
        Context context;
        String str;
        InterfaceC75403cz interfaceC75403cz;
        FbSharedPreferences fbSharedPreferencesA0B;
        C28051Cd c28051Cd;
        DUG dug;
        int i3;
        D8I d8i;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        ViewModelProvider.Factory defaultViewModelProviderFactory;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2;
        Object objInvoke;
        Object objInvoke2;
        Object objInvoke3;
        switch (this.f1506$t) {
            case 5:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Function0 function0 = (Function0) this.A00;
                return (function0 == null || (objInvoke2 = function0.invoke()) == null) ? ((ComponentActivity) this.A01).getDefaultViewModelCreationExtras() : objInvoke2;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            default:
                Function0 function02 = (Function0) this.A00;
                return (function02 == null || (objInvoke3 = function02.invoke()) == null) ? AbstractC22359AkK.A0H(this.A01) : objInvoke3;
            case 13:
            case 15:
            case 17:
            case 20:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                Function0 function03 = (Function0) this.A00;
                if (function03 != null && (objInvoke = function03.invoke()) != null) {
                    return objInvoke;
                }
                ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory2 = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras();
            case 14:
            case 16:
            case 18:
            case 21:
                ViewModelStoreOwner viewModelStoreOwnerA0E2 = AbstractC22356AkH.A0E(this.A00);
                return (!(viewModelStoreOwnerA0E2 instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E2) == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? ((Fragment) this.A01).getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            case 19:
                return new C22618Aod(AbstractC22353AkE.A0C(this.A01), (C30360EJs) this.A00, C29366DrT.A00);
            case 22:
                D4R d4r = (D4R) this.A00;
                interfaceC75403cz = (InterfaceC75403cz) this.A01;
                C24750yX.A0G(interfaceC75403cz, 0);
                fbSharedPreferencesA0B = C273418w.A0B(d4r.A01);
                C273418w.A0G(d4r.A00);
                c28051Cd = C1DM.A0C;
                fbSharedPreferencesA0B.DH1(interfaceC75403cz, c28051Cd);
                return C0Es.A00;
            case 23:
                D4R d4r2 = (D4R) this.A00;
                dug = new DUG(this.A01, d4r2, 0);
                FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(d4r2.A01);
                C273418w.A0G(d4r2.A00);
                fbSharedPreferencesA0B2.CmX(dug, C1DM.A0C);
                i3 = 22;
                d8i = d4r2;
                return AbstractC22352AkD.A0K(A00(dug, d8i, i3));
            case 24:
                D8I d8i2 = (D8I) this.A00;
                interfaceC75403cz = (InterfaceC75403cz) this.A01;
                C24750yX.A0G(interfaceC75403cz, 0);
                fbSharedPreferencesA0B = C273418w.A0B(d8i2.A00);
                c28051Cd = D8I.A01;
                fbSharedPreferencesA0B.DH1(interfaceC75403cz, c28051Cd);
                return C0Es.A00;
            case 25:
                D8I d8i3 = (D8I) this.A00;
                dug = new DUG(this.A01, d8i3, 1);
                C273418w.A0B(d8i3.A00).CmX(dug, D8I.A01);
                i3 = 24;
                d8i = d8i3;
                return AbstractC22352AkD.A0K(A00(dug, d8i, i3));
            case 26:
                c27641CzB = (C27641CzB) this.A00;
                context = ((C28439Dac) this.A01).A00;
                str = "AI_STUDIO_ENGAGEMENT_NUX_CONSENT";
                c27641CzB.A01(context, str);
                return C0Es.A00;
            case 27:
                C22367AkT c22367AkT = (C22367AkT) this.A01;
                InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
                c27641CzB = (C27641CzB) C273418w.A0D(c22367AkT.A06);
                context = (Context) this.A00;
                str = "AI_STUDIO_IMAGE_UPLOAD_NUX_CONSENT";
                c27641CzB.A01(context, str);
                return C0Es.A00;
            case 28:
                C22367AkT c22367AkT2 = (C22367AkT) this.A01;
                InterfaceC09800Mt[] interfaceC09800MtArr2 = C22367AkT.A09;
                c27641CzB = (C27641CzB) C273418w.A0D(c22367AkT2.A06);
                context = (Context) this.A00;
                str = "AI_STUDIO_ENGAGEMENT_NUX_CONSENT";
                c27641CzB.A01(context, str);
                return C0Es.A00;
            case 29:
                C22367AkT c22367AkT3 = (C22367AkT) this.A01;
                InterfaceC09800Mt[] interfaceC09800MtArr3 = C22367AkT.A09;
                c27641CzB = (C27641CzB) C273418w.A0D(c22367AkT3.A06);
                context = (Context) this.A00;
                str = "AI_STUDIO_VOICE_NUX_CONSENT";
                c27641CzB.A01(context, str);
                return C0Es.A00;
            case 30:
                C22367AkT c22367AkT4 = (C22367AkT) this.A01;
                InterfaceC09800Mt[] interfaceC09800MtArr4 = C22367AkT.A09;
                C273418w c273418w = c22367AkT4.A06;
                C27641CzB c27641CzB2 = (C27641CzB) C273418w.A0D(c273418w);
                Context context2 = (Context) this.A00;
                c27641CzB2.A01(context2, "AI_STUDIO_ENGAGEMENT_NUX_CONSENT");
                ((C27641CzB) C273418w.A0D(c273418w)).A01(context2, "AI_STUDIO_CREATION_NUX_CONSENT");
                return C0Es.A00;
            case 31:
                C22367AkT c22367AkT5 = (C22367AkT) this.A01;
                InterfaceC09800Mt[] interfaceC09800MtArr5 = C22367AkT.A09;
                c27641CzB = (C27641CzB) C273418w.A0D(c22367AkT5.A06);
                context = (Context) this.A00;
                str = "AI_STUDIO_CREATION_NUX_CONSENT";
                c27641CzB.A01(context, str);
                return C0Es.A00;
            case 32:
                ((Function1) this.A00).invoke(this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C8V0 c8v0 = (C8V0) this.A01;
                C8V0.A00(c8v0).A0w(false);
                c45401z8A0Q = AbstractC22357AkI.A0Q(c8v0.A00);
                C24750yX.A0G(this.A00, 0);
                strA00 = AbstractC165597oP.A00(413);
                i2 = 414;
                C45401z8.A09(c45401z8A0Q, strA00, AbstractC165597oP.A00(i2));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C8V0 c8v02 = (C8V0) this.A01;
                C8V0.A00(c8v02).A0p(((C181488gO) this.A00).A03.A0V);
                c45401z8A0Q = AbstractC22357AkI.A0Q(c8v02.A00);
                C1BN.A09();
                strA00 = AbstractC165597oP.A00(411);
                i2 = 412;
                C45401z8.A09(c45401z8A0Q, strA00, AbstractC165597oP.A00(i2));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C8V0 c8v03 = (C8V0) this.A01;
                C8V0.A00(c8v03).A0l(((C181488gO) this.A00).A03.A0V);
                c45401z8A0Q = AbstractC22357AkI.A0Q(c8v03.A00);
                C1BN.A09();
                strA00 = AbstractC165597oP.A00(408);
                i2 = 409;
                C45401z8.A09(c45401z8A0Q, strA00, AbstractC165597oP.A00(i2));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                D8F d8f = (D8F) AbstractC165617oR.A0o(this.A01);
                C5TO c5to = (C5TO) this.A00;
                long jLongValue = (c5to == null || (l = c5to.A04) == null) ? 0L : l.longValue();
                C56332fO c56332fOA01 = D8F.A01(d8f);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22362AkN.A1E(c56332fOA01, "thread_details_remix_button_shown", jLongValue);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C195649Kl c195649Kl = (C195649Kl) this.A01;
                C479229a c479229a = (C479229a) this.A00;
                int i4 = c195649Kl.A00.A01;
                Context context3 = c479229a.A06.A0C;
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context3.getResources(), i4);
                int iA05 = AbstractC165637oT.A05(c479229a, 24.0d);
                AbstractC11090Sv.A00(bitmapDecodeResource);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, iA05, iA05, true);
                C24750yX.A0C(bitmapCreateScaledBitmap);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(context3.getResources(), bitmapCreateScaledBitmap);
                bitmapDecodeResource.recycle();
                return bitmapDrawable;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C42702KHu.A01((C42702KHu) this.A01, (OnPSIQueryResultShared) this.A00);
                return C0Es.A00;
            case 44:
                C42702KHu.A00((C42702KHu) this.A01, (OnPSIQueryResultShared) this.A00);
                return C0Es.A00;
            case 45:
                Fragment fragment = (Fragment) this.A01;
                AbstractC42681u7.A02(null, null, new C22434AlY(this.A00, fragment, null, 32), LifecycleOwnerKt.getLifecycleScope(fragment), 3);
                return C0Es.A00;
            case 46:
                EnumC25938CKk[] enumC25938CKkArrValues = EnumC25938CKk.values();
                C479229a c479229a2 = (C479229a) this.A00;
                ArrayList arrayListA0u = AnonymousClass001.A0u(enumC25938CKkArrValues.length);
                for (EnumC25938CKk enumC25938CKk : enumC25938CKkArrValues) {
                    arrayListA0u.add(AbstractC480029j.A08(c479229a2, enumC25938CKk.tabName));
                }
                ImmutableList immutableListA00 = AbstractC26537CfL.A00(arrayListA0u);
                C24178Bbb c24178Bbb = (C24178Bbb) this.A01;
                int iOrdinal = c24178Bbb.A00.ordinal();
                DST dst = new DST(c24178Bbb, 0);
                MigColorScheme migColorScheme = c24178Bbb.A01;
                EnumC120715ma enumC120715ma = EnumC120715ma.A03;
                C29Y c29y = C29X.A02;
                return new C120725mb(null, AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(migColorScheme)), EnumC44251wz.A04, null, migColorScheme, enumC120715ma, dst, immutableListA00, iOrdinal, true, false, false);
            case 47:
                C28358DWb c28358DWb = (C28358DWb) this.A01;
                Object obj2 = this.A00;
                int i5 = C28358DWb.A0c;
                FbUserSession fbUserSession = c28358DWb.A04;
                C24750yX.A0G(fbUserSession, 0);
                C56715SSy c56715SSyA01 = TUi.A01(fbUserSession);
                c56715SSyA01.onStartFlow(null);
                C22403Al3 c22403Al3A02 = C22403Al3.A02(c28358DWb, obj2, 48);
                C0X0 c0x0BjJ = c28358DWb.A0M.BjJ();
                if (c0x0BjJ != null) {
                    ((C27385Cu3) AbstractC272018e.A05(82659)).A00(c28358DWb.A00, c0x0BjJ, BRO.A00(c28358DWb.A0E), c28358DWb.A04, c56715SSyA01, C29960E3b.A00(c22403Al3A02, 19), false);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                lifecycleScope = LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) this.A00);
                obj = this.A01;
                i = 6;
                C22429AlT.A0D(obj, lifecycleScope, i);
                return C0Es.A00;
            case 49:
                lifecycleScope = LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) this.A00);
                obj = this.A01;
                i = 15;
                C22429AlT.A0D(obj, lifecycleScope, i);
                return C0Es.A00;
        }
    }
}
