package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.71I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C71I implements InterfaceC163917lH {
    public int A00;
    public C89744Gn A01;
    public InterfaceC60152UAw A02;
    public String A03;
    public C159407da A04;
    public C1513172d A05;
    public final FrameLayout A06;
    public final C0X0 A07;
    public final LifecycleOwner A08;
    public final C273418w A09;
    public final C71G A0A;
    public final EB6 A0B;
    public final C71K A0C;
    public final C142476lW A0D;
    public final Drawable A0E;
    public final C41681s6 A0F;
    public final C57162hE A0G;
    public final C57162hE A0H;
    public final C57162hE A0I;
    public final MigColorScheme A0J;
    public final InterfaceC30156EAq A0K;
    public final C22423AlN A0L;
    public final C22423AlN A0M;
    public final C22423AlN A0N;
    public final C149666y5 A0O;
    public final InterfaceC30106E8s A0P;
    public final C71B A0Q;
    public final C142446lT A0R;
    public final C142486lX A0S;
    public final C142456lU A0T;
    public final C142466lV A0U;
    public final C142496lY A0V;
    public final C71J A0W;
    public final InterfaceC30108E8u A0X;
    public final EB8 A0Y;
    public final EB8 A0Z;
    public final C142506lZ A0a;
    public final E99 A0b;
    public final Boolean A0c;
    public final Integer A0d;
    public final InterfaceC12750aj A0e;
    public final Function1 A0f;
    public final boolean A0g;
    public final boolean A0h;
    public final boolean A0i;
    public final boolean A0j;
    public final boolean A0k;
    public final boolean A0l;
    public final boolean A0m;

    public C71I(Drawable drawable, FrameLayout frameLayout, C0X0 c0x0, LifecycleOwner lifecycleOwner, C41681s6 c41681s6, C71G c71g, EB6 eb6, InterfaceC30156EAq interfaceC30156EAq, C22423AlN c22423AlN, C22423AlN c22423AlN2, C22423AlN c22423AlN3, C149666y5 c149666y5, InterfaceC30106E8s interfaceC30106E8s, C71B c71b, InterfaceC30108E8u interfaceC30108E8u, EB8 eb8, EB8 eb82, C142506lZ c142506lZ, E99 e99, Boolean bool, Integer num, InterfaceC12750aj interfaceC12750aj, Function1 function1, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        InterfaceC30108E8u interfaceC30108E8u2 = interfaceC30108E8u;
        this.A0e = interfaceC12750aj;
        this.A0O = c149666y5;
        this.A0K = interfaceC30156EAq;
        this.A0F = c41681s6;
        this.A0a = c142506lZ;
        this.A06 = frameLayout;
        this.A0M = c22423AlN2;
        this.A0L = c22423AlN;
        this.A0N = c22423AlN3;
        this.A0E = drawable;
        this.A0X = interfaceC30108E8u == null ? new C159357dV() : interfaceC30108E8u2;
        this.A07 = c0x0;
        this.A08 = lifecycleOwner;
        this.A0P = interfaceC30106E8s;
        this.A0Q = c71b;
        this.A0A = c71g;
        this.A0Z = eb82;
        this.A0Y = eb8;
        this.A0g = z;
        this.A0B = eb6;
        this.A0k = z5;
        this.A0c = bool;
        this.A0b = e99;
        this.A0f = function1;
        this.A0d = num;
        this.A0m = z7;
        this.A0i = z3;
        this.A0j = z4;
        this.A0h = z2;
        this.A0l = z6;
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        this.A0J = (MigColorScheme) AbstractC272018e.A07(context, 66203);
        this.A09 = C273518x.A00(83245);
        C57162hE c57162hE = new C57162hE();
        this.A0G = c57162hE;
        C57162hE c57162hE2 = new C57162hE();
        this.A0H = c57162hE2;
        C57162hE c57162hE3 = new C57162hE();
        this.A0I = c57162hE3;
        this.A0W = new C71J();
        this.A0R = new C142446lT(c41681s6);
        this.A0T = new C142456lU(c41681s6);
        this.A0U = new C142466lV(c41681s6, c57162hE, c57162hE2);
        this.A0D = new C142476lW(c41681s6, c57162hE, c57162hE3);
        this.A0S = new C142486lX(c41681s6);
        this.A0C = new C71K(c41681s6);
        this.A0V = new C142496lY(c41681s6, c57162hE3);
        String string = AbstractC066106z.A00().toString();
        C24750yX.A0C(string);
        this.A03 = string;
    }

    @NeverInline
    private final C159407da A00(FbUserSession fbUserSession, C41681s6 c41681s6, C137236bs c137236bs) throws Resources.NotFoundException {
        C159407da c159407da = this.A04;
        if (c159407da != null) {
            return c159407da;
        }
        C1513172d c1513172dA01 = A01(fbUserSession, c41681s6, c137236bs);
        C159407da c159407da2 = new C159407da();
        c159407da2.A00 = c1513172dA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c159407da2;
        return c159407da2;
    }

    private final C1513172d A01(FbUserSession fbUserSession, C41681s6 c41681s6, C137236bs c137236bs) throws Resources.NotFoundException {
        C1513172d c1513172d = this.A05;
        if (c1513172d != null) {
            return c1513172d;
        }
        C1513172d c1513172d2 = new C1513172d(AbstractC93734aB.A0B(this.A06), this.A08, this.A0d, this.A0g, this.A0i, this.A0m);
        c1513172d2.A07(this.A0W);
        int dimensionPixelSize = this.A00;
        if (dimensionPixelSize == 0) {
            dimensionPixelSize = c41681s6.A0C.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039);
            this.A00 = dimensionPixelSize;
        }
        C1513272e c1513272e = c1513172d2.A03;
        c1513272e.A01 = dimensionPixelSize;
        InterfaceC60152UAw dzu = this.A02;
        if (dzu == null) {
            dzu = new DZU(fbUserSession, c137236bs, this);
        }
        this.A02 = dzu;
        c1513272e.A07 = dzu;
        c1513272e.A02 = this.A0Q.A02 ? dimensionPixelSize : 0;
        this.A05 = c1513172d2;
        return c1513172d2;
    }

    @NeverInline
    public static final boolean A02(C71I c71i, C70F c70f) {
        if (c71i.A03(c70f)) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 34 && c70f.A01.contains(AbstractC22351AkC.A00(0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    private final boolean A03(C70F c70f) {
        ?? arrayList;
        boolean z = Build.VERSION.SDK_INT >= 34;
        ImmutableList immutableList = c70f.A02;
        if (z) {
            C24750yX.A0C(immutableList);
            arrayList = new ArrayList();
            Iterator it = immutableList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!C24750yX.areEqual(next, AbstractC22351AkC.A00(0))) {
                    arrayList.add(next);
                }
            }
        } else {
            C24750yX.A0C(immutableList);
            arrayList = immutableList;
        }
        return ((List) arrayList).isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0318  */
    @Override // p000X.InterfaceC163917lH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        C71G c71g;
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(interfaceC1518978u, 1);
        C24750yX.A0G(capabilities, 2);
        C70F c70f = (C70F) interfaceC1518978u.AW9(C70F.class);
        if (!c70f.A06) {
            C1513172d c1513172d = this.A05;
            if (c1513172d != null) {
                c1513172d.A03(this.A06, interfaceC1518978u);
                return;
            }
            return;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(c137236bs.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C41681s6 c41681s6 = this.A0F;
        C1513172d c1513172dA01 = A01(fbUserSessionA06, c41681s6, c137236bs);
        C159407da c159407daA00 = A00(fbUserSessionA06, c41681s6, c137236bs);
        InterfaceC30156EAq interfaceC30156EAq = this.A0K;
        interfaceC30156EAq.DI3(interfaceC1518978u);
        C147186tn c147186tn = (C147186tn) interfaceC1518978u.AWb(C147186tn.class);
        int iBJu = c147186tn != null ? c147186tn.A00 : interfaceC30156EAq.BJu();
        C147186tn c147186tn2 = (C147186tn) interfaceC1518978u.AWb(C147186tn.class);
        int i = c147186tn2 != null ? c147186tn2.A02 : -6841697;
        C149666y5 c149666y5 = this.A0O;
        C142486lX c142486lX = this.A0S;
        C24750yX.A0G(c142486lX, 0);
        c149666y5.A01 = c142486lX;
        c149666y5.A03 = c159407daA00;
        C24750yX.A0G(fbUserSessionA06, 0);
        c149666y5.A00 = fbUserSessionA06;
        C142506lZ c142506lZ = this.A0a;
        c149666y5.A04 = c142506lZ;
        C142496lY c142496lY = this.A0V;
        C24750yX.A0G(c142496lY, 0);
        c149666y5.A02 = c142496lY;
        Function1 function1 = this.A0f;
        boolean z4 = false;
        boolean z5 = function1 != null;
        c1513172dA01.A05(new C22612AoW(interfaceC30156EAq.Aqt(), interfaceC30156EAq.Aap()));
        BZH bzhA05 = C22506Amk.A05(c41681s6);
        bzhA05.A01.A04 = fbUserSessionA06;
        bzhA05.A02.set(2);
        bzhA05.A1m(this.A0G);
        bzhA05.A15(interfaceC30156EAq.Aap());
        C89744Gn c49332Fj = this.A01;
        if (c49332Fj == null) {
            c49332Fj = new C49332Fj(new C22611AoV(c137236bs, 41));
            this.A01 = c49332Fj;
        }
        C22506Amk c22506Amk = bzhA05.A01;
        c22506Amk.A05 = c49332Fj;
        c22506Amk.A0G = c159407daA00;
        bzhA05.A02.set(0);
        bzhA05.A01.A0O = A02(this, c70f);
        bzhA05.A02.set(10);
        bzhA05.A01.A0P = A02(this, c70f);
        bzhA05.A02.set(11);
        bzhA05.A1A(C01882._name_removed__res_0x7f190039);
        C142456lU c142456lU = this.A0T;
        C22506Amk c22506Amk2 = bzhA05.A01;
        c22506Amk2.A0D = c142456lU;
        BitSet bitSet = bzhA05.A02;
        bitSet.set(5);
        C142446lT c142446lT = this.A0R;
        c22506Amk2.A06 = c142446lT.A00;
        c22506Amk2.A09 = c142486lX.A00;
        c22506Amk2.A07 = this.A0C.A00;
        c22506Amk2.A0F = this.A0D;
        bitSet.set(4);
        c22506Amk2.A0E = c142456lU;
        bitSet.set(9);
        int iBCT = interfaceC30156EAq.BCT();
        C22506Amk c22506Amk3 = bzhA05.A01;
        c22506Amk3.A01 = iBCT;
        bzhA05.A2P(iBJu);
        c22506Amk3.A00 = i;
        if (A02(this, c70f)) {
            z = this.A0Q.A02;
        }
        bzhA05.A2Q(z);
        MigColorScheme migColorScheme = this.A0J;
        bzhA05.A01.A0B = migColorScheme;
        bzhA05.A02.set(6);
        bzhA05.A01.A0N = z5 ? AbstractC131636Hp.A01() : false;
        bzhA05.A02.set(3);
        int iB7S = interfaceC30156EAq.B7S();
        C22506Amk c22506Amk4 = bzhA05.A01;
        c22506Amk4.A03 = iB7S;
        c22506Amk4.A0C = this.A0P;
        BitSet bitSet2 = bzhA05.A02;
        bitSet2.set(1);
        c22506Amk4.A0J = new C186598qI(c137236bs, 3);
        bitSet2.set(8);
        c22506Amk4.A0I = new C186588qH(c137236bs, 10);
        bitSet2.set(7);
        c22506Amk4.A0M = z5;
        bzhA05.A0q(100.0f);
        C22506Amk c22506AmkA2N = bzhA05.A2N();
        C24750yX.A0C(c22506AmkA2N);
        c1513172dA01.A06(c22506AmkA2N);
        BZR bzrA05 = C22502Amg.A05(c41681s6);
        bzrA05.A2R(this.A0e);
        bzrA05.A15(interfaceC30156EAq.Aap());
        C89744Gn c49332Fj2 = this.A01;
        if (c49332Fj2 == null) {
            c49332Fj2 = new C49332Fj(new C22611AoV(c137236bs, 41));
            this.A01 = c49332Fj2;
        }
        bzrA05.A01.A03 = c49332Fj2;
        bzrA05.A29("gallery");
        bzrA05.A2Q(c70f);
        bzrA05.A01.A01 = this.A0E;
        int iB7S2 = interfaceC30156EAq.B7S();
        C22502Amg c22502Amg = bzrA05.A01;
        c22502Amg.A00 = iB7S2;
        bzrA05.A0T();
        c22502Amg.A04 = new C22511Amp(this, c70f);
        C24051BYy c24051BYyA07 = C22501Amf.A07(c41681s6);
        C22501Amf c22501Amf = c24051BYyA07.A01;
        c22501Amf.A06 = fbUserSessionA06;
        BitSet bitSet3 = c24051BYyA07.A02;
        bitSet3.set(6);
        c24051BYyA07.A1m(this.A0I);
        C0X0 c0x0 = this.A07;
        c22501Amf.A04 = c0x0;
        c22501Amf.A0K = c142446lT;
        bitSet3.set(1);
        c22501Amf.A0Q = this.A0Y;
        bitSet3.set(0);
        c22501Amf.A0F = this.A0H;
        bitSet3.set(2);
        int iAap = interfaceC30156EAq.Aap();
        C22501Amf c22501Amf2 = c24051BYyA07.A01;
        c22501Amf2.A00 = iAap;
        c22501Amf2.A0O = c159407daA00;
        c24051BYyA07.A02.set(3);
        C89744Gn c49332Fj3 = this.A01;
        if (c49332Fj3 == null) {
            c49332Fj3 = new C49332Fj(new C22611AoV(c137236bs, 41));
            this.A01 = c49332Fj3;
        }
        C22501Amf c22501Amf3 = c24051BYyA07.A01;
        c22501Amf3.A07 = c49332Fj3;
        c22501Amf3.A0Y = true;
        c22501Amf3.A0S = c142506lZ;
        c24051BYyA07.A02.set(8);
        c24051BYyA07.A29("MultipickerGalleryPluginComponentSpec_Key");
        C22423AlN c22423AlN = this.A0M;
        C22501Amf c22501Amf4 = c24051BYyA07.A01;
        c22501Amf4.A0I = c22423AlN;
        c22501Amf4.A0H = this.A0L;
        c22501Amf4.A0J = this.A0N;
        c22501Amf4.A0C = c142456lU.A01;
        c22501Amf4.A0A = c142456lU.A00;
        c22501Amf4.A0L = this.A0U;
        BitSet bitSet4 = c24051BYyA07.A02;
        bitSet4.set(11);
        c22501Amf4.A0M = c142496lY;
        bitSet4.set(9);
        c24051BYyA07.A01.A01 = interfaceC30156EAq.B7S();
        c24051BYyA07.A01.A05 = new C37550Hsj(this.A0W);
        int iBCT2 = interfaceC30156EAq.BCT();
        C22501Amf c22501Amf5 = c24051BYyA07.A01;
        c22501Amf5.A02 = iBCT2;
        c22501Amf5.A0N = this.A0X;
        BitSet bitSet5 = c24051BYyA07.A02;
        bitSet5.set(5);
        c22501Amf5.A03 = iBJu;
        bitSet5.set(13);
        boolean zAreEqual = C24750yX.areEqual(this.A0c, true);
        C22501Amf c22501Amf6 = c24051BYyA07.A01;
        c22501Amf6.A0h = zAreEqual;
        c24051BYyA07.A02.set(12);
        c22501Amf6.A0T = this.A0b;
        if (Build.VERSION.SDK_INT < 34 || !c70f.A01.contains(AbstractC22351AkC.A00(0))) {
            z2 = false;
        } else {
            z2 = true;
            if (A03(c70f)) {
            }
        }
        C22501Amf c22501Amf7 = c24051BYyA07.A01;
        c22501Amf7.A0f = z2;
        c22501Amf7.A0G = migColorScheme;
        BitSet bitSet6 = c24051BYyA07.A02;
        bitSet6.set(10);
        c22501Amf7.A0U = this.A03;
        bitSet6.set(7);
        c22501Amf7.A0V = new C186698qT(1, c137236bs, this);
        c22501Amf7.A0R = this.A0Z;
        bitSet6.set(4);
        if (this.A0k) {
            z3 = capabilities.A00(183);
        }
        c22501Amf7.A0a = z3;
        c22501Amf7.A0W = function1;
        C71B c71b = this.A0Q;
        c22501Amf7.A0e = c71b.A00;
        c22501Amf7.A0c = this.A0j;
        boolean z6 = this.A0m;
        c22501Amf7.A0i = z6;
        if (!c70f.A07 && z6 && this.A0i) {
            z4 = true;
        }
        c22501Amf7.A0Z = z4;
        c22501Amf7.A0b = this.A0h;
        c22501Amf7.A0g = this.A0l;
        FrameLayout frameLayout = this.A06;
        Context contextA00 = AnonymousClass039.A00(frameLayout.getContext(), Activity.class);
        c24051BYyA07.A01.A0d = contextA00 == null ? false : ((C51p) AbstractC272018e.A05(49243)).A00(contextA00).BRi(new String[]{"android.permission.CAMERA"});
        bzrA05.A2P(c24051BYyA07.A2N());
        C22502Amg c22502AmgA2N = bzrA05.A2N();
        C24750yX.A0C(c22502AmgA2N);
        c1513172dA01.A04(c22502AmgA2N);
        c1513172dA01.A02(frameLayout, interfaceC1518978u);
        if (c0x0 == null || !c71b.A01 || (c71g = this.A0A) == null) {
            return;
        }
        c71g.A00(c0x0, this.A08, EnumC25899CIx.A02, new C22405Al5(this, 5));
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }
}
