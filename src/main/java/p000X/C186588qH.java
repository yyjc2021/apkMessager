package p000X;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.externalmedia.events.LaunchExternalMediaPickerEvent;
import com.facebook.xapp.messaging.composer.text.event.OnTextPastedEvent;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.8qH */
/* loaded from: classes5.dex */
public final class C186588qH extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f441$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186588qH(Object obj, int i) {
        super(1);
        this.f441$t = i;
        this.A00 = obj;
    }

    public static InterfaceC165047nF A00(Object obj, C186588qH c186588qH) {
        C24750yX.A0G(obj, 0);
        return ((C134206Ru) c186588qH.A00).A00;
    }

    public static Object A01(Object obj, C186588qH c186588qH, int i) {
        ViewGroup viewGroup;
        switch (i) {
            case 9:
                C168907v3 c168907v3 = (C168907v3) c186588qH.A00;
                C72O c72o = c168907v3.A00;
                ComposerEvent composerEvent = c72o.A05;
                if (composerEvent != null) {
                    c168907v3.A01.ARf(composerEvent);
                }
                c168907v3.A01.ARf(c72o.A04);
                break;
            case 10:
                Intent intent = (Intent) obj;
                C24750yX.A0F(intent);
                C24750yX.A0G(intent, 1);
                LaunchExternalMediaPickerEvent launchExternalMediaPickerEvent = new LaunchExternalMediaPickerEvent();
                launchExternalMediaPickerEvent.A00 = intent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC167517se.A02((C137236bs) c186588qH.A00, launchExternalMediaPickerEvent);
                break;
            case 14:
                C206739rG c206739rG = (C206739rG) obj;
                C41681s6 c41681s6 = (C41681s6) c186588qH.A00;
                C24750yX.A0F(c206739rG);
                C89744Gn c89744GnA05 = C168987vB.A05(c41681s6);
                if (c89744GnA05 != null) {
                    String str = c206739rG.A01;
                    if (str == null) {
                        C24750yX.A0O("text");
                        throw C0RU.createAndThrow();
                    }
                    OnTextPastedEvent onTextPastedEvent = new OnTextPastedEvent();
                    onTextPastedEvent.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C168987vB.A06(c89744GnA05, onTextPastedEvent);
                    break;
                }
                break;
            case 31:
                View view = (View) obj;
                C24750yX.A0G(view, 0);
                C136246a6 c136246a6 = (C136246a6) c186588qH.A00;
                if (c136246a6.A00 == view) {
                    c136246a6.A00 = null;
                }
                ViewParent parent = view.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    viewGroup.removeView(view);
                    break;
                }
                break;
            case 32:
                CharSequence charSequence = (CharSequence) obj;
                C24750yX.A0G(charSequence, 0);
                ((EBO) c186588qH.A00).D5M(charSequence);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Object obj2 = (C6DJ) obj;
                C24750yX.A0G(obj2, 0);
                return ((ECS) obj2).mResultSet.getNullableInteger(0, 53);
            case 34:
                C6DJ c6dj = (C6DJ) obj;
                return A00(c6dj, c186588qH).AhD(c6dj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C6DJ c6dj2 = (C6DJ) obj;
                return A00(c6dj2, c186588qH).AhF(c6dj2);
            case 36:
                C6DJ c6dj3 = (C6DJ) obj;
                return A00(c6dj3, c186588qH).AhE(c6dj3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C6DJ c6dj4 = (C6DJ) obj;
                return A00(c6dj4, c186588qH).AhG(c6dj4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C6DJ c6dj5 = (C6DJ) obj;
                return A00(c6dj5, c186588qH).AhO(c6dj5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Object obj3 = (C6DJ) obj;
                C24750yX.A0G(obj3, 0);
                return ((ECS) obj3).mResultSet.getNullableInteger(0, 63);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C6DJ c6dj6 = (C6DJ) obj;
                return A00(c6dj6, c186588qH).AhJ(c6dj6);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C6DJ c6dj7 = (C6DJ) obj;
                return A00(c6dj7, c186588qH).AhL(c6dj7);
            case 44:
                C6DJ c6dj8 = (C6DJ) obj;
                return A00(c6dj8, c186588qH).AhK(c6dj8);
            case 45:
                C6DJ c6dj9 = (C6DJ) obj;
                return A00(c6dj9, c186588qH).AhM(c6dj9);
            case 46:
                C6DJ c6dj10 = (C6DJ) obj;
                return A00(c6dj10, c186588qH).AhC(c6dj10);
            case 47:
                Object obj4 = (C6DJ) obj;
                C24750yX.A0G(obj4, 0);
                return ((ECS) obj4).mResultSet.getNullableInteger(0, 43);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C6DJ c6dj11 = (C6DJ) obj;
                return A00(c6dj11, c186588qH).Ah7(c6dj11);
            default:
                C6DJ c6dj12 = (C6DJ) obj;
                return A00(c6dj12, c186588qH).Ah9(c6dj12);
        }
        return C0Es.A00;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C189608wU c189608wU;
        int i;
        C8US c189358w1;
        boolean zAcD;
        int i2;
        int i3;
        AnonymousClass706 anonymousClass706;
        int i4;
        C5W3 c5w3;
        InterfaceC22152Agc interfaceC22152AgcA02;
        C1508770g c1508770g;
        AnonymousClass709 anonymousClass709;
        List listA1H;
        List listB24;
        AnonymousClass706 anonymousClass7062;
        C5W3 c5w32;
        Object obj2;
        int i5;
        C1508770g c1508770g2;
        AnonymousClass709 anonymousClass7092;
        List listAj6;
        Function0 c187248rS;
        InterfaceC165467o1[] interfaceC165467o1Arr;
        List list;
        Object c7t2;
        AnonymousClass706 anonymousClass7063;
        C5W3 c5w33;
        Function0 c187258rT;
        List listSingletonList;
        int i6 = this.f441$t;
        switch (i6) {
            case 0:
                c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C185078n8 c185078n8 = new C072509z() { // from class: X.8n8
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj3) {
                        return ((CallModel) obj3).selfParticipant;
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1085981134);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", 461204241);
                    try {
                        C06A c06a = c189608wU.A03;
                        Object arrayList = c06a.get(CallModel.class);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            c06a.put(CallModel.class, arrayList);
                        }
                        C07260Aa.A04(c185078n8, 1);
                        ((List) arrayList).add(c185078n8);
                        C06A c06a2 = c189608wU.A05;
                        C07260Aa.A04(c185078n8, 1);
                        c06a2.put(c185078n8, null);
                        C02M.A00(-483224885);
                        C02M.A00(-1520521570);
                        C185088n9 c185088n9 = new C072509z() { // from class: X.8n9
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj3) {
                                return ((CallModel) obj3).remoteParticipants;
                            }
                        };
                        C02M.A05("SubscriptionInitializerV3.selectProperty", 459854064);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectProperty", -2034660122);
                            try {
                                Object objA0w = c06a.get(CallModel.class);
                                if (objA0w == null) {
                                    objA0w = AbstractC165617oR.A0w(CallModel.class, c06a);
                                }
                                C07260Aa.A04(c185088n9, 1);
                                ((List) objA0w).add(c185088n9);
                                C07260Aa.A04(c185088n9, 1);
                                c06a2.put(c185088n9, null);
                                C02M.A00(-1555213602);
                                C02M.A00(853958009);
                                c189358w1 = new C189358w1(this.A00, 11);
                                if (c189608wU.A00 != null) {
                                    throw AbstractC165607oQ.A10();
                                }
                                c189608wU.A00 = c189358w1;
                                return C0Es.A00;
                            } catch (Throwable th) {
                                C02M.A00(1322038143);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = 558978688;
                            C02M.A00(i);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        C02M.A00(-1637665297);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    i = 2079472299;
                }
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                zAcD = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(zBooleanValue ? C1DO.A09 : C1DO.A0A, 36317908448589028L);
                return Boolean.valueOf(zAcD);
            case 2:
                c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C02M.A05("SubscriptionInitializerV3.selectModel", -1110869648);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectModel", -699339013);
                    try {
                        c189608wU.A04.put(State.class, null);
                        C02M.A00(825918581);
                        C02M.A00(1274891837);
                        c189358w1 = new C191128zA((Function1) this.A00, 7);
                        if (c189608wU.A00 != null) {
                            throw AbstractC165607oQ.A10();
                        }
                        c189608wU.A00 = c189358w1;
                        return C0Es.A00;
                    } catch (Throwable th5) {
                        C02M.A00(942282390);
                        throw th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    i2 = 2062132096;
                    C02M.A00(i2);
                    throw th;
                }
            case 3:
                c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C02M.A05("SubscriptionInitializerV3.selectModel", 522951611);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectModel", 1457585133);
                    try {
                        c189608wU.A04.put(C189438w9.class, null);
                        C02M.A00(729816180);
                        C02M.A00(107413216);
                        c189358w1 = new C191128zA((Function1) this.A00, 7);
                        if (c189608wU.A00 != null) {
                            throw AbstractC165607oQ.A10();
                        }
                        c189608wU.A00 = c189358w1;
                        return C0Es.A00;
                    } catch (Throwable th7) {
                        C02M.A00(81282157);
                        throw th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    i2 = -997007075;
                    C02M.A00(i2);
                    throw th;
                }
            case 4:
                C189608wU c189608wU2 = (C189608wU) obj;
                C24750yX.A0G(c189608wU2, 0);
                C1917691t c1917691t = new C1917691t(this.A00, 9);
                C02M.A05("SubscriptionInitializerV3.selectAction", 1896248513);
                try {
                    c189608wU2.A02.put(C185378nh.class, c1917691t);
                    i3 = 1534365298;
                    C02M.A00(i3);
                    return C0Es.A00;
                } catch (Throwable th9) {
                    th = th9;
                    i2 = -1296421967;
                    C02M.A00(i2);
                    throw th;
                }
            case 5:
                C189608wU c189608wU3 = (C189608wU) obj;
                C24750yX.A0G(c189608wU3, 0);
                C185758oQ c185758oQ = C185758oQ.A00;
                C22461Am1 c22461Am1 = new C22461Am1(this.A00, 19);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1229231161);
                try {
                    C187748sS c187748sS = new C187748sS(c22461Am1, 22);
                    C06A c06a3 = c189608wU3.A03;
                    Object arrayList2 = c06a3.get(CallModel.class);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        c06a3.put(CallModel.class, arrayList2);
                    }
                    C07260Aa.A04(c185758oQ, 1);
                    ((List) arrayList2).add(c185758oQ);
                    C06A c06a4 = c189608wU3.A05;
                    C07260Aa.A04(c185758oQ, 1);
                    c06a4.put(c185758oQ, c187748sS);
                    i3 = 12071148;
                    C02M.A00(i3);
                    return C0Es.A00;
                } catch (Throwable th10) {
                    th = th10;
                    i2 = 801360819;
                    C02M.A00(i2);
                    throw th;
                }
            case 6:
                C189608wU c189608wU4 = (C189608wU) obj;
                C24750yX.A0G(c189608wU4, 0);
                C185728oL c185728oL = new C072509z() { // from class: X.8oL
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj3) {
                        return Integer.valueOf(((State) obj3).callState);
                    }
                };
                C22461Am1 c22461Am12 = new C22461Am1(this.A00, 20);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 1467744405);
                try {
                    C187748sS c187748sS2 = new C187748sS(c22461Am12, 23);
                    C06A c06a5 = c189608wU4.A03;
                    Object arrayList3 = c06a5.get(State.class);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        c06a5.put(State.class, arrayList3);
                    }
                    C07260Aa.A04(c185728oL, 1);
                    ((List) arrayList3).add(c185728oL);
                    C06A c06a6 = c189608wU4.A05;
                    C07260Aa.A04(c185728oL, 1);
                    c06a6.put(c185728oL, c187748sS2);
                    i3 = 1419173622;
                    C02M.A00(i3);
                    return C0Es.A00;
                } catch (Throwable th11) {
                    th = th11;
                    i2 = -1399058115;
                    C02M.A00(i2);
                    throw th;
                }
            case 7:
                C24750yX.A0G(obj, 0);
                zAcD = ((C89S) this.A00).A01.contains(obj);
                return Boolean.valueOf(zAcD);
            case 8:
                C6FA c6fa = (C6FA) obj;
                C24750yX.A0G(c6fa, 0);
                C113205Sr c113205Sr = (C113205Sr) this.A00;
                c113205Sr.A00 = c6fa;
                c6fa.addResultCallback(new C22388Ako(c113205Sr, 154));
                return C0Es.A00;
            case 9:
            case 10:
            case 14:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                return A01(obj, this, i6);
            case 11:
                C169207vY c169207vY = (C169207vY) obj;
                C24750yX.A0G(c169207vY, 0);
                c169207vY.A01 = (List) this.A00;
                return C0Es.A00;
            case 12:
                C171247z0 c171247z0 = (C171247z0) obj;
                C24750yX.A0G(c171247z0, 0);
                c171247z0.A00 = (List) this.A00;
                return C0Es.A00;
            case 13:
                AnonymousClass813 anonymousClass813 = (AnonymousClass813) obj;
                C24750yX.A0G(anonymousClass813, 0);
                anonymousClass813.A02 = (Long) this.A00;
                return C0Es.A00;
            case 15:
                anonymousClass706 = (AnonymousClass706) obj;
                i4 = 0;
                C24750yX.A0G(anonymousClass706, 0);
                c5w3 = C5W3.A07;
                interfaceC22152AgcA02 = C186848qi.A02(AnonymousClass709.A08, new C168107tg(), new C187248rS(this.A00, 33));
                anonymousClass706.A02(c5w3, interfaceC22152AgcA02, new InterfaceC22152Agc[i4]);
                return C0Es.A00;
            case 16:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass709 = AnonymousClass709.A08;
                C186848qi c186848qi = (C186848qi) this.A00;
                Object objA08 = c186848qi.A00;
                if (objA08 == null) {
                    objA08 = c186848qi.A08();
                }
                InterfaceC165467o1 interfaceC165467o1AcV = ((InterfaceC22255Aib) objA08).AcV();
                Object objA082 = c186848qi.A00;
                if (objA082 == null) {
                    objA082 = c186848qi.A08();
                }
                listA1H = AbstractC16250gj.A1H(interfaceC165467o1AcV, ((InterfaceC22255Aib) objA082).AkR());
                Object objA083 = c186848qi.A00;
                if (objA083 == null) {
                    objA083 = c186848qi.A08();
                }
                listB24 = ((InterfaceC22255Aib) objA083).B24();
                listSingletonList = AbstractC12100Xa.A0e(listB24, listA1H);
                c1508770g.A00(anonymousClass709, listSingletonList);
                return C0Es.A00;
            case 17:
                anonymousClass7062 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass7062, 0);
                c5w32 = C5W3.A0B;
                obj2 = this.A00;
                i5 = 38;
                c187248rS = new C187248rS(obj2, i5);
                anonymousClass7062.A04(c5w32, c187248rS);
                return C0Es.A00;
            case 18:
                c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                anonymousClass7092 = AnonymousClass709.A0E;
                C186848qi c186848qi2 = (C186848qi) this.A00;
                Object objA084 = c186848qi2.A00;
                if (objA084 == null) {
                    objA084 = c186848qi2.A08();
                }
                listAj6 = ((InterfaceC22255Aib) objA084).Aj6();
                c1508770g2.A01(anonymousClass7092, listAj6);
                return C0Es.A00;
            case 19:
                anonymousClass7062 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass7062, 0);
                c5w32 = C5W3.A0D;
                obj2 = this.A00;
                i5 = 42;
                c187248rS = new C187248rS(obj2, i5);
                anonymousClass7062.A04(c5w32, c187248rS);
                return C0Es.A00;
            case 20:
                c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                anonymousClass7092 = AnonymousClass709.A0I;
                C186848qi c186848qi3 = (C186848qi) this.A00;
                Object objA085 = c186848qi3.A00;
                if (objA085 == null) {
                    objA085 = c186848qi3.A08();
                }
                InterfaceC165467o1 interfaceC165467o1Az4 = ((InterfaceC22255Aib) objA085).Az4();
                Object objA086 = c186848qi3.A00;
                if (objA086 == null) {
                    objA086 = c186848qi3.A08();
                }
                interfaceC165467o1Arr = new InterfaceC165467o1[]{interfaceC165467o1Az4, ((InterfaceC22255Aib) objA086).BO1()};
                listAj6 = AbstractC16250gj.A1H(interfaceC165467o1Arr);
                c1508770g2.A01(anonymousClass7092, listAj6);
                return C0Es.A00;
            case 21:
                list = (List) obj;
                C24750yX.A0G(list, 0);
                C140626hx c140626hx = (C140626hx) this.A00;
                c7t2 = new C7t2(c140626hx.AZ5(), c140626hx.Ao4(), c140626hx.BMt(), c140626hx.Af7());
                list.add(c7t2);
                return C0Es.A00;
            case 22:
                anonymousClass706 = (AnonymousClass706) obj;
                i4 = 0;
                C24750yX.A0G(anonymousClass706, 0);
                C86F c86f = (C86F) ((C186848qi) this.A00).A07;
                if (c86f.A0E.A06("messenger_photo_placeholder")) {
                    c5w3 = C5W3.A0I;
                    interfaceC22152AgcA02 = new C1731086j(c86f.A0B, (Integer) c86f.A0G.getValue());
                    anonymousClass706.A02(c5w3, interfaceC22152AgcA02, new InterfaceC22152Agc[i4]);
                }
                return C0Es.A00;
            case 23:
                anonymousClass7063 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass7063, 0);
                c5w33 = C5W3.A0K;
                c187258rT = new C187258rT(this.A00, 12);
                anonymousClass7063.A03(c5w33, c187258rT);
                return C0Es.A00;
            case 24:
                AnonymousClass706 anonymousClass7064 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass7064, 0);
                C5W3 c5w34 = C5W3.A0Z;
                Object obj3 = this.A00;
                AnonymousClass709 anonymousClass7093 = AnonymousClass709.A0X;
                C187258rT c187258rT2 = new C187258rT(obj3, 29);
                C149366xb c149366xb = C149366xb.A00;
                anonymousClass7064.A00(c5w34, C186848qi.A02(anonymousClass7093, c149366xb, c187258rT2), C186848qi.A02(AnonymousClass709.A0W, c149366xb, new C187258rT(obj3, 30)));
                return C0Es.A00;
            case 25:
                anonymousClass7062 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass7062, 0);
                c5w32 = C5W3.A0W;
                c187248rS = new C187258rT(this.A00, 43);
                anonymousClass7062.A04(c5w32, c187248rS);
                return C0Es.A00;
            case 26:
                c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                anonymousClass7092 = AnonymousClass709.A0i;
                C186848qi c186848qi4 = (C186848qi) this.A00;
                Object objA087 = c186848qi4.A00;
                if (objA087 == null) {
                    objA087 = c186848qi4.A08();
                }
                InterfaceC165467o1 interfaceC165467o1AzA = ((InterfaceC22255Aib) objA087).AzA();
                Object objA088 = c186848qi4.A00;
                if (objA088 == null) {
                    objA088 = c186848qi4.A08();
                }
                InterfaceC165467o1 interfaceC165467o1AcV2 = ((InterfaceC22255Aib) objA088).AcV();
                Object objA089 = c186848qi4.A00;
                if (objA089 == null) {
                    objA089 = c186848qi4.A08();
                }
                InterfaceC165467o1 interfaceC165467o1Agl = ((InterfaceC22255Aib) objA089).Agl();
                Object objA0810 = c186848qi4.A00;
                if (objA0810 == null) {
                    objA0810 = c186848qi4.A08();
                }
                InterfaceC165467o1 interfaceC165467o1Az42 = ((InterfaceC22255Aib) objA0810).Az4();
                Object objA0811 = c186848qi4.A00;
                if (objA0811 == null) {
                    objA0811 = c186848qi4.A08();
                }
                interfaceC165467o1Arr = new InterfaceC165467o1[]{interfaceC165467o1AzA, interfaceC165467o1AcV2, interfaceC165467o1Agl, interfaceC165467o1Az42, ((InterfaceC22255Aib) objA0811).BJo(), C1508970i.A02};
                listAj6 = AbstractC16250gj.A1H(interfaceC165467o1Arr);
                c1508770g2.A01(anonymousClass7092, listAj6);
                return C0Es.A00;
            case 27:
                list = (List) obj;
                C24750yX.A0G(list, 0);
                c7t2 = C186848qi.A03(new C167667su(), new C187258rT(this.A00, 46));
                list.add(c7t2);
                return C0Es.A00;
            case 28:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass709 = AnonymousClass709.A0k;
                listSingletonList = Collections.singletonList(C186848qi.A01(EnumC149266xR.A0A, C149366xb.A00, C168317u2.A00));
                C24750yX.A0C(listSingletonList);
                c1508770g.A00(anonymousClass709, listSingletonList);
                return C0Es.A00;
            case 29:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass709 = AnonymousClass709.A0o;
                C140626hx c140626hx2 = (C140626hx) this.A00;
                C149256xQ c149256xQ = (C149256xQ) c140626hx2.A07;
                listA1H = AbstractC061004r.A0C(new InterfaceC165467o1[]{new C7r6((InterfaceC22181AhA) c149256xQ.A0K.getValue(), (InterfaceC22136AgM) c149256xQ.A0H.getValue(), false, false, false), new C168137tj(c149256xQ.A0W.AqS(), c140626hx2.Af7(), AbstractC144746pK.A01, 255)});
                listB24 = ((InterfaceC22255Aib) c140626hx2.A08()).Aj6();
                listSingletonList = AbstractC12100Xa.A0e(listB24, listA1H);
                c1508770g.A00(anonymousClass709, listSingletonList);
                return C0Es.A00;
            case 30:
                anonymousClass7063 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass7063, 0);
                c5w33 = C5W3.A0Y;
                c187258rT = new C22462Am2(this.A00, 1);
                anonymousClass7063.A03(c5w33, c187258rT);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C6DJ c6dj = (C6DJ) obj;
                C24750yX.A0G(c6dj, 0);
                return ((C134206Ru) this.A00).A00.AhN(c6dj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C6DJ c6dj2 = (C6DJ) obj;
                C24750yX.A0G(c6dj2, 0);
                return ((C134206Ru) this.A00).A00.AhB(c6dj2);
        }
    }
}
