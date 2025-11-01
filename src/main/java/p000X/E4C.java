package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.widget.Chronometer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E4C extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1581$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4C(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(2);
        this.f1581$t = i;
        this.A03 = obj;
        this.A04 = obj2;
        this.A01 = obj3;
        this.A00 = obj4;
        this.A02 = obj5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0139  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Function0 c22368AkU;
        boolean z;
        C38416IKn c38416IKn;
        String strA05;
        EnumC25907CJf enumC25907CJf;
        C03R c03rA17;
        String str;
        int i;
        switch (this.f1581$t) {
            case 0:
                C24750yX.A0G(obj2, 1);
                C45441zC c45441zC = (C45441zC) this.A03;
                if (c45441zC != null) {
                    C03G c03g = (C03G) this.A04;
                    Object obj3 = c03g.element;
                    Object obj4 = obj3;
                    if (obj3 == null) {
                        DJB djb = new DJB((C27429Cuw) this.A01, c45441zC, obj2, (Function3) this.A00);
                        c03g.element = djb;
                        obj4 = djb;
                    }
                    if (obj4 != null) {
                        c45441zC.A01.add(obj4);
                    }
                    Object obj5 = c45441zC.A00;
                    Object obj6 = this.A01;
                    if (obj6 != null) {
                        ((Function3) this.A00).invoke(obj6, obj2, obj5);
                    }
                }
                c22368AkU = new C22368AkU(7, this.A02, c45441zC, this.A04, obj2);
                break;
            case 1:
                C37291Hmd c37291Hmd = (C37291Hmd) obj2;
                C24750yX.A0G(c37291Hmd, 1);
                C38596IRn c38596IRn = (C38596IRn) this.A04;
                C169087vL c169087vL = c38596IRn.A0J;
                if (c169087vL != null) {
                    AtomicReference atomicReference = (AtomicReference) AbstractC22352AkD.A0n(this.A01);
                    AtomicReference atomicReference2 = (AtomicReference) AbstractC22352AkD.A0n(this.A03);
                    AtomicReference atomicReference3 = (AtomicReference) AbstractC22352AkD.A0n(this.A02);
                    C2JG c2jg = (C2JG) this.A00;
                    C24750yX.A0G(atomicReference, 1);
                    c169087vL.A01 = c37291Hmd;
                    c169087vL.A02 = atomicReference;
                    c169087vL.A04 = atomicReference2;
                    c169087vL.A03 = atomicReference3;
                    c169087vL.A00 = c2jg;
                }
                c22368AkU = new C36442HSy(c38596IRn, 21);
                break;
            case 2:
                C24750yX.A0I(obj, obj2);
                ImmutableMap immutableMap = (ImmutableMap) this.A02;
                AbstractCollection abstractCollection = (AbstractCollection) this.A01;
                ImmutableList.Builder builder = (ImmutableList.Builder) this.A00;
                C0CN c0cn = (C0CN) this.A03;
                MagicWord magicWord = (MagicWord) immutableMap.get(obj2);
                if (magicWord != null) {
                    abstractCollection.add(obj2);
                    builder.add(obj);
                    if (magicWord.A00 == 3) {
                        c0cn.element = 3;
                    }
                }
                return C0Es.A00;
            case 3:
                C120955my c120955my = (C120955my) obj;
                InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) obj2;
                boolean zA0Q = C24750yX.A0Q(0, c120955my, interfaceC21908AcS);
                int iA03 = AbstractC22356AkH.A03(this.A01);
                C29Y c29y = C29X.A02;
                Object obj7 = this.A00;
                C24836BmD c24836BmD = (C24836BmD) this.A04;
                C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A00, C22660ApM.A00(obj7, c24836BmD, 44));
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                long jA05 = C18O.A05(enumC45451zD);
                long jA06 = AbstractC22359AkK.A06();
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
                C29X c29xA0U = AbstractC22362AkN.A0U(C61682qx.A00(c29xA0Y, C0RG.A07, 0, jA05), AbstractC165607oQ.A0s(C0RG.A1G, 0, jA06), 0, C18O.A05(enumC45451zD2));
                C28u c28u = C28u.FLEX_START;
                EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
                C45761zk c45761zk = (C45761zk) this.A03;
                C2VJ c2vj = (C2VJ) this.A02;
                C41681s6 c41681s6 = c120955my.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(new C169217vZ(C61692qy.A01(C61692qy.A01(null, C0RG.A0C, false, 2), C0RG.A0D, null, 2), new C44101wk(c24836BmD.A03), c24836BmD.A05, interfaceC21908AcS, c24836BmD.A07, c24836BmD.A0A, iA03, false), c2h4A0V);
                C2GG c2ggA05 = C2GF.A05(c41681s6A0M);
                AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A1u, c45761zk);
                c2ggA05.A0G();
                c2ggA05.A0p(24.0f);
                c2ggA05.A0a(24.0f);
                c2ggA05.A0h(24.0f);
                c2ggA05.A0g(24.0f);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
                AbstractC165617oR.A1J(c2ggA05, enumC45451zD2, anonymousClass277);
                MigColorScheme migColorScheme = c24836BmD.A06;
                c2ggA05.A2P(migColorScheme.BCT());
                AbstractC165617oR.A17(c2ggA05, c2h4A0V);
                C2HE c2heA05 = C2H9.A05(c41681s6A0M, 0);
                c2heA05.A2q(c2vj.A03(((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A02));
                c2heA05.A2p(migColorScheme);
                c2heA05.A0R();
                AbstractC22355AkG.A1G(c2heA05, enumC45451zD, anonymousClass277);
                AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
                AbstractC22355AkG.A1G(c2heA05, enumC45451zD2, anonymousClass2772);
                c2heA05.A2V();
                c2heA05.A2W();
                AbstractC93744aC.A1H(c2h4A0V, c2heA05);
                AnonymousClass271 anonymousClass271A0m = C2H5.A0m(c41681s6, c2h4A0V, c29xA0U, c28u, enumC49622Gn);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                FbUserSession fbUserSession = c24836BmD.A02;
                ThreadKey threadKey = c24836BmD.A04;
                EnumC26007CNh enumC26007CNh = c24836BmD.A01;
                Function1 function1 = c24836BmD.A0B;
                C24750yX.A0G(threadKey, zA0Q ? 1 : 0);
                int iA0A = AbstractC165627oS.A0A(enumC26007CNh, function1, 2);
                C28450Dav c28450Dav = new C28450Dav();
                c28450Dav.A01 = threadKey;
                c28450Dav.A00 = enumC26007CNh;
                c28450Dav.A02 = function1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C0X0 c0x0 = c24836BmD.A00;
                C24750yX.A0G(c0x0, iA0A);
                C28451Daw c28451Daw = new C28451Daw();
                c28451Daw.A02 = threadKey;
                c28451Daw.A01 = enumC26007CNh;
                c28451Daw.A00 = c0x0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C51542Pz c51542PzA05 = C51532Py.A05(AbstractC22352AkD.A0M(new C169427vv(fbUserSession, anonymousClass271A0m, c28450Dav, null, c28451Daw, interfaceC21908AcS, zA0Q, zA0Q, false), c2h4A0V2));
                c51542PzA05.A2R(0);
                c51542PzA05.A2Q(migColorScheme.Aw9());
                c51542PzA05.A2P(0.8f);
                AbstractC165617oR.A1J(c51542PzA05, enumC45451zD2, anonymousClass2772);
                c51542PzA05.A0w(60.0f);
                return AbstractC165617oR.A0H(c51542PzA05.A2N(), c41681s6, c2h4A0V2);
            case 4:
                ReboundViewPager reboundViewPager = (ReboundViewPager) obj2;
                C24750yX.A0G(reboundViewPager, 1);
                reboundViewPager.A0D = new C39384Io5();
                ReboundViewPager.A09(reboundViewPager, 2);
                C25270BtQ c25270BtQ = (C25270BtQ) this.A04;
                C479229a c479229a = (C479229a) this.A03;
                FbUserSession fbUserSession2 = c25270BtQ.A00;
                C27836D8t c27836D8t = (C27836D8t) this.A00;
                float[] fArr = (float[]) this.A01;
                Drawable drawable = (Drawable) this.A02;
                C25858CHe c25858CHe = new C25858CHe(drawable, fbUserSession2, c479229a, c27836D8t, c25270BtQ, fArr);
                reboundViewPager.A0I(c25858CHe);
                List list = c25270BtQ.A01.A04;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                int i2 = 0;
                for (Object obj8 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    BTO bto = (BTO) obj8;
                    Drawable drawable2 = null;
                    if (i2 < AnonymousClass001.A05(list)) {
                        drawable2 = drawable;
                    }
                    arrayListA1R.add(C25270BtQ.A05(drawable2, fbUserSession2, bto, c479229a, c25270BtQ, fArr));
                    i2 = i3;
                }
                ArrayList arrayList = c27836D8t.A07;
                int size = arrayList.size();
                AbstractC42311tU.A00();
                try {
                    if (ComponentsSystrace.A00.Bc3()) {
                        ComponentsSystrace.A01("LithoViewPagerAdapter.insertItemsAt");
                    }
                    int size2 = arrayListA1R.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        C27598CyK c27598CyK = new C27598CyK(c27836D8t);
                        C2Q6 c2q6 = (C2Q6) arrayListA1R.get(i4);
                        if (!c27598CyK.A02) {
                            z = false;
                            if (!C24750yX.areEqual(c2q6, c27598CyK.A01)) {
                                z = true;
                            }
                        }
                        c27598CyK.A02 = z;
                        c27598CyK.A01 = c2q6;
                        arrayList.add(size + i4, c27598CyK);
                    }
                    C27836D8t.A00(c27836D8t);
                    CHc cHc = c27836D8t.A05;
                    cHc.A01();
                    C18P.A0u();
                    int iA05 = AnonymousClass001.A05(c25270BtQ.A01.A04);
                    AbstractC42311tU.A00();
                    reboundViewPager.A0H(cHc, iA05);
                    reboundViewPager.A0I(c27836D8t.A06);
                    reboundViewPager.A0B = new C26739Cim(c27836D8t);
                    c22368AkU = C22472AmC.A09(c25858CHe, reboundViewPager, c27836D8t, 3);
                    break;
                } catch (Throwable th) {
                    C18P.A0u();
                    throw th;
                }
            case 5:
                Chronometer chronometer = (Chronometer) obj2;
                C24750yX.A0G(chronometer, 1);
                C25275Btc c25275Btc = (C25275Btc) this.A04;
                Typeface typeface = (Typeface) this.A03;
                C2JG c2jg2 = (C2JG) this.A00;
                C49352Fl c49352Fl = (C49352Fl) this.A02;
                C50122Iq c50122Iq = (C50122Iq) this.A01;
                chronometer.setTextColor(c25275Btc.A00);
                chronometer.setTextSize(c25275Btc.A01);
                chronometer.setTypeface(typeface);
                chronometer.setGravity(16);
                chronometer.setOnChronometerTickListener(new C27936DFj(chronometer, c50122Iq, c49352Fl, c2jg2, c25275Btc));
                c22368AkU = C29675DwU.A00(chronometer, 4);
                break;
            case 6:
                C120955my c120955my2 = (C120955my) obj;
                JSK jsk = (JSK) obj2;
                boolean zA0Q2 = C24750yX.A0Q(0, c120955my2, jsk);
                int i5 = 0;
                if (jsk instanceof C39458IpM) {
                    IO8 io8 = (IO8) this.A04;
                    Iterator<E> it = io8.A0I.iterator();
                    while (it.hasNext() && !C24750yX.areEqual(((JSK) it.next()).A00, jsk.A00)) {
                    }
                    C39458IpM c39458IpM = (C39458IpM) jsk;
                    Function1 function12 = io8.A0D;
                    C27806D5g c27806D5g = io8.A07;
                    EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
                    C29Y c29y2 = C29X.A02;
                    C24750yX.A0H(c39458IpM, zA0Q2 ? 1 : 0, function12);
                    C18O.A1P(c29y2, 5, c27806D5g);
                    C38543IPk c38543IPk = new C38543IPk();
                    c38543IPk.A03 = c39458IpM;
                    c38543IPk.A05 = function12;
                    c38543IPk.A00 = 2132018499;
                    c38543IPk.A04 = enumC40033Iyx;
                    c38543IPk.A01 = c29y2;
                    c38543IPk.A02 = c27806D5g;
                    c38416IKn = c38543IPk;
                } else {
                    if (jsk instanceof C39453IpH) {
                        IO8 io82 = (IO8) this.A04;
                        Iterator<E> it2 = io82.A0I.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                i5 = -1;
                            } else if (!C24750yX.areEqual(((C39458IpM) it2.next()).A03, ((C39453IpH) jsk).A01)) {
                                i5++;
                            }
                        }
                        return new C38556IPx(io82.A07, (C39453IpH) jsk, (Function1) this.A02, E3D.A00, i5);
                    }
                    if (jsk instanceof C39457IpL) {
                        IO8 io83 = (IO8) this.A04;
                        Iterator<E> it3 = io83.A0I.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                i5 = -1;
                            } else if (!C24750yX.areEqual(((C39458IpM) it3.next()).A03, ((C39457IpL) jsk).A08)) {
                                i5++;
                            }
                        }
                        return new IQR((Drawable) this.A03, (C29X) this.A00, (C29X) ((Map) this.A01).get(jsk.A00), null, io83.A07, (C39457IpL) jsk, null, (Function1) this.A02, null, i5, false, false);
                    }
                    if (!(jsk instanceof C39454IpI)) {
                        return C2H5.A0Q(c120955my2.A00, AbstractC165637oT.A0J(AbstractC22362AkN.A0E(), 8.0d, 0));
                    }
                    C39454IpI c39454IpI = (C39454IpI) jsk;
                    Function1 function13 = (Function1) this.A02;
                    C24750yX.A0H(c39454IpI, zA0Q2 ? 1 : 0, function13);
                    C38416IKn c38416IKn2 = new C38416IKn();
                    c38416IKn2.A00 = c39454IpI;
                    c38416IKn2.A01 = function13;
                    c38416IKn = c38416IKn2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38416IKn;
            default:
                C40342JAl c40342JAl = (C40342JAl) obj;
                int iA01 = AnonymousClass001.A01(obj2);
                C24750yX.A0G(c40342JAl, 0);
                C38523IOq c38523IOq = (C38523IOq) this.A04;
                CanvasCreationViewModel canvasCreationViewModel = c38523IOq.A01;
                C43987Koe c43987Koe = new C43987Koe(4, this.A01, c38523IOq);
                C40955JZk c40955JZk = (C40955JZk) this.A02;
                if (c40955JZk == null) {
                    throw AnonymousClass001.A0O();
                }
                C41774JnK c41774JnK = new C41774JnK(null, C0RG.A00, c40342JAl.A00, c40342JAl.A04, c40342JAl.A05, c40342JAl.A01, c40342JAl.A03, c40342JAl.A02, c40342JAl.A06);
                String string = this.A00.toString();
                C2JG c2jg3 = (C2JG) this.A03;
                String str2 = c41774JnK.A06;
                Map map = (Map) c2jg3.A00();
                EnumC39904Iwn enumC39904Iwn = c40955JZk.A02;
                Collection collection = (Collection) map.get(enumC39904Iwn);
                ArrayList arrayListA0v = collection != null ? AnonymousClass001.A0v(collection) : AnonymousClass001.A0t();
                if ((arrayListA0v instanceof Collection) && arrayListA0v.isEmpty()) {
                    i = c40955JZk.A00;
                    if (i <= -1) {
                    }
                } else {
                    Iterator it4 = arrayListA0v.iterator();
                    while (it4.hasNext()) {
                        if (C24750yX.areEqual(((C41774JnK) it4.next()).A08, c41774JnK.A08)) {
                            arrayListA0v.remove(c41774JnK);
                            strA05 = C38523IOq.A05(str2, string);
                            enumC25907CJf = EnumC25907CJf.A04;
                            c03rA17 = C18N.A17(strA05, enumC25907CJf);
                            Object obj9 = c03rA17.first;
                            if (c03rA17.second != EnumC25907CJf.A03) {
                                LinkedHashMap linkedHashMapA04 = C05A.A04((Map) c2jg3.A00());
                                linkedHashMapA04.put(enumC39904Iwn, TSj.A00(arrayListA0v));
                                c2jg3.A05(new C43992Kon(linkedHashMapA04, 13));
                                CanvasCreationViewModel canvasCreationViewModel2 = c38523IOq.A01;
                                InterfaceC44807L6m interfaceC44807L6mA03 = TSj.A03(linkedHashMapA04);
                                C24750yX.A0G(interfaceC44807L6mA03, 0);
                                canvasCreationViewModel2.A0F = interfaceC44807L6mA03;
                                c43987Koe.invoke(obj9);
                            }
                            String str3 = c40955JZk.A06;
                            str = c40342JAl.A06;
                            if (str == null) {
                                str = c40342JAl.A00;
                            }
                            CanvasCreationViewModel canvasCreationViewModel3 = c38523IOq.A01;
                            C24750yX.A0G(str, 2);
                            C41789Jna c41789Jna = canvasCreationViewModel3.A02;
                            C41789Jna.A00(c41789Jna);
                            Map map2 = c41789Jna.A03;
                            map2.put(AbstractC36434HSp.A00(409), str3);
                            map2.put("suggestion_type", "tile");
                            map2.put("content_id", str);
                            AbstractC22363AkO.A1Y(str, map2, iA01);
                            C41789Jna.A01(c41789Jna, "suggestion_tile_tap", false);
                        }
                    }
                    i = c40955JZk.A00;
                    if (i <= -1) {
                        String strA04 = C24750yX.A04(c40955JZk.A06);
                        C42779KLc c42779KLc = new C42779KLc();
                        c42779KLc.A00 = i;
                        c42779KLc.A01 = strA04;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        canvasCreationViewModel.A05(c42779KLc);
                        c03rA17 = C18N.A17(str2, EnumC25907CJf.A03);
                        Object obj92 = c03rA17.first;
                        if (c03rA17.second != EnumC25907CJf.A03) {
                        }
                        String str32 = c40955JZk.A06;
                        str = c40342JAl.A06;
                        if (str == null) {
                        }
                        CanvasCreationViewModel canvasCreationViewModel32 = c38523IOq.A01;
                        C24750yX.A0G(str, 2);
                        C41789Jna c41789Jna2 = canvasCreationViewModel32.A02;
                        C41789Jna.A00(c41789Jna2);
                        Map map22 = c41789Jna2.A03;
                        map22.put(AbstractC36434HSp.A00(409), str32);
                        map22.put("suggestion_type", "tile");
                        map22.put("content_id", str);
                        AbstractC22363AkO.A1Y(str, map22, iA01);
                        C41789Jna.A01(c41789Jna2, "suggestion_tile_tap", false);
                    } else if (i > arrayListA0v.size()) {
                        arrayListA0v.add(c41774JnK);
                        strA05 = AbstractC18130li.A0V(str2, "{subject}", false) ? AbstractC18140lj.A0Z(str2, "{subject}", string) : AbstractC10760Rg.A0b(string, str2, ' ');
                        enumC25907CJf = EnumC25907CJf.A02;
                        c03rA17 = C18N.A17(strA05, enumC25907CJf);
                        Object obj922 = c03rA17.first;
                        if (c03rA17.second != EnumC25907CJf.A03) {
                        }
                        String str322 = c40955JZk.A06;
                        str = c40342JAl.A06;
                        if (str == null) {
                        }
                        CanvasCreationViewModel canvasCreationViewModel322 = c38523IOq.A01;
                        C24750yX.A0G(str, 2);
                        C41789Jna c41789Jna22 = canvasCreationViewModel322.A02;
                        C41789Jna.A00(c41789Jna22);
                        Map map222 = c41789Jna22.A03;
                        map222.put(AbstractC36434HSp.A00(409), str322);
                        map222.put("suggestion_type", "tile");
                        map222.put("content_id", str);
                        AbstractC22363AkO.A1Y(str, map222, iA01);
                        C41789Jna.A01(c41789Jna22, "suggestion_tile_tap", false);
                    } else {
                        if (i == 1 && arrayListA0v.size() == 1) {
                            C41774JnK c41774JnK2 = (C41774JnK) arrayListA0v.remove(0);
                            arrayListA0v.add(c41774JnK);
                            String strA052 = C38523IOq.A05(c41774JnK2.A06, string);
                            c03rA17 = C18N.A17(AbstractC18130li.A0V(str2, "{subject}", false) ? AbstractC18140lj.A0Z(str2, "{subject}", strA052) : AbstractC10760Rg.A0b(strA052, str2, ' '), EnumC25907CJf.A02);
                        }
                        Object obj9222 = c03rA17.first;
                        if (c03rA17.second != EnumC25907CJf.A03) {
                        }
                        String str3222 = c40955JZk.A06;
                        str = c40342JAl.A06;
                        if (str == null) {
                        }
                        CanvasCreationViewModel canvasCreationViewModel3222 = c38523IOq.A01;
                        C24750yX.A0G(str, 2);
                        C41789Jna c41789Jna222 = canvasCreationViewModel3222.A02;
                        C41789Jna.A00(c41789Jna222);
                        Map map2222 = c41789Jna222.A03;
                        map2222.put(AbstractC36434HSp.A00(409), str3222);
                        map2222.put("suggestion_type", "tile");
                        map2222.put("content_id", str);
                        AbstractC22363AkO.A1Y(str, map2222, iA01);
                        C41789Jna.A01(c41789Jna222, "suggestion_tile_tap", false);
                    }
                }
                return C0Es.A00;
        }
        return new C2K7(c22368AkU);
    }
}
