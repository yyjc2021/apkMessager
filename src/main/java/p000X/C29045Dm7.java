package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dm7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29045Dm7 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1465$t = 1;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;
    public final Object A0A;
    public final Object A0B;
    public final Object A0C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29045Dm7(Context context, MJ1 mj1, FbUserSession fbUserSession, C27614Cyd c27614Cyd, C45907LmD c45907LmD, GamingLoginNativeToSComponent gamingLoginNativeToSComponent, C41681s6 c41681s6, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.A0A = fbUserSession;
        this.A02 = gamingLoginNativeToSComponent;
        this.A08 = context;
        this.A04 = c45907LmD;
        this.A0B = c27614Cyd;
        this.A09 = mj1;
        this.A07 = c41681s6;
        this.A05 = c2jg;
        this.A06 = c2jg2;
        this.A03 = c2jg3;
        this.A0C = c2jg4;
    }

    public static void A00(C29045Dm7 c29045Dm7) {
        B4T.A02(((GamingLoginNativeToSComponent) c29045Dm7.A02).A06.A01);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        if (this.f1465$t != 0) {
            return new C29045Dm7((Context) this.A07, (C0X0) this.A09, (FbUserSession) this.A08, (C273418w) this.A0A, (ThreadKey) this.A0B, (List) this.A0C, interfaceC09350Kg);
        }
        FbUserSession fbUserSession = (FbUserSession) this.A0A;
        GamingLoginNativeToSComponent gamingLoginNativeToSComponent = (GamingLoginNativeToSComponent) this.A02;
        Context context = (Context) this.A08;
        C45907LmD c45907LmD = (C45907LmD) this.A04;
        return new C29045Dm7(context, (MJ1) this.A09, fbUserSession, (C27614Cyd) this.A0B, c45907LmD, gamingLoginNativeToSComponent, (C41681s6) this.A07, (C2JG) this.A05, (C2JG) this.A06, (C2JG) this.A03, (C2JG) this.A0C, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29045Dm7) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016c A[PHI: r0 r3 r4
      0x016c: PHI (r0v5 com.facebook.litho.LithoView) = (r0v4 com.facebook.litho.LithoView), (r0v11 com.facebook.litho.LithoView) binds: [B:59:0x01c8, B:45:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x016c: PHI (r3v7 X.B4T) = (r3v4 X.B4T), (r3v8 X.B4T) binds: [B:59:0x01c8, B:45:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x016c: PHI (r4v6 X.1GB) = (r4v3 X.1GB), (r4v7 X.1GB) binds: [B:59:0x01c8, B:45:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0199  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C23423B7s c23423B7s;
        C23414B7j c23414B7j;
        C1GB c1gbA2N;
        B4T b4t;
        String str;
        LithoView lithoView;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        C28294DTo c28294DTo;
        Object objA08 = obj;
        int i = this.f1465$t;
        C0AY c0ay = C0AY.A02;
        if (i != 0) {
            int i2 = this.A00;
            if (i2 == 0) {
                C0AX.A01(objA08);
                FbUserSession fbUserSession = (FbUserSession) this.A08;
                ThreadKey threadKey = (ThreadKey) this.A0B;
                List list = (List) this.A0C;
                Context context = (Context) this.A07;
                C0X0 c0x0 = (C0X0) this.A09;
                C273418w c273418w = (C273418w) this.A0A;
                this.A03 = fbUserSession;
                this.A04 = threadKey;
                this.A05 = list;
                this.A06 = context;
                this.A01 = c0x0;
                this.A02 = c273418w;
                this.A00 = 1;
                C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                C28349DVs c28349DVs = new C28349DVs(c42811uKA0w);
                C78343kV.A03.A07("StartCastCallUseCase", "Starting group call", C18N.A1Z());
                ((C34209GCn) C273418w.A0D(c273418w)).A00(context, c0x0, fbUserSession, threadKey, c28349DVs, "messenger_mr_cast_to_friends", list, true);
                if (c42811uKA0w.A0F() == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA08);
            }
        } else {
            int i3 = this.A00;
            C36798HdS c36798HdS = null;
            c124755u4 = null;
            C124755u4 c124755u4 = null;
            c36798HdS = null;
            try {
                try {
                    try {
                    } catch (Exception e) {
                        GamingLoginNativeToSComponent.A0B((Context) this.A08, e, "Fails to open edit Permission NT surface");
                        A00(this);
                        c23423B7s = null;
                    }
                } catch (Exception e2) {
                    GamingLoginNativeToSComponent.A0B((Context) this.A08, e2, "Fails to open edit Permission Bloks surface");
                    A00(this);
                    c23414B7j = null;
                }
                if (i3 != 0) {
                    c28294DTo = (C28294DTo) this.A01;
                    if (i3 == 1) {
                        C0AX.A01(objA08);
                        c23423B7s = (C23423B7s) objA08;
                        C38393IJq c38393IJqA05 = C38677IUs.A05((C41681s6) this.A07);
                        if (c23423B7s != null && (ht4A0J2 = C18N.A0J(c23423B7s, C23422B7r.class, -1552856244, -1215030549)) != null) {
                            TreeJNI treeJNIA0I = ht4A0J2.A0I();
                            C24750yX.A0C(treeJNIA0I);
                            c124755u4 = (C124755u4) treeJNIA0I;
                        }
                        c38393IJqA05.A2P(c124755u4);
                        c38393IJqA05.A01.A01 = c28294DTo;
                        c1gbA2N = c38393IJqA05.A2N();
                        C24750yX.A0C(c1gbA2N);
                        b4t = ((GamingLoginNativeToSComponent) this.A02).A06.A01;
                        lithoView = b4t.A07;
                        if (lithoView != null) {
                            str = "nativeToSEditPermissionNTViewContainer";
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    C0AX.A01(objA08);
                    c23414B7j = (C23414B7j) objA08;
                    if (c23414B7j != null && (ht4A0J = C18N.A0J(c23414B7j, C23413B7i.class, 1455985403, -53376787)) != null) {
                        c36798HdS = (C36798HdS) AbstractC165607oQ.A0H(ht4A0J, C36798HdS.class, -2001937414, 1015453512);
                    }
                    if (c36798HdS != null) {
                        C38381IJe c38381IJeA05 = C38654ITv.A05((C41681s6) this.A07);
                        c38381IJeA05.A2P(c36798HdS);
                        c38381IJeA05.A2Q("fb_gaming_login_native_tos_component");
                        c38381IJeA05.A00.A01 = c28294DTo;
                        c1gbA2N = c38381IJeA05.A2N();
                        C24750yX.A0C(c1gbA2N);
                        b4t = ((GamingLoginNativeToSComponent) this.A02).A06.A01;
                        LithoView lithoView2 = b4t.A06;
                        str = "nativeToSEditPermissionBloksViewContainer";
                        if (lithoView2 != null) {
                            lithoView2.A12(null);
                            lithoView = b4t.A06;
                            if (lithoView != null) {
                                lithoView.A11(c1gbA2N);
                                LithoView lithoView3 = b4t.A08;
                                if (lithoView3 == null) {
                                    str = "nativeToSLithoViewContainer";
                                } else {
                                    lithoView3.bringToFront();
                                }
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                } else {
                    C0AX.A01(objA08);
                    C272118f.A01(132785);
                    C27614Cyd c27614Cyd = (C27614Cyd) this.A0B;
                    C28007DIe c28007DIe = new C28007DIe((Context) this.A08, c27614Cyd, (C45907LmD) this.A04, (GamingLoginNativeToSComponent) this.A02, (C2JG) this.A05, (C2JG) this.A06);
                    C28005DIc c28005DIc = new C28005DIc(c27614Cyd, (C2JG) this.A03, (C2JG) this.A0C);
                    c28294DTo = new C28294DTo();
                    c28294DTo.A01 = c28007DIe;
                    c28294DTo.A00 = c28005DIc;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A0A;
                    if (!C18N.A1X(C1CO.A08(), 36311964216332439L) || NPR.A05()) {
                        GamingLoginNativeToSComponent gamingLoginNativeToSComponent = (GamingLoginNativeToSComponent) this.A02;
                        C45907LmD c45907LmD = (C45907LmD) this.A04;
                        MJ1 mj1 = (MJ1) this.A09;
                        this.A01 = c28294DTo;
                        this.A00 = 1;
                        objA08 = GamingLoginNativeToSComponent.A08(mj1, fbUserSession2, c27614Cyd, c45907LmD, gamingLoginNativeToSComponent, this);
                        if (objA08 == c0ay) {
                            return c0ay;
                        }
                        c23423B7s = (C23423B7s) objA08;
                        C38393IJq c38393IJqA052 = C38677IUs.A05((C41681s6) this.A07);
                        if (c23423B7s != null) {
                            TreeJNI treeJNIA0I2 = ht4A0J2.A0I();
                            C24750yX.A0C(treeJNIA0I2);
                            c124755u4 = (C124755u4) treeJNIA0I2;
                        }
                        c38393IJqA052.A2P(c124755u4);
                        c38393IJqA052.A01.A01 = c28294DTo;
                        c1gbA2N = c38393IJqA052.A2N();
                        C24750yX.A0C(c1gbA2N);
                        b4t = ((GamingLoginNativeToSComponent) this.A02).A06.A01;
                        lithoView = b4t.A07;
                        if (lithoView != null) {
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    GamingLoginNativeToSComponent gamingLoginNativeToSComponent2 = (GamingLoginNativeToSComponent) this.A02;
                    C45907LmD c45907LmD2 = (C45907LmD) this.A04;
                    MJ1 mj12 = (MJ1) this.A09;
                    this.A01 = c28294DTo;
                    this.A00 = 2;
                    objA08 = GamingLoginNativeToSComponent.A07(mj12, fbUserSession2, c27614Cyd, c45907LmD2, gamingLoginNativeToSComponent2, this);
                    if (objA08 == c0ay) {
                        return c0ay;
                    }
                    c23414B7j = (C23414B7j) objA08;
                    if (c23414B7j != null) {
                        c36798HdS = (C36798HdS) AbstractC165607oQ.A0H(ht4A0J, C36798HdS.class, -2001937414, 1015453512);
                    }
                    if (c36798HdS != null) {
                    }
                }
            } finally {
                A00(this);
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29045Dm7(Context context, C0X0 c0x0, FbUserSession fbUserSession, C273418w c273418w, ThreadKey threadKey, List list, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.A08 = fbUserSession;
        this.A0B = threadKey;
        this.A0C = list;
        this.A07 = context;
        this.A09 = c0x0;
        this.A0A = c273418w;
    }
}
