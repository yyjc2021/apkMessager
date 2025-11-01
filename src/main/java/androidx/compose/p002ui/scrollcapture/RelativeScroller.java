package androidx.compose.p002ui.scrollcapture;

import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18N;
import p000X.C29009Dkz;
import p000X.InterfaceC09350Kg;

/* loaded from: classes11.dex */
public final class RelativeScroller {
    public float A00;
    public int A01;
    public Function2 A02;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(RelativeScroller relativeScroller, InterfaceC09350Kg interfaceC09350Kg, float f) {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(10, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(relativeScroller, interfaceC09350Kg, 10);
            }
        }
        Object objInvoke = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        if (i2 == 0) {
            C0AX.A01(objInvoke);
            Function2 function2 = relativeScroller.A02;
            Float f2 = new Float(f);
            c29009Dkz.A00 = 1;
            objInvoke = function2.invoke(f2, c29009Dkz);
            if (objInvoke == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objInvoke);
        }
        relativeScroller.A00 += C18N.A00(objInvoke);
        return C0Es.A00;
    }
}
