package p000X;

import androidx.compose.foundation.gestures.ScrollableKt;
import redex.C$StoreFenceHelper;

/* renamed from: X.Slw */
/* loaded from: classes11.dex */
public abstract class AbstractC57356Slw {
    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C58591TYo A00(InterfaceC10960Sg interfaceC10960Sg) {
        Object obj;
        Object obj2;
        float f = AbstractC57739SuN.A00;
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        InterfaceC60178UCi interfaceC60178UCi = (InterfaceC60178UCi) TUZ.A04(c11000Sk, TRj.A00);
        boolean zAEd = interfaceC10960Sg.AEd(interfaceC60178UCi.AjX());
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (!zAEd) {
            obj = objA0G;
            if (objA0G == C10950Sf.A00) {
                TYS tys = new TYS(interfaceC60178UCi);
                TYJ tyj = new TYJ();
                tyj.A00 = tys;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C11000Sk.A0n(c11000Sk, tyj);
                obj = tyj;
            }
        }
        InterfaceC60040U5a interfaceC60040U5a = (InterfaceC60040U5a) obj;
        boolean zAEg = interfaceC10960Sg.AEg(interfaceC60040U5a);
        Object objA0G2 = C11000Sk.A0G(c11000Sk);
        if (!zAEg) {
            obj2 = objA0G2;
            if (objA0G2 == C10950Sf.A00) {
                UE2 ue2 = ScrollableKt.A01;
                C58591TYo c58591TYo = new C58591TYo();
                c58591TYo.A01 = interfaceC60040U5a;
                c58591TYo.A02 = ue2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C11000Sk.A0n(c11000Sk, c58591TYo);
                obj2 = c58591TYo;
            }
        }
        return (C58591TYo) obj2;
    }
}
