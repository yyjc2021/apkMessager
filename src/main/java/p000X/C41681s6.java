package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.view.View;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1s6 */
/* loaded from: classes2.dex */
public class C41681s6 {
    public int A00;
    public int A01;
    public C1GB A02;
    public C41761sE A03;
    public InterfaceC78153k7 A04;
    public AnonymousClass260 A05;
    public C45111yW A06;
    public C45111yW A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public final Context A0C;
    public final C20F A0D;
    public final C41731sB A0E;
    public final ThreadLocal A0F;

    public C41681s6(Context context) {
        this(context, null, null);
    }

    public static Context A00(C41681s6 c41681s6) {
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        return context;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C41681s6 A01(C1GB c1gb, C41681s6 c41681s6, String str) {
        boolean z;
        C89744Gn c89744GnA05;
        C41681s6 c41681s62 = new C41681s6(c41681s6, c41681s6.A07);
        c41681s62.A02 = c1gb;
        c41681s62.A08 = str;
        c41681s62.A06 = c41681s6.A07;
        if (!C1GB.isLayoutSpecWithSizeSpec(c1gb)) {
            z = c41681s6.A0A;
        }
        c41681s62.A0A = z;
        if (c1gb instanceof AbstractC63432tz) {
            AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
            if (abstractC63432tz.A0c()) {
                c89744GnA05 = new C89744Gn(new C1GF(c41681s62, abstractC63432tz), C1GE.A02, null, C1GB.ERROR_EVENT_HANDLER_ID);
            } else {
                c89744GnA05 = c41681s6.A05();
            }
        }
        c41681s62.A05 = new AnonymousClass260(c1gb, c41681s62, c89744GnA05);
        return c41681s62;
    }

    public static C41681s6 A02(C41681s6 c41681s6) {
        Context context = c41681s6.A0C;
        C45111yW c45111yW = c41681s6.A07;
        return new C41681s6(context, c41681s6.A03, null, null, c45111yW == null ? null : AbstractC45101yV.A00(c45111yW), null, null);
    }

    public TypedArray A03(int i, int[] iArr) {
        Context context = this.A0C;
        if (i == 0) {
            i = this.A00;
        }
        return context.obtainStyledAttributes(null, iArr, i, this.A01);
    }

    public View A04(Object obj) {
        AbstractC42311tU.A00();
        C20F c20f = this.A0D;
        if (c20f == null) {
            throw AnonymousClass001.A0T("Calling findViewWithTag on a ComponentContext which isn't associated with a Tree. Make sure it's one received in `render` or `onCreateLayout`");
        }
        View viewB19 = c20f.A02.B19();
        if (viewB19 == null) {
            return null;
        }
        return viewB19.findViewWithTag(obj);
    }

    public C89744Gn A05() {
        if (this.A02 != null) {
            try {
                AnonymousClass260 anonymousClass260 = this.A05;
                if (anonymousClass260 == null) {
                    C06D.A02(anonymousClass260);
                    throw C0RU.createAndThrow();
                }
                C89744Gn c89744Gn = anonymousClass260.A02;
                if (c89744Gn != null) {
                    return c89744Gn;
                }
            } catch (IllegalStateException unused) {
                return this.A03.A01.A01;
            }
        }
        return this.A03.A01.A01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x0050, code lost:
    
        if (r0 != null) goto L125;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C89744Gn A06(C1GE c1ge, Class cls, final String str, Object[] objArr, int i) {
        C1GF c1gf;
        C2IG c2ig;
        final C1GB c1gb = this.A02;
        AnonymousClass260 anonymousClass260 = this.A05;
        if (!(c1gb instanceof C4AQ)) {
            AbstractC82113rT.A00(C1HA.A02, "EventHandlerWithoutContext", new Function1() { // from class: X.3au
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((Map) obj).put(Property.SYMBOL_Z_ORDER_SOURCE, str);
                    return C0Es.A00;
                }
            }, -1);
            C38397IJu c38397IJu = C38397IJu.A00;
            C24750yX.A0K(c38397IJu, "null cannot be cast to non-null type com.facebook.litho.NoOpEventHandler<E of com.facebook.litho.NoOpEventHandler.Companion.getNoOpEventHandler>");
            return c38397IJu;
        }
        if (cls != c1gb.getClass()) {
            AbstractC82113rT.A00(C1HA.A02, "WrongContextForEventHandler", new Function1() { // from class: X.3av
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String str2 = str;
                    C1GB c1gb2 = c1gb;
                    Map map = (Map) obj;
                    map.put(Property.SYMBOL_Z_ORDER_SOURCE, str2);
                    map.put("reference", c1gb2.getSimpleName());
                    return C0Es.A00;
                }
            }, -1);
        }
        Object obj = this.A0F.get();
        if (c1ge == C1GE.A03 && obj != null && anonymousClass260 != null && (c2ig = anonymousClass260.A03) != null && c2ig.A00 != null) {
            AnonymousClass260 anonymousClass2602 = this.A05;
            C1GF c1gf2 = anonymousClass2602;
            if (anonymousClass2602 != 0) {
                C2IG c2ig2 = anonymousClass2602.A03;
                c1gf2 = c2ig2;
                if (c2ig2 != 0) {
                    C1GF c1gf3 = c2ig2.A00;
                    c1gf = c1gf3;
                    c1gf2 = c1gf3;
                }
            }
            C06D.A02(c1gf2);
            throw C0RU.createAndThrow();
        }
        c1gf = new C1GF(this, (C4AQ) c1gb);
        C89744Gn c89744Gn = new C89744Gn(c1gf, c1ge, objArr, i);
        if (obj != null) {
            return c89744Gn;
        }
        c89744Gn.A00.A02 = true;
        if (!AnonymousClass050.isEventHandlerRebindLoggingEnabled) {
            return c89744Gn;
        }
        AbstractC82113rT.A00(C1HA.A02, "EventHandlerCreatedAfterLayout", new C63702uW(c1gb, 0), -1);
        return c89744Gn;
    }

