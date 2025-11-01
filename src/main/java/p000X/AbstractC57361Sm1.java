package p000X;

import androidx.compose.foundation.ScrollingContainerElement;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierElement;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifier;
import androidx.compose.runtime.MutableState;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikInternals;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Sm1 */
/* loaded from: classes11.dex */
public abstract class AbstractC57361Sm1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0330  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(final U7J u7j, final InterfaceC60047U5h interfaceC60047U5h, U92 u92, U93 u93, final UBB ubb, final LazyListState lazyListState, InterfaceC10960Sg interfaceC10960Sg, InterfaceC60084U7b interfaceC60084U7b, U64 u64, final UCC ucc, final Function1 function1, int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        boolean z4;
        C58641TaE c58641TaE;
        C58641TaE c58641TaE2;
        int i5 = i;
        InterfaceC60084U7b interfaceC60084U7b2 = interfaceC60084U7b;
        U93 u932 = u93;
        U64 u642 = u64;
        U92 u922 = u92;
        interfaceC10960Sg.DCg(924924659);
        int iA03 = (i4 & 1) != 0 ? i2 | 6 : (i2 & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc) | i2 : i2;
        if ((i4 & 2) != 0) {
            iA03 |= 48;
        } else if ((i2 & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, lazyListState);
        }
        if ((i4 & 4) != 0) {
            iA03 |= 384;
        } else if ((i2 & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, ubb);
        }
        int i6 = i4 & 8;
        int i7 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        if (i6 != 0) {
            iA03 |= 3072;
        } else if ((i2 & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0I(interfaceC10960Sg, z);
        }
        if ((i4 & 16) != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i2 & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56225RyY.A0A(interfaceC10960Sg.AEh(z2) ? 1 : 0);
        }
        int iA0G = 196608;
        if ((i4 & 32) != 0) {
            iA03 |= iA0G;
        } else if ((196608 & i2) == 0) {
            iA0G = AbstractC56226RyZ.A0G(interfaceC10960Sg, interfaceC60047U5h);
            iA03 |= iA0G;
        }
        int iA06 = 1572864;
        if ((i4 & 64) != 0) {
            iA03 |= iA06;
        } else if ((1572864 & i2) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEh(z3) ? 1 : 0);
            iA03 |= iA06;
        }
        int iA0E = 12582912;
        if ((i4 & 128) != 0) {
            iA03 |= iA0E;
        } else if ((12582912 & i2) == 0) {
            iA0E = AbstractC56225RyY.A0E(interfaceC10960Sg.AEg(u7j) ? 1 : 0);
            iA03 |= iA0E;
        }
        if ((100663296 & i2) == 0) {
            if ((i4 & 256) == 0) {
                int i8 = interfaceC10960Sg.AEe(i5) ? 67108864 : 33554432;
                iA03 |= i8;
            }
        }
        int i9 = i4 & 512;
        int iA07 = 805306368;
        if (i9 != 0) {
            iA03 |= iA07;
        } else if ((805306368 & i2) == 0) {
            iA07 = AbstractC56225RyY.A07(interfaceC10960Sg.AEg(interfaceC60084U7b2) ? 1 : 0);
            iA03 |= iA07;
        }
        int i10 = i4 & 1024;
        int iA032 = i10 != 0 ? i3 | 6 : (i3 & 6) == 0 ? i3 | AbstractC22364AkP.A03(interfaceC10960Sg, u932) : i3;
        int i11 = i4 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        if (i11 != 0) {
            iA032 |= 48;
        } else if ((i3 & 48) == 0) {
            iA032 |= interfaceC10960Sg.AEg(u642) ? 32 : 16;
        }
        int i12 = i4 & 4096;
        if (i12 != 0) {
            iA032 |= 384;
        } else if ((i3 & 384) == 0) {
            iA032 |= interfaceC10960Sg.AEg(u922) ? 256 : 128;
        }
        if ((i4 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            iA032 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (!interfaceC10960Sg.AEi(function1)) {
                i7 = 1024;
            }
            iA032 |= i7;
        }
        if ((306783379 & iA03) == 306783378) {
            z4 = (iA032 & 1171) != 1170;
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA03, z4)) {
            interfaceC10960Sg.DBz();
            if ((i2 & 1) == 0 || interfaceC10960Sg.AjO()) {
                if ((i4 & 256) != 0) {
                    i5 = 0;
                    iA03 &= -234881025;
                }
                if (i9 != 0) {
                    interfaceC60084U7b2 = null;
                }
                if (i10 != 0) {
                    u932 = null;
                }
                if (i11 != 0) {
                    u642 = null;
                }
                if (i12 != 0) {
                    u922 = null;
                }
            } else {
                interfaceC10960Sg.DB8();
                if ((i4 & 256) != 0) {
                    iA03 &= -234881025;
                }
            }
            interfaceC10960Sg.ARK();
            int i13 = (iA03 >> 3) & 14;
            int i14 = i13 | ((iA032 >> 6) & 112);
            MutableState mutableStateA00 = AbstractC57376SmG.A00(interfaceC10960Sg, function1);
            if (((i14 & 14) ^ 6) <= 4 || !interfaceC10960Sg.AEg(lazyListState)) {
                boolean z5 = (i14 & 6) == 4;
                C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                Object objA0G = C11000Sk.A0G(c11000Sk);
                if (z5 || objA0G == C10950Sf.A00) {
                    TBV tbv = new TBV();
                    C58615TZo c58615TZo = C58615TZo.A00;
                    String strA00 = AnonymousClass000.A00(30);
                    C24750yX.A0K(c58615TZo, strA00);
                    S5R s5r = new S5R(c58615TZo, C59819TyB.A00(mutableStateA00, 14));
                    C24750yX.A0K(c58615TZo, strA00);
                    objA0G = new Kq1(new S5R(c58615TZo, new C59817Ty9(1, tbv, s5r, lazyListState)), 0);
                    C11000Sk.A0n(c11000Sk, objA0G);
                }
                Function0 function0 = (Function0) objA0G;
                int i15 = iA03 >> 9;
                int i16 = i13 | (i15 & 112);
                if (((i16 & 14) ^ 6) <= 4 || !interfaceC10960Sg.AEg(lazyListState)) {
                    boolean z6 = (i16 & 6) == 4;
                    boolean z7 = z6 | ((((i16 & 112) ^ 48) > 32 && interfaceC10960Sg.AEh(z2)) || (i16 & 48) == 32);
                    Object objA0G2 = C11000Sk.A0G(c11000Sk);
                    if (z7 || objA0G2 == C10950Sf.A00) {
                        objA0G2 = new TZR(lazyListState, z2);
                        C11000Sk.A0n(c11000Sk, objA0G2);
                    }
                    InterfaceC60060U5u interfaceC60060U5u = (InterfaceC60060U5u) objA0G2;
                    Object objA0G3 = C11000Sk.A0G(c11000Sk);
                    Object obj = C10950Sf.A00;
                    if (objA0G3 == obj) {
                        objA0G3 = TUE.A00(interfaceC10960Sg, C0AR.A00);
                        C11000Sk.A0n(c11000Sk, objA0G3);
                    }
                    C4D0 c4d0 = (C4D0) objA0G3;
                    U7e u7e = (U7e) TUZ.A04(c11000Sk, TRj.A02);
                    UBC ubc = !AnonymousClass001.A1U(TUZ.A04(c11000Sk, TRj.A07)) ? TKL.A00 : null;
                    int i17 = (iA03 & 112) | (iA03 & 896) | (iA03 & 7168) | (57344 & iA03) | (458752 & i15) | (3670016 & i15);
                    int i18 = iA032 << 18;
                    int i19 = i17 | (29360128 & i18) | (i18 & 234881024) | ((iA032 << 27) & 1879048192);
                    if (((i19 & 112) ^ 48) <= 32 || !interfaceC10960Sg.AEg(lazyListState)) {
                        boolean z8 = (i19 & 48) == 32;
                        if (((i19 & 896) ^ 384) <= 256 || !interfaceC10960Sg.AEg(ubb)) {
                            boolean z9 = (i19 & 384) == 256;
                            boolean z10 = z8 | z9;
                            if (((i19 & 7168) ^ 3072) <= 2048 || !interfaceC10960Sg.AEh(z)) {
                                boolean z11 = (i19 & 3072) == 2048;
                                boolean z12 = z10 | z11;
                                if (((57344 & i19) ^ DalvikInternals.IOPRIO_BACKGROUND) <= 16384 || !interfaceC10960Sg.AEh(z2)) {
                                    boolean z13 = (i19 & DalvikInternals.IOPRIO_BACKGROUND) == 16384;
                                    boolean z14 = z12 | z13;
                                    if (((458752 & i19) ^ 196608) <= 131072 || !interfaceC10960Sg.AEe(i5)) {
                                        boolean z15 = (196608 & i19) == 131072;
                                        boolean z16 = z14 | z15;
                                        if (((3670016 & i19) ^ 1572864) <= 1048576 || !interfaceC10960Sg.AEg(interfaceC60084U7b2)) {
                                            boolean z17 = (1572864 & i19) == 1048576;
                                            boolean z18 = z16 | z17;
                                            if (((29360128 & i19) ^ 12582912) <= 8388608 || !interfaceC10960Sg.AEg(u642)) {
                                                boolean z19 = (12582912 & i19) == 8388608;
                                                boolean z20 = z18 | z19;
                                                if (((234881024 & i19) ^ 100663296) <= 67108864 || !interfaceC10960Sg.AEg(u922)) {
                                                    boolean z21 = (100663296 & i19) == 67108864;
                                                    boolean z22 = z20 | z21;
                                                    if (((1879048192 & i19) ^ 805306368) <= 536870912 || !interfaceC10960Sg.AEg(u932)) {
                                                        boolean z23 = (i19 & 805306368) == 536870912;
                                                        boolean zAEg = z23 | z22 | interfaceC10960Sg.AEg(u7e) | AbstractC50864Ofz.A1X(interfaceC10960Sg.AEg(ubc) ? 1 : 0);
                                                        Object objA0G4 = C11000Sk.A0G(c11000Sk);
                                                        if (zAEg || objA0G4 == obj) {
                                                            objA0G4 = new TZN(u922, u932, ubb, lazyListState, ubc, interfaceC60084U7b2, u642, u7e, function0, c4d0, i5, z2, z);
                                                            C11000Sk.A0n(c11000Sk, objA0G4);
                                                        }
                                                        InterfaceC60058U5s interfaceC60058U5s = (InterfaceC60058U5s) objA0G4;
                                                        EnumC56735STs enumC56735STs = z2 ? EnumC56735STs.A03 : EnumC56735STs.A02;
                                                        if (z3) {
                                                            interfaceC10960Sg.DCf(-2077085864);
                                                            c58641TaE = UCC.A00;
                                                            int i20 = i13 | ((iA03 >> 21) & 112);
                                                            if (((i20 & 14) ^ 6) <= 4 || !interfaceC10960Sg.AEg(lazyListState)) {
                                                                boolean z24 = (i20 & 6) == 4;
                                                                boolean z25 = z24 | ((((i20 & 112) ^ 48) > 32 && interfaceC10960Sg.AEe(i5)) || (i20 & 48) == 32);
                                                                Object objA0G5 = C11000Sk.A0G(c11000Sk);
                                                                Object obj2 = objA0G5;
                                                                if (z25 || objA0G5 == obj) {
                                                                    TZJ tzj = new TZJ();
                                                                    tzj.A01 = lazyListState;
                                                                    tzj.A00 = i5;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    C11000Sk.A0n(c11000Sk, tzj);
                                                                    obj2 = tzj;
                                                                }
                                                                C58319T9l c58319T9l = lazyListState.A0B;
                                                                LazyLayoutBeyondBoundsModifierElement lazyLayoutBeyondBoundsModifierElement = new LazyLayoutBeyondBoundsModifierElement();
                                                                lazyLayoutBeyondBoundsModifierElement.A02 = (TZJ) obj2;
                                                                lazyLayoutBeyondBoundsModifierElement.A01 = c58319T9l;
                                                                lazyLayoutBeyondBoundsModifierElement.A03 = z;
                                                                lazyLayoutBeyondBoundsModifierElement.A00 = enumC56735STs;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                C11000Sk.A0p(c11000Sk, false);
                                                                c58641TaE2 = lazyLayoutBeyondBoundsModifierElement;
                                                            }
                                                        } else {
                                                            interfaceC10960Sg.DCf(-2076657041);
                                                            C11000Sk.A0p(c11000Sk, false);
                                                            C58641TaE c58641TaE3 = UCC.A00;
                                                            c58641TaE = c58641TaE3;
                                                            c58641TaE2 = c58641TaE3;
                                                        }
                                                        UCC uccDEr = ucc.DEr(lazyListState.A0L).DEr(lazyListState.A0A);
                                                        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = new LazyLayoutSemanticsModifier();
                                                        lazyLayoutSemanticsModifier.A02 = function0;
                                                        lazyLayoutSemanticsModifier.A01 = interfaceC60060U5u;
                                                        lazyLayoutSemanticsModifier.A00 = enumC56735STs;
                                                        lazyLayoutSemanticsModifier.A04 = z3;
                                                        lazyLayoutSemanticsModifier.A03 = z;
                                                        UCC uccDEr2 = AbstractC56225RyY.A0X(uccDEr, lazyLayoutSemanticsModifier).DEr(c58641TaE2).DEr(lazyListState.A0C.A03);
                                                        InterfaceC60160UBq interfaceC60160UBq = lazyListState.A07;
                                                        UCC uccDEr3 = uccDEr2.DEr(AbstractC57385SmP.A00(c58641TaE, enumC56735STs == EnumC56735STs.A03 ? C58662TaZ.A00 : C58661TaY.A00));
                                                        ScrollingContainerElement scrollingContainerElement = new ScrollingContainerElement();
                                                        scrollingContainerElement.A03 = lazyListState;
                                                        scrollingContainerElement.A02 = enumC56735STs;
                                                        scrollingContainerElement.A05 = z3;
                                                        scrollingContainerElement.A06 = z;
                                                        scrollingContainerElement.A01 = interfaceC60047U5h;
                                                        scrollingContainerElement.A04 = interfaceC60160UBq;
                                                        scrollingContainerElement.A07 = false;
                                                        scrollingContainerElement.A00 = u7j;
                                                        AbstractC57364Sm4.A00(interfaceC60058U5s, lazyListState.A0E, interfaceC10960Sg, AbstractC56225RyY.A0X(uccDEr3, scrollingContainerElement), function0, 0, 0);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            final InterfaceC60084U7b interfaceC60084U7b3 = interfaceC60084U7b2;
            final U64 u643 = u642;
            final int i21 = i5;
            final U92 u923 = u922;
            final U93 u933 = u932;
            C58610TZj.A00(u61ARR, new Function2() { // from class: X.Tz1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    UCC ucc2 = ucc;
                    LazyListState lazyListState2 = lazyListState;
                    UBB ubb2 = ubb;
                    boolean z26 = z;
                    boolean z27 = z2;
                    InterfaceC60047U5h interfaceC60047U5h2 = interfaceC60047U5h;
                    boolean z28 = z3;
                    U7J u7j2 = u7j;
                    int i22 = i21;
                    InterfaceC60084U7b interfaceC60084U7b4 = interfaceC60084U7b3;
                    U93 u934 = u933;
                    U64 u644 = u643;
                    U92 u924 = u923;
                    Function1 function12 = function1;
                    int i23 = i2;
                    int i24 = i3;
                    AbstractC57361Sm1.A00(u7j2, interfaceC60047U5h2, u924, u934, ubb2, lazyListState2, (InterfaceC10960Sg) obj3, interfaceC60084U7b4, u644, ucc2, function12, i22, AbstractC58458THb.A00(i23), AbstractC58458THb.A01(i24), i4, z26, z27, z28);
                    return C0Es.A00;
                }
            });
        }
    }
}
