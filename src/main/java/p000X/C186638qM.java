package p000X;

import android.animation.Animator;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.media.AudioAttributesCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.rtc.fbwebrtc.pytorchmodelloader.PytorchModelLoadManager;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qM */
/* loaded from: classes5.dex */
public final class C186638qM extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f446$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C186638qM(Object obj, int i) {
        super(0);
        this.f446$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        ArrayList arrayList;
        QuickPromotionDefinition.Action action;
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        switch (this.f446$t) {
            case 0:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36312917696256127L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j));
            case 1:
                C8NP c8np = (C8NP) this.A00;
                C9U0 c9u0A01 = ((C174228Bp) C273318u.A05(c8np.A05, 66373)).A01(c8np.A06);
                c9u0A01.A02.A03 = true;
                return c9u0A01;
            case 2:
                AbstractC29061Hl.A06(((C8NP) this.A00).A06, 66857);
                return C18N.A0g();
            case 3:
                return ((C177218Ro) ((C8SS) this.A00).A0A.A00.get()).A02.getValue();
            case 4:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36324020186076271L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j));
            case 5:
                C272118f.A01(66852);
                C24750yX.A0G(AbstractC175878It.A01((View) this.A00, "RtcOmniGridView"), 0);
                return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317277088002257L));
            case 6:
                return AbstractC29061Hl.A06(AbstractC175878It.A01((View) this.A00, "RtcOmniGridView"), 68132);
            case 7:
                final C95584dk c95584dk = (C95584dk) this.A00;
                return new Object() { // from class: X.9qA
                };
            case 8:
                return new C29975E3q(this.A00, 45);
            case 9:
                return new C197899Vl(this.A00, 3);
            case 10:
                return new C29975E3q(this.A00, 46);
            case 11:
                return new C29975E3q(this.A00, 49);
            case 12:
                AbstractC272018e.A05(68282);
                C6Y2 c6y2 = (C6Y2) this.A00;
                return new C6Y4(c6y2.A06, c6y2.A02);
            case 13:
                AbstractC272018e.A05(148325);
                C60T c60t = (C60T) this.A00;
                return QTM.A00(c60t.A00, c60t.A01, C17700kr.A00);
            case 14:
                C6V3 c6v3 = (C6V3) this.A00;
                Set set = C6V3.A0N;
                Context context = c6v3.A0D;
                C273318u.A05(context, 68343);
                return new C2Aq(c6v3.A0E, context);
            case 15:
                return ((C184518m3) this.A00).A02;
            case 16:
                return this.A00;
            case 17:
                return new C1729285q((FbUserSession) this.A00);
            case 18:
                return Boolean.valueOf(((NotesAnimatedEmoji) this.A00).A00);
            case 19:
                final C1075453g c1075453g = (C1075453g) this.A00;
                return new Runnable() { // from class: X.628
                    public static final String __redex_internal_original_name = "NotesStandardAnimatedEmojiComponent$render$growAnimatorRunnable$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1075453g c1075453g2 = c1075453g;
                        AbstractC42311tU.A00();
                        Animator animator = (Animator) c1075453g2.A00;
                        if (animator != null) {
                            C0ID.A00(animator);
                        }
                    }
                };
            case 20:
                return new C2JO(new C22464Am4(this.A00, 17));
            case 21:
                C1075453g c1075453g2 = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                Animator animator = (Animator) c1075453g2.A00;
                if (animator != null) {
                    animator.cancel();
                }
                return C0Es.A00;
            case 22:
                return new C119245jk(((C119235jj) this.A00).A00.A00);
            case 23:
                QuickPromotionDefinition.BooleanFilter booleanFilter = ((C119195jf) this.A00).A00.booleanFilter;
                if (booleanFilter != null) {
                    return new C119235jj(booleanFilter);
                }
                return null;
            case 24:
                return new C124865uH(((C119195jf) this.A00).A00.A05());
            case 25:
                action = ((C124865uH) this.A00).A00.dismissAction;
                if (action != null) {
                    return new C124875uI(action);
                }
                return null;
            case 26:
                action = ((C124865uH) this.A00).A00.primaryAction;
                if (action != null) {
                }
                break;
            case 27:
                action = ((C124865uH) this.A00).A00.secondaryAction;
                if (action != null) {
                }
                break;
            case 28:
                ImmutableList<QuickPromotionDefinition.FilterClause> immutableList = ((C119245jk) this.A00).A00.clauses;
                arrayList = new ArrayList(AnonymousClass177.A1Q(immutableList, 10));
                Iterator<QuickPromotionDefinition.FilterClause> it = immutableList.iterator();
                while (it.hasNext()) {
                    QuickPromotionDefinition.FilterClause next = it.next();
                    if (next == null) {
                        C24750yX.A0F(next);
                    }
                    arrayList.add(new C119245jk(next));
                }
                return arrayList;
            case 29:
                ImmutableList<QuickPromotionDefinition.ContextualFilter> immutableList2 = ((C119245jk) this.A00).A00.filters;
                arrayList = new ArrayList(AnonymousClass177.A1Q(immutableList2, 10));
                Iterator<QuickPromotionDefinition.ContextualFilter> it2 = immutableList2.iterator();
                while (it2.hasNext()) {
                    QuickPromotionDefinition.ContextualFilter next2 = it2.next();
                    if (next2 == null) {
                        C24750yX.A0F(next2);
                    }
                    arrayList.add(new C119255jl(next2));
                }
                return arrayList;
            case 30:
                return new C176488Lz((C174278Bu) this.A00);
            case 31:
                ContextWrapper contextWrapper = (ContextWrapper) this.A00;
                return LayoutInflater.from(contextWrapper.getBaseContext()).cloneInContext(contextWrapper);
            case 32:
                return C8NM.A00((Context) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C176398Lm c176398Lm = (C176398Lm) this.A00;
                AudioAttributesCompat audioAttributesCompat = C176398Lm.A0J;
                Queue queue = c176398Lm.A08;
                if (queue.isEmpty()) {
                    c176398Lm.A07();
                } else {
                    Object objRemove = queue.remove();
                    if (objRemove == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c176398Lm.A09((C185568o1) objRemove, false);
                }
                return C0Es.A00;
            case 34:
                C176398Lm c176398Lm2 = (C176398Lm) this.A00;
                AudioAttributesCompat audioAttributesCompat2 = C176398Lm.A0J;
                c176398Lm2.A03.AMZ("RtcAudioHandler", "MediaPlayer prepared", C18N.A1Z());
                C176398Lm.A04(c176398Lm2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06((InterfaceC90234Iy) ((PytorchModelLoadManager) this.A00).A01.A00.get());
                return C1CO.A03();
            case 36:
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06((InterfaceC90234Iy) ((PytorchModelLoadManager) this.A00).A01.A00.get());
                return C1CO.A08();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return ((C19p) C272118f.A01(66011)).A05((Fragment) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((C185058n6) this.A00).A0B.getValue();
                interfaceC90164IoA08 = C1CO.A08();
                j = 36324750331107195L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j));
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC272018e.A05(68447);
                C185058n6 c185058n6 = (C185058n6) this.A00;
                return new C176238Kr((FbUserSession) c185058n6.A0B.getValue(), c185058n6.requireContext());
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((C185058n6) this.A00).A0B.getValue();
                interfaceC90164IoA08 = C1CO.A08();
                j = 36324750330517365L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return C28231Dh.A01(((Fragment) this.A00).requireContext(), 67513);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36324750330582902L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j));
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36324750330517365L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j));
            case 44:
                return new C103234sA(AbstractC93754aD.A0K());
            case 45:
                C185578o2 c185578o2 = (C185578o2) this.A00;
                InterfaceC22261Aih interfaceC22261Aih = c185578o2.A0D;
                if (interfaceC22261Aih.B1D() == null) {
                    return null;
                }
                return new A1D(c185578o2.A09, c185578o2.A0C, interfaceC22261Aih, c185578o2.A0E);
            case 46:
                C185578o2 c185578o22 = (C185578o2) this.A00;
                C185578o2.A02(c185578o22);
                AbstractC186988qx abstractC186988qx = c185578o22.A02;
                if (abstractC186988qx != null) {
                    C185578o2.A01(abstractC186988qx, c185578o22, false, false);
                }
                return C0Es.A00;
            case 47:
                return ((C185578o2) this.A00).A0P.invoke();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36317908448392418L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j));
            default:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36317908448457955L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j));
        }
    }
}
