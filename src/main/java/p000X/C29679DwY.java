package p000X;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.Timer;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DwY */
/* loaded from: classes6.dex */
public final class C29679DwY extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1509$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29679DwY(int i, Object obj, Object obj2) {
        super(0);
        this.f1509$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static C29679DwY A00(Object obj, Object obj2, int i) {
        return new C29679DwY(i, obj, obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        float f;
        C2JG c2jg;
        Activity activity;
        Function0 function0A01;
        boolean z;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        Object defaultViewModelProviderFactory;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2;
        switch (this.f1509$t) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 15:
            case 17:
            case 23:
            case 25:
            case 27:
            case 29:
            case 31:
                ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A00);
                if (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) {
                    return ((Fragment) this.A01).getDefaultViewModelProviderFactory();
                }
                return defaultViewModelProviderFactory;
            case 2:
            case 4:
            case 6:
            case 8:
            case 10:
            case 12:
            case 14:
            case 16:
            case 18:
            case 20:
            case 21:
            case 22:
            case 24:
            case 26:
            case 28:
            case 30:
            default:
                Function0 function0 = (Function0) this.A00;
                if (function0 == null || (defaultViewModelProviderFactory = function0.invoke()) == null) {
                    ViewModelStoreOwner viewModelStoreOwnerA0E2 = AbstractC22356AkH.A0E(this.A01);
                    return (!(viewModelStoreOwnerA0E2 instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory2 = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E2) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras();
                }
                return defaultViewModelProviderFactory;
            case 19:
                Object obj = this.A00;
                EAN eanA13 = ((CHM) this.A01).A13();
                C24750yX.A0I(obj, eanA13);
                return AbstractC22362AkN.A08(CDB.class, C18N.A10(), C29978E3t.A00(obj, eanA13, 9));
            case 32:
                C26161CUr c26161CUr = ((C28564Dcs) this.A01).A01;
                if (c26161CUr != null) {
                    Object obj2 = this.A00;
                    D9l d9l = c26161CUr.A03;
                    d9l.A02.A01.remove(obj2);
                    D9l.A01(d9l);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((J77) this.A01).A00.unregisterNetworkCallback((ConnectivityManager.NetworkCallback) this.A00);
                return C0Es.A00;
            case 34:
                OUE oue = (OUE) this.A01;
                Nv1 nv1 = new Nv1(3);
                Map map = (Map) this.A00;
                C18P.A1I(nv1, map);
                oue.CQ2(nv1, null, map);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24742Bkh c24742Bkh = (C24742Bkh) this.A01;
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC22361AkM.A1J(c1075453g);
                c1075453g.A01(null);
                NotesMusicGrootComponent$Companion.A00(c24742Bkh.A03, c24742Bkh.A06);
                return C0Es.A00;
            case 36:
                C1CI c1ciA0N = AbstractC165627oS.A0N();
                C24742Bkh c24742Bkh2 = (C24742Bkh) this.A01;
                C1075453g c1075453g2 = (C1075453g) this.A00;
                c1ciA0N.A03(new RunnableC28766DgR(c1075453g2, c24742Bkh2));
                AbstractC22361AkM.A1J(c1075453g2);
                AbstractC22355AkG.A1N(c1075453g2);
                function0A01 = A00(c24742Bkh2, c1075453g2, 35);
                return AbstractC22352AkD.A0K(function0A01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                z = ((C25176Brh) this.A01).A06;
                if (z) {
                    return null;
                }
                ((C1075453g) this.A00).A01(C18N.A0g());
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                if (C18N.A1X(C1CO.A08(), 36323887042286401L)) {
                    AbstractC22359AkK.A1N((C1075453g) this.A00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Context contextA0A = AbstractC22353AkE.A0A(this.A00);
                C25224Bsb c25224Bsb = (C25224Bsb) this.A01;
                MusicData musicData = c25224Bsb.A06;
                long j = musicData.A00;
                Long l = c25224Bsb.A09;
                return new C27547CxE(contextA0A, j, (l == null && (l = musicData.A02) == null) ? 0L : l.longValue(), c25224Bsb.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                z = ((C24838BmF) this.A01).A08;
                if (z) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C463322a c463322a = ((AnonymousClass625) this.A01).A02;
                if (c463322a != null) {
                    Object obj3 = this.A00;
                    C24750yX.A0G(obj3, 0);
                    c463322a.A00.remove(obj3);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C25145BrC c25145BrC = (C25145BrC) this.A01;
                DFN dfn = new DFN(c25145BrC, 4);
                if (c25145BrC.A0A.A0A) {
                    ((View) this.A00).addOnLayoutChangeListener(dfn);
                }
                function0A01 = C22472AmC.A09(dfn, c25145BrC, this.A00, 36);
                return AbstractC22352AkD.A0K(function0A01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C25145BrC c25145BrC2 = (C25145BrC) this.A01;
                if (c25145BrC2.A0M && c25145BrC2.A0L) {
                    C1075453g c1075453g3 = (C1075453g) this.A00;
                    AbstractC22359AkK.A1N(c1075453g3);
                    AbstractC22355AkG.A1N(c1075453g3);
                    ((Timer) AbstractC22352AkD.A0m(c1075453g3)).schedule(new C28979Djx(c25145BrC2), LocationComponentOptions.STALE_STATE_DELAY_MS);
                }
                function0A01 = C29685Dwe.A01(this.A00, 10);
                return AbstractC22352AkD.A0K(function0A01);
            case 44:
                C1075453g c1075453g4 = (C1075453g) this.A00;
                AbstractC22361AkM.A1K(c1075453g4);
                c1075453g4.A01(null);
                C1075453g c1075453g5 = (C1075453g) this.A01;
                AbstractC22361AkM.A1K(c1075453g5);
                c1075453g5.A01(null);
                return C0Es.A00;
            case 45:
                C81433qH c81433qH = (C81433qH) this.A00;
                C24775BlE c24775BlE = (C24775BlE) this.A01;
                BS3 bs3 = c24775BlE.A03;
                EnumC131656Hr enumC131656Hr = bs3.A02;
                EnumC56827SXp enumC56827SXp = bs3.A03;
                boolean z2 = bs3.A0A;
                Note note = c24775BlE.A02;
                c81433qH.A0E(EnumC81693qi.A1y, enumC131656Hr, C2KO.A0j, enumC56827SXp, C2KS.A12, bs3.A01(), bs3.A00, note.A05, BS3.A00(bs3), note.A07, z2, bs3.A09, true);
                return C0Es.A00;
            case 46:
                ((C2JG) this.A00).A03(((C24649BjC) this.A01).A05);
                return null;
            case 47:
                Object obj4 = this.A01;
                if (obj4 != null) {
                    AbstractC22352AkD.A1V(this.A00, obj4);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                Context context = ((C26086CRe) this.A00).A00;
                if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
                    f = 0.0f;
                    c2jg = (C2JG) this.A01;
                    if (AbstractC22358AkJ.A02(c2jg) == 0.0f && f > 0.0f) {
                        c2jg.A05(new C29697Dwq(f, 5));
                    }
                } else {
                    Window window = activity.getWindow();
                    float f2 = C18O.A08(context).density;
                    C0A1 c0a1A00 = AbstractC09630Lu.A00(window.getDecorView());
                    if (c0a1A00 != null) {
                        C24750yX.A0C(c0a1A00.A00.A0C(7));
                        float fMax = (Math.max(0, r1.A0C(8).A00 - r2.A00) / f2) + 16.0f;
                        if (fMax > 100.0f) {
                            f = fMax + 70.0f;
                        }
                        c2jg = (C2JG) this.A01;
                        if (AbstractC22358AkJ.A02(c2jg) == 0.0f) {
                            c2jg.A05(new C29697Dwq(f, 5));
                        }
                    }
                }
                return C0Es.A00;
            case 49:
                return AbstractC165627oS.A0x().Alc(((C24298BdX) this.A01).A02.A00, AbstractC165637oT.A05((C479229a) this.A00, 24.0d));
        }
    }
}
