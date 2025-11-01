package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxObservable;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.storyreply.sender.StoryReplyMessageSender;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.8rn */
/* loaded from: classes5.dex */
public final class C187438rn extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f501$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C187438rn(int i, Object obj, Object obj2) {
        super(0);
        this.f501$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static Object A00(C187438rn c187438rn) {
        C479229a c479229a = (C479229a) c187438rn.A00;
        EnumC78663l7 enumC78663l7 = EnumC78663l7.A1W;
        Integer num = C0RG.A0C;
        return AbstractC16250gj.A1H(new BS2(null, null, enumC78663l7, COS.A0D, num, AbstractC480029j.A08(c479229a, 2132034690), "", 0), new BS2(null, null, EnumC78663l7.A0V, COS.A05, num, AbstractC480029j.A08(c479229a, 2132023448), "LAUGH", 1), new BS2(null, null, EnumC78663l7.A0g, COS.A06, num, AbstractC480029j.A08(c479229a, 2132024919), "LOVE", 2), new BS2(null, null, EnumC78663l7.A0W, COS.A08, num, AbstractC480029j.A08(c479229a, 2132032528), "SAD", 3), new BS2(null, null, EnumC78663l7.A1Y, COS.A02, num, AbstractC480029j.A08(c479229a, 2132019604), "BYE", 4), new BS2(null, null, EnumC78663l7.A0e, COS.A0C, num, AbstractC480029j.A08(c479229a, 2132034539), "THUMBS_UP", 5), new BS2(null, null, EnumC78663l7.A0F, COS.A03, num, AbstractC480029j.A08(c479229a, 2132019817), "CELEBRATION", 6));
    }

    public static Object A01(C187438rn c187438rn) {
        int[] iArr;
        Context contextA00;
        int i;
        C195569Kd c195569Kd = (C195569Kd) c187438rn.A01;
        C479229a c479229a = (C479229a) c187438rn.A00;
        EnumC113145Sj enumC113145Sj = c195569Kd.A01;
        AbstractC57692StS abstractC57692StS = AbstractC57692StS.$redex_init_class;
        int iOrdinal = enumC113145Sj.ordinal();
        if (iOrdinal == 10) {
            iArr = new int[]{AbstractC480329m.A00(c479229a).getColor(C01872._name_removed__res_0x7f1802e1), 0};
            contextA00 = AbstractC480329m.A00(c479229a);
            i = C01872._name_removed__res_0x7f1802e2;
        } else if (iOrdinal == 12) {
            iArr = new int[]{AbstractC480329m.A00(c479229a).getColor(C01872._name_removed__res_0x7f1802e3), 0};
            contextA00 = AbstractC480329m.A00(c479229a);
            i = C01872._name_removed__res_0x7f1802e4;
        } else if (iOrdinal == 11) {
            iArr = new int[]{AbstractC480329m.A00(c479229a).getColor(C01872._name_removed__res_0x7f1802e7), 0};
            contextA00 = AbstractC480329m.A00(c479229a);
            i = C01872._name_removed__res_0x7f1802e8;
        } else {
            if (iOrdinal != 9) {
                return null;
            }
            iArr = new int[]{AbstractC480329m.A00(c479229a).getColor(C01872._name_removed__res_0x7f1802e5), 0};
            contextA00 = AbstractC480329m.A00(c479229a);
            i = C01872._name_removed__res_0x7f1802e6;
        }
        iArr[1] = contextA00.getColor(i);
        return new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
    }

