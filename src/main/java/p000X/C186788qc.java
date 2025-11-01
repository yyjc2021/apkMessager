package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qc */
/* loaded from: classes5.dex */
public final class C186788qc extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f462$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186788qc(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        super(0);
        this.f462$t = i;
        this.A02 = obj;
        this.A03 = obj2;
        this.A05 = obj3;
        this.A00 = obj4;
        this.A04 = obj5;
        this.A01 = obj6;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x003f  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C1512972b c1512972b;
        C168847uw c168847uw;
        C166767qn c166767qn;
        EnumC25928CKa enumC25928CKa;
        EnumC170477xf enumC170477xf;
        Function0 c22424AlO;
        String str;
        boolean zA1V;
        Function0 c29679DwY;
        boolean z;
        Drawable c1729685v;
        C03R c03r;
        Drawable drawable;
        int i;
        C1727985d c1727985d;
        switch (this.f462$t) {
            case 0:
                C168827uu c168827uu = (C168827uu) this.A02;
                c1512972b = (C1512972b) this.A05;
                long jA0w = c1512972b.A01.A0w();
                C72W c72w = c1512972b.A07;
                if (c72w != null) {
                    str = c72w.A06;
                    zA1V = AbstractC165627oS.A1V(c72w.A0C ? 1 : 0);
                } else {
                    str = null;
                    zA1V = false;
                }
                C168827uu.A00(c168827uu, str, null, jA0w, 8L, 2L, zA1V);
                c168847uw = (C168847uw) this.A00;
                c166767qn = (C166767qn) this.A03;
                enumC25928CKa = EnumC25928CKa.A0D;
                enumC170477xf = EnumC170477xf.A06;
                c22424AlO = new L8D(29, this.A01, this.A04, c1512972b);
                C1512972b.A0A(c1512972b, enumC25928CKa, c166767qn, c168847uw, enumC170477xf, c22424AlO);
                return C0Es.A00;
            case 1:
                ((C2JG) this.A02).A01();
                C168827uu c168827uu2 = (C168827uu) this.A03;
                c1512972b = (C1512972b) this.A05;
                long jA0w2 = c1512972b.A01.A0w();
                C72W c72w2 = c1512972b.A07;
                C168827uu.A00(c168827uu2, c72w2 != null ? c72w2.A06 : null, null, jA0w2, 8L, 3L, true);
                c168847uw = (C168847uw) this.A00;
                c166767qn = (C166767qn) this.A04;
                enumC25928CKa = EnumC25928CKa.A0C;
                enumC170477xf = EnumC170477xf.A05;
                c22424AlO = new C22424AlO(this.A01, 0);
                C1512972b.A0A(c1512972b, enumC25928CKa, c166767qn, c168847uw, enumC170477xf, c22424AlO);
                return C0Es.A00;
            case 2:
                C121155nI c121155nI = new C121155nI((C45441zC) this.A04, (C2JG) this.A00);
                C03b c03bA01 = AnonymousClass016.A01(new C22496Ama(40, this.A02, this.A03, this.A01));
                C120615mJ c120615mJ = (C120615mJ) this.A05;
                c120615mJ.A04.A02.add(c121155nI);
                Object value = c03bA01.getValue();
                C24750yX.A0C(value);
                ((C4EB) value).Cm1();
                c29679DwY = new C22496Ama(39, c03bA01, c120615mJ, c121155nI);
                return new C2JO(c29679DwY);
            case 3:
                c29679DwY = new C22552AnX(10, this.A02, this.A03, this.A04, this.A05, this.A00, this.A01);
                return new C2JO(c29679DwY);
            case 4:
                final AnonymousClass625 anonymousClass625 = (AnonymousClass625) this.A05;
                final Handler handler = (Handler) this.A04;
                final C1075453g c1075453g = (C1075453g) this.A03;
                final C1075453g c1075453g2 = (C1075453g) this.A01;
                final C1075453g c1075453g3 = (C1075453g) this.A00;
                final C1075453g c1075453g4 = (C1075453g) this.A02;
                InterfaceC76183ed interfaceC76183ed = new InterfaceC76183ed() { // from class: X.62B
                    @Override // p000X.InterfaceC76183ed
                    public void CA3() {
                        AnonymousClass625.A05(handler, c1075453g, c1075453g2, c1075453g3, c1075453g4);
                    }

                    @Override // p000X.InterfaceC76183ed
                    public void CeO() {
                        Handler handler2 = handler;
                        C1075453g c1075453g5 = c1075453g;
                        AbstractC42311tU.A00();
                        handler2.postDelayed((Runnable) c1075453g5.A00, AbstractC08010Dg.A01.A09(50L, 800L));
                    }
                };
                C463322a c463322a = anonymousClass625.A02;
                if (c463322a != null) {
                    c463322a.A00.add(interfaceC76183ed);
                }
                c29679DwY = new C29679DwY(41, anonymousClass625, interfaceC76183ed);
                return new C2JO(c29679DwY);
            case 5:
                final AnonymousClass625 anonymousClass6252 = (AnonymousClass625) this.A05;
                final Handler handler2 = (Handler) this.A04;
                final C1075453g c1075453g5 = (C1075453g) this.A01;
                final C1075453g c1075453g6 = (C1075453g) this.A00;
                final C1075453g c1075453g7 = (C1075453g) this.A03;
                final C45441zC c45441zC = (C45441zC) this.A02;
                return new Runnable() { // from class: X.629
                    public static final String __redex_internal_original_name = "NotesStandardAnimatedEmojiComponent$render$startAnimatorRunnable$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        final AnonymousClass625 anonymousClass6253 = anonymousClass6252;
                        final Handler handler3 = handler2;
                        final C1075453g c1075453g8 = c1075453g5;
                        C1075453g c1075453g9 = c1075453g6;
                        C1075453g c1075453g10 = c1075453g7;
                        final C45441zC c45441zC2 = c45441zC;
                        AbstractC42311tU.A00();
                        Animator animator = (Animator) c1075453g9.A00;
                        if (animator != null) {
                            animator.cancel();
                        }
                        AbstractC42311tU.A00();
                        C62D c62d = (C62D) c1075453g10.A00;
                        if (c62d != null) {
                            c62d.A02();
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.1f);
                        valueAnimatorOfFloat.setDuration(200L);
                        AbstractC93744aC.A13(valueAnimatorOfFloat, c45441zC2, 5);
                        valueAnimatorOfFloat.addListener(new HVz(anonymousClass6253, c1075453g10, 1));
                        c1075453g9.A01(valueAnimatorOfFloat);
                        C62D c62d2 = new C62D(new C62E());
                        C62G c62g = new C62G();
                        c62g.A02 = 1.0d;
                        c62g.A03(400.0f);
                        c62g.A02(0.2f);
                        c62d2.A07 = c62g;
                        float f = anonymousClass6253.A00;
                        if (f <= 0.0f) {
                            throw AnonymousClass001.A0L("Minimum visible change must be positive.");
                        }
                        c62d2.A04 = f;
                        c62d2.A06(new InterfaceC161697hX() { // from class: X.62I
                            @Override // p000X.InterfaceC161697hX
                            public final void BpE(float f2) {
                                c45441zC2.A00(Float.valueOf(f2));
                            }
                        });
                        c62d2.A05(new InterfaceC161687hW() { // from class: X.62J
                            @Override // p000X.InterfaceC161687hW
                            public final void Bp6(C62D c62d3, float f2, float f3, boolean z2) {
                                if (z2) {
                                    return;
                                }
                                Handler handler4 = handler3;
                                C1075453g c1075453g11 = c1075453g8;
                                AbstractC42311tU.A00();
                                handler4.postDelayed((Runnable) c1075453g11.A00, anonymousClass6253.A01);
                            }
                        });
                        c1075453g10.A01(c62d2);
                        AbstractC42311tU.A00();
                        Animator animator2 = (Animator) c1075453g9.A00;
                        if (animator2 != null) {
                            C0ID.A00(animator2);
                        }
                    }
                };
            default:
                C1728385h c1728385h = (C1728385h) this.A05;
                C41681s6 c41681s6 = ((C479229a) this.A04).A06;
                Photo photo = c1728385h.A0E;
                FbUserSession fbUserSession = c1728385h.A02;
                JZA jza = c1728385h.A04;
                InterfaceC84623wX interfaceC84623wX = c1728385h.A03;
                C53V c53v = c1728385h.A05;
                int color = c1728385h.A00;
                int i2 = c1728385h.A01;
                Boolean bool = c1728385h.A0K;
                if (C24750yX.areEqual(c1728385h.A0J, true)) {
                    z = c1728385h.A0a;
                }
                C4ZN c4zn = c1728385h.A06;
                boolean z2 = c1728385h.A0Z;
                boolean z3 = c1728385h.A0U;
                C113465Tw c113465Tw = (C113465Tw) ((C2JG) this.A03).A00();
                C1729485t c1729485t = (C1729485t) ((C2JG) this.A01).A00();
                boolean zBooleanValue = ((Boolean) ((C2JG) this.A00).A00()).booleanValue();
                Object obj = this.A02;
                boolean z4 = photo.A0K;
                int iA08 = z4 ? C18N.A08(C1CO.A08(), 36597308955037473L) : Integer.MAX_VALUE;
                if (color == -1) {
                    color = c41681s6.A0C.getColor(C01872._name_removed__res_0x7f1800de);
                }
                C53G c53gA00 = C53T.A00(C53F.A0P);
                if (!z4 || !z3) {
                    zBooleanValue = true;
                }
                c53gA00.A0J = zBooleanValue;
                ((HTF) c53gA00).A04 = jza;
                c53gA00.A0H = Integer.valueOf(color);
                c53gA00.A00 = 0;
                C78303kQ c78303kQ = null;
                c53gA00.A09 = null;
                c53gA00.A0L = true;
                C2CA c2ca = new C2CA();
                c2ca.A07 = false;
                c2ca.A08 = true;
                c2ca.A0A = bool != null ? bool.booleanValue() : false;
                c2ca.A00 = iA08;
                ((HTF) c53gA00).A06 = new C2C8(c2ca);
                ((HTF) c53gA00).A0E = true;
                ((HTF) c53gA00).A0D = z;
                if (obj != null && (c1727985d = c1728385h.A0G) != null) {
                    c4zn = (AbstractC36457HTv) c1727985d.A00.getValue();
                }
                ((HTF) c53gA00).A0A = c4zn;
                ((HTF) c53gA00).A0B = true;
                int i3 = photo.A03;
                if (i3 > 0 && (i = photo.A04) > 0) {
                    long jA05 = AbstractC480029j.A05(new C479229a(c41681s6), C01882._name_removed__res_0x7f190013);
                    C24750yX.A0C(c41681s6.A0E);
                    c78303kQ = new C78303kQ(i, i3, Math.max(C2H6.A00(r12, jA05), C2H6.A00(r12, AbstractC480029j.A05(new C479229a(c41681s6), C01882._name_removed__res_0x7f1900ed))), 0.6666667f);
                }
                ((HTF) c53gA00).A07 = c78303kQ;
                ((HTF) c53gA00).A05 = c53v;
                c53gA00.A01(interfaceC84623wX);
                if (c1729485t == null || (c03r = (C03R) c1729485t.A00.get()) == null || (drawable = (Drawable) c03r.second) == null) {
                    c53gA00.A03(color);
                } else {
                    c53gA00.A08(drawable, InterfaceC84623wX.A01);
                }
                c53gA00.A0M = true;
                if (z2 || !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340525009147280L)) {
                    Context context = c41681s6.A0C;
                    C24750yX.A0C(context);
                    C1729785w c1729785w = new C1729785w(context, c113465Tw);
                    ((C8t5) c1729785w).A01 = false;
                    if (i2 == 0) {
                        i2 = -1;
                    }
                    ((C8t5) c1729785w).A00 = i2;
                    c1729785w.invalidateSelf();
                    c1729785w.A01 = AnonymousClass862.A00;
                    c1729685v = c1729785w;
                } else {
                    C41731sB c41731sB = c41681s6.A0E;
                    C24750yX.A0C(c41731sB);
                    c1729685v = new C1729685v(fbUserSession, c41731sB);
                }
                c53gA00.A0C = c1729685v;
                return new C53F(c53gA00);
        }
    }
}
