package p000X;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.facebook.xapp.messaging.magicchat.blokssheet.composer.event.ActivateMagicExpressionsEvent;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.8rR */
/* loaded from: classes5.dex */
public final class C187238rR extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f481$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C187238rR(Object obj, int i) {
        super(1);
        this.f481$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object obj2;
        Object obj3;
        Function2 function2;
        AnonymousClass706 anonymousClass706;
        C5W3 c5w3;
        Object obj4;
        int i;
        AnonymousClass706 anonymousClass7062;
        C5W3 c5w32;
        Function0 c187248rS;
        AnonymousClass706 anonymousClass7063;
        int i2;
        C5W3 c5w33;
        AnonymousClass709 anonymousClass709;
        Function0 c187248rS2;
        C1508770g c1508770g;
        AnonymousClass709 anonymousClass7092;
        Object objA01;
        Function0 c187248rS3;
        C1508770g c1508770g2;
        InterfaceC21903AcN interfaceC21903AcN;
        List listA1F;
        List listB24;
        List listB242;
        InterfaceC22152Agc interfaceC22152AgcA02;
        List list;
        InterfaceC163087js c7t3;
        Function0 c187258rT;
        AnonymousClass706 anonymousClass7064;
        int i3;
        C5W3 c5w34;
        C1508570e c1508570eA02;
        List listA0e;
        String str;
        boolean z;
        C4H5 c4h5Adn;
        String str2;
        String str3;
        Object obj5;
        int i4;
        Object value;
        Function0 function0;
        switch (this.f481$t) {
            case 0:
                List list2 = (List) obj;
                C24750yX.A0G(list2, 0);
                obj2 = list2.get(0);
                obj3 = list2.get(1);
                function2 = (Function2) this.A00;
                if (obj2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (obj3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                return function2.invoke(obj2, obj3);
            case 1:
                List list3 = (List) obj;
                C24750yX.A0G(list3, 0);
                obj2 = list3.get(0);
                obj3 = list3.get(1);
                function2 = (Function2) this.A00;
                if (obj2 == null) {
                    throw AnonymousClass001.A0O();
                }
                return function2.invoke(obj2, obj3);
            case 2:
                List list4 = (List) obj;
                C24750yX.A0G(list4, 0);
                Object obj6 = list4.get(0);
                Object obj7 = list4.get(1);
                Object obj8 = list4.get(2);
                Function3 function3 = (Function3) this.A00;
                if (obj6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (obj7 != null) {
                    return function3.invoke(obj6, obj7, obj8);
                }
                throw AnonymousClass001.A0P("Required value was null.");
            case 3:
                anonymousClass706 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass706, 0);
                c5w3 = C5W3.A05;
                obj4 = this.A00;
                i = 27;
                c187248rS3 = new C187248rS(obj4, i);
                anonymousClass706.A04(c5w3, c187248rS3);
                return C0Es.A00;
            case 4:
                anonymousClass7062 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass7062, 0);
                c5w32 = C5W3.A0Z;
                c187248rS = new C187248rS(this.A00, 32);
                anonymousClass7062.A03(c5w32, c187248rS);
                return C0Es.A00;
            case 5:
                anonymousClass7063 = (AnonymousClass706) obj;
                i2 = 0;
                C24750yX.A0G(anonymousClass7063, 0);
                c5w33 = C5W3.A08;
                Object obj9 = this.A00;
                anonymousClass709 = AnonymousClass709.A09;
                c187248rS2 = new C187248rS(obj9, 34);
                interfaceC22152AgcA02 = C186848qi.A02(anonymousClass709, C149366xb.A00, c187248rS2);
                anonymousClass7063.A02(c5w33, interfaceC22152AgcA02, new InterfaceC22152Agc[i2]);
                return C0Es.A00;
            case 6:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass7092 = AnonymousClass709.A09;
                objA01 = C186848qi.A01(EnumC149266xR.A0A, C149366xb.A00, C168327u3.A00);
                listA0e = Collections.singletonList(objA01);
                C24750yX.A0C(listA0e);
                c1508770g.A01(anonymousClass7092, listA0e);
                return C0Es.A00;
            case 7:
                anonymousClass706 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass706, 0);
                c5w3 = C5W3.A0B;
                obj4 = this.A00;
                i = 40;
                c187248rS3 = new C187248rS(obj4, i);
                anonymousClass706.A04(c5w3, c187248rS3);
                return C0Es.A00;
            case 8:
                C200109dD c200109dD = (C200109dD) obj;
                C24750yX.A0G(c200109dD, 0);
                C186848qi.A05(c200109dD, this.A00);
                return C0Es.A00;
            case 9:
                C140626hx c140626hx = (C140626hx) obj;
                C24750yX.A0G(c140626hx, 0);
                AbstractC165667oW.A02(c140626hx, true);
                Object obj10 = this.A00;
                C24750yX.A0G(obj10, 1);
                c140626hx.A0C(new C22393Akt(39, obj10, c140626hx));
                c140626hx.A0B(new C187238rR(c140626hx, 13));
                return C0Es.A00;
            case 10:
                Iterable iterable = (Iterable) obj;
                C24750yX.A0G(iterable, 0);
                Object obj11 = this.A00;
                E52 e52 = new E52(obj11, 3);
                return AbstractC12100Xa.A0e(iterable, AbstractC16250gj.A1F(C186848qi.A02(AnonymousClass709.A0J, C149366xb.A00, new C187438rn(32, e52, obj11))));
            case 11:
                AnonymousClass706 anonymousClass7065 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass7065, 0);
                anonymousClass7065.A05(C5W3.A0E, new C187238rR(this.A00, 10));
                return C0Es.A00;
            case 12:
                c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                interfaceC21903AcN = AnonymousClass709.A0J;
                EnumC149266xR enumC149266xR = EnumC149266xR.A0C;
                C168167tm c168167tm = new C168167tm();
                C186848qi c186848qi = (C186848qi) this.A00;
                listA1F = AbstractC16250gj.A1F(C186848qi.A01(enumC149266xR, c168167tm, new C187258rT(c186848qi, 2)));
                Object objA08 = c186848qi.A00;
                if (objA08 == null) {
                    objA08 = c186848qi.A08();
                }
                listB24 = ((InterfaceC22255Aib) objA08).B24();
                listB242 = AbstractC12100Xa.A0e(listB24, listA1F);
                c1508770g2.A00(interfaceC21903AcN, listB242);
                return C0Es.A00;
            case 13:
                c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                interfaceC21903AcN = AnonymousClass709.A0T;
                listB242 = ((InterfaceC22255Aib) ((C186848qi) this.A00).A08()).B24();
                c1508770g2.A00(interfaceC21903AcN, listB242);
                return C0Es.A00;
            case 14:
                anonymousClass7063 = (AnonymousClass706) obj;
                i2 = 0;
                C24750yX.A0G(anonymousClass7063, 0);
                C5W3 c5w35 = C5W3.A0F;
                Object obj12 = this.A00;
                AnonymousClass709 anonymousClass7093 = AnonymousClass709.A0N;
                C187258rT c187258rT2 = new C187258rT(obj12, 3);
                C149366xb c149366xb = C149366xb.A00;
                anonymousClass7063.A02(c5w35, C186848qi.A02(anonymousClass7093, c149366xb, c187258rT2), new InterfaceC22152Agc[0]);
                c5w33 = C5W3.A0G;
                interfaceC22152AgcA02 = C186848qi.A02(AnonymousClass709.A0O, c149366xb, new C187258rT(obj12, 4));
                anonymousClass7063.A02(c5w33, interfaceC22152AgcA02, new InterfaceC22152Agc[i2]);
                return C0Es.A00;
            case 15:
                list = (List) obj;
                C24750yX.A0G(list, 0);
                c7t3 = new C7t3();
                c187258rT = C7t4.A00;
                list.add(C186848qi.A03(c7t3, c187258rT));
                return C0Es.A00;
            case 16:
                list = (List) obj;
                C24750yX.A0G(list, 0);
                C140626hx c140626hx2 = (C140626hx) this.A00;
                final FbUserSession fbUserSessionAo4 = c140626hx2.Ao4();
                c7t3 = new InterfaceC163087js(fbUserSessionAo4) { // from class: X.7t5
                    public final FbUserSession A00;

                    {
                        C24750yX.A0G(fbUserSessionAo4, 1);
                        this.A00 = fbUserSessionAo4;
                    }

                    @Override // p000X.InterfaceC163087js
                    public /* bridge */ /* synthetic */ boolean BZW(InterfaceC164647mX interfaceC164647mX) {
                        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343780593772732L);
                    }
                };
                c187258rT = new C187258rT(c140626hx2, 5);
                list.add(C186848qi.A03(c7t3, c187258rT));
                return C0Es.A00;
            case 17:
                anonymousClass7062 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass7062, 0);
                c5w32 = C5W3.A0K;
                c187248rS = new C187258rT(this.A00, 14);
                anonymousClass7062.A03(c5w32, c187248rS);
                return C0Es.A00;
            case 18:
                anonymousClass7064 = (AnonymousClass706) obj;
                i3 = 0;
                C24750yX.A0G(anonymousClass7064, 0);
                c5w34 = C5W3.A0Q;
                c1508570eA02 = C186848qi.A02(AnonymousClass709.A0S, new AK2(), new C187258rT(this.A00, 15));
                anonymousClass7064.A00(c5w34, c1508570eA02, new InterfaceC22152Agc[i3]);
                return C0Es.A00;
            case 19:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass7092 = AnonymousClass709.A0S;
                C186848qi c186848qi2 = (C186848qi) this.A00;
                listA0e = AbstractC12100Xa.A0e(((AMW) c186848qi2.A08()).A01, AbstractC93734aB.A1E(new InterfaceC165467o1[]{((AMW) c186848qi2.A08()).A04.AcV(), C1508970i.A02}));
                c1508770g.A01(anonymousClass7092, listA0e);
                return C0Es.A00;
            case 20:
                anonymousClass7064 = (AnonymousClass706) obj;
                i3 = 0;
                C24750yX.A0G(anonymousClass7064, 0);
                c5w34 = C5W3.A0Z;
                c1508570eA02 = C186848qi.A02(AnonymousClass709.A0L, C149366xb.A00, C1730386c.A00);
                anonymousClass7064.A00(c5w34, c1508570eA02, new InterfaceC22152Agc[i3]);
                return C0Es.A00;
            case 21:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass7092 = AnonymousClass709.A0L;
                objA01 = this.A00;
                listA0e = Collections.singletonList(objA01);
                C24750yX.A0C(listA0e);
                c1508770g.A01(anonymousClass7092, listA0e);
                return C0Es.A00;
            case 22:
                str = (String) obj;
                z = false;
                C24750yX.A0G(str, 0);
                c4h5Adn = ((C140626hx) this.A00).Adn();
                if (c4h5Adn != null) {
                    str2 = null;
                    str3 = "reaction";
                    AbstractC169187vW.A01(c4h5Adn, str, str3, str2, z);
                }
                return C0Es.A00;
            case 23:
            case 27:
                str = (String) obj;
                z = false;
                C24750yX.A0G(str, 0);
                c4h5Adn = ((C140626hx) this.A00).Adn();
                if (c4h5Adn != null) {
                    str2 = null;
                    str3 = "hotlike";
                    AbstractC169187vW.A01(c4h5Adn, str, str3, str2, z);
                }
                return C0Es.A00;
            case 24:
                anonymousClass706 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass706, 0);
                C5W3 c5w36 = C5W3.A0O;
                obj5 = this.A00;
                anonymousClass706.A04(c5w36, new C187258rT(obj5, 32));
                c5w3 = C5W3.A0N;
                i4 = 34;
                c187248rS3 = new C187258rT(obj5, i4);
                anonymousClass706.A04(c5w3, c187248rS3);
                return C0Es.A00;
            case 25:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                AnonymousClass709 anonymousClass7094 = AnonymousClass709.A0b;
                C186848qi c186848qi3 = (C186848qi) this.A00;
                Object objA082 = c186848qi3.A00;
                if (objA082 == null) {
                    objA082 = c186848qi3.A08();
                }
                List listSingletonList = Collections.singletonList(((C86Z) objA082).A00.getValue());
                C24750yX.A0C(listSingletonList);
                c1508770g.A01(anonymousClass7094, listSingletonList);
                anonymousClass7092 = AnonymousClass709.A0Z;
                Object objA083 = c186848qi3.A00;
                if (objA083 == null) {
                    objA083 = c186848qi3.A08();
                }
                objA01 = ((C86Z) objA083).A00.getValue();
                listA0e = Collections.singletonList(objA01);
                C24750yX.A0C(listA0e);
                c1508770g.A01(anonymousClass7092, listA0e);
                return C0Es.A00;
            case 26:
                c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                interfaceC21903AcN = AnonymousClass709.A0c;
                C186848qi c186848qi4 = (C186848qi) this.A00;
                Object objA084 = c186848qi4.A00;
                if (objA084 == null) {
                    objA084 = c186848qi4.A08();
                }
                value = ((C86Z) objA084).A05.getValue();
                listB242 = Collections.singletonList(value);
                C24750yX.A0C(listB242);
                c1508770g2.A00(interfaceC21903AcN, listB242);
                return C0Es.A00;
            case 28:
                anonymousClass7063 = (AnonymousClass706) obj;
                i2 = 0;
                C24750yX.A0G(anonymousClass7063, 0);
                c5w33 = C5W3.A0U;
                Object obj13 = this.A00;
                anonymousClass709 = AnonymousClass709.A0f;
                c187248rS2 = new C187258rT(obj13, 38);
                interfaceC22152AgcA02 = C186848qi.A02(anonymousClass709, C149366xb.A00, c187248rS2);
                anonymousClass7063.A02(c5w33, interfaceC22152AgcA02, new InterfaceC22152Agc[i2]);
                return C0Es.A00;
            case 29:
                anonymousClass7063 = (AnonymousClass706) obj;
                i2 = 0;
                C24750yX.A0G(anonymousClass7063, 0);
                c5w33 = C5W3.A0V;
                interfaceC22152AgcA02 = (C1508570e) this.A00;
                anonymousClass7063.A02(c5w33, interfaceC22152AgcA02, new InterfaceC22152Agc[i2]);
                return C0Es.A00;
            case 30:
                c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                interfaceC21903AcN = ((C1508570e) this.A00).A00;
                value = C168297tz.A01;
                listB242 = Collections.singletonList(value);
                C24750yX.A0C(listB242);
                c1508770g2.A00(interfaceC21903AcN, listB242);
                return C0Es.A00;
            case 31:
                c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                interfaceC21903AcN = AnonymousClass709.A0h;
                C186848qi c186848qi5 = (C186848qi) this.A00;
                Object objA085 = c186848qi5.A00;
                if (objA085 == null) {
                    objA085 = c186848qi5.A08();
                }
                InterfaceC165467o1 interfaceC165467o1Az5 = ((InterfaceC22255Aib) objA085).Az5();
                Object objA086 = c186848qi5.A00;
                if (objA086 == null) {
                    objA086 = c186848qi5.A08();
                }
                InterfaceC165467o1 interfaceC165467o1BO1 = ((InterfaceC22255Aib) objA086).BO1();
                Object objA087 = c186848qi5.A00;
                if (objA087 == null) {
                    objA087 = c186848qi5.A08();
                }
                listA1F = AbstractC061004r.A0C(new InterfaceC165467o1[]{interfaceC165467o1Az5, interfaceC165467o1BO1, ((InterfaceC22255Aib) objA087).Agl()});
                Object objA088 = c186848qi5.A00;
                if (objA088 == null) {
                    objA088 = c186848qi5.A08();
                }
                listB24 = ((InterfaceC22255Aib) objA088).Aj6();
                listB242 = AbstractC12100Xa.A0e(listB24, listA1F);
                c1508770g2.A00(interfaceC21903AcN, listB242);
                return C0Es.A00;
            case 32:
                anonymousClass706 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass706, 0);
                c5w3 = C5W3.A0W;
                obj5 = this.A00;
                i4 = 45;
                c187248rS3 = new C187258rT(obj5, i4);
                anonymousClass706.A04(c5w3, c187248rS3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass7092 = AnonymousClass709.A0j;
                C186848qi c186848qi6 = (C186848qi) this.A00;
                Object objA089 = c186848qi6.A00;
                if (objA089 == null) {
                    objA089 = c186848qi6.A08();
                }
                InterfaceC165467o1 interfaceC165467o1 = (InterfaceC165467o1) ((C86Z) objA089).A05.getValue();
                Object objA0810 = c186848qi6.A00;
                if (objA0810 == null) {
                    objA0810 = c186848qi6.A08();
                }
                listA0e = AbstractC16250gj.A1H(interfaceC165467o1, (InterfaceC165467o1) ((C86Z) objA0810).A01.getValue());
                c1508770g.A01(anonymousClass7092, listA0e);
                return C0Es.A00;
            case 34:
                anonymousClass7063 = (AnonymousClass706) obj;
                i2 = 0;
                C24750yX.A0G(anonymousClass7063, 0);
                c5w33 = C5W3.A0Y;
                interfaceC22152AgcA02 = (InterfaceC22152Agc) this.A00;
                anonymousClass7063.A02(c5w33, interfaceC22152AgcA02, new InterfaceC22152Agc[i2]);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                anonymousClass7063 = (AnonymousClass706) obj;
                i2 = 0;
                C24750yX.A0G(anonymousClass7063, 0);
                c5w33 = C5W3.A0Y;
                final InterfaceC22348Ak9 interfaceC22348Ak9 = ((C86F) ((C186848qi) this.A00).A07).A0B;
                interfaceC22152AgcA02 = new InterfaceC22152Agc(interfaceC22348Ak9) { // from class: X.86b
                    public final AnonymousClass709 A00 = AnonymousClass709.A0m;
                    public final InterfaceC22290AjA A01;

                    {
                        this.A01 = interfaceC22348Ak9;
                    }

                    @Override // p000X.InterfaceC22152Agc
                    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC22152Agc
                    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list5, int i5) {
                        int iA04 = AbstractC93754aD.A04(c44101wk, interfaceC21908AcS, 0);
                        C113945We c113945We = (C113945We) ((C131016Ek) interfaceC21908AcS).A00;
                        Uri uri = c113945We.A00.A0C;
                        if (uri == null) {
                            return null;
                        }
                        Context context = c44101wk.A0C;
                        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
                        C196879Pg c196879Pg = new C196879Pg();
                        C9JS c9js = new C9JS(c196879Pg, c44101wk, 0, 0);
                        c9js.A03 = new String[]{"fbUserSession", "placeholderColor", "progressBarColor", "thumbnailUri"};
                        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                        c9js.A02 = bitSetA1D;
                        c9js.A01 = c196879Pg;
                        c9js.A00 = c44101wk;
                        bitSetA1D.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c196879Pg.A03 = fbUserSessionA0G;
                        bitSetA1D.set(0);
                        c9js.A17(2132035200);
                        InterfaceC22290AjA interfaceC22290AjA = this.A01;
                        c9js.A01.A00 = interfaceC22290AjA.B5R(context);
                        c9js.A02.set(1);
                        int iBMQ = interfaceC22290AjA.BMQ(context, c113945We);
                        C196879Pg c196879Pg2 = c9js.A01;
                        c196879Pg2.A01 = iBMQ;
                        BitSet bitSet = c9js.A02;
                        bitSet.set(iA04);
                        c196879Pg2.A02 = uri;
                        bitSet.set(3);
                        AbstractC88894Cm.A05(bitSet, c9js.A03, 4);
                        c9js.A0D();
                        return c9js.A01;
                    }
                };
                anonymousClass7063.A02(c5w33, interfaceC22152AgcA02, new InterfaceC22152Agc[i2]);
                return C0Es.A00;
            case 36:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                AbstractC165637oT.A1C(c27632Cyy);
                c27632Cyy.A00().setFocusableInTouchMode(true);
                if (((C31965EwV) this.A00).A04.A02.isEmpty()) {
                    c27632Cyy.A00().requestFocus();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C24750yX.A0G(c112665Pu, 0);
                c112665Pu.A00();
                return AnonymousClass001.A0K();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C27068CoL c27068CoL = (C27068CoL) obj;
                C24750yX.A0G(c27068CoL, 0);
                GalleryMediaItem galleryMediaItem = c27068CoL.A00;
                if (galleryMediaItem != null) {
                    return C22515Amt.A05(galleryMediaItem);
                }
                C24750yX.A0O("galleryMediaItem");
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C25223Bsa c25223Bsa = (C25223Bsa) this.A00;
                long j = C25223Bsa.A0E;
                function0 = c25223Bsa.A0A;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                function0 = ((C25187Brs) this.A00).A06;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ((C09Z) this.A00).A0z();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return Integer.valueOf((AnonymousClass001.A01(obj) + 1) % ((C9OK) this.A00).A05.size());
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((C9N6) this.A00).A03.ARf(ActivateMagicExpressionsEvent.A00);
                return C0Es.A00;
            case 44:
                Paint paint = (Paint) obj;
                C24750yX.A0G(paint, 0);
                paint.setColorFilter((ColorFilter) this.A00);
                return C0Es.A00;
            case 45:
                return ((C86A) this.A00).A02;
            case 46:
                ((C187078r9) this.A00).A01(AnonymousClass001.A1U(obj));
                return C0Es.A00;
            case 47:
                C112665Pu c112665Pu2 = (C112665Pu) obj;
                C9OZ c9oz = (C9OZ) this.A00;
                View viewA01 = c112665Pu2.A01();
                MotionEvent motionEventA00 = c112665Pu2.A00();
                c9oz.A00.A00 = viewA01;
                return Boolean.valueOf(c9oz.onTouchEvent(motionEventA00));
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
        }
    }
}
