package p000X;

import androidx.compose.runtime.MutableState;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TKf */
/* loaded from: classes11.dex */
public abstract class AbstractC58510TKf {
    public static final TYP A00 = new TYP(null, 1.0f, 1500.0f);
    public static final TYP A01;
    public static final TYP A02;
    public static final TYP A03;
    public static final TYP A04;
    public static final TYP A05;
    public static final TYP A06;
    public static final TYP A07;

    static {
        C59565TsU c59565TsU = new C59565TsU();
        c59565TsU.A00 = 0.1f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = new TYP(c59565TsU, 1.0f, 1500.0f);
        long jA0H = AbstractC56224RyX.A0H(0.5f);
        long j = (jA0H << 32) | (jA0H & KeyPairVersion.UINT32MAX);
        TMv tMv = new TMv();
        tMv.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A07 = new TYP(tMv, 1.0f, 1500.0f);
        A05 = new TYP(new C58570TUn(j), 1.0f, 1500.0f);
        A06 = new TYP(T8P.A00, 1.0f, 1500.0f);
        A02 = new TYP(1, 1.0f, 1500.0f);
        long j2 = (1 << 32) | 1;
        C58542TMw c58542TMw = new C58542TMw();
        c58542TMw.A00 = j2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = new TYP(c58542TMw, 1.0f, 1500.0f);
        A04 = new TYP(new TGM(j2), 1.0f, 1500.0f);
    }

    public static final U7V A00(U7F u7f, InterfaceC60042U5c interfaceC60042U5c, InterfaceC10960Sg interfaceC10960Sg, Object obj, Object obj2, int i) {
        if ((i & 8) != 0) {
            obj2 = null;
        }
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        Object obj3 = C10950Sf.A00;
        if (objA0G == obj3) {
            objA0G = AbstractC58634Ta7.A03(null);
            C11000Sk.A0n(c11000Sk, objA0G);
        }
        MutableState mutableState = (MutableState) objA0G;
        Object objA0G2 = C11000Sk.A0G(c11000Sk);
        if (objA0G2 == obj3) {
            objA0G2 = new TLL(interfaceC60042U5c, obj, obj2);
            C11000Sk.A0n(c11000Sk, objA0G2);
        }
        TLL tll = (TLL) objA0G2;
        MutableState mutableStateA00 = AbstractC57376SmG.A00(interfaceC10960Sg, null);
        if (obj2 != null && (u7f instanceof TYP)) {
            TYP typ = (TYP) u7f;
            if (!C24750yX.areEqual(typ.A02, obj2)) {
                u7f = new TYP(obj2, typ.A00, typ.A01);
            }
        }
        MutableState mutableStateA002 = AbstractC57376SmG.A00(interfaceC10960Sg, u7f);
        Object objA0G3 = C11000Sk.A0G(c11000Sk);
        if (objA0G3 == obj3) {
            objA0G3 = AbstractC43111us.A00(C0RG.A00, -1);
            C11000Sk.A0n(c11000Sk, objA0G3);
        }
        InterfaceC43091uq interfaceC43091uq = (InterfaceC43091uq) objA0G3;
        boolean zA1X = AbstractC50864Ofz.A1X(interfaceC10960Sg.AEi(obj) ? 1 : 0) | interfaceC10960Sg.AEi(interfaceC43091uq);
        Object objA0G4 = C11000Sk.A0G(c11000Sk);
        if (zA1X || objA0G4 == obj3) {
            objA0G4 = new C59816Ty8(interfaceC43091uq, obj, 0);
            C11000Sk.A0n(c11000Sk, objA0G4);
        }
        c11000Sk.A0N.A0Z((Function0) objA0G4);
        boolean zAEi = interfaceC10960Sg.AEi(interfaceC43091uq) | interfaceC10960Sg.AEi(tll) | interfaceC10960Sg.AEg(mutableStateA002) | interfaceC10960Sg.AEg(mutableStateA00);
        Object objA0G5 = C11000Sk.A0G(c11000Sk);
        if (zAEi || objA0G5 == obj3) {
            objA0G5 = new C22715AqH(tll, mutableStateA002, mutableStateA00, (InterfaceC09350Kg) null, interfaceC43091uq);
            C11000Sk.A0n(c11000Sk, objA0G5);
        }
        TUE.A02(interfaceC10960Sg, interfaceC43091uq, (Function2) objA0G5);
        U7V u7v = (U7V) mutableState.getValue();
        return u7v == null ? tll.A02 : u7v;
    }
}