    public static Object A02(C187438rn c187438rn) {
        C140626hx c140626hx = (C140626hx) c187438rn.A01;
        FbUserSession fbUserSessionAo4 = c140626hx.Ao4();
        InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        MigColorScheme migColorScheme = c149256xQ.BJF().A0E;
        C24750yX.A0C(migColorScheme);
        InterfaceC22181AhA interfaceC22181AhA = (InterfaceC22181AhA) c149256xQ.A0G.getValue();
        InterfaceC147926v3 interfaceC147926v3AyX = c140626hx.AyX();
        boolean zBDt = c140626hx.BDt();
        C2X9 c2x9 = (C2X9) C273418w.A0D(c149256xQ.A04);
        InterfaceC90084Ig interfaceC90084IgAr1 = c149256xQ.A0W.Ar1();
        C1727885c c1727885c = new C1727885c(AbstractC16250gj.A1F(C18N.A1X(c140626hx.A06(), 36310632781513682L) ? new C149536xs(C21732AYt.A00) : null));
        C1513472h c1513472h = new C1513472h();
        C199659cB c199659cB = new C199659cB();
        c199659cB.A00 = c149256xQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C08Q c08q = (C08Q) c187438rn.A00;
        C148026vD c148026vD = new C148026vD();
        AbstractC165637oT.A1P(fbUserSessionAo4, interfaceC22348Ak9Af7, interfaceC22181AhA);
        C24750yX.A0G(interfaceC147926v3AyX, 5);
        C21426AMg c21426AMg = new C21426AMg();
        c21426AMg.A00 = fbUserSessionAo4;
        c21426AMg.A08 = interfaceC22348Ak9Af7;
        c21426AMg.A01 = migColorScheme;
        c21426AMg.A07 = interfaceC22181AhA;
        c21426AMg.A0B = interfaceC147926v3AyX;
        c21426AMg.A0D = zBDt;
        c21426AMg.A05 = c2x9;
        c21426AMg.A06 = c148026vD;
        c21426AMg.A09 = interfaceC90084IgAr1;
        c21426AMg.A0A = c1727885c;
        c21426AMg.A04 = c1513472h;
        c21426AMg.A0C = c08q;
        c21426AMg.A03 = c199659cB;
        c21426AMg.A02 = AnonymousClass709.A0J;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c21426AMg;
    }