    public final C89744Gn A07(Class cls, String str) {
        return A06(C1GE.A03, cls, str, null, 378110312);
    }

    public final C89744Gn A08(Class cls, String str) {
        return A06(C1GE.A03, cls, str, null, 466811311);
    }

    public final C89744Gn A09(Class cls, String str) {
        return A06(C1GE.A03, cls, str, null, -1932591986);
    }

    public final C89744Gn A0A(Class cls, String str) {
        return A06(C1GE.A03, cls, str, null, -1974694341);
    }

    public final C89744Gn A0B(Class cls, String str) {
        return A06(C1GE.A03, cls, str, null, -1351902487);
    }

    public final C89744Gn A0C(Class cls, String str) {
        return A06(C1GE.A03, cls, str, null, 1803022739);
    }

    public final C89744Gn A0D(Class cls, String str, int i) {
        return A06(C1GE.A02, cls, str, null, i);
    }

    public final C89744Gn A0E(Class cls, String str, int i) {
        return A06(C1GE.A03, cls, str, null, i);
    }

    public final C89744Gn A0F(Class cls, String str, Object[] objArr) {
        return A06(C1GE.A03, cls, str, objArr, -1351902487);
    }

    public final C89744Gn A0G(Class cls, String str, Object[] objArr, int i) {
        return A06(C1GE.A03, cls, str, objArr, i);
    }

    public C49602Gl A0H() {
        C4D3 c4d3 = (C4D3) this.A0F.get();
        if (c4d3 instanceof C49602Gl) {
            return (C49602Gl) c4d3;
        }
        return null;
    }

    public AnonymousClass260 A0I() {
        AnonymousClass260 anonymousClass260 = this.A05;
        if (anonymousClass260 != null) {
            return anonymousClass260;
        }
        C06D.A02(anonymousClass260);
        throw C0RU.createAndThrow();
    }

    public AbstractC64162vT A0J(AbstractC64162vT abstractC64162vT) {
        C20F c20f = this.A0D;
        return c20f == null ? abstractC64162vT : c20f.A03.A99(abstractC64162vT, A0O(), this.A0A);
    }

    public CharSequence A0K(int i) {
        CharSequence charSequenceA0B = this.A0E.A0B(i);
        if (charSequenceA0B != null) {
            return charSequenceA0B;
        }
        throw AbstractC10760Rg.A06("String resource not found for ID #0x", Integer.toHexString(i));
    }

    public Object A0L(Class cls) {
        C45111yW c45111yW = this.A06;
        if (c45111yW == null) {
            return null;
        }
        return c45111yW.A01(cls);
    }

    public Object A0M(Class cls) {
        C45111yW c45111yW = this.A07;
        if (c45111yW == null) {
            return null;
        }
        return c45111yW.A01(cls);
    }

    public Object A0N(Object obj, String str, int i) {
        C20F c20f = this.A0D;
        if (c20f == null) {
            return null;
        }
        return c20f.A03.AdD(obj, str, i, this.A0A);
    }

    public String A0O() {
        if (this.A02 == null) {
            throw AnonymousClass001.A0T("getGlobalKey cannot be accessed from a ComponentContext without a scope");
        }
        String str = this.A08;
        return str == null ? "undefined" : str;
    }

    public String A0P(int i) {
        String strA0C = this.A0E.A0C(i);
        if (strA0C != null) {
            return strA0C;
        }
        throw AbstractC10760Rg.A06("String resource not found for ID #0x", Integer.toHexString(i));
    }

