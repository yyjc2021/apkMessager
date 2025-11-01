package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.mentions.xma.data.repository.ReshareStoryDetailsRepositoryImpl;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.KdU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43327KdU extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2517$t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43327KdU(InterfaceC09350Kg interfaceC09350Kg, Function0 function0) {
        super(2, interfaceC09350Kg);
        this.f2517$t = 4;
        this.A05 = function0;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C43327KdU c43327KdU;
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        int i2;
        switch (this.f2517$t) {
            case 0:
                ReshareStoryDetailsRepositoryImpl reshareStoryDetailsRepositoryImpl = (ReshareStoryDetailsRepositoryImpl) this.A04;
                c43327KdU = new C43327KdU((Context) this.A05, (FbUserSession) this.A02, reshareStoryDetailsRepositoryImpl, interfaceC09350Kg);
                c43327KdU.A03 = obj;
                return c43327KdU;
            case 1:
                obj2 = null;
                obj3 = this.A02;
                i = this.A00;
                obj4 = this.A05;
                i2 = 1;
                c43327KdU = new C43327KdU(obj2, obj3, obj4, interfaceC09350Kg, i, i2);
                c43327KdU.A03 = obj;
                return c43327KdU;
            case 2:
                obj4 = this.A05;
                obj3 = this.A02;
                obj2 = this.A04;
                i = this.A00;
                i2 = 2;
                c43327KdU = new C43327KdU(obj2, obj3, obj4, interfaceC09350Kg, i, i2);
                c43327KdU.A03 = obj;
                return c43327KdU;
            case 3:
                obj4 = this.A05;
                obj3 = this.A02;
                obj2 = this.A04;
                i = this.A00;
                i2 = 3;
                c43327KdU = new C43327KdU(obj2, obj3, obj4, interfaceC09350Kg, i, i2);
                c43327KdU.A03 = obj;
                return c43327KdU;
            default:
                C43327KdU c43327KdU2 = new C43327KdU(interfaceC09350Kg, (Function0) this.A05);
                c43327KdU2.A02 = obj;
                return c43327KdU2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43327KdU) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e9  */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean, int] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        HT4 ht4;
        Object objA0V;
        HT4 ht42;
        HT4 ht4A0Q;
        HT4 ht4A0J;
        int i;
        boolean zA1N;
        String strValueOf;
        C5VO c5vo;
        String strValueOf2;
        String strValueOf3;
        int i2;
        C0AY c0ay;
        C4BV c4bvA01;
        Object obj2;
        InterfaceC17500kW interfaceC17500kW;
        C43258Kbm c43258Kbm;
        int i3;
        C4BV c4bvA012;
        InterfaceC89424Fb interfaceC89424Fb;
        C0CN c0cn;
        C0BN c0bn;
        int i4;
        switch (this.f2517$t) {
            case 0:
                C0AY c0ay2 = C0AY.A02;
                int i5 = this.A01;
                if (i5 == 0) {
                    C0AX.A01(obj);
                    HT4 ht43 = (HT4) ((HT4) this.A03).A0T(I5R.class, -427083074);
                    if (ht43 != null) {
                        ht4 = (HT4) ht43.A0W(I5Q.class, 17745340, 80218325, -1032056531);
                        if (ht4 != null && (ht4A0J = C18N.A0J(ht4, I5P.class, -2034953805, -838503331)) != null) {
                            ImmutableList immutableListA0e = ht4A0J.A0e(EnumC39973Ixu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 417210788);
                            C24750yX.A0C(immutableListA0e);
                            objA0V = AbstractC12100Xa.A0V(immutableListA0e);
                        }
                        ?? A1W = C18O.A1W(objA0V, EnumC39973Ixu.MENTION);
                        if (ht4 != null) {
                            HT4 ht44 = (HT4) AbstractC36438HSt.A0r(ht4, I5O.class, -738997328, -1582388745);
                            HT4 ht4A0J2 = ht44 != null ? C18N.A0J(ht44, I5N.class, 103772132, -1638274222) : null;
                            ht42 = (HT4) AbstractC36438HSt.A0r(ht4, I5L.class, -1422944994, 508876602);
                            if (ht42 != null) {
                                if ((ht44 != null ? ht44.A0h(Ph4.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1939875509) : null) != Ph4.PHOTO || ht4A0J2 == null || (ht4A0Q = ECF.A0Q(ht4A0J2, I5M.class, -1033870402)) == null || ht4A0Q.A0n() == null) {
                                    if ((ht44 != null ? ht44.A0h(Ph4.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1939875509) : null) != Ph4.VIDEO || ht4A0J2 == null || ht4A0J2.A0t(752641086) == null) {
                                        C18960nH.A0E("ReshareStoryDetailsRepository", "Unsupported media type or media is null");
                                        return null;
                                    }
                                    ReshareStoryDetailsRepositoryImpl reshareStoryDetailsRepositoryImpl = (ReshareStoryDetailsRepositoryImpl) this.A04;
                                    FbUserSession fbUserSession = (FbUserSession) this.A02;
                                    String strA13 = AbstractC36437HSs.A13(ht4A0J2, 752641086);
                                    Context context = (Context) this.A05;
                                    this.A03 = ht42;
                                    this.A00 = A1W;
                                    this.A01 = 2;
                                    obj = ReshareStoryDetailsRepositoryImpl.A00(context, fbUserSession, reshareStoryDetailsRepositoryImpl, strA13, this);
                                    i2 = A1W;
                                    if (obj == c0ay2) {
                                        return c0ay2;
                                    }
                                    zA1N = AnonymousClass001.A1N(i2);
                                    strValueOf = String.valueOf(obj);
                                    c5vo = C5VO.A0I;
                                    strValueOf2 = String.valueOf(ht42.A0m());
                                    strValueOf3 = String.valueOf(ht42.A0l());
                                } else {
                                    ReshareStoryDetailsRepositoryImpl reshareStoryDetailsRepositoryImpl2 = (ReshareStoryDetailsRepositoryImpl) this.A04;
                                    FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                                    HT4 ht4A0Q2 = ECF.A0Q(ht4A0J2, I5M.class, -1033870402);
                                    String strValueOf4 = String.valueOf(ht4A0Q2 != null ? ht4A0Q2.A0n() : null);
                                    Context context2 = (Context) this.A05;
                                    this.A03 = ht42;
                                    this.A00 = A1W;
                                    this.A01 = 1;
                                    obj = ReshareStoryDetailsRepositoryImpl.A00(context2, fbUserSession2, reshareStoryDetailsRepositoryImpl2, strValueOf4, this);
                                    i = A1W;
                                    if (obj == c0ay2) {
                                        return c0ay2;
                                    }
                                    zA1N = AnonymousClass001.A1N(i);
                                    strValueOf = String.valueOf(obj);
                                    c5vo = C5VO.A0G;
                                    strValueOf2 = String.valueOf(ht42.A0m());
                                    strValueOf3 = String.valueOf(ht42.A0l());
                                }
                            }
                        }
                        return null;
                    }
                    ht4 = null;
                    objA0V = null;
                    ?? A1W2 = C18O.A1W(objA0V, EnumC39973Ixu.MENTION);
                    if (ht4 != null) {
                    }
                    return null;
                }
                if (i5 == 1) {
                    int i6 = this.A00;
                    ht42 = (HT4) this.A03;
                    C0AX.A01(obj);
                    i = i6;
                    zA1N = AnonymousClass001.A1N(i);
                    strValueOf = String.valueOf(obj);
                    c5vo = C5VO.A0G;
                    strValueOf2 = String.valueOf(ht42.A0m());
                    strValueOf3 = String.valueOf(ht42.A0l());
                } else {
                    if (i5 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    int i7 = this.A00;
                    ht42 = (HT4) this.A03;
                    C0AX.A01(obj);
                    i2 = i7;
                    zA1N = AnonymousClass001.A1N(i2);
                    strValueOf = String.valueOf(obj);
                    c5vo = C5VO.A0I;
                    strValueOf2 = String.valueOf(ht42.A0m());
                    strValueOf3 = String.valueOf(ht42.A0l());
                }
                AbstractC22361AkM.A0y(2, strValueOf, strValueOf2, strValueOf3);
                BQ8 bq8 = new BQ8();
                bq8.A04 = zA1N;
                bq8.A03 = strValueOf;
                bq8.A00 = c5vo;
                bq8.A01 = strValueOf2;
                bq8.A02 = strValueOf3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bq8;
            case 1:
                int i8 = this.A01;
                if (i8 == 0) {
                    C0AX.A01(obj);
                    AbstractC39001IeZ.A01();
                    throw null;
                }
                if (i8 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                AbstractC39001IeZ.A02();
                throw null;
            case 2:
                c0ay = C0AY.A02;
                int i9 = this.A01;
                if (i9 == 0) {
                    C0AX.A01(obj);
                    C4D0 c4d0 = (C4D0) this.A03;
                    C43331KdY c43331KdY = new C43331KdY(this.A04, this.A02, null, 13);
                    C0AR c0ar = C0AR.A00;
                    Integer num = C0RG.A00;
                    C122715q4 c122715q4A01 = AbstractC42681u7.A01(num, c0ar, c43331KdY, c4d0);
                    c4bvA012 = AbstractC42681u7.A01(num, c0ar, new C43332KdZ(this.A04, this.A02, null, this.A00, 5), c4d0);
                    this.A03 = c4bvA012;
                    this.A01 = 1;
                    obj = c122715q4A01.AAi(this);
                    if (obj == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i9 != 1) {
                        if (i9 == 2) {
                            obj2 = this.A03;
                            C0AX.A01(obj);
                            interfaceC17500kW = (InterfaceC17500kW) obj;
                            Object obj3 = this.A02;
                            C43246KbY c43246KbY = new C43246KbY(this.A05, 3);
                            this.A03 = null;
                            this.A01 = 3;
                            c43258Kbm = new C43258Kbm(c43246KbY, obj3, 7);
                            i3 = 6;
                            if (interfaceC17500kW.collect(new C43258Kbm(c43258Kbm, obj2, i3), this) == c0ay) {
                                return c0ay;
                            }
                            return C0Es.A00;
                        }
                        C0AX.A01(obj);
                        return C0Es.A00;
                    }
                    c4bvA012 = (C4BV) this.A03;
                    C0AX.A01(obj);
                }
                this.A03 = obj;
                this.A01 = 2;
                Object objAAi = c4bvA012.AAi(this);
                if (objAAi != c0ay) {
                    obj2 = obj;
                    obj = objAAi;
                    interfaceC17500kW = (InterfaceC17500kW) obj;
                    Object obj32 = this.A02;
                    C43246KbY c43246KbY2 = new C43246KbY(this.A05, 3);
                    this.A03 = null;
                    this.A01 = 3;
                    c43258Kbm = new C43258Kbm(c43246KbY2, obj32, 7);
                    i3 = 6;
                    if (interfaceC17500kW.collect(new C43258Kbm(c43258Kbm, obj2, i3), this) == c0ay) {
                    }
                    return C0Es.A00;
                }
                return c0ay;
            case 3:
                c0ay = C0AY.A02;
                int i10 = this.A01;
                if (i10 == 0) {
                    C0AX.A01(obj);
                    C4D0 c4d02 = (C4D0) this.A03;
                    C43331KdY c43331KdY2 = new C43331KdY(this.A04, this.A02, null, 14);
                    C0AR c0ar2 = C0AR.A00;
                    Integer num2 = C0RG.A00;
                    C122715q4 c122715q4A012 = AbstractC42681u7.A01(num2, c0ar2, c43331KdY2, c4d02);
                    c4bvA01 = AbstractC42681u7.A01(num2, c0ar2, new C43332KdZ(this.A04, this.A02, null, this.A00, 8), c4d02);
                    this.A03 = c4bvA01;
                    this.A01 = 1;
                    obj = c122715q4A012.AAi(this);
                    if (obj == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            obj2 = this.A03;
                            C0AX.A01(obj);
                            interfaceC17500kW = (InterfaceC17500kW) obj;
                            Object obj4 = this.A02;
                            C43246KbY c43246KbY3 = new C43246KbY(this.A05, 4);
                            this.A03 = null;
                            this.A01 = 3;
                            c43258Kbm = new C43258Kbm(c43246KbY3, obj4, 9);
                            i3 = 8;
                            if (interfaceC17500kW.collect(new C43258Kbm(c43258Kbm, obj2, i3), this) == c0ay) {
                            }
                            return C0Es.A00;
                        }
                        C0AX.A01(obj);
                        return C0Es.A00;
                    }
                    c4bvA01 = (C4BV) this.A03;
                    C0AX.A01(obj);
                }
                this.A03 = obj;
                this.A01 = 2;
                Object objAAi2 = c4bvA01.AAi(this);
                if (objAAi2 != c0ay) {
                    obj2 = obj;
                    obj = objAAi2;
                    interfaceC17500kW = (InterfaceC17500kW) obj;
                    Object obj42 = this.A02;
                    C43246KbY c43246KbY32 = new C43246KbY(this.A05, 4);
                    this.A03 = null;
                    this.A01 = 3;
                    c43258Kbm = new C43258Kbm(c43246KbY32, obj42, 9);
                    i3 = 8;
                    if (interfaceC17500kW.collect(new C43258Kbm(c43258Kbm, obj2, i3), this) == c0ay) {
                    }
                    return C0Es.A00;
                }
                return c0ay;
            default:
                c0ay = C0AY.A02;
                int i11 = this.A01;
                if (i11 == 0) {
                    C0AX.A01(obj);
                    interfaceC89424Fb = (InterfaceC89424Fb) this.A02;
                    c0cn = new C0CN();
                    c0bn = new C0BN();
                    i4 = 60;
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    i4 = this.A00;
                    c0bn = (C0BN) this.A04;
                    c0cn = (C0CN) this.A03;
                    interfaceC89424Fb = (InterfaceC89424Fb) this.A02;
                    C0AX.A01(obj);
                }
                while (!c0bn.element && c0cn.element < i4) {
                    InterfaceC17500kW interfaceC17500kW2 = (InterfaceC17500kW) AbstractC22353AkE.A0t(this.A05);
                    C29049DmB c29049DmB = new C29049DmB(c0bn, c0cn, interfaceC89424Fb, (InterfaceC09350Kg) null, 40);
                    this.A02 = interfaceC89424Fb;
                    this.A03 = c0cn;
                    this.A04 = c0bn;
                    this.A00 = i4;
                    this.A01 = 1;
                    if (C0B1.A00(this, c29049DmB, interfaceC17500kW2) == c0ay) {
                        return c0ay;
                    }
                }
                interfaceC89424Fb.AGG(null);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43327KdU(Context context, FbUserSession fbUserSession, ReshareStoryDetailsRepositoryImpl reshareStoryDetailsRepositoryImpl, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2517$t = 0;
        this.A04 = reshareStoryDetailsRepositoryImpl;
        this.A02 = fbUserSession;
        this.A05 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43327KdU(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f2517$t = i2;
        this.A04 = obj;
        this.A02 = obj2;
        this.A00 = i;
        this.A05 = obj3;
    }
}
