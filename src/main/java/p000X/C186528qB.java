package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qB */
/* loaded from: classes5.dex */
public final class C186528qB extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f435$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186528qB(Object obj, int i) {
        super(0);
        this.f435$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        AbstractC187088rA abstractC187088rAA01;
        switch (this.f435$t) {
            case 0:
                return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343101989004860L));
            case 1:
                return new AK9((FbUserSession) this.A00, 0);
            case 2:
                return new AK9((FbUserSession) this.A00, 1);
            case 3:
                return ((HTL) C273418w.A0D(((C61O) this.A00).A01)).A08(FbInjector.A00(), "hotlike_animation");
            case 4:
                String string = ((C1298969o) this.A00).A00.getString(2132022860);
                C24750yX.A0C(string);
                return string;
            case 5:
                return ((InterfaceC22187AhG) this.A00).AlE();
            case 6:
                return ((InterfaceC22187AhG) this.A00).AlG();
            case 7:
                return ((C143886nv) this.A00).A00();
            case 8:
                final Function0 function0 = ((C143886nv) this.A00).A00;
                return new InterfaceC22065Af1(function0) { // from class: X.7z9
                    public final C0K4 A00;

                    {
                        C24750yX.A0G(function0, 1);
                        this.A00 = AnonymousClass016.A00(C0RG.A01, new C186528qB(function0, 9));
                    }

                    @Override // p000X.InterfaceC22065Af1
                    public EnumC171507zT Al6(InterfaceC164647mX interfaceC164647mX) {
                        C24750yX.A0G(interfaceC164647mX, 0);
                        Iterator it = ((List) this.A00.getValue()).iterator();
                        while (it.hasNext()) {
                            EnumC171507zT enumC171507zTAl6 = ((InterfaceC22065Af1) ((C0K4) it.next()).getValue()).Al6(interfaceC164647mX);
                            if (enumC171507zTAl6 != null) {
                                return enumC171507zTAl6;
                            }
                        }
                        return EnumC171507zT.A08;
                    }
                };
            case 9:
                return ((Function0) this.A00).invoke();
            case 10:
                C206639r3 c206639r3 = new C206639r3();
                InterfaceC22279Aiz interfaceC22279AizAz8 = ((C7s0) this.A00).A0G.Az8();
                C24750yX.A0G(interfaceC22279AizAz8, 0);
                c206639r3.A00 = interfaceC22279AizAz8;
                return new C7sP(c206639r3);
            case 11:
                InterfaceC22349AkA interfaceC22349AkA = ((C7s0) this.A00).A0G;
                return new C169387vr(interfaceC22349AkA.Af7(), interfaceC22349AkA.Az8());
            case 12:
                C0K4 c0k4AzG = ((C7s0) this.A00).A0G.AzG();
                return new C7r6(null, c0k4AzG != null ? (InterfaceC22136AgM) c0k4AzG.getValue() : null, true, false, false);
            case 13:
                InterfaceC22349AkA interfaceC22349AkA2 = ((C7s0) this.A00).A0G;
                return new C168137tj(interfaceC22349AkA2.AqS(), interfaceC22349AkA2.Af7(), AbstractC144746pK.A01, 255);
            case 14:
                InterfaceC22349AkA interfaceC22349AkA3 = ((C7s0) this.A00).A0G;
                C167397sR c167397sR = new C167397sR(interfaceC22349AkA3.Azf());
                C0K4 c0k4AzG2 = interfaceC22349AkA3.AzG();
                return new C7r6(c167397sR, c0k4AzG2 != null ? (InterfaceC22136AgM) c0k4AzG2.getValue() : null, false, false, false);
            case 15:
                C207199sS c207199sS = new C207199sS();
                c207199sS.A00 = ((C7s0) this.A00).A0G.Af7();
                c207199sS.A01 = C7sB.A00;
                return new C167307sE(c207199sS);
            case 16:
                return new ANP(((C7s0) this.A00).A0G.Af7());
            case 17:
                C86F c86f = (C86F) this.A00;
                FbUserSession fbUserSession = c86f.A02;
                C112095Na c112095Na = (C112095Na) AbstractC29061Hl.A06(fbUserSession, 68019);
                C1279761b c1279761b = (C1279761b) AbstractC29061Hl.A06(fbUserSession, 68552);
                InterfaceC112105Nb interfaceC112105NbA00 = c112095Na.A00(c86f.A09);
                ThreadKey threadKey = c86f.A04;
                C61Y c61y = c1279761b.Aid(threadKey).A01;
                final InterfaceC22052Aeo c173958Ag = (threadKey.A1S() || threadKey.A16()) ? new C173958Ag(fbUserSession, threadKey, interfaceC112105NbA00, c61y) : new C1730886h(fbUserSession, interfaceC112105NbA00, c61y);
                return new InterfaceC165467o1(c173958Ag) { // from class: X.86i
                    public final InterfaceC21901AcL A00 = EnumC149266xR.A0B;
                    public final InterfaceC22052Aeo A01;

                    {
                        this.A01 = c173958Ag;
                    }

                    @Override // p000X.InterfaceC165467o1
                    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
                        C24750yX.A0G(c1gb, 2);
                        C24750yX.A0G(interfaceC21908AcS, 3);
                        C24750yX.A0G(list, 5);
                        return new C1731386m(c1gb, this.A01, ((C131016Ek) interfaceC21908AcS).A00, list);
                    }

                    @Override // p000X.InterfaceC163077jr
                    public /* bridge */ /* synthetic */ Object AoT() {
                        return this.A00;
                    }
                };
            case 18:
                C86Z c86z = (C86Z) this.A00;
                return AbstractC16250gj.A1H((InterfaceC165467o1) c86z.A05.getValue(), (InterfaceC165467o1) c86z.A00.getValue());
            case 19:
                C86Z c86z2 = (C86Z) this.A00;
                List listSingletonList = Collections.singletonList(c86z2.A01.getValue());
                C24750yX.A0C(listSingletonList);
                return AbstractC12100Xa.A0e((Iterable) c86z2.A02.getValue(), listSingletonList);
            case 20:
                return new C167377sO(((C86F) this.A00).A00);
            case 21:
                C86Z c86z3 = (C86Z) this.A00;
                final InterfaceC22279Aiz interfaceC22279Aiz = (InterfaceC22279Aiz) c86z3.A04.getValue();
                final boolean z = c86z3.A06;
                return new InterfaceC165467o1(interfaceC22279Aiz, z) { // from class: X.86g
                    public final InterfaceC21901AcL A00;
                    public final InterfaceC22279Aiz A01;
                    public final boolean A02;

                    {
                        C24750yX.A0G(interfaceC22279Aiz, 1);
                        this.A01 = interfaceC22279Aiz;
                        this.A02 = z;
                        this.A00 = EnumC149266xR.A0H;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                    @Override // p000X.InterfaceC165467o1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
                        boolean z2;
                        C24750yX.A0G(c44101wk, 0);
                        C24750yX.A0G(c1gb, 2);
                        C24750yX.A0G(interfaceC21908AcS, 3);
                        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
                        InterfaceC118405he interfaceC118405heB09 = c131016Ek.A00.B09(C1297669b.A00);
                        if (interfaceC118405heB09 == null) {
                            throw C18N.A0j();
                        }
                        if (((C130816Dl) interfaceC118405heB09).A02) {
                            z2 = this.A02 ? false : true;
                        }
                        C6ER c6er = c131016Ek.A01.A02;
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                        anonymousClass273A01.A2P(new C169417vu(c1gb, null, this.A01.Agk(c6er, z2)));
                        return anonymousClass273A01.A00;
                    }

                    @Override // p000X.InterfaceC163077jr
                    public /* bridge */ /* synthetic */ Object AoT() {
                        return this.A00;
                    }
                };
            case 22:
                return new C167377sO(((C148036vE) this.A00).A00);
            case 23:
                Object obj = (Drawable) this.A00;
                if (obj instanceof C85K) {
                    ((C85K) obj).Bpd();
                }
                return new C2JO(new C187728sQ(obj, 9));
            case 24:
                C169377vq c169377vq = (C169377vq) this.A00;
                return c169377vq.A02.Aas(c169377vq.A03, c169377vq.A04, c169377vq.A00);
            case 25:
                C1289965x c1289965x = new C1289965x();
                float[] fArr = ((C169417vu) this.A00).A02;
                c1289965x.A03((int) fArr[0]);
                c1289965x.A04((int) fArr[2]);
                c1289965x.A02((int) fArr[4]);
                c1289965x.A01((int) fArr[6]);
                return new C1290065y(c1289965x);
            case 26:
                Object obj2 = (Drawable) this.A00;
                if (obj2 instanceof C85K) {
                    ((C85K) obj2).Bpd();
                }
                return new C2JO(new C187728sQ(obj2, 14));
            case 27:
                C85J c85j = (C85J) this.A00;
                Object objAas = c85j.A00.Aas(c85j.A01, c85j.A02, 255);
                if (objAas instanceof InterfaceC21911AcV) {
                    ((C170637xv) ((InterfaceC21911AcV) objAas)).A04.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                return objAas;
            case 28:
                C1728385h c1728385h = (C1728385h) this.A00;
                InterfaceC22192AhL interfaceC22192AhL = c1728385h.A0H;
                if (interfaceC22192AhL != null) {
                    interfaceC22192AhL.Bj8(c1728385h.A0M, c1728385h.A0N, c1728385h.A0E, c1728385h.A0O, c1728385h.A0Z, false);
                }
                return new C2JO(new C8sD(36));
            case 29:
                return Boolean.valueOf(!((C1728385h) this.A00).A0U);
            case 30:
                C1728385h c1728385h2 = (C1728385h) this.A00;
                Photo photo = c1728385h2.A0E;
                boolean z2 = c1728385h2.A0Y;
                int i = photo.A01;
                float fMax = i == 0 ? 1.0f : photo.A02 / i;
                if (z2) {
                    fMax = Math.max(fMax, 1.0f);
                }
                return Float.valueOf(fMax);
            case 31:
                return false;
            case 32:
                if (((C1728385h) this.A00).A0W) {
                    return new C1729485t();
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340258720780952L) ? TriState.YES : TriState.UNSET;
            case 34:
                CallerContext callerContext = C85I.A0I;
                return false;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C208209uZ c208209uZ = new C208209uZ();
                c208209uZ.A09 = true;
                c208209uZ.A03 = C85I.A0I;
                C85I c85i = (C85I) this.A00;
                c208209uZ.A0A = c85i.A06;
                boolean z3 = c85i.A05;
                c208209uZ.A0C = z3;
                c208209uZ.A0B = !z3;
                c208209uZ.A07 = c85i.A03;
                c208209uZ.A08 = c85i.A04;
                c208209uZ.A00 = c85i.A00;
                c208209uZ.A05 = c85i.A01;
                Integer num = c85i.A02;
                if (num != null) {
                    c208209uZ.A01 = num.intValue();
                }
                return new C82W(c208209uZ);
            case 36:
                C169367vp c169367vp = (C169367vp) this.A00;
                C5W2 c5w2 = c169367vp.A0A;
                if (c5w2 == null) {
                    return null;
                }
                AbstractC187958sr abstractC187958sr = c169367vp.A0B;
                if (abstractC187958sr == null || (abstractC187088rAA01 = abstractC187958sr.A01(c169367vp.A08, c5w2)) == null) {
                    abstractC187088rAA01 = c5w2;
                }
                return abstractC187088rAA01.B09(C130946Dy.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            default:
                return ((Function0) this.A00).invoke();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C3Jk c3Jk = new C3Jk(new C2YD(), new C2YW());
                Object obj3 = this.A00;
                c3Jk.A01(new C36872Heh(obj3, 3));
                new C36872Heh(obj3, 4).invoke(c3Jk.A00);
                return c3Jk.A00();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C166287pm c166287pm = (C166287pm) this.A00;
                return new C53242Za(new C21395ALb(c166287pm.A00, c166287pm.A01));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343101988939323L));
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Context contextA00 = FbInjector.A00();
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                C272118f.A01(68586);
                C24750yX.A0G(fbUserSessionA06, 0);
                return new C6F5(new C1723683d((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36607024171589675L), (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36607024171655212L), ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36607024171720749L), ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325549195090530L)));
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA002, 65552);
                FbUserSession fbUserSession3 = C19p.A07;
                C1BN.A06(interfaceC90234Iy2);
                return new LruCache((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36593907341789071L));
        }
    }
}