    public String A0Q(int i, Object... objArr) {
        String strA0D = this.A0E.A0D(i, objArr);
        if (strA0D != null) {
            return strA0D;
        }
        throw AbstractC10760Rg.A06("String resource not found for ID #0x", Integer.toHexString(i));
    }

    public void A0R(C52122Sr c52122Sr) {
        C20F c20f = this.A0D;
        if (c20f != null) {
            c20f.A03.DJI(c52122Sr, A0O(), this.A0A);
        }
    }

    public void A0S(C52122Sr c52122Sr, String str) {
        if (!(this instanceof C44101wk)) {
            String str2 = this.A09;
            if (str2 != null) {
                throw C18O.A0X("Updating the state of a component during ", str2, " leads to unexpected behaviour, consider using lazy state updates.");
            }
            C20F c20f = this.A0D;
            if (c20f != null) {
                c20f.A03.DJH(c52122Sr, A0O(), str, this.A0A);
                return;
            }
            return;
        }
        C44101wk c44101wk = (C44101wk) this;
        AbstractC874845h abstractC874845hA0V = c44101wk.A0V();
        C44481xR c44481xR = c44101wk.A02;
        if (abstractC874845hA0V == null || c44481xR == null) {
            return;
        }
        if (AbstractC45071yS.A00) {
            c44481xR.hashCode();
        }
        c44481xR.A0Q(c52122Sr, abstractC874845hA0V.A06, str);
    }

    public void A0T(C52122Sr c52122Sr, String str) {
        if (!(this instanceof C44101wk)) {
            String str2 = this.A09;
            if (str2 != null) {
                throw C18O.A0X("Updating the state of a component during ", str2, " leads to unexpected behaviour, consider using lazy state updates.");
            }
            C20F c20f = this.A0D;
            if (c20f != null) {
                c20f.A03.DJJ(c52122Sr, A0O(), str, this.A0A);
                return;
            }
            return;
        }
        C44101wk c44101wk = (C44101wk) this;
        WeakReference weakReference = c44101wk.A03;
        AbstractC874845h abstractC874845h = weakReference != null ? (AbstractC874845h) weakReference.get() : null;
        C44481xR c44481xR = c44101wk.A02;
        if (abstractC874845h == null || c44481xR == null) {
            return;
        }
        if (AbstractC45071yS.A00) {
            c44481xR.hashCode();
        }
        c44481xR.A0P(c52122Sr, abstractC874845h.A06, str);
    }

    public void A0U(Object obj, Object obj2, String str, int i) {
        C20F c20f = this.A0D;
        if (c20f != null) {
            c20f.A03.Ck0(obj, obj2, str, i, this.A0A);
        }
    }

    public C41681s6(C41681s6 c41681s6, C45111yW c45111yW) {
        this.A01 = 0;
        this.A00 = 0;
        this.A0C = c41681s6.A0C;
        this.A0E = c41681s6.A0E;
        this.A02 = c41681s6.A02;
        this.A04 = c41681s6.A04;
        this.A0D = c41681s6.A0D;
        this.A07 = c45111yW == null ? c41681s6.A07 : c45111yW;
        this.A06 = c41681s6.A06;
        this.A08 = c41681s6.A08;
        this.A0F = c41681s6.A0F;
        this.A03 = c41681s6.A03;
    }

    public C41681s6(Context context, C41761sE c41761sE, C20F c20f, InterfaceC78153k7 interfaceC78153k7, C45111yW c45111yW, C45111yW c45111yW2, String str) {
        AbstractC41691s7 abstractC41691s7A00;
        this.A01 = 0;
        this.A00 = 0;
        this.A0F = new ThreadLocal();
        if (context != null) {
            this.A0C = context;
            Configuration configuration = context.getResources().getConfiguration();
            synchronized (AbstractC41691s7.class) {
                abstractC41691s7A00 = AbstractC41691s7.A01.A00(configuration);
            }
            this.A0E = new C41731sB(context, abstractC41691s7A00);
            this.A07 = c45111yW;
            c41761sE = c41761sE == null ? AbstractC41741sC.A00(context, null, AnonymousClass050.defaultInstance) : c41761sE;
            this.A03 = c41761sE;
            AnonymousClass050 anonymousClass050 = c41761sE.A01;
            if (anonymousClass050.A03 != null && anonymousClass050.A09 == null) {
                throw AnonymousClass001.A0P("When a ComponentsLogger is set, a LogTag must be set");
            }
            this.A0D = c20f;
            this.A08 = str;
            this.A04 = interfaceC78153k7;
            this.A02 = null;
            this.A06 = c45111yW2;
            return;
        }
        C06D.A03(context, "ComponentContext requires a non null Android Context");
        throw C0RU.createAndThrow();
    }

    public C41681s6(Context context, C41761sE c41761sE, C45111yW c45111yW) {
        this(context, c41761sE, null, null, c45111yW, null, null);
    }
}
