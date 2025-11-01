package p000X;

import com.instagram.direct.modularsync.retry.C0423x964fed90;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import kotlin.jvm.functions.Function2;

/* renamed from: X.J6p, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40252J6p {
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(JQx jQx, Throwable th, InterfaceC09350Kg interfaceC09350Kg, Function2 function2, Function2 function22, int i) throws Throwable {
        Boolean boolValueOf;
        JQx jQx2 = jQx;
        Function2 function23 = function2;
        int i2 = i;
        if (this instanceof C0423x964fed90) {
            C0423x964fed90 c0423x964fed90 = (C0423x964fed90) this;
            if (C43305Kcn.A00(3, interfaceC09350Kg)) {
                C43305Kcn c43305Kcn = (C43305Kcn) interfaceC09350Kg;
                int i3 = c43305Kcn.A01;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c43305Kcn.A01 = i3 - Integer.MIN_VALUE;
                } else {
                    c43305Kcn = new C43305Kcn(c0423x964fed90, interfaceC09350Kg, 3);
                }
                Object objA01 = c43305Kcn.A05;
                Object obj = C0AY.A02;
                int i4 = c43305Kcn.A01;
                boolean z = true;
                if (i4 == 0) {
                    C0AX.A01(objA01);
                    if (i2 >= c0423x964fed90.A00) {
                        c43305Kcn.A02 = c0423x964fed90;
                        c43305Kcn.A03 = jQx2;
                        c43305Kcn.A04 = function23;
                        c43305Kcn.A00 = i2;
                        c43305Kcn.A01 = 1;
                        if (function22.invoke(th, c43305Kcn) == obj) {
                            return obj;
                        }
                    }
                } else if (i4 == 1) {
                    i2 = c43305Kcn.A00;
                    function23 = (Function2) c43305Kcn.A04;
                    jQx2 = (JQx) c43305Kcn.A03;
                    c0423x964fed90 = (C0423x964fed90) c43305Kcn.A02;
                    C0AX.A01(objA01);
                } else if (i4 == 2) {
                    function23 = (Function2) c43305Kcn.A03;
                    jQx2 = (JQx) c43305Kcn.A02;
                    C0AX.A01(objA01);
                    if (objA01 == null) {
                        ECD ecd = jQx2.A01;
                        if (ecd != null) {
                            ecd.ADv(null);
                        }
                        jQx2.A01 = null;
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                    c43305Kcn.A02 = null;
                    c43305Kcn.A03 = null;
                    c43305Kcn.A01 = 3;
                    if (function23.invoke(boolValueOf, c43305Kcn) == obj) {
                        return obj;
                    }
                } else {
                    if (i4 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                long jMin = Math.min(1000 * ((long) Math.pow(2.0d, i2 - 1)), LocationComponentOptions.STALE_STATE_DELAY_MS);
                if (i2 < c0423x964fed90.A00) {
                    long jA07 = AnonymousClass001.A07(AbstractC40563JJe.A00.invoke(new Long(jMin)));
                    C36563HYq c36563HYq = new C36563HYq(jQx2, null, 29);
                    c43305Kcn.A02 = jQx2;
                    c43305Kcn.A03 = function23;
                    c43305Kcn.A04 = null;
                    c43305Kcn.A01 = 2;
                    objA01 = C5U2.A01(c43305Kcn, c36563HYq, jA07);
                    if (objA01 == obj) {
                        return obj;
                    }
                    if (objA01 == null) {
                    }
                    boolValueOf = Boolean.valueOf(z);
                    c43305Kcn.A02 = null;
                    c43305Kcn.A03 = null;
                    c43305Kcn.A01 = 3;
                    if (function23.invoke(boolValueOf, c43305Kcn) == obj) {
                    }
                }
            }
        } else {
            ECD ecd2 = jQx2.A01;
            if (ecd2 != null) {
                ecd2.ADv(null);
            }
            jQx2.A01 = null;
            Object objInvoke = function22.invoke(th, interfaceC09350Kg);
            if (objInvoke == C0AY.A02) {
                return objInvoke;
            }
        }
        return C0Es.A00;
    }
}
