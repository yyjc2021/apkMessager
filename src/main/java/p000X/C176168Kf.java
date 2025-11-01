package p000X;

import android.content.Context;
import android.graphics.Rect;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.view.gen.MessengerCallingModel;
import com.google.common.base.Optional;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.8Kf */
/* loaded from: classes5.dex */
public final class C176168Kf extends AbstractC191338zW {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C4BO A0H;
    public final InterfaceC22214Ahr A0I;
    public final InterfaceC21961AdK A0J;
    public final AbstractC190188xX A0K;
    public final InterfaceC21964AdN A0L;
    public final AbstractC200799fs A0M;
    public final AbstractC89654Ge A0N;
    public final AbstractC201249gl A0O;
    public final AbstractC190198xY A0P;
    public final InterfaceC22110Afs A0Q;
    public final InterfaceC22017AeF A0R;
    public final AbstractC191298zS A0S;
    public final C4H8 A0T;
    public final C0K4 A0U;
    public final C273418w A0V;
    public final C273418w A0W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C176168Kf(Context context, FbUserSession fbUserSession, String str) {
        super(str);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(context, 3);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A0V = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A0W = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 67464);
        this.A0F = AbstractC29061Hl.A00(context, fbUserSession, 68146);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 66075);
        this.A09 = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        this.A0C = AbstractC29061Hl.A00(context, fbUserSession, 65714);
        this.A0D = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        this.A0E = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        this.A0G = AbstractC29061Hl.A00(context, fbUserSession, 66479);
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 68180);
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66478);
        this.A05 = C273318u.A01(context, 66427);
        this.A0U = AnonymousClass016.A00(C0RG.A0C, new C186548qD(this, 15));
        this.A08 = C273318u.A01(context, 68145);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A0K = new C1916691h(this, 4);
        this.A0I = new C1916791i(this, 5);
        this.A0O = new C1916491f(this, 1);
        this.A0L = new InterfaceC21964AdN() { // from class: X.936
            @Override // p000X.InterfaceC21964AdN
            public void Bsc() {
                C176168Kf.A03(this.A00);
            }
        };
        this.A0M = new C1916591g(this, 1);
        this.A0P = new C1916391e(this, 1);
        this.A0T = new C187788sY(this, 4);
        this.A0H = new C188478uY(this, 6);
        this.A0S = new C191408zd(this, 4);
        this.A0N = new C191448zo(this, 2);
        this.A0Q = new C91G(this, 1);
        this.A0J = new InterfaceC21961AdK() { // from class: X.935
            @Override // p000X.InterfaceC21961AdK
            public final void CD7() {
                C176168Kf.A03(this.A00);
            }
        };
        this.A0R = new C191288zR(this, 1);
    }

    public static final C8GR A00(C176168Kf c176168Kf) {
        return (C8GR) c176168Kf.A0W.A00.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0231  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C189698wd A01(C176168Kf c176168Kf, Boolean bool, Integer num) {
        int iIntValue;
        boolean zBooleanValue;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        float f = A00(c176168Kf).A00;
        float fMax = f != 0.0f ? Math.max(0.0f, f) : 0.0f;
        float fAbs = 1.0f - Math.abs((fMax < 0.0f ? 0.0f : 1.5f) * fMax);
        if (fAbs < 0.0f) {
            fAbs = 0.0f;
        }
        float fAbs2 = 1.0f - Math.abs(fMax * (fMax < 0.0f ? 0.0f : 1.5f));
        if (fAbs2 < 0.0f) {
            fAbs2 = 0.0f;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            C189698wd c189698wd = (C189698wd) Optional.fromNullable(((C8r3) c176168Kf).A01).orNull();
            iIntValue = c189698wd != null ? c189698wd.A02 : 0;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            C189698wd c189698wd2 = (C189698wd) Optional.fromNullable(((C8r3) c176168Kf).A01).orNull();
            zBooleanValue = c189698wd2 != null ? c189698wd2.A0C : false;
        }
        boolean zA05 = c176168Kf.A05();
        C8GR c8grA00 = A00(c176168Kf);
        if (c8grA00.A0D != zA05) {
            c8grA00.A0D = zA05;
            Iterator it = c8grA00.A0d.iterator();
            while (it.hasNext()) {
                it.next();
            }
            C8GR.A02(c8grA00);
        }
        if (c176168Kf.A04()) {
            C0M4 c0m4 = c176168Kf.A02.A00;
            AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c0m4.get()).A01();
            InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
            if ((!c176168Kf.A04() || callModel == null || ((i2 = callModel.inCallState) != 1 && i2 != 2 && i2 != 4 && (((((C189598wT) C273418w.A0D(c176168Kf.A04)).A03() && AbstractC165617oR.A0V(c176168Kf.A0D).BVK()) || AbstractC165617oR.A0O(c176168Kf.A0F).A02 || (c176168Kf.A05() && C8R2.A00(C8QN.A01(AbstractC165627oS.A0s(c0m4))) > 2)) && A02(c176168Kf).A0B))) && !((AbstractC191428zf) c176168Kf.A07.A00.get()).A00) {
                i = 2;
            } else if (c176168Kf.A04()) {
                i = 0;
                if (((AbstractC191428zf) C273418w.A0D(c176168Kf.A07)).A00) {
                    i = 3;
                }
            } else {
                i = 1;
            }
        }
        InterfaceC22286Aj6 interfaceC22286Aj6 = A00(c176168Kf).A08;
        Rect rect = A02(c176168Kf).A06;
        C0M4 c0m42 = c176168Kf.A0A.A00;
        if (!((C189808wr) c0m42.get()).A01 || A00(c176168Kf).A03 == 4 || A00(c176168Kf).A02 != 1 || fAbs <= 0.0f) {
            z = false;
        } else {
            z = true;
            if (AbstractC165637oT.A0a(c176168Kf.A09).A0H) {
            }
        }
        if (((C189808wr) c0m42.get()).A01 && A00(c176168Kf).A03 == 0 && A00(c176168Kf).A02 == 1) {
            z2 = true;
            if (!AbstractC165637oT.A0a(c176168Kf.A09).A0H) {
            }
        } else {
            z2 = false;
        }
        c176168Kf.A08.A00.get();
        if (!C189648wY.A00(c176168Kf.A01) || ((C4FH) C273418w.A0D(c176168Kf.A0C)).AdJ(C1q6.PENDING_APPROVAL).isEmpty() || A00(c176168Kf).A03 == 0 || A00(c176168Kf).A03 == 4) {
            z3 = false;
        } else {
            z3 = true;
            if (A00(c176168Kf).A02 != 1) {
            }
        }
        boolean z4 = ((C40531pn) ((C49W) c176168Kf.A0D.A00.get())).A0N;
        boolean zA00 = ((C189658wZ) c176168Kf.A0U.getValue()).A00();
        C0M4 c0m43 = c176168Kf.A02.A00;
        AbstractC186988qx abstractC186988qxA012 = ((C40561pr) c0m43.get()).A01();
        InterfaceC881448s interfaceC881448s2 = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s2);
        CallModel callModel2 = (CallModel) abstractC186988qxA012.A05(interfaceC881448s2);
        boolean z5 = false;
        if (callModel2 != null && callModel2.callStartedWithCamera == 1) {
            z5 = true;
        }
        AbstractC186988qx abstractC186988qxA013 = ((C40561pr) c0m43.get()).A01();
        InterfaceC881448s interfaceC881448s3 = MessengerCallingModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s3);
        MessengerCallingModel messengerCallingModel = (MessengerCallingModel) abstractC186988qxA013.A05(interfaceC881448s3);
        boolean z6 = messengerCallingModel != null ? messengerCallingModel.isInVideoCall : false;
        C8BY c8by = (C8BY) c176168Kf.A03.A00.get();
        InterfaceC186898qn interfaceC186898qnA0Y = c8by.A06;
        if (interfaceC186898qnA0Y == null) {
            interfaceC186898qnA0Y = c8by.A0Y();
        }
        return new C189698wd(rect, interfaceC22286Aj6, fAbs, fAbs2, i, iIntValue, zA05, z, z2, z3, zBooleanValue, z4, zA00, z5, z6, interfaceC186898qnA0Y.AhZ() == C8C9.A05);
    }

    public static final C8J7 A02(C176168Kf c176168Kf) {
        return (C8J7) c176168Kf.A0V.A00.get();
    }

    @NeverInline
    public static final void A03(C176168Kf c176168Kf) {
        c176168Kf.A0a(A01(c176168Kf, null, null));
    }

    private final boolean A04() {
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) this.A02.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        if (callModel == null) {
            return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342158121638503888L);
        }
        int i = callModel.inCallState;
        if (i == 2 || i == 0) {
            return false;
        }
        A02(this);
        C0M4 c0m4 = this.A0D.A00;
        return (((C49W) c0m4.get()).BZS() || ((C40531pn) ((C49W) c0m4.get())).A0O || ((C8JB) this.A06.A00.get()).A02 != C8JC.A08 || A02(this).A07 == C0RG.A0C || ((C40601pw) this.A0B.A00.get()).A05()) ? false : true;
    }

    private final boolean A05() {
        return ((C40531pn) ((C49W) this.A0D.A00.get())).A0V && !((C189598wT) this.A04.A00.get()).A03();
    }

    public void A0d(float f) {
        C8GR c8grA00 = A00(this);
        if (A00(this).AXR() == 35) {
            f = 1.0f;
        }
        if (f != c8grA00.A00) {
            c8grA00.A00 = f;
            for (InterfaceC22214Ahr interfaceC22214Ahr : c8grA00.A0d) {
                if (interfaceC22214Ahr instanceof C1916791i) {
                    C1916791i c1916791i = (C1916791i) interfaceC22214Ahr;
                    switch (c1916791i.f625$t) {
                        case 1:
                            C176048Jr.A02((C176048Jr) c1916791i.A00);
                            break;
                        case 5:
                            A03((C176168Kf) c1916791i.A00);
                            break;
                        case 11:
                            C8HQ.A02(c1916791i.A00);
                            break;
                        case 13:
                            c1916791i.A00();
                            break;
                        case 18:
                            C176138Kc.A06((C176138Kc) c1916791i.A00);
                            break;
                    }
                } else if (interfaceC22214Ahr instanceof C9RC) {
                    C9RC c9rc = (C9RC) interfaceC22214Ahr;
                    if (c9rc.f689$t == 0) {
                        C38816IaV.A00((C38816IaV) c9rc.A00);
                    }
                }
            }
            C8GR.A02(c8grA00);
        }
    }

    public void A0e(int i) {
        C8GR c8grA00 = A00(this);
        if (c8grA00.A01 != i) {
            c8grA00.A01 = i;
            for (InterfaceC22214Ahr interfaceC22214Ahr : c8grA00.A0d) {
                if (interfaceC22214Ahr instanceof C1916791i) {
                    C1916791i c1916791i = (C1916791i) interfaceC22214Ahr;
                    if (12 - c1916791i.f625$t == 0) {
                        C176198Kj c176198Kj = (C176198Kj) c1916791i.A00;
                        Optional optionalFromNullable = Optional.fromNullable(((C8r3) c176198Kj).A01);
                        C0M4 c0m4 = c176198Kj.A09.A00;
                        c0m4.get();
                        if (optionalFromNullable.isPresent()) {
                            C190738yU c190738yU = (C190738yU) optionalFromNullable.get();
                            C2N6.A06(c190738yU);
                            C194939Hi c194939Hi = c190738yU.A00;
                            c0m4.get();
                            c176198Kj.A0a(new C190738yU(c194939Hi, true));
                        }
                    }
                }
            }
            C8GR.A02(c8grA00);
        }
    }

    public void A0f(int i, String str, int i2) {
        String str2;
        if (A00(this).A03 != i) {
            if ("none".equals(str)) {
                str = null;
                str2 = null;
            } else if (i2 != 0) {
                str2 = null;
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 3) {
                        str2 = "immediate_controls";
                    } else if (i2 == 4) {
                        str2 = "extensions";
                    }
                }
            } else {
                str2 = "hidden";
            }
            if (i == 0) {
                C191188zH.A02(AbstractC165627oS.A0l(this.A0E), "DRAWER_HIDE", str, str2, AnonymousClass001.A0w());
            } else if (i == 3) {
                C191188zH.A02((C191188zH) ((InterfaceC22288Aj8) this.A0E.A00.get()), "DRAWER_SHOW_IMMEDIATE_CONTROLS", str, str2, new HashMap());
            } else if (i == 4) {
                C191188zH.A02(AbstractC165627oS.A0l(this.A0E), "DRAWER_SHOW_EXTENSIONS", str, str2, AnonymousClass001.A0w());
            }
            A00(this).A05(i);
            if (i == 0) {
                if (str != null && A02(this).A07 == C0RG.A00 && AbstractC165627oS.A0h(this.A06).A02 == C8JC.A08) {
                    A02(this).A0A(C0RG.A01);
                }
            } else if ((i == 3 || i == 4) && str != null && A02(this).A07 == C0RG.A01) {
                A02(this).A0A(C0RG.A00);
            }
            A0a(A01(this, null, Integer.valueOf(i)));
        }
    }

    public void A0g(InterfaceC22286Aj6 interfaceC22286Aj6, String str) {
        if (interfaceC22286Aj6.equals(A00(this).A08)) {
            A00(this).Crs(str);
        }
    }
}
