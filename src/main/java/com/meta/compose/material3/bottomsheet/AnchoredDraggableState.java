package com.meta.compose.material3.bottomsheet;

import androidx.compose.runtime.MutableState;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC066207a;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC42831uN;
import p000X.AnonymousClass001;
import p000X.C08Q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C36912HfM;
import p000X.C40753JQy;
import p000X.C43307Kcp;
import p000X.C43309Kct;
import p000X.C43337Kde;
import p000X.EnumC39729Ity;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60045U5f;
import p000X.JBB;
import p000X.JP3;
import p000X.L0E;
import p000X.U7V;

/* loaded from: classes8.dex */
public final class AnchoredDraggableState {
    public InterfaceC60045U5f A00;
    public L0E A01;
    public L0E A02;
    public MutableState A03;
    public MutableState A04;
    public MutableState A05;
    public U7V A06;
    public U7V A07;
    public U7V A08;
    public JP3 A09;
    public C40753JQy A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function1 A0D;
    public Function1 A0E;

    public static float A00(AnchoredDraggableState anchoredDraggableState, Object obj) {
        return Math.abs(anchoredDraggableState.A02.Ap9() - ((JBB) anchoredDraggableState.A03.getValue()).A01(obj));
    }

    @NeverInline
    public static JBB A01(AnchoredDraggableState anchoredDraggableState) {
        return (JBB) anchoredDraggableState.A03.getValue();
    }

