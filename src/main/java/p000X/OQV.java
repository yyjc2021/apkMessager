package p000X;

import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function3;

/* loaded from: classes9.dex */
public final class OQV extends C0RQ implements Function3 {
    public static final OQV A00 = new OQV();

    public OQV() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        String strA0G;
        HTZ htzB0l;
        C118825ig c118825ig = (C118825ig) obj2;
        if (c118825ig != null) {
            InterfaceC44480KxM interfaceC44480KxM = c118825ig.A02;
            C24750yX.A0K(interfaceC44480KxM, "null cannot be cast to non-null type com.facebook.bloks.messenger.hosting.host.MSGBloksFragmentHost");
            LD7 ld7 = (LD7) interfaceC44480KxM;
            if (ld7 != null) {
                InterfaceC875145m interfaceC875145mA02 = ld7.A02();
                if (interfaceC875145mA02 != null) {
                    Fragment fragment = ld7.A01;
                    C24750yX.A0K(fragment, "null cannot be cast to non-null type com.facebook.bloks.messenger.hosting.screens.MSGBloksScreenFragment");
                    LDW ldw = (LDW) fragment;
                    HTZ htz = ldw.A0A;
                    if (htz != null) {
                        strA0G = LFN.A05(htz);
                    } else {
                        HTZ htz2 = ldw.A09;
                        if (htz2 == null || (htzB0l = htz2.B0l(41)) == null || (strA0G = htzB0l.A0G()) == null) {
                            strA0G = "MSGBloksScreenFragment_default_screen_id";
                        }
                    }
                    interfaceC875145mA02.Coi(strA0G, true);
                } else {
                    ld7.A02.A0v();
                }
            }
        }
        return C0Es.A00;
    }
}
