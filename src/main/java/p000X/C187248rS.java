package p000X;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.text.style.CharacterStyle;
import android.util.LruCache;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8rS */
/* loaded from: classes5.dex */
public final class C187248rS extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f482$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C187248rS(Object obj, int i) {
        super(0);
        this.f482$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC163107ju interfaceC163107ju;
        switch (this.f482$t) {
            case 0:
                return Integer.valueOf(((C22531AnA) this.A00).A05.A01 + 1);
            case 1:
                return Integer.valueOf(C18N.A08(C1CO.A03(), 72623524698654097L));
            case 2:
                ((C37297Hmj) this.A00).A00();
                return C0Es.A00;
            case 3:
                return new C34631eO(((C22553AnY) this.A00).A01);
            case 4:
                return Integer.valueOf(((C8tR) this.A00).A01);
            case 5:
                return Integer.valueOf(((C8tR) this.A00).A02);
            case 6:
                CallerContext callerContext = C8tR.A08;
                C8tR c8tR = (C8tR) this.A00;
                return new C82W(callerContext, null, c8tR.A06, 255, -1, true, c8tR.A07, true, false, true);
            case 7:
                return ((C9MY) this.A00).A0H;
            case 8:
                return new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}}, new int[]{((C9MY) this.A00).A00});
            case 9:
                return new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}}, new int[]{((C9MY) this.A00).A02});
            case 10:
                return ((C24799Blc) this.A00).A06.AVy();
            case 11:
                C64X c64x = new C64X(((C24711BkC) this.A00).A02);
                c64x.CxJ(true);
                return c64x;
            case 12:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.A00;
                lottieAnimationView.A04();
                lottieAnimationView.setImageResource(0);
                return C0Es.A00;
            case 13:
                AbstractC272018e.A05(115555);
                return Boolean.valueOf(C18N.A1X(C1CO.A0A(((C24826Bm3) this.A00).A04), 36317483246301775L));
            case 14:
                C27857DAn c27857DAn = ((C24826Bm3) this.A00).A08;
                C27857DAn.A01(c27857DAn, c27857DAn.A0G, true);
                return C0Es.A00;
            case 15:
                C24859Bma c24859Bma = (C24859Bma) this.A00;
                FbUserSession fbUserSession = c24859Bma.A07;
                ThreadKey threadKey = c24859Bma.A08;
                C27857DAn c27857DAnA00 = D1C.A00(fbUserSession, threadKey, c24859Bma.A0H, c24859Bma.A0G, true);
                c27857DAnA00.A08(threadKey);
                return c27857DAnA00;
            case 16:
                return new MutableLiveData(((C25237Bso) this.A00).A0U);
            case 17:
                ((Handler) this.A00).removeCallbacksAndMessages(null);
                return C0Es.A00;
            case 18:
                C9OH c9oh = (C9OH) this.A00;
                int i = c9oh.A00;
                List list = c9oh.A06;
                int size = list.size();
                if (i > size) {
                    i = size;
                }
                List listSubList = list.subList(0, i);
                return AbstractC16250gj.A1D(listSubList.size() == list.size() ? new List[]{listSubList} : new List[]{listSubList, list.subList(i, list.size())});
            case 19:
                C5O0 c5o0 = (C5O0) this.A00;
                c5o0.A02.A6p(c5o0.A01);
                InterfaceC163977lN interfaceC163977lN = c5o0.A02;
                if ((interfaceC163977lN instanceof InterfaceC163107ju) && (interfaceC163107ju = (InterfaceC163107ju) interfaceC163977lN) != null) {
                    interfaceC163107ju.CrH(3);
                }
                return C0Es.A00;
            case 20:
                C5O0 c5o02 = (C5O0) this.A00;
                c5o02.A02.Cp8(c5o02.A01);
                return C0Es.A00;
            case 21:
            case 22:
            case 24:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 46:
            default:
                return this.A00;
            case 23:
                C140626hx c140626hx = (C140626hx) this.A00;
                InterfaceC22070Af6 interfaceC22070Af6 = c140626hx.A07;
                C24750yX.A0K(interfaceC22070Af6, "null cannot be cast to non-null type com.facebook.messaging.msys.threadview.renderconfig.messenger.dependencies.MessengerRenderingConfigDependencies");
                C149256xQ c149256xQ = (C149256xQ) interfaceC22070Af6;
                return new C1724383l(c140626hx.Ao4(), c140626hx.BIw(), c149256xQ.Af6(), c149256xQ.A0W.Adn(), C165847oo.A00, new C167007rZ(), true, ((C165777oh) interfaceC22070Af6).A01);
            case 25:
                C140626hx c140626hx2 = (C140626hx) this.A00;
                return new ANL(((C1279761b) AbstractC29061Hl.A06(c140626hx2.Ao4(), 68552)).Aid(c140626hx2.BIw()).A01);
            case 26:
                C86F c86f = (C86F) ((C186848qi) this.A00).A07;
                return new C1731086j(c86f.A0B, (Integer) c86f.A0G.getValue());
            case 27:
                return new C1730486d((InterfaceC22181AhA) this.A00);
            case 28:
                return new C169907wj(AbstractC93734aB.A1E(new InterfaceC22233AiB[]{new C169777wW(EnumC78663l7.A19), ((C140626hx) this.A00).BIw().A14() ? new C140526hn(null, null, true) : null}), C17700kr.A00);
            case 29:
            case 30:
                C140626hx c140626hx3 = (C140626hx) this.A00;
                return new C166467qJ(c140626hx3.AZ5(), c140626hx3.Ao4(), c140626hx3.BIw(), c140626hx3.Ar1(), false);
            case 31:
                C86F c86f2 = (C86F) ((C186848qi) this.A00).A07;
                FbUserSession fbUserSession2 = c86f2.A02;
                InterfaceC22348Ak9 interfaceC22348Ak9 = c86f2.A0B;
                MigColorScheme migColorScheme = c86f2.A05.A0E;
                C24750yX.A0C(migColorScheme);
                return new C21437AMr(fbUserSession2, new C188048ta(migColorScheme, new C166237ph(true), C96P.A00, (C2YN) c86f2.A0F.getValue(), new AMM(), interfaceC22348Ak9, null, C21458ANm.A00));
            case 32:
                List listSingletonList = Collections.singletonList(C186848qi.A02(AnonymousClass709.A07, C149366xb.A00, new C187248rS(this.A00, 31)));
                C24750yX.A0C(listSingletonList);
                return listSingletonList;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C140626hx c140626hx4 = (C140626hx) this.A00;
                return new C21440AMu(((C149256xQ) c140626hx4.A07).Af6(), c140626hx4.Af7(), c140626hx4.BDt());
            case 34:
                C149256xQ c149256xQ2 = (C149256xQ) ((C186848qi) this.A00).A07;
                return new C21441AMv(c149256xQ2.Af6(), c149256xQ2.A0W.Af7(), new C22433AlX(C210299zg.A00, 70));
            case 36:
                CharacterStyle characterStyle = C9X5.A01;
                return new C9X5((AnonymousClass713) AbstractC165607oQ.A14(this.A00));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C140626hx c140626hx5 = (C140626hx) this.A00;
                return new C21435AMp(new C21377AKd(((C133806Qf) AbstractC29061Hl.A06(c140626hx5.Ao4(), 69190)).Aid(c140626hx5.BIw())), c140626hx5.Af7());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return C186848qi.A02(AnonymousClass709.A0E, C149366xb.A00, new C187248rS(this.A00, 37));
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new C21431AMl(((C86F) ((C186848qi) this.A00).A07).A0B);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return C186848qi.A02(AnonymousClass709.A0F, C149366xb.A00, new C187248rS(this.A00, 39));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                InterfaceC22349AkA interfaceC22349AkA = (InterfaceC22349AkA) ((C186848qi) this.A00).A07;
                final FbUserSession fbUserSessionAo4 = interfaceC22349AkA.Ao4();
                final InterfaceC22348Ak9 interfaceC22348Ak9Af7 = interfaceC22349AkA.Af7();
                final InterfaceC22278Aiy interfaceC22278AiyAqS = interfaceC22349AkA.AqS();
                final Function1 function1 = AbstractC144746pK.A02;
                return new InterfaceC22152Agc(fbUserSessionAo4, interfaceC22278AiyAqS, interfaceC22348Ak9Af7, function1) { // from class: X.8uI
                    public final FbUserSession A00;
                    public final InterfaceC22278Aiy A01;
                    public final InterfaceC22290AjA A02;
                    public final Function1 A03;

                    {
                        C18P.A1I(fbUserSessionAo4, interfaceC22348Ak9Af7);
                        C24750yX.A0G(function1, 5);
                        this.A00 = fbUserSessionAo4;
                        this.A02 = interfaceC22348Ak9Af7;
                        this.A01 = interfaceC22278AiyAqS;
                        this.A03 = function1;
                    }

                    @Override // p000X.InterfaceC22152Agc
                    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
                        return AnonymousClass709.A0I;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
                    /* JADX WARN: Removed duplicated region for block: B:6:0x002c  */
                    @Override // p000X.InterfaceC22152Agc
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list2, int i2) {
                        boolean z;
                        boolean z2;
                        C24750yX.A0G(c44101wk, 0);
                        AbstractC165637oT.A11(1, c6ba, interfaceC21908AcS, list2);
                        C6EW c6ew = (C6EW) ((C131016Ek) interfaceC21908AcS).A00;
                        String str = c6ew.A02;
                        C57152hC c57152hC = InterfaceC77103i2.A00;
                        int iBMQ = 0;
                        if (!C24750yX.areEqual(str, C57152hC.A01)) {
                            z = C24750yX.areEqual(str, C57152hC.A00);
                        }
                        if (str == null || c6ew.A00 == null) {
                            z2 = false;
                            iBMQ = this.A02.BMQ(C41681s6.A00(c44101wk), c6ew);
                        } else {
                            z2 = true;
                            if (z) {
                            }
                        }
                        List listAqR = this.A02.AqR(C41681s6.A00(c44101wk));
                        FbUserSession fbUserSession3 = this.A00;
                        Drawable drawable = z2 ? c6ew.A00 : null;
                        C7ZR c7zr = c6ew.A01;
                        C8tR c8tR2 = new C8tR(drawable, fbUserSession3, c7zr, iBMQ, false);
                        if (!z2 && !listAqR.isEmpty()) {
                            InterfaceC22278Aiy interfaceC22278Aiy = this.A01;
                            if (interfaceC22278Aiy instanceof C168127ti) {
                                C168127ti c168127ti = (C168127ti) interfaceC22278Aiy;
                                return c168127ti.A00.intValue() != 0 ? new C8tR(null, fbUserSession3, c7zr, iBMQ, true) : new C85J(fbUserSession3, c8tR2, c168127ti, (String) this.A03.invoke(c6ew), listAqR);
                            }
                        }
                        return c8tR2;
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return C186848qi.A02(AnonymousClass709.A0I, C149366xb.A00, new C187248rS(this.A00, 41));
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C140626hx c140626hx6 = (C140626hx) this.A00;
                return new C27285Cry(c140626hx6.Adn(), c140626hx6.BEi(), c140626hx6.Ar1());
            case 44:
                return new C190458xz((C22586Ao5) ((C0K4) this.A00).getValue());
            case 45:
                C140626hx c140626hx7 = (C140626hx) this.A00;
                return new C22586Ao5(((C149256xQ) c140626hx7.A07).A0W.Ao4(), (C190488y4) AbstractC272018e.A05(69163), c140626hx7.BIw());
            case 47:
                C149256xQ c149256xQ3 = (C149256xQ) ((C186848qi) this.A00).A07;
                InterfaceC22349AkA interfaceC22349AkA2 = c149256xQ3.A0W;
                final InterfaceC22348Ak9 interfaceC22348Ak9Af72 = interfaceC22349AkA2.Af7();
                final C1513772l c1513772l = (C1513772l) c149256xQ3.A02.A00.get();
                final InterfaceC22180Ah9 interfaceC22180Ah9 = (InterfaceC22180Ah9) c149256xQ3.A03.A00.get();
                final FbUserSession fbUserSessionAo42 = interfaceC22349AkA2.Ao4();
                return new InterfaceC165467o1(fbUserSessionAo42, interfaceC22180Ah9, c1513772l, interfaceC22348Ak9Af72) { // from class: X.85i
                    public final InterfaceC21901AcL A00;
                    public final FbUserSession A01;
                    public final InterfaceC22180Ah9 A02;
                    public final InterfaceC22045Aeh A03;
                    public final InterfaceC22290AjA A04;

                    {
                        C24750yX.A0G(interfaceC22348Ak9Af72, 1);
                        C24750yX.A0G(interfaceC22180Ah9, 3);
                        C24750yX.A0G(fbUserSessionAo42, 4);
                        this.A04 = interfaceC22348Ak9Af72;
                        this.A03 = c1513772l;
                        this.A02 = interfaceC22180Ah9;
                        this.A01 = fbUserSessionAo42;
                        this.A00 = EnumC149266xR.A0T;
                    }

                    @Override // p000X.InterfaceC165467o1
                    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list2, int i2) {
                        InterfaceC22045Aeh interfaceC22045Aeh;
                        Set setA0x;
                        C5WZ c5wz;
                        ImmutableList immutableList;
                        C24750yX.A0G(c44101wk, 0);
                        C24750yX.A0G(c6ba, 1);
                        C24750yX.A0G(c1gb, 2);
                        C24750yX.A0G(interfaceC21908AcS, 3);
                        C24750yX.A0G(list2, 5);
                        FbUserSession fbUserSession3 = this.A01;
                        if (!new C167267rz(fbUserSession3).BZY(interfaceC21908AcS, i2) || (interfaceC22045Aeh = this.A03) == null) {
                            return c1gb;
                        }
                        long jAZn = interfaceC22045Aeh.AZn(interfaceC21908AcS);
                        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                        if (!(interfaceC164647mX instanceof C5WZ) || (c5wz = (C5WZ) interfaceC164647mX) == null || (immutableList = c5wz.A01) == null || immutableList.size() <= 1) {
                            setA0x = null;
                        } else {
                            ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(immutableList, 10));
                            Iterator<E> it = immutableList.iterator();
                            while (it.hasNext()) {
                                Photo photo = (Photo) it.next();
                                C24750yX.A0F(photo);
                                C24750yX.A0G(photo, 0);
                                String str = photo.A0G;
                                LruCache lruCache = C0C4.A00;
                                Uri uri = Uri.parse(str);
                                C24750yX.A0C(uri);
                                arrayList.add(Long.valueOf(C66I.A00(uri)));
                            }
                            setA0x = AbstractC12100Xa.A0x(arrayList);
                        }
                        C26u c26uA01 = C26D.A01(c44101wk, null, 0);
                        c26uA01.A2P(c1gb);
                        c26uA01.A2P(new C1728585j(fbUserSession3, this.A02, this.A04, setA0x, jAZn, interfaceC164647mX instanceof C113945We));
                        return c26uA01.A00;
                    }

                    @Override // p000X.InterfaceC163077jr
                    public /* bridge */ /* synthetic */ Object AoT() {
                        return this.A00;
                    }
                };
        }
    }
}