    public static Object A02(AnchoredDraggableState anchoredDraggableState) {
        return ((JBB) anchoredDraggableState.A03.getValue()).A02(anchoredDraggableState.A02.Ap9());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(AnchoredDraggableState anchoredDraggableState, Object obj, float f, float f2) {
        boolean z;
        Object objA03;
        float fA01;
        JBB jbbA01 = A01(anchoredDraggableState);
        float fA012 = jbbA01.A01(obj);
        float fA00 = C18N.A00(anchoredDraggableState.A0C.invoke());
        if (fA012 != f && !Float.isNaN(fA012)) {
            if (fA012 < f) {
                z = true;
                if (f2 < fA00) {
                    objA03 = jbbA01.A03(f, true);
                    C24750yX.A0F(objA03);
                    fA01 = Math.abs(fA012 + Math.abs(C18N.A00(anchoredDraggableState.A0E.invoke(Float.valueOf(AbstractC165607oQ.A01(jbbA01.A01(objA03), fA012))))));
                    if (f < fA01) {
                        return objA03;
                    }
                }
                Object objA032 = jbbA01.A03(f, z);
                C24750yX.A0F(objA032);
                return objA032;
            }
            z = false;
            if (f2 > (-fA00)) {
                objA03 = jbbA01.A03(f, false);
                C24750yX.A0F(objA03);
                fA01 = AbstractC165607oQ.A01(fA012, Math.abs(C18N.A00(anchoredDraggableState.A0E.invoke(Float.valueOf(AbstractC165607oQ.A01(fA012, jbbA01.A01(objA03)))))));
                if (f >= 0.0f) {
                    return f > fA01 ? obj : objA03;
                }
                f = Math.abs(f);
                if (f < fA01) {
                }
            }
            Object objA0322 = jbbA01.A03(f, z);
            C24750yX.A0F(objA0322);
            return objA0322;
        }
        return obj;
    }

    @NeverInline
    public final float A04() {
        if (Float.isNaN(this.A02.Ap9())) {
            throw AnonymousClass001.A0P("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return this.A02.Ap9();
    }

    public final float A05(float f) {
        float fA00 = L0E.A00(this) + f;
        float fA002 = A01(this).A00();
        Float fA0L = AbstractC12100Xa.A0L(A01(this).A00.values());
        return AbstractC066207a.A01(fA00, fA002, fA0L != null ? fA0L.floatValue() : Float.NaN);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(EnumC39729Ity enumC39729Ity, Object obj, InterfaceC09350Kg interfaceC09350Kg, C08Q c08q) {
        C43307Kcp c43307Kcp;
        AnchoredDraggableState anchoredDraggableState;
        MutableState mutableState;
        Object objA02;
        Object objA022 = obj;
        if (C43307Kcp.A01(25, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 25);
            }
        }
        Object obj2 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(obj2);
            if (A01(this).A00.containsKey(objA022)) {
                try {
                    C40753JQy c40753JQy = this.A0A;
                    C43309Kct c43309Kct = new C43309Kct(objA022, c08q, this, null, 3);
                    c43307Kcp.A01 = this;
                    c43307Kcp.A00 = 1;
                    if (AbstractC42831uN.A00(c43307Kcp, new C43337Kde(enumC39729Ity, c40753JQy, c43309Kct, null, 7)) == c0ay) {
                        return c0ay;
                    }
                    anchoredDraggableState = this;
                    anchoredDraggableState.A05.D60(null);
                    objA022 = A02(anchoredDraggableState);
                    if (objA022 != null) {
                        mutableState = anchoredDraggableState.A04;
                        mutableState.D60(objA022);
                    }
                } catch (Throwable th) {
                    th = th;
                    anchoredDraggableState = this;
                    anchoredDraggableState.A05.D60(null);
                    objA02 = A02(anchoredDraggableState);
                    if (objA02 != null) {
                        anchoredDraggableState.A04.D60(objA02);
                    }
                    throw th;
                }
            } else {
                mutableState = this.A04;
                mutableState.D60(objA022);
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            anchoredDraggableState = (AnchoredDraggableState) c43307Kcp.A01;
            try {
                C0AX.A01(obj2);
                anchoredDraggableState.A05.D60(null);
                objA022 = A02(anchoredDraggableState);
                if (objA022 != null && A00(anchoredDraggableState, objA022) <= 0.5f && AbstractC165627oS.A1Z(objA022, anchoredDraggableState.A0D)) {
                    mutableState = anchoredDraggableState.A04;
                    mutableState.D60(objA022);
                }
            } catch (Throwable th2) {
                th = th2;
                anchoredDraggableState.A05.D60(null);
                objA02 = A02(anchoredDraggableState);
                if (objA02 != null && A00(anchoredDraggableState, objA02) <= 0.5f && AbstractC165627oS.A1Z(objA02, anchoredDraggableState.A0D)) {
                    anchoredDraggableState.A04.D60(objA02);
                }
                throw th;
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A07(EnumC39729Ity enumC39729Ity, InterfaceC09350Kg interfaceC09350Kg, Function3 function3) throws Throwable {
        C43307Kcp c43307Kcp;
        AnchoredDraggableState anchoredDraggableState;
        Object objA02;
        Object objA022;
        if (C43307Kcp.A01(24, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 24);
            }
        }
        Object obj = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            anchoredDraggableState = (AnchoredDraggableState) c43307Kcp.A01;
            try {
                C0AX.A01(obj);
                objA022 = A02(anchoredDraggableState);
                if (objA022 != null && A00(anchoredDraggableState, objA022) <= 0.5f && AbstractC165627oS.A1Z(objA022, anchoredDraggableState.A0D)) {
                    anchoredDraggableState.A04.D60(objA022);
                }
                return C0Es.A00;
            } catch (Throwable th) {
                th = th;
                objA02 = A02(anchoredDraggableState);
                if (objA02 != null && A00(anchoredDraggableState, objA02) <= 0.5f && AbstractC165627oS.A1Z(objA02, anchoredDraggableState.A0D)) {
                    anchoredDraggableState.A04.D60(objA02);
                }
                throw th;
            }
        }
        C0AX.A01(obj);
        try {
            C40753JQy c40753JQy = this.A0A;
            C36912HfM c36912HfM = new C36912HfM(this, function3, null, 4);
            c43307Kcp.A01 = this;
            c43307Kcp.A00 = 1;
            if (AbstractC42831uN.A00(c43307Kcp, new C43337Kde(enumC39729Ity, c40753JQy, c36912HfM, null, 7)) == c0ay) {
                return c0ay;
            }
            anchoredDraggableState = this;
            objA022 = A02(anchoredDraggableState);
            if (objA022 != null) {
                anchoredDraggableState.A04.D60(objA022);
            }
            return C0Es.A00;
        } catch (Throwable th2) {
            th = th2;
            anchoredDraggableState = this;
            objA02 = A02(anchoredDraggableState);
            if (objA02 != null) {
                anchoredDraggableState.A04.D60(objA02);
            }
            throw th;
        }
    }
}
