package p000X;

import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.SmK */
/* loaded from: classes11.dex */
public abstract class AbstractC57380SmK {
    @Deprecated(message = " 'rememberSaveable' with a custom 'key' is no longer supported. It bypasses positional scoping, leading to state bugs and inconsistent behavior (e.g., unintentional state sharing or loss, issues in nested LazyLayouts). Please remove the 'key' parameter to use positional scoping for consistent, locally-scoped state. See https://r.android.com/3610053 for details.")
    public static final Object A00(InterfaceC10960Sg interfaceC10960Sg, final U9A u9a, Function0 function0, final Object[] objArr) {
        final Object objInvoke;
        Object objInvoke2;
        Object objAHz;
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        final String string = Long.toString(c11000Sk.A03, 36);
        C24750yX.A0C(string);
        C24750yX.A0K(u9a, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final UAR uar = (UAR) TUZ.A04(c11000Sk, AbstractC57755Sud.A00);
        Object objA0G = C11000Sk.A0G(c11000Sk);
        Object obj = C10950Sf.A00;
        Object obj2 = objA0G;
        if (objA0G == obj) {
            if (uar == null || (objAHz = uar.AHz(string)) == null || (objInvoke2 = u9a.CsR(objAHz)) == null) {
                objInvoke2 = function0.invoke();
            }
            C58613TZm c58613TZm = new C58613TZm();
            c58613TZm.A02 = u9a;
            c58613TZm.A01 = uar;
            c58613TZm.A04 = string;
            c58613TZm.A03 = objInvoke2;
            c58613TZm.A06 = objArr;
            c58613TZm.A05 = C59819TyB.A00(c58613TZm, 30);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C11000Sk.A0n(c11000Sk, c58613TZm);
            obj2 = c58613TZm;
        }
        final C58613TZm c58613TZm2 = (C58613TZm) obj2;
        if (!Arrays.equals(objArr, c58613TZm2.A06) || (objInvoke = c58613TZm2.A03) == null) {
            objInvoke = function0.invoke();
        }
        boolean zA1S = AbstractC56225RyY.A1S(interfaceC10960Sg, objInvoke, AbstractC56225RyY.A1S(interfaceC10960Sg, uar, interfaceC10960Sg.AEi(c58613TZm2), AbstractC50864Ofz.A1X(interfaceC10960Sg.AEi(u9a) ? 1 : 0)), interfaceC10960Sg.AEg(string)) | interfaceC10960Sg.AEi(objArr);
        Object objA0G2 = C11000Sk.A0G(c11000Sk);
        if (zA1S || objA0G2 == obj) {
            objA0G2 = new Function0() { // from class: X.Tyh
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean z;
                    C58613TZm c58613TZm3 = c58613TZm2;
                    U9A u9a2 = u9a;
                    UAR uar2 = uar;
                    String str = string;
                    Object obj3 = objInvoke;
                    Object[] objArr2 = objArr;
                    boolean z2 = true;
                    if (c58613TZm3.A01 != uar2) {
                        c58613TZm3.A01 = uar2;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (C24750yX.areEqual(c58613TZm3.A04, str)) {
                        z2 = z;
                    } else {
                        c58613TZm3.A04 = str;
                    }
                    c58613TZm3.A02 = u9a2;
                    c58613TZm3.A03 = obj3;
                    c58613TZm3.A06 = objArr2;
                    U7Y u7y = c58613TZm3.A00;
                    if (u7y != null && z2) {
                        u7y.DGl();
                        c58613TZm3.A00 = null;
                        C58613TZm.A00(c58613TZm3);
                    }
                    return C0Es.A00;
                }
            };
            C11000Sk.A0n(c11000Sk, objA0G2);
        }
        c11000Sk.A0N.A0Z((Function0) objA0G2);
        return objInvoke;
    }
}