    public static Object A03(C187438rn c187438rn) {
        C9LX c9lx = (C9LX) c187438rn.A01;
        CXW cxw = (CXW) AbstractC29061Hl.A06(c9lx.A01, 82677);
        A24 a24 = (A24) C272118f.A01(69345);
        C273418w.A0G(cxw.A00);
        C1BN.A0A();
        a24.A02(true, C18N.A1X(C1CO.A08(), 36320322221064429L));
        return new C2JO(new C187438rn(48, AbstractC42681u7.A02(null, null, new C22684Apk(c187438rn.A00, c9lx, a24, cxw, (InterfaceC09350Kg) null, 39, 42), AbstractC43061un.A01(AbstractC43031uk.A00()), 3), a24));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ShapeDrawable shapeDrawableA0E;
        Paint paint;
        InterfaceC22548AnS interfaceC22548AnS;
        Integer num;
        C479229a c479229a;
        int i;
        long j;
        float fA02;
        float[] fArr;
        int i2;
        C5W2 c5w2;
        switch (this.f501$t) {
            case 0:
                AbstractC272018e.A05(148120);
                Context contextA00 = AbstractC480329m.A00((C479229a) this.A00);
                IR9 ir9 = (IR9) this.A01;
                ThreadKey threadKey = ir9.A08;
                C41998JtT c41998JtT = new C41998JtT(contextA00, threadKey, ir9.A0E, C18O.A1W(ir9.A0B, C9Y7.A02));
                c41998JtT.A07(threadKey);
                return c41998JtT;
            case 1:
                AbstractC165617oR.A1Z(((C25052Bph) this.A01).A03, AbstractC165607oQ.A1b((List) this.A00));
                return AbstractC165627oS.A0S(30);
            case 2:
                AbstractC272018e.A05(148135);
                return new StoryReplyMessageSender((FbUserSession) this.A01, (Context) this.A00);
            case 3:
                ((C146676sx) this.A00).A00((ThreadKey) this.A01, C0RG.A01);
                return C0Es.A00;
            case 4:
                Resources resourcesA09 = AbstractC165607oQ.A09(((C479229a) this.A00).A06);
                return Integer.valueOf(resourcesA09.getDisplayMetrics().widthPixels / (resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19000b) + (resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e) * 2)));
            case 5:
                AbstractCollection abstractCollection = (AbstractCollection) ((C2JG) this.A00).A00();
                int[] iArr = new int[abstractCollection.size() + 1];
                Iterator it = abstractCollection.iterator();
                int size = 0;
                int i3 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    iArr[i3] = size;
                    List list = ((EmojiSet) next).A03.A01;
                    size += (list.isEmpty() ? 1 : list.size()) + 1;
                    i3 = i4;
                }
                iArr[abstractCollection.size()] = size;
                return iArr;
            case 6:
                C25116Bqj c25116Bqj = (C25116Bqj) this.A01;
                float fA01 = C8t6.A01(C0RG.A0N);
                float[] fArr2 = new float[8];
                int i5 = 0;
                do {
                    fArr2[i5] = fA01;
                    i5++;
                } while (i5 < 8);
                shapeDrawableA0E = AbstractC165637oT.A0E(fArr2);
                paint = shapeDrawableA0E.getPaint();
                interfaceC22548AnS = c25116Bqj.A05;
                num = C0RG.A0Y;
                paint.setColor(interfaceC22548AnS.CsH(num));
                shapeDrawableA0E.mutate();
                return shapeDrawableA0E;
            case 7:
                C24855BmW c24855BmW = (C24855BmW) this.A01;
                float fA012 = C8t6.A01(C0RG.A0N);
                float[] fArr3 = new float[8];
                int i6 = 0;
                do {
                    fArr3[i6] = fA012;
                    i6++;
                } while (i6 < 8);
                shapeDrawableA0E = AbstractC165637oT.A0E(fArr3);
                paint = shapeDrawableA0E.getPaint();
                interfaceC22548AnS = c24855BmW.A0A;
                num = C0RG.A0C;
                paint.setColor(interfaceC22548AnS.CsH(num));
                shapeDrawableA0E.mutate();
                return shapeDrawableA0E;
            case 8:
                return Integer.valueOf(((int) (AbstractC1732086v.A01(AbstractC480329m.A00(r3)) * ((C24840BmH) this.A01).A00)) - AbstractC165637oT.A05((C479229a) this.A00, C8t6.A00(C0RG.A00)));
            case 9:
                return Integer.valueOf(D46.A00.A00(AbstractC480329m.A00((C479229a) this.A00), ((C24861Bmc) this.A01).A08));
            case 10:
                float dimensionPixelSize = AbstractC165607oQ.A09(((C479229a) this.A00).A06).getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                C24709BkA c24709BkA = (C24709BkA) this.A01;
                return AbstractC50172Iv.A03(dimensionPixelSize, c24709BkA.A00, c24709BkA.A01);
            case 11:
                C22531AnA c22531AnA = (C22531AnA) this.A01;
                C479229a c479229a2 = (C479229a) this.A00;
                int iA00 = C2H6.A00(AbstractC480329m.A01(c479229a2), AbstractC480029j.A05(c479229a2, C01882._name_removed__res_0x7f1900fc));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(c22531AnA.A01);
                gradientDrawable.setSize(iA00, iA00);
                return gradientDrawable;
            case 12:
                return A00(this);
            case 13:
                boolean z = ((C9MY) this.A01).A0K;
                Object objA00 = ((C2JG) this.A00).A00();
                return z ? AbstractC210149zP.A00((ImmutableList) objA00, AbstractC204819nj.A00) : objA00;
            case 14:
                C9LU c9lu = (C9LU) this.A01;
                SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(c9lu.A04);
                C479229a c479229a3 = (C479229a) this.A00;
                InterfaceC77103i2 interfaceC77103i2A0y = AbstractC165627oS.A0y(c9lu.A03);
                long j2 = c9lu.A01;
                C41731sB c41731sB = c479229a3.A06.A0E;
                C24750yX.A0C(c41731sB);
                interfaceC77103i2A0y.A7c(spannableStringBuilderA0A, C2H6.A00(c41731sB, j2));
                return spannableStringBuilderA0A;
            case 15:
                ((InputMethodManager) AbstractC165627oS.A12(((C137236bs) this.A00).A00, 131209)).hideSoftInputFromWindow(((View) this.A01).getWindowToken(), 0);
                return C0Es.A00;
            case 16:
                C1513172d.A00((ViewGroup) this.A00, (C1513172d) this.A01);
                return C0Es.A00;
            case 17:
                C25130Bqx c25130Bqx = (C25130Bqx) this.A01;
                c479229a = (C479229a) this.A00;
                i = c25130Bqx.A02;
                j = c25130Bqx.A07;
                fA02 = AbstractC165617oR.A02(c479229a, j);
                fArr = new float[8];
                i2 = 0;
                do {
                    fArr[i2] = fA02;
                    i2++;
                } while (i2 < 8);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(i);
                gradientDrawable2.setCornerRadii(fArr);
                gradientDrawable2.setShape(0);
                return gradientDrawable2;
            case 18:
                C25130Bqx c25130Bqx2 = (C25130Bqx) this.A01;
                c479229a = (C479229a) this.A00;
                i = c25130Bqx2.A05;
                j = c25130Bqx2.A09;
                fA02 = AbstractC165617oR.A02(c479229a, j);
                fArr = new float[8];
                i2 = 0;
                do {
                    fArr[i2] = fA02;
                    i2++;
                } while (i2 < 8);
                GradientDrawable gradientDrawable22 = new GradientDrawable();
                gradientDrawable22.setColor(i);
                gradientDrawable22.setCornerRadii(fArr);
                gradientDrawable22.setShape(0);
                return gradientDrawable22;
            case 19:
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                C22612AoW c22612AoW = (C22612AoW) this.A01;
                C479229a c479229a4 = (C479229a) this.A00;
                gradientDrawable3.setColor(c22612AoW.A00);
                gradientDrawable3.setShape(0);
                gradientDrawable3.setCornerRadius(AbstractC165617oR.A02(c479229a4, AbstractC480029j.A05(c479229a4, C01882._name_removed__res_0x7f190008)));
                return gradientDrawable3;
            case 20:
                C479229a c479229a5 = (C479229a) this.A00;
                return new C99T(AbstractC480329m.A00(c479229a5), ((C24710BkB) this.A01).A00, C41601rw.A02.A03(AbstractC480329m.A00(c479229a5), EnumC41571rt.A0K));
            case 21:
                return AbstractC168877uz.A01(AbstractC165617oR.A09(this.A00), ((C24800Bld) this.A01).A07);
            case 22:
                C45811zp c45811zp = C45801zo.A03;
                Context context = ((C479229a) this.A00).A06.A0C;
                return c45811zp.A02(C18N.A0F(context), ((C24800Bld) this.A01).A02, AbstractC41929Jru.A00(context, EnumC41571rt.A2G));
            case 23:
                return Integer.valueOf(D46.A00.A00(C41681s6.A00(((C479229a) this.A00).A06), ((C24859Bma) this.A01).A07));
            case 24:
                ((C2JG) this.A00).A05(new C22405Al5(this.A01, 48));
                return C0Es.A00;
            case 25:
            case 27:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            default:
                C140626hx c140626hx = (C140626hx) this.A00;
                return new InterfaceC165467o1(((InterfaceC22349AkA) c140626hx.A07).Ao4(), c140626hx.BIw(), c140626hx.Af7(), (InterfaceC22075AfB) this.A01) { // from class: X.7xb
                    public final InterfaceC21901AcL A00;
                    public final FbUserSession A01;
                    public final ThreadKey A02;
                    public final InterfaceC22290AjA A03;
                    public final C167187rr A04;
                    public final InterfaceC22075AfB A05;

                    public C170437xb(FbUserSession fbUserSession, ThreadKey threadKey2, InterfaceC22290AjA interfaceC22290AjA, InterfaceC22075AfB interfaceC22075AfB) {
                        C24750yX.A0G(interfaceC22290AjA, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        C24750yX.A0G(threadKey2, 3);
                        this.A03 = interfaceC22290AjA;
                        this.A01 = fbUserSession;
                        this.A02 = threadKey2;
                        this.A05 = interfaceC22075AfB;
                        this.A00 = EnumC149266xR.A13;
                        this.A04 = new C167187rr(threadKey2);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:38:0x004f  */
                    @Override // p000X.InterfaceC165467o1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list2, int i7) {
                        boolean z2;
                        C24750yX.A0G(c44101wk, 0);
                        C24750yX.A0G(c1gb, 2);
                        C24750yX.A0G(interfaceC21908AcS, 3);
                        if (!this.A04.BZY(interfaceC21908AcS, i7)) {
                            return c1gb;
                        }
                        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
                        C131006Ej c131006Ej = c131016Ek.A01;
                        HeterogeneousMap heterogeneousMap = c131006Ej.A01;
                        AnonymousClass289 anonymousClass289 = C168687uf.A04;
                        C168687uf c168687uf = (C168687uf) heterogeneousMap.A00(anonymousClass289);
                        C186418px c186418pxBK7 = null;
                        Integer numValueOf = c168687uf != null ? Integer.valueOf(c168687uf.A01) : null;
                        C168687uf c168687uf2 = (C168687uf) heterogeneousMap.A00(anonymousClass289);
                        int i8 = c168687uf2 != null ? c168687uf2.A00 : 1;
                        C168687uf c168687uf3 = (C168687uf) heterogeneousMap.A00(anonymousClass289);
                        if (c168687uf3 != null) {
                            z2 = c168687uf3.A03;
                        }
                        Context context2 = c44101wk.A0C;
                        C24750yX.A0C(context2);
                        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context2, 66203);
                        InterfaceC22075AfB interfaceC22075AfB = this.A05;
                        if (interfaceC22075AfB != null) {
                            c186418pxBK7 = interfaceC22075AfB.BK7(c131006Ej.A00, numValueOf, Integer.valueOf(i8), Integer.valueOf(this.A03.BHJ(context2)), Long.valueOf(((AbstractC187088rA) c131016Ek.A00).A02), z2);
                        }
                        C26u c26uA01 = C26D.A01(c44101wk, null, 0);
                        c26uA01.A0Y(1.0f);
                        c26uA01.A2P(new C170497xh(this.A01, c186418pxBK7, migColorScheme, i8));
                        c26uA01.A2P(c1gb);
                        return c26uA01.A00;
                    }

                    @Override // p000X.InterfaceC163077jr
                    public /* bridge */ /* synthetic */ Object AoT() {
                        return this.A00;
                    }
                };
            case 26:
                return new C21434AMo(((InterfaceC22349AkA) ((C186848qi) this.A01).A07).Af7(), (InterfaceC22152Agc) this.A00);
            case 28:
                return new ANR((C170317xO) AbstractC165607oQ.A14(this.A00), ((C140626hx) this.A01).Af7());
            case 29:
                EnumC149266xR enumC149266xR = EnumC149266xR.A0D;
                C0K4 c0k4 = (C0K4) this.A00;
                return C186848qi.A01(enumC149266xR, new C7sL(c0k4), new C187438rn(28, c0k4, this.A01));
            case 30:
                C0K4 c0k42 = (C0K4) this.A00;
                C186018pJ c186018pJ = c0k42 != null ? (C186018pJ) c0k42.getValue() : null;
                C140626hx c140626hx2 = (C140626hx) this.A01;
                return new C186028pK(c140626hx2.AZ5(), c186018pJ, c140626hx2.BMt(), c140626hx2.Af7(), C0RG.A00);
            case 31:
                final InterfaceC22348Ak9 interfaceC22348Ak9Af7 = ((C140626hx) this.A01).Af7();
                final InterfaceC22048Aek interfaceC22048Aek = (InterfaceC22048Aek) ((C0K4) this.A00).getValue();
                final C165847oo c165847oo = C165847oo.A00;
                return new InterfaceC165467o1(c165847oo, interfaceC22048Aek, interfaceC22348Ak9Af7) { // from class: X.8sw
                    public final InterfaceC21901AcL A00;
                    public final C7p1 A01;
                    public final InterfaceC22048Aek A02;
                    public final InterfaceC22182AhB A03;

                    {
                        C18P.A1I(interfaceC22348Ak9Af7, interfaceC22048Aek);
                        this.A03 = interfaceC22348Ak9Af7;
                        this.A02 = interfaceC22048Aek;
                        this.A00 = EnumC149266xR.A0b;
                        this.A01 = new C7p1(new C166497qM(new C0DF(interfaceC22048Aek)), c165847oo);
                    }

                    @Override // p000X.InterfaceC165467o1
                    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list2, int i7) {
                        C24750yX.A0G(c44101wk, 0);
                        C18Q.A0W(c6ba, c1gb, interfaceC21908AcS);
                        C24750yX.A0G(list2, 5);
                        if (this.A01.BZY(interfaceC21908AcS, i7)) {
                            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                            InterfaceC22237AiH interfaceC22237AiHB2t = this.A02.B2t(interfaceC21908AcS);
                            if (interfaceC22237AiHB2t != null) {
                                return new C188528ud(C41681s6.A00(c44101wk), c1gb, interfaceC22237AiHB2t, this.A03, interfaceC164647mX, interfaceC21908AcS, ((AbstractC187088rA) interfaceC164647mX).A0F ? C28u.FLEX_END : C28u.FLEX_START, C01882._name_removed__res_0x7f190027, C01882._name_removed__res_0x7f19001b);
                            }
                        }
                        return c1gb;
                    }

                    @Override // p000X.InterfaceC163077jr
                    public /* bridge */ /* synthetic */ Object AoT() {
                        return this.A00;
                    }
                };
            case 32:
                return A02(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                FbUserSession fbUserSessionAo4 = ((C140626hx) this.A01).Ao4();
                C189398w5 c189398w5 = (C189398w5) this.A00;
                return new AN9(fbUserSessionAo4, c189398w5.A02, c189398w5.A03, c189398w5.A04, c189398w5.A05, c189398w5.A06, c189398w5.A07, c189398w5.A08, c189398w5.A09, c189398w5.A01, c189398w5.A00, c189398w5.A0A);
            case 34:
                return new ANS((C206649r4) AbstractC165607oQ.A14(this.A01), (C1514472u) this.A00);
            case 36:
                C140626hx c140626hx3 = (C140626hx) this.A01;
                MigColorScheme migColorScheme = ((C149256xQ) c140626hx3.A07).BJF().A0E;
                C24750yX.A0C(migColorScheme);
                return new C21445AMz(c140626hx3.Ao4(), migColorScheme, c140626hx3.Af7(), C18N.A1X(c140626hx3.A06(), 36322894905298432L) ? (C08Q) this.A00 : null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24827Bm4 c24827Bm4 = (C24827Bm4) this.A01;
                boolean zA02 = ((C146606sq) C272118f.A01(68452)).A02();
                Integer num2 = C0RG.A0N;
                int iA002 = zA02 ? C8t6.A00(num2) : C8t6.A01(num2);
                float[] fArr4 = new float[8];
                int i7 = 0;
                do {
                    fArr4[i7] = iA002;
                    i7++;
                } while (i7 < 8);
                shapeDrawableA0E = AbstractC165637oT.A0E(fArr4);
                paint = shapeDrawableA0E.getPaint();
                interfaceC22548AnS = c24827Bm4.A03;
                num = C0RG.A0C;
                paint.setColor(interfaceC22548AnS.CsH(num));
                shapeDrawableA0E.mutate();
                return shapeDrawableA0E;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return AbstractC93754aD.A0O().A07(((C25187Brs) this.A01).A01, C2JK.SIZE_36);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC165617oR.A1T((C133746Pz) AbstractC165627oS.A12((Context) this.A00, 49494), 2132022758);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C9W7 c9w7 = (C9W7) this.A01;
                InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) this.A00;
                C4H5 c4h5 = c9w7.A01.A07;
                CKZ ckz = CKZ.A0E;
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                String str = null;
                if ((interfaceC164647mX instanceof C5W2) && (c5w2 = (C5W2) interfaceC164647mX) != null) {
                    str = c5w2.A03;
                }
                c4h5.ARf(AbstractC26581Cg6.A00(ckz, str));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                MailboxObservable mailboxObservable = (MailboxObservable) this.A01;
                mailboxObservable.removeResultCallback((MailboxCallback) this.A00);
                mailboxObservable.addResultCallback(new C187208rO(mailboxObservable, 38));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return C5LL.A01(((C9O0) this.A01).A00, C18O.A0x("globalKey", ((C479229a) this.A00).A06.A0O()));
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new AKu(this.A00, this.A01, 0);
            case 44:
                C8ZJ c8zj = (C8ZJ) C272118f.A01(68570);
                C195569Kd c195569Kd = (C195569Kd) this.A01;
                String str2 = c195569Kd.A02;
                C28456Db4 c28456Db4 = (C28456Db4) this.A00;
                c8zj.A00(c28456Db4, str2);
                return new C2JO(new C187348rc(36, c28456Db4, c8zj, c195569Kd));
            case 45:
                return A01(this);
            case 46:
                return new AKu(this.A00, this.A01, 1);
            case 47:
                return new AKu(this.A00, this.A01, 2);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((A24) this.A01).A01(C9WY.A00);
                ((InterfaceC880948m) this.A00).ADv(null);
                return C0Es.A00;
            case 49:
                return A03(this);
        }
    }
}
