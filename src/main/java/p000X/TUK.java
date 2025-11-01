package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TUK {
    public static final TYO A01 = new TYO(0.2f, 0.8f);
    public static final TYO A02 = new TYO(0.4f, 1.0f);
    public static final TYO A03 = new TYO(0.0f, 0.65f);
    public static final TYO A04 = new TYO(0.1f, 0.45f);
    public static final TYO A00 = new TYO(0.4f, 0.2f);

    public static final C58619TZs A00(TYF tyf, C57258Sjq c57258Sjq, InterfaceC10960Sg interfaceC10960Sg, float f) {
        Float fA0o = AbstractC22355AkG.A0o();
        Float fValueOf = Float.valueOf(f);
        InterfaceC60042U5c interfaceC60042U5c = AbstractC58511TKg.A02;
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        Object obj = C10950Sf.A00;
        if (objA0G == obj) {
            objA0G = new C58619TZs(tyf, c57258Sjq, interfaceC60042U5c, fA0o, fValueOf);
            C11000Sk.A0n(c11000Sk, objA0G);
        }
        C58619TZs c58619TZs = (C58619TZs) objA0G;
        boolean z = interfaceC10960Sg.AEi(tyf);
        Object objA0G2 = C11000Sk.A0G(c11000Sk);
        if (z || objA0G2 == obj) {
            objA0G2 = new C59818TyA(0, c58619TZs, tyf, fA0o, fValueOf);
            C11000Sk.A0n(c11000Sk, objA0G2);
        }
        c11000Sk.A0N.A0Z((Function0) objA0G2);
        boolean zAEi = interfaceC10960Sg.AEi(c57258Sjq);
        Object objA0G3 = C11000Sk.A0G(c11000Sk);
        if (zAEi || objA0G3 == obj) {
            objA0G3 = new C59830TyM(c57258Sjq, c58619TZs, 0);
            C11000Sk.A0n(c11000Sk, objA0G3);
        }
        TUE.A01(interfaceC10960Sg, c58619TZs, (Function1) objA0G3);
        return c58619TZs;
    }

    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, float f, int i, int i2, long j) {
        float f2 = f;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(-1482707784);
        int i3 = i2 & 1;
        int iA03 = i3 != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc2) | i : i;
        if ((i2 & 2) != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56225RyY.A0D(interfaceC10960Sg.AEf(j) ? 1 : 0);
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56225RyY.A0I(interfaceC10960Sg, f2);
        }
        if ((iA03 & 147) == 146 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                f2 = 4.0f;
            }
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            float fDFA = ((InterfaceC60178UCi) TUZ.A04(c11000Sk, TRj.A00)).DFA(f2);
            C56429S6c c56429S6c = new C56429S6c();
            c56429S6c.A01 = fDFA;
            c56429S6c.A00 = 4.0f;
            c56429S6c.A02 = 2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            Object obj = C10950Sf.A00;
            Object obj2 = objA0G;
            if (objA0G == obj) {
                C57258Sjq c57258Sjq = new C57258Sjq();
                c57258Sjq.A03 = C59779TxW.A02(new C58619TZs[16]);
                C58616TZp c58616TZp = C58616TZp.A00;
                c57258Sjq.A02 = AbstractC58634Ta7.A02(c58616TZp, false, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
                c57258Sjq.A00 = Long.MIN_VALUE;
                c57258Sjq.A01 = AbstractC58634Ta7.A02(c58616TZp, AnonymousClass001.A0K(), "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C11000Sk.A0n(c11000Sk, c57258Sjq);
                obj2 = c57258Sjq;
            }
            C57258Sjq c57258Sjq2 = (C57258Sjq) obj2;
            c57258Sjq2.A00(interfaceC10960Sg, 0);
            InterfaceC60042U5c interfaceC60042U5c = AbstractC58511TKg.A05;
            U7H u7h = T9I.A01;
            TYM tym = new TYM(u7h, 6660, 0);
            Integer num = C0RG.A00;
            TYF tyf = new TYF();
            tyf.A00 = tym;
            tyf.A01 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object objA0G2 = C11000Sk.A0G(c11000Sk);
            if (objA0G2 == obj) {
                objA0G2 = new C58619TZs(tyf, c57258Sjq2, interfaceC60042U5c, 0, 5);
                C11000Sk.A0n(c11000Sk, objA0G2);
            }
            C58619TZs c58619TZs = (C58619TZs) objA0G2;
            boolean z = interfaceC10960Sg.AEi(tyf);
            Object objA0G3 = C11000Sk.A0G(c11000Sk);
            if (z || objA0G3 == obj) {
                objA0G3 = new C59818TyA(0, c58619TZs, tyf, 0, 5);
                C11000Sk.A0n(c11000Sk, objA0G3);
            }
            c11000Sk.A0N.A0Z((Function0) objA0G3);
            boolean zAEi = interfaceC10960Sg.AEi(c57258Sjq2);
            Object objA0G4 = C11000Sk.A0G(c11000Sk);
            if (zAEi || objA0G4 == obj) {
                objA0G4 = new C59830TyM(c57258Sjq2, c58619TZs, 0);
                C11000Sk.A0n(c11000Sk, objA0G4);
            }
            TUE.A01(interfaceC10960Sg, c58619TZs, (Function1) objA0G4);
            TYM tym2 = new TYM(u7h, 1332, 0);
            TYF tyf2 = new TYF();
            tyf2.A00 = tym2;
            tyf2.A01 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C58619TZs c58619TZsA00 = A00(tyf2, c57258Sjq2, interfaceC10960Sg, 286.0f);
            Object objA0G5 = C11000Sk.A0G(c11000Sk);
            if (objA0G5 == obj) {
                objA0G5 = U3H.A00;
                C11000Sk.A0n(c11000Sk, objA0G5);
            }
            TM9 tm9 = new TM9(0);
            ((Function1) objA0G5).invoke(tm9);
            TYK tyk = new TYK();
            tyk.A00 = tm9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            TYF tyf3 = new TYF();
            tyf3.A00 = tyk;
            tyf3.A01 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C58619TZs c58619TZsA002 = A00(tyf3, c57258Sjq2, interfaceC10960Sg, 290.0f);
            Object objA0G6 = C11000Sk.A0G(c11000Sk);
            if (objA0G6 == obj) {
                objA0G6 = U3I.A00;
                C11000Sk.A0n(c11000Sk, objA0G6);
            }
            TM9 tm92 = new TM9(0);
            ((Function1) objA0G6).invoke(tm92);
            TYK tyk2 = new TYK();
            tyk2.A00 = tm92;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            TYF tyf4 = new TYF();
            tyf4.A00 = tyk2;
            tyf4.A01 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C58619TZs c58619TZsA003 = A00(tyf4, c57258Sjq2, interfaceC10960Sg, 290.0f);
            UCC uccA02 = TUN.A02(AbstractC58484TIv.A00(ucc2, new C59820TyC(20), true), 40.0f);
            boolean zA1S = AbstractC56225RyY.A1S(interfaceC10960Sg, c56429S6c, AbstractC56225RyY.A1R(interfaceC10960Sg, c58619TZs, c58619TZsA002) | interfaceC10960Sg.AEg(c58619TZsA003) | interfaceC10960Sg.AEg(c58619TZsA00) | AnonymousClass001.A1P(iA03 & 896, 256), AnonymousClass001.A1P(iA03 & 112, 32));
            Object objA0G7 = C11000Sk.A0G(c11000Sk);
            if (zA1S || objA0G7 == obj) {
                objA0G7 = new U29(c58619TZs, c58619TZsA002, c58619TZsA003, c58619TZsA00, c56429S6c, f2, j);
                C11000Sk.A0n(c11000Sk, objA0G7);
            }
            AbstractC57348Slo.A00(interfaceC10960Sg, uccA02, (Function1) objA0G7, 0);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59990U3c(ucc2, f2, i, i2, j));
        }
    }

    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, SU9 su9, final float f, float f2, float f3, int i, int i2, long j, long j2, boolean z) {
        float f4 = f3;
        float f5 = f2;
        SU9 su92 = su9;
        boolean z2 = z;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(1772270518);
        int iA0C = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56225RyY.A0C(interfaceC10960Sg.AEd(f) ? 1 : 0) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA0C |= 48;
        } else if ((i & 48) == 0) {
            iA0C |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        if ((i2 & 4) != 0) {
            iA0C |= 384;
        } else if ((i & 384) == 0) {
            iA0C |= interfaceC10960Sg.AEf(j) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            iA0C |= 3072;
        } else if ((i & 3072) == 0) {
            iA0C |= AbstractC56226RyZ.A0I(interfaceC10960Sg, z2);
        }
        if ((i2 & 16) != 0) {
            iA0C |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA0C |= AbstractC56225RyY.A0A(interfaceC10960Sg.AEf(j2) ? 1 : 0);
        }
        int i5 = i2 & 32;
        int iA08 = 196608;
        if (i5 != 0) {
            iA0C |= iA08;
        } else if ((196608 & i) == 0) {
            iA08 = AbstractC56225RyY.A08(interfaceC10960Sg.AEd(f5) ? 1 : 0);
            iA0C |= iA08;
        }
        int i6 = i2 & 64;
        int iA06 = 1572864;
        if (i6 != 0) {
            iA0C |= iA06;
        } else if ((1572864 & i) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEd(f4) ? 1 : 0);
            iA0C |= iA06;
        }
        int i7 = i2 & 128;
        int iA0E = 12582912;
        if (i7 != 0) {
            iA0C |= iA0E;
        } else if ((12582912 & i) == 0) {
            iA0E = AbstractC56225RyY.A0E(interfaceC10960Sg.AEg(su92) ? 1 : 0);
            iA0C |= iA0E;
        }
        if ((iA0C & 4793491) == 4793490 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                z2 = false;
            }
            if (i5 != 0) {
                f5 = 4.0f;
            }
            if (i6 != 0) {
                f4 = 40.0f;
            }
            if (i7 != 0) {
                su92 = SU9.A03;
            }
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            float fDFA = ((InterfaceC60178UCi) TUZ.A04(c11000Sk, TRj.A00)).DFA(f5);
            C56429S6c c56429S6c = new C56429S6c();
            c56429S6c.A01 = fDFA;
            c56429S6c.A00 = 4.0f;
            c56429S6c.A02 = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            final C22180su c22180su = new C22180su(0.0f, 1.0f);
            UCC uccA02 = TUN.A02(AbstractC58484TIv.A00(ucc2, new Function1() { // from class: X.Tyj
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    float f6 = f;
                    C22180su c22180su2 = c22180su;
                    InterfaceC60094U7o interfaceC60094U7o = (InterfaceC60094U7o) obj;
                    C58444TGd c58444TGd = C58444TGd.A02;
                    float fA00 = C18N.A00(AbstractC066207a.A06(Float.valueOf(f6), c22180su2));
                    C58444TGd c58444TGd2 = new C58444TGd();
                    c58444TGd2.A00 = fA00;
                    c58444TGd2.A01 = c22180su2;
                    if (Float.isNaN(fA00)) {
                        throw AnonymousClass001.A0L("current must not be NaN");
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC60094U7o.Cvk(T9h.A0Q, c58444TGd2);
                    return C0Es.A00;
                }
            }, true), f4);
            boolean zA1S = AbstractC56225RyY.A1S(interfaceC10960Sg, c56429S6c, AnonymousClass001.A1P(57344 & iA0C, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET), AnonymousClass001.A1P(29360128 & iA0C, DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) | AnonymousClass001.A1P(iA0C & 14, 4) | AnonymousClass001.A1P(iA0C & 7168, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH)) | AnonymousClass001.A1P(iA0C & 896, 256);
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zA1S || objA0G == C10950Sf.A00) {
                objA0G = new U28(c56429S6c, su92, f, j2, j, z2);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            AbstractC57348Slo.A00(interfaceC10960Sg, uccA02, (Function1) objA0G, 0);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U42(ucc2, su92, f, f5, f4, i, i2, j, j2, z2));
        }
    }

    public static final void A03(InterfaceC60177UCh interfaceC60177UCh, C56429S6c c56429S6c, float f, float f2, long j) {
        float f3 = c56429S6c.A01 / 2.0f;
        float fA01 = AbstractC36439HSu.A01(interfaceC60177UCh.BEG()) - (2.0f * f3);
        long jA0H = AbstractC56224RyX.A0H(f3);
        long j2 = (jA0H & KeyPairVersion.UINT32MAX) | (jA0H << 32);
        long jA0H2 = AbstractC56224RyX.A0H(fA01);
        interfaceC60177UCh.APY(c56429S6c, f, f2, j, j2, (jA0H2 << 32) | (jA0H2 & KeyPairVersion.UINT32MAX));
    }
}
