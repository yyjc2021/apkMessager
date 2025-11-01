package p000X;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.gestures.DraggableElement;
import androidx.compose.foundation.layout.BoxChildDataElement;
import androidx.compose.foundation.layout.SizeElement;
import androidx.compose.p002ui.Alignment;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollElement;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p002ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.MutableState;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R$style.C01942;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import com.meta.compose.material3.bottomsheet.DraggableAnchorsElement;
import com.meta.compose.material3.bottomsheet.ModalBottomSheetKt$ModalBottomSheetContent$4$1;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TUA {
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final JYC A00(InterfaceC10960Sg interfaceC10960Sg, int i, int i2, boolean z) {
        boolean z2;
        boolean z3 = z;
        if ((i2 & 1) != 0) {
            z3 = false;
        }
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        Object obj = C10950Sf.A00;
        if (objA0G == obj) {
            objA0G = U3O.A00;
            C11000Sk.A0n(c11000Sk, objA0G);
        }
        EnumC39778Iul enumC39778Iul = EnumC39778Iul.A03;
        int i3 = (i & 14) | 384;
        U7F u7f = T8J.A00;
        Object objA04 = TUZ.A04(c11000Sk, TRj.A00);
        boolean zAEg = interfaceC10960Sg.AEg(objA04) | AbstractC50864Ofz.A1X(interfaceC10960Sg.AEd(56.0f) ? 1 : 0);
        Object objA0G2 = C11000Sk.A0G(c11000Sk);
        if (zAEg || objA0G2 == obj) {
            objA0G2 = new C29104DnD(objA04, 56.0f, 4);
            C11000Sk.A0n(c11000Sk, objA0G2);
        }
        boolean zA1X = AbstractC50864Ofz.A1X(interfaceC10960Sg.AEd(125.0f) ? 1 : 0) | interfaceC10960Sg.AEg(objA04);
        Object objA0G3 = C11000Sk.A0G(c11000Sk);
        if (zA1X || objA0G3 == obj) {
            objA0G3 = new C29104DnD(objA04, 125.0f, 5);
            C11000Sk.A0n(c11000Sk, objA0G3);
        }
        Object[] objArr = {Boolean.valueOf(z3), objA0G, false};
        C24750yX.A0G(objA0G2, 1);
        C24750yX.A0G(objA0G3, 2);
        C24750yX.A0G(objA0G, 3);
        C58632Ta5 c58632Ta5 = new C58632Ta5(new DxQ(2, objA0G3, objA0G2, objA0G, z3, false), C60023U4j.A00);
        if (((i3 & 14) ^ 6) <= 4 || !interfaceC10960Sg.AEh(z3)) {
            z2 = (i3 & 6) == 4;
        }
        boolean zAEg2 = z2 | interfaceC10960Sg.AEg(objA0G2) | interfaceC10960Sg.AEg(objA0G3) | AbstractC50864Ofz.A1X(interfaceC10960Sg.AEg(objA0G) ? 1 : 0) | (interfaceC10960Sg.AEh(false));
        Object objA0G4 = C11000Sk.A0G(c11000Sk);
        if (zAEg2 || objA0G4 == obj) {
            objA0G4 = new C29122DnV(1, objA0G, objA0G2, objA0G3, enumC39778Iul, false, z3);
            C11000Sk.A0n(c11000Sk, objA0G4);
        }
        return (JYC) AbstractC57380SmK.A00(interfaceC10960Sg, c58632Ta5, (Function0) objA0G4, Arrays.copyOf(objArr, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(InterfaceC60052U5m interfaceC60052U5m, InterfaceC10960Sg interfaceC10960Sg, UCC ucc, InterfaceC60085U7f interfaceC60085U7f, JYC jyc, Function0 function0, Function1 function1, Function2 function2, Function2 function22, Function3 function3, C4D0 c4d0, float f, int i, int i2, int i3, long j, boolean z) {
        int i4;
        C11000Sk c11000Sk;
        C58641TaE c58641TaE;
        UCC uccDEr;
        AnchoredDraggableState anchoredDraggableState;
        EnumC56735STs enumC56735STs;
        int i5;
        boolean z2;
        Object objA0G;
        UCC ucc2 = ucc;
        boolean z3 = z;
        JYC jycA00 = jyc;
        float f2 = f;
        Function2 function23 = function22;
        InterfaceC60085U7f interfaceC60085U7fA00 = interfaceC60085U7f;
        C24750yX.A0G(interfaceC60052U5m, 0);
        C18O.A1M(c4d0, 1, function0);
        C24750yX.A0G(function1, 5);
        C24750yX.A0G(function3, 12);
        interfaceC10960Sg.DCg(-1547951332);
        int iA03 = (Integer.MIN_VALUE & i3) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, interfaceC60052U5m) | i : i;
        if ((i3 & 1) != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A08(interfaceC10960Sg, c4d0);
        }
        if ((i3 & 2) != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= interfaceC10960Sg.AEf(j) ? 256 : 128;
        }
        if ((i3 & 4) != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0A(interfaceC10960Sg, function2);
        }
        if ((i3 & 8) != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56226RyZ.A0B(interfaceC10960Sg, function0);
        }
        int iA08 = 196608;
        if ((i3 & 16) != 0) {
            iA03 |= iA08;
        } else if ((196608 & i) == 0) {
            iA08 = AbstractC56225RyY.A08(interfaceC10960Sg.AEi(function1) ? 1 : 0);
            iA03 |= iA08;
        }
        int i6 = i3 & 32;
        int iA06 = 1572864;
        if (i6 != 0) {
            iA03 |= iA06;
        } else if ((1572864 & i) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEg(ucc2) ? 1 : 0);
            iA03 |= iA06;
        }
        if ((i & 12582912) == 0) {
            if ((i3 & 64) == 0) {
                boolean zAEg = interfaceC10960Sg.AEg(jycA00);
                int i7 = DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE;
                if (!zAEg) {
                    i7 = 4194304;
                }
                iA03 |= i7;
            }
        }
        int i8 = i3 & 128;
        int iA09 = 100663296;
        if (i8 != 0) {
            iA03 |= iA09;
        } else if ((100663296 & i) == 0) {
            iA09 = AbstractC56225RyY.A09(interfaceC10960Sg.AEd(f2) ? 1 : 0);
            iA03 |= iA09;
        }
        int i9 = i3 & 256;
        int iA07 = 805306368;
        if (i9 != 0) {
            iA03 |= iA07;
        } else if ((805306368 & i) == 0) {
            iA07 = AbstractC56225RyY.A07(interfaceC10960Sg.AEh(z3) ? 1 : 0);
            iA03 |= iA07;
        }
        if ((i2 & 6) != 0) {
            i4 = i2;
        } else if ((i3 & 512) == 0) {
            int i10 = interfaceC10960Sg.AEg(interfaceC60085U7fA00) ? 4 : 2;
            i4 = i2 | i10;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 1024) == 0) {
                int i11 = interfaceC10960Sg.AEi(function23) ? 32 : 16;
                i4 |= i11;
            }
        }
        if ((i3 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= interfaceC10960Sg.AEi(function3) ? 256 : 128;
        }
        if ((306783379 & iA03) == 306783378 && (i4 & 147) == 146 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            interfaceC10960Sg.DBz();
            if ((i & 1) == 0 || interfaceC10960Sg.AjO()) {
                if (i6 != 0) {
                    ucc2 = UCC.A00;
                }
                if ((i3 & 64) != 0) {
                    jycA00 = A00(interfaceC10960Sg, 0, 3, false);
                    iA03 &= -29360129;
                }
                if (i8 != 0) {
                    f2 = 640.0f;
                }
                if (i9 != 0) {
                    z3 = true;
                }
                if ((i3 & 512) != 0) {
                    interfaceC60085U7fA00 = C58557TRx.A00();
                    i4 &= -15;
                }
                if ((i3 & 1024) != 0) {
                    function23 = C44033KpV.A00;
                    i4 &= -113;
                }
                interfaceC10960Sg.ARK();
                String strA00 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132019377);
                Alignment alignment = C58514TKj.A0A;
                Function1 function12 = AbstractC57772Suu.A00;
                BoxChildDataElement boxChildDataElement = new BoxChildDataElement();
                boxChildDataElement.A00 = alignment;
                boxChildDataElement.A01 = function12;
                UCC uccA0X = AbstractC56225RyY.A0X(ucc2, boxChildDataElement);
                SizeElement sizeElement = new SizeElement();
                sizeElement.A03 = Float.NaN;
                sizeElement.A02 = Float.NaN;
                sizeElement.A01 = f2;
                sizeElement.A00 = Float.NaN;
                sizeElement.A05 = true;
                sizeElement.A04 = function12;
                UCC uccDEr2 = AbstractC56225RyY.A0X(uccA0X, sizeElement).DEr(TUN.A02);
                if (z3) {
                    interfaceC10960Sg.DCf(-135359258);
                    c11000Sk = (C11000Sk) interfaceC10960Sg;
                    C11000Sk.A0p(c11000Sk, false);
                    c58641TaE = UCC.A00;
                } else {
                    interfaceC10960Sg.DCf(-135372899);
                    if (((iA03 & 29360128) ^ 12582912) <= 8388608 || !interfaceC10960Sg.AEg(jycA00)) {
                        boolean z4 = (iA03 & 12582912) == 8388608;
                        c11000Sk = (C11000Sk) interfaceC10960Sg;
                        Object objA0G2 = C11000Sk.A0G(c11000Sk);
                        if (z4 || objA0G2 == C10950Sf.A00) {
                            EnumC56735STs enumC56735STs2 = EnumC56735STs.A03;
                            U7F u7f = T8J.A00;
                            C24750yX.A0G(jycA00, 0);
                            objA0G2 = new K2J(enumC56735STs2, jycA00, function1);
                            C11000Sk.A0n(c11000Sk, objA0G2);
                        }
                        NestedScrollElement nestedScrollElement = new NestedScrollElement();
                        nestedScrollElement.A00 = (UAT) objA0G2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C11000Sk.A0p(c11000Sk, false);
                        c58641TaE = nestedScrollElement;
                    }
                }
                uccDEr = uccDEr2.DEr(c58641TaE);
                anchoredDraggableState = jycA00.A03;
                enumC56735STs = EnumC56735STs.A03;
                i5 = (iA03 & 29360128) ^ 12582912;
                if (i5 > 8388608 || !interfaceC10960Sg.AEg(jycA00)) {
                    z2 = (iA03 & 12582912) == 8388608;
                    objA0G = C11000Sk.A0G(c11000Sk);
                    if (!z2 || objA0G == C10950Sf.A00) {
                        objA0G = new C36628Had(jycA00, 5);
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    Function2 function24 = (Function2) objA0G;
                    C24750yX.A0G(uccDEr, 0);
                    C18O.A1L(anchoredDraggableState, 1, function24);
                    DraggableAnchorsElement draggableAnchorsElement = new DraggableAnchorsElement();
                    draggableAnchorsElement.A01 = anchoredDraggableState;
                    draggableAnchorsElement.A02 = function24;
                    draggableAnchorsElement.A00 = enumC56735STs;
                    UCC uccA0X2 = AbstractC56225RyY.A0X(uccDEr, draggableAnchorsElement);
                    InterfaceC60045U5f interfaceC60045U5f = anchoredDraggableState.A00;
                    if (!z3) {
                        boolean z5 = anchoredDraggableState.A04.getValue() != EnumC39778Iul.A03;
                        boolean zA1S = AnonymousClass001.A1S(anchoredDraggableState.A05.getValue());
                        boolean zA1P = AnonymousClass001.A1P(458752 & iA03, 131072);
                        Object objA0G3 = C11000Sk.A0G(c11000Sk);
                        if (zA1P || objA0G3 == C10950Sf.A00) {
                            objA0G3 = new ModalBottomSheetKt$ModalBottomSheetContent$4$1(function1, null);
                            C11000Sk.A0n(c11000Sk, objA0G3);
                        }
                        Function3 function32 = T8R.A00;
                        DraggableElement draggableElement = new DraggableElement();
                        draggableElement.A00 = interfaceC60045U5f;
                        draggableElement.A01 = enumC56735STs;
                        draggableElement.A04 = z5;
                        draggableElement.A05 = zA1S;
                        draggableElement.A02 = function32;
                        draggableElement.A03 = (Function3) objA0G3;
                        UCC uccA0X3 = AbstractC56225RyY.A0X(uccA0X2, draggableElement);
                        boolean zAEg2 = interfaceC10960Sg.AEg(strA00);
                        Object objA0G4 = C11000Sk.A0G(c11000Sk);
                        if (zAEg2 || objA0G4 == C10950Sf.A00) {
                            objA0G4 = new C22373AkZ(strA00, 39);
                            C11000Sk.A0n(c11000Sk, objA0G4);
                        }
                        UCC uccA00 = AbstractC58484TIv.A00(uccA0X3, (Function1) objA0G4, false);
                        boolean z6 = (i5 > 8388608 && interfaceC10960Sg.AEg(jycA00)) || (iA03 & 12582912) == 8388608;
                        Object objA0G5 = C11000Sk.A0G(c11000Sk);
                        if (z6 || objA0G5 == C10950Sf.A00) {
                            objA0G5 = new C36872Heh(jycA00, 37);
                            C11000Sk.A0n(c11000Sk, objA0G5);
                        }
                        UCC uccA002 = AbstractC57395SmZ.A00(uccA00, (Function1) objA0G5);
                        C24750yX.A0G(uccA002, 0);
                        AbstractC57724Su2.A00(null, null, interfaceC10960Sg, AbstractC57395SmZ.A00(uccA002, new C36872Heh(jycA00, 41)), interfaceC60085U7fA00, null, null, AbstractC58461THe.A00(interfaceC10960Sg, new E4I(2, function2, function3, jycA00, function23, c4d0, function0, z3), -863353530), null, 0.0f, ((i4 << 9) & 7168) | ((iA03 << 6) & 57344), 48, 2022, j, false);
                    }
                }
            } else {
                interfaceC10960Sg.DB8();
                if ((i3 & 64) != 0) {
                    iA03 &= -29360129;
                }
                if ((i3 & 512) != 0) {
                    i4 &= -15;
                }
                if ((i3 & 1024) != 0) {
                    i4 &= -113;
                }
                interfaceC10960Sg.ARK();
                String strA002 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132019377);
                Alignment alignment2 = C58514TKj.A0A;
                Function1 function122 = AbstractC57772Suu.A00;
                BoxChildDataElement boxChildDataElement2 = new BoxChildDataElement();
                boxChildDataElement2.A00 = alignment2;
                boxChildDataElement2.A01 = function122;
                UCC uccA0X4 = AbstractC56225RyY.A0X(ucc2, boxChildDataElement2);
                SizeElement sizeElement2 = new SizeElement();
                sizeElement2.A03 = Float.NaN;
                sizeElement2.A02 = Float.NaN;
                sizeElement2.A01 = f2;
                sizeElement2.A00 = Float.NaN;
                sizeElement2.A05 = true;
                sizeElement2.A04 = function122;
                UCC uccDEr22 = AbstractC56225RyY.A0X(uccA0X4, sizeElement2).DEr(TUN.A02);
                if (z3) {
                }
                uccDEr = uccDEr22.DEr(c58641TaE);
                anchoredDraggableState = jycA00.A03;
                enumC56735STs = EnumC56735STs.A03;
                i5 = (iA03 & 29360128) ^ 12582912;
                if (i5 > 8388608) {
                    if ((iA03 & 12582912) == 8388608) {
                    }
                    objA0G = C11000Sk.A0G(c11000Sk);
                    if (!z2) {
                        objA0G = new C36628Had(jycA00, 5);
                        C11000Sk.A0n(c11000Sk, objA0G);
                        Function2 function242 = (Function2) objA0G;
                        C24750yX.A0G(uccDEr, 0);
                        C18O.A1L(anchoredDraggableState, 1, function242);
                        DraggableAnchorsElement draggableAnchorsElement2 = new DraggableAnchorsElement();
                        draggableAnchorsElement2.A01 = anchoredDraggableState;
                        draggableAnchorsElement2.A02 = function242;
                        draggableAnchorsElement2.A00 = enumC56735STs;
                        UCC uccA0X22 = AbstractC56225RyY.A0X(uccDEr, draggableAnchorsElement2);
                        InterfaceC60045U5f interfaceC60045U5f2 = anchoredDraggableState.A00;
                        if (!z3) {
                        }
                    }
                }
            }
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U4C(interfaceC60052U5m, ucc2, interfaceC60085U7fA00, jycA00, function0, function1, function2, function23, function3, c4d0, f2, i, i2, i3, j, z3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, InterfaceC60085U7f interfaceC60085U7f, C58441TFw c58441TFw, JYC jyc, Function0 function0, Function2 function2, Function2 function22, Function3 function3, float f, int i, int i2, int i3, long j, long j2, boolean z) {
        int iA08;
        TYP typ;
        TYP typ2;
        TYP typ3;
        int i4;
        boolean z2;
        C11000Sk c11000Sk;
        Object objA0G;
        Object objA0G2;
        Object obj;
        C4D0 c4d0;
        int i5;
        boolean zAEi;
        Object objA0G3;
        Function0 function02;
        boolean zAEi2;
        boolean zA1P;
        Object objA0G4;
        Function1 function1;
        boolean zAEi3;
        Object objA0G5;
        UCC ucc2 = ucc;
        JYC jycA00 = jyc;
        boolean z3 = z;
        float f2 = f;
        InterfaceC60085U7f interfaceC60085U7fA00 = interfaceC60085U7f;
        long jA02 = j2;
        Function2 function23 = function2;
        C58441TFw c58441TFw2 = c58441TFw;
        Function2 function24 = function22;
        C24750yX.A0G(function0, 0);
        C24750yX.A0G(function3, 11);
        interfaceC10960Sg.DCg(1828981906);
        int iA07 = (i3 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, function0) | i : i;
        if ((i3 & 2) != 0) {
            iA07 |= 48;
        } else if ((i & 48) == 0) {
            iA07 |= AbstractC56225RyY.A0D(interfaceC10960Sg.AEf(j) ? 1 : 0);
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            iA07 |= 384;
        } else if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, ucc2);
        }
        if ((i & 3072) == 0) {
            if ((i3 & 8) == 0) {
                boolean zAEg = interfaceC10960Sg.AEg(jycA00);
                int i7 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                if (!zAEg) {
                    i7 = 1024;
                }
                iA07 |= i7;
            }
        }
        int i8 = i3 & 16;
        if (i8 != 0) {
            iA07 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA07 |= AbstractC56225RyY.A0A(interfaceC10960Sg.AEd(f2) ? 1 : 0);
        }
        int i9 = i3 & 32;
        int iA0J = 196608;
        if (i9 != 0) {
            iA07 |= iA0J;
        } else if ((i & 196608) == 0) {
            iA0J = AbstractC56226RyZ.A0J(interfaceC10960Sg, z3);
            iA07 |= iA0J;
        }
        if ((i & 1572864) == 0) {
            if ((i3 & 64) == 0) {
                boolean zAEg2 = interfaceC10960Sg.AEg(interfaceC60085U7fA00);
                int i10 = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
                if (!zAEg2) {
                    i10 = Constants.LOAD_RESULT_WITH_VDEX_ODEX;
                }
                iA07 |= i10;
            }
        }
        if ((i & 12582912) == 0) {
            if ((i3 & 128) == 0) {
                boolean zAEf = interfaceC10960Sg.AEf(jA02);
                int i11 = DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE;
                if (!zAEf) {
                    i11 = 4194304;
                }
                iA07 |= i11;
            }
        }
        int i12 = i3 & 256;
        int iA09 = 100663296;
        if (i12 != 0) {
            iA07 |= iA09;
        } else if ((100663296 & i) == 0) {
            iA09 = AbstractC56225RyY.A09(interfaceC10960Sg.AEi(function23) ? 1 : 0);
            iA07 |= iA09;
        }
        if ((i & 805306368) == 0) {
            if ((i3 & 512) == 0) {
                boolean zAEi4 = interfaceC10960Sg.AEi(function24);
                int i13 = Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION;
                if (!zAEi4) {
                    i13 = 268435456;
                }
                iA07 |= i13;
            }
        }
        if ((i2 & 6) != 0) {
            iA08 = i2;
        } else if ((i3 & 1024) == 0) {
            int i14 = interfaceC10960Sg.AEg(c58441TFw2) ? 4 : 2;
            iA08 = i2 | i14;
        }
        if ((i3 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            iA08 |= 48;
        } else if ((i2 & 48) == 0) {
            iA08 |= AbstractC56226RyZ.A08(interfaceC10960Sg, function3);
        }
        if ((306783379 & iA07) == 306783378 && (iA08 & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            interfaceC10960Sg.DBz();
            if ((i & 1) == 0 || interfaceC10960Sg.AjO()) {
                if (i6 != 0) {
                    ucc2 = UCC.A00;
                }
                if ((i3 & 8) != 0) {
                    jycA00 = A00(interfaceC10960Sg, 0, 3, false);
                    iA07 &= -7169;
                }
                if (i8 != 0) {
                    f2 = 640.0f;
                }
                if (i9 != 0) {
                    z3 = true;
                }
                if ((i3 & 64) != 0) {
                    interfaceC60085U7fA00 = C58557TRx.A00();
                    iA07 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    jA02 = TSS.A02(0.4f, TVs.A01);
                    iA07 &= -29360129;
                }
                if (i12 != 0) {
                    function23 = AbstractC26672Chg.A00;
                }
                if ((i3 & 512) != 0) {
                    function24 = C44032KpU.A00;
                    iA07 &= -1879048193;
                }
                if ((i3 & 1024) != 0) {
                    S4M s4m = AndroidCompositionLocals_androidKt.A00;
                    C11000Sk c11000Sk2 = (C11000Sk) interfaceC10960Sg;
                    boolean z4 = !AnonymousClass001.A1P(((Configuration) TUZ.A04(c11000Sk2, s4m)).uiMode & 48, 32);
                    boolean z5 = !AnonymousClass001.A1P(((Configuration) TUZ.A04(c11000Sk2, s4m)).uiMode & 48, 32);
                    Integer num = C0RG.A00;
                    C24750yX.A0G(num, 1);
                    c58441TFw2 = new C58441TFw();
                    c58441TFw2.A00 = num;
                    c58441TFw2.A03 = true;
                    c58441TFw2.A02 = z4;
                    c58441TFw2.A01 = z5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iA08 &= -15;
                }
                interfaceC10960Sg.ARK();
                typ = new TYP(null, 0.9f, 700.0f);
                typ2 = new TYP(null, 0.9f, 700.0f);
                typ3 = new TYP(null, 1.0f, 3800.0f);
                i4 = (iA07 & 7168) ^ 3072;
                if (i4 > 2048 || !interfaceC10960Sg.AEg(jycA00)) {
                    z2 = (iA07 & 3072) == 2048;
                    c11000Sk = (C11000Sk) interfaceC10960Sg;
                    objA0G = C11000Sk.A0G(c11000Sk);
                    if (!z2 || objA0G == C10950Sf.A00) {
                        objA0G = new C22687Apn(32, typ3, typ2, typ, jycA00);
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    c11000Sk.A0N.A0Z((Function0) objA0G);
                    objA0G2 = C11000Sk.A0G(c11000Sk);
                    obj = C10950Sf.A00;
                    if (objA0G2 == obj) {
                        objA0G2 = TUE.A00(interfaceC10960Sg, C0AR.A00);
                        C11000Sk.A0n(c11000Sk, objA0G2);
                    }
                    c4d0 = (C4D0) objA0G2;
                    if (i4 > 2048 || !interfaceC10960Sg.AEg(jycA00)) {
                        boolean z6 = (iA07 & 3072) == 2048;
                        i5 = iA07 & 14;
                        zAEi = z6 | interfaceC10960Sg.AEi(c4d0) | AnonymousClass001.A1P(i5, 4);
                        objA0G3 = C11000Sk.A0G(c11000Sk);
                        if (!zAEi || objA0G3 == obj) {
                            objA0G3 = new HU8(24, function0, c4d0, jycA00);
                            C11000Sk.A0n(c11000Sk, objA0G3);
                        }
                        function02 = (Function0) objA0G3;
                        zAEi2 = interfaceC10960Sg.AEi(c4d0);
                        if (i4 > 2048 || !interfaceC10960Sg.AEg(jycA00)) {
                            boolean z7 = (iA07 & 3072) == 2048;
                            zA1P = z7 | zAEi2 | AnonymousClass001.A1P(i5, 4);
                            objA0G4 = C11000Sk.A0G(c11000Sk);
                            if (!zA1P || objA0G4 == obj) {
                                objA0G4 = new C36486HVd(2, c4d0, function0, jycA00);
                                C11000Sk.A0n(c11000Sk, objA0G4);
                            }
                            function1 = (Function1) objA0G4;
                            if (i4 > 2048 || !interfaceC10960Sg.AEg(jycA00)) {
                                boolean z8 = (iA07 & 3072) == 2048;
                                zAEi3 = z8 | interfaceC10960Sg.AEi(c4d0) | AnonymousClass001.A1P(i5, 4);
                                objA0G5 = C11000Sk.A0G(c11000Sk);
                                if (!zAEi3 || objA0G5 == obj) {
                                    objA0G5 = new HU8(23, function0, c4d0, jycA00);
                                    C11000Sk.A0n(c11000Sk, objA0G5);
                                }
                                A03(interfaceC10960Sg, c58441TFw2, (Function0) objA0G5, AbstractC58461THe.A00(interfaceC10960Sg, new U47(ucc2, interfaceC60085U7fA00, jycA00, function02, function1, function23, function24, function3, c4d0, f2, jA02, j, z3), -1128285872), ((iA08 << 3) & 112) | 384);
                                if (((JBB) jycA00.A03.A03.getValue()).A00.containsKey(EnumC39778Iul.A02)) {
                                    interfaceC10960Sg.DCf(-1767049881);
                                } else {
                                    interfaceC10960Sg.DCf(-1767105619);
                                    if (i4 <= 2048 || !interfaceC10960Sg.AEg(jycA00)) {
                                        boolean z9 = (iA07 & 3072) == 2048;
                                        Object objA0G6 = C11000Sk.A0G(c11000Sk);
                                        if (z9 || objA0G6 == obj) {
                                            objA0G6 = new C36563HYq(jycA00, null, 33);
                                            C11000Sk.A0n(c11000Sk, objA0G6);
                                        }
                                        TUE.A02(interfaceC10960Sg, jycA00, (Function2) objA0G6);
                                    }
                                }
                                C11000Sk.A0p(c11000Sk, false);
                            }
                        }
                    }
                }
            } else {
                interfaceC10960Sg.DB8();
                if ((i3 & 8) != 0) {
                    iA07 &= -7169;
                }
                if ((i3 & 64) != 0) {
                    iA07 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    iA07 &= -29360129;
                }
                if ((i3 & 512) != 0) {
                    iA07 &= -1879048193;
                }
                if ((i3 & 1024) != 0) {
                    iA08 &= -15;
                }
                interfaceC10960Sg.ARK();
                typ = new TYP(null, 0.9f, 700.0f);
                typ2 = new TYP(null, 0.9f, 700.0f);
                typ3 = new TYP(null, 1.0f, 3800.0f);
                i4 = (iA07 & 7168) ^ 3072;
                if (i4 > 2048) {
                    if ((iA07 & 3072) == 2048) {
                    }
                    c11000Sk = (C11000Sk) interfaceC10960Sg;
                    objA0G = C11000Sk.A0G(c11000Sk);
                    if (!z2) {
                        objA0G = new C22687Apn(32, typ3, typ2, typ, jycA00);
                        C11000Sk.A0n(c11000Sk, objA0G);
                        c11000Sk.A0N.A0Z((Function0) objA0G);
                        objA0G2 = C11000Sk.A0G(c11000Sk);
                        obj = C10950Sf.A00;
                        if (objA0G2 == obj) {
                        }
                        c4d0 = (C4D0) objA0G2;
                        if (i4 > 2048) {
                            if ((iA07 & 3072) == 2048) {
                            }
                            i5 = iA07 & 14;
                            zAEi = z6 | interfaceC10960Sg.AEi(c4d0) | AnonymousClass001.A1P(i5, 4);
                            objA0G3 = C11000Sk.A0G(c11000Sk);
                            if (!zAEi) {
                                objA0G3 = new HU8(24, function0, c4d0, jycA00);
                                C11000Sk.A0n(c11000Sk, objA0G3);
                                function02 = (Function0) objA0G3;
                                zAEi2 = interfaceC10960Sg.AEi(c4d0);
                                if (i4 > 2048) {
                                    if ((iA07 & 3072) == 2048) {
                                    }
                                    zA1P = z7 | zAEi2 | AnonymousClass001.A1P(i5, 4);
                                    objA0G4 = C11000Sk.A0G(c11000Sk);
                                    if (!zA1P) {
                                        objA0G4 = new C36486HVd(2, c4d0, function0, jycA00);
                                        C11000Sk.A0n(c11000Sk, objA0G4);
                                        function1 = (Function1) objA0G4;
                                        if (i4 > 2048) {
                                            if ((iA07 & 3072) == 2048) {
                                            }
                                            zAEi3 = z8 | interfaceC10960Sg.AEi(c4d0) | AnonymousClass001.A1P(i5, 4);
                                            objA0G5 = C11000Sk.A0G(c11000Sk);
                                            if (!zAEi3) {
                                                objA0G5 = new HU8(23, function0, c4d0, jycA00);
                                                C11000Sk.A0n(c11000Sk, objA0G5);
                                                A03(interfaceC10960Sg, c58441TFw2, (Function0) objA0G5, AbstractC58461THe.A00(interfaceC10960Sg, new U47(ucc2, interfaceC60085U7fA00, jycA00, function02, function1, function23, function24, function3, c4d0, f2, jA02, j, z3), -1128285872), ((iA08 << 3) & 112) | 384);
                                                if (((JBB) jycA00.A03.A03.getValue()).A00.containsKey(EnumC39778Iul.A02)) {
                                                }
                                                C11000Sk.A0p(c11000Sk, false);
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
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U4B(ucc2, interfaceC60085U7fA00, c58441TFw2, jycA00, function0, function23, function24, function3, f2, i, i2, i3, j, jA02, z3));
        }
    }

    public static final void A03(InterfaceC10960Sg interfaceC10960Sg, C58441TFw c58441TFw, Function0 function0, Function2 function2, int i) {
        boolean zA1a = AbstractC22361AkM.A1a(function0, c58441TFw, function2);
        interfaceC10960Sg.DCg(-49050567);
        int iA07 = (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, function0) | i : i;
        if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, c58441TFw);
        }
        if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A09(interfaceC10960Sg, function2);
        }
        if ((iA07 & 147) == 146 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            View view = (View) TUZ.A04(c11000Sk, AndroidCompositionLocals_androidKt.A02);
            InterfaceC60178UCi interfaceC60178UCi = (InterfaceC60178UCi) TUZ.A04(c11000Sk, TRj.A00);
            EnumC56738STv enumC56738STv = (EnumC56738STv) TUZ.A04(c11000Sk, TRj.A05);
            C10980Si c10980SiACa = interfaceC10960Sg.ACa();
            MutableState mutableStateA00 = AbstractC57376SmG.A00(interfaceC10960Sg, function2);
            Object[] objArr = new Object[0];
            Object objA0G = C11000Sk.A0G(c11000Sk);
            Object obj = C10950Sf.A00;
            if (objA0G == obj) {
                objA0G = U23.A00;
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, 0);
            U9A u9a = AbstractC57756Sue.A00;
            C24750yX.A0K(u9a, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>");
            Object objA00 = AbstractC57380SmK.A00(interfaceC10960Sg, u9a, (Function0) objA0G, objArrCopyOf);
            boolean zA1R = AbstractC56225RyY.A1R(interfaceC10960Sg, view, interfaceC60178UCi);
            Object objA0G2 = C11000Sk.A0G(c11000Sk);
            Object obj2 = objA0G2;
            if (zA1R || objA0G2 == obj) {
                C24750yX.A0F(objA00);
                AbstractC22361AkM.A0y(3, view, enumC56738STv, interfaceC60178UCi);
                C24750yX.A0G(objA00, 6);
                DialogC37351HoZ dialogC37351HoZ = new DialogC37351HoZ(new ContextThemeWrapper(view.getContext(), C01942._name_removed__res_0x7f1f0111), 0);
                dialogC37351HoZ.A02 = function0;
                dialogC37351HoZ.A01 = c58441TFw;
                Window window = dialogC37351HoZ.getWindow();
                if (window == null) {
                    throw AnonymousClass001.A0P("Dialog has no window");
                }
                window.requestFeature(zA1a ? 1 : 0);
                window.setBackgroundDrawableResource(R.color.transparent);
                C0Kh.A00(window, false);
                Context context = dialogC37351HoZ.getContext();
                C24750yX.A0C(context);
                S82 s82 = new S82(context);
                s82.A00 = window;
                s82.A01 = AbstractC58634Ta7.A03(T8I.A00);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                s82.setTag(com.facebook.orca.R.id._name_removed__res_0x7f0b052a, AnonymousClass001.A0Z(objA00, "Dialog:", AnonymousClass001.A0k()));
                s82.setClipChildren(false);
                s82.setElevation(interfaceC60178UCi.DFA(8.0f));
                s82.setOutlineProvider(new HU7(9));
                dialogC37351HoZ.A00 = s82;
                dialogC37351HoZ.setContentView(s82);
                s82.setTag(com.facebook.orca.R.id._name_removed__res_0x7f0b1872, ViewTreeLifecycleOwner.get(view));
                s82.setTag(com.facebook.orca.R.id._name_removed__res_0x7f0b1875, ViewTreeViewModelStoreOwner.get(view));
                s82.setTag(com.facebook.orca.R.id._name_removed__res_0x7f0b1874, AbstractC57436SnG.A00(view));
                dialogC37351HoZ.A05(enumC56738STv, dialogC37351HoZ.A02);
                C11670Vf c11670Vf = new C11670Vf(window.getDecorView(), window);
                c11670Vf.A02(c58441TFw.A02);
                c11670Vf.A01(c58441TFw.A01);
                C08B c08b = ((C0RW) dialogC37351HoZ).A01;
                C36872Heh c36872Heh = new C36872Heh(dialogC37351HoZ, 35);
                C24750yX.A0G(c08b, 0);
                c08b.A06(new C17Q(c36872Heh), dialogC37351HoZ);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C59874Tz5 c59874Tz5A01 = AbstractC58461THe.A01(new C36628Had(mutableStateA00, 6), 403870508, zA1a);
                S82 s822 = dialogC37351HoZ.A00;
                s822.A05(c10980SiACa);
                s822.A01.D60(c59874Tz5A01);
                s822.A02 = zA1a;
                if (((AbstractC56363S3h) s822).A02 == null && !s822.isAttachedToWindow()) {
                    throw AnonymousClass001.A0P("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
                }
                AbstractC56363S3h.A01(s822);
                C11000Sk.A0n(c11000Sk, dialogC37351HoZ);
                obj2 = dialogC37351HoZ;
            }
            boolean zAEi = interfaceC10960Sg.AEi(obj2);
            Object objA0G3 = C11000Sk.A0G(c11000Sk);
            if (zAEi || objA0G3 == obj) {
                objA0G3 = new C36872Heh(obj2, 38);
                C11000Sk.A0n(c11000Sk, objA0G3);
            }
            TUE.A01(interfaceC10960Sg, obj2, (Function1) objA0G3);
            boolean zAEi2 = interfaceC10960Sg.AEi(obj2) | AnonymousClass001.A1P(iA07 & 14, 4) | interfaceC10960Sg.AEg(enumC56738STv);
            Object objA0G4 = C11000Sk.A0G(c11000Sk);
            if (zAEi2 || objA0G4 == obj) {
                objA0G4 = new HU8(27, obj2, enumC56738STv, function0);
                C11000Sk.A0n(c11000Sk, objA0G4);
            }
            c11000Sk.A0N.A0Z((Function0) objA0G4);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new E48(i, 5, function0, c58441TFw, function2));
        }
    }

    public static final void A04(InterfaceC10960Sg interfaceC10960Sg, Function0 function0, int i, long j, boolean z) {
        UCC uccA00;
        interfaceC10960Sg.DCg(1208324758);
        int iA0C = (i & 6) == 0 ? AbstractC56225RyY.A0C(interfaceC10960Sg.AEf(j) ? 1 : 0) | i : i;
        if ((i & 48) == 0) {
            iA0C |= AbstractC56226RyZ.A08(interfaceC10960Sg, function0);
        }
        if ((i & 384) == 0) {
            iA0C |= AbstractC56226RyZ.A0H(interfaceC10960Sg, z);
        }
        if ((iA0C & 147) == 146 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (j != 16) {
                interfaceC10960Sg.DCf(-1046747742);
                float f = z ? 1.0f : 0.0f;
                TYP typ = new TYP(null, 1.0f, 1600.0f);
                TYP typ2 = AbstractC58510TKf.A00;
                interfaceC10960Sg.DCf(1144218757);
                C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                C11000Sk.A0p(c11000Sk, false);
                Object objA00 = AbstractC58510TKf.A00(typ, AbstractC58511TKg.A02, interfaceC10960Sg, Float.valueOf(f), Float.valueOf(0.01f), 0);
                String strA00 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132019378);
                if (z) {
                    interfaceC10960Sg.DCf(-1046448189);
                    int i2 = iA0C & 112;
                    boolean zA1P = AnonymousClass001.A1P(i2, 32);
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    if (zA1P || objA0G == C10950Sf.A00) {
                        objA0G = new C58679Tar(function0, 3);
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    TCs tCs = AbstractC57763Sul.A00;
                    SuspendPointerInputElement suspendPointerInputElement = new SuspendPointerInputElement();
                    suspendPointerInputElement.A01 = function0;
                    suspendPointerInputElement.A00 = (PointerInputEventHandler) objA0G;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    boolean zA1P2 = AnonymousClass001.A1P(i2, 32) | interfaceC10960Sg.AEg(strA00);
                    Object objA0G2 = C11000Sk.A0G(c11000Sk);
                    if (zA1P2 || objA0G2 == C10950Sf.A00) {
                        objA0G2 = new C22481AmL(strA00, function0, 44);
                        C11000Sk.A0n(c11000Sk, objA0G2);
                    }
                    uccA00 = AbstractC58484TIv.A00(suspendPointerInputElement, (Function1) objA0G2, true);
                    C11000Sk.A0p(c11000Sk, false);
                } else {
                    interfaceC10960Sg.DCf(-1046059790);
                    C11000Sk.A0p(c11000Sk, false);
                    uccA00 = UCC.A00;
                }
                UCC uccDEr = TUN.A01.DEr(uccA00);
                boolean zAEg = interfaceC10960Sg.AEg(objA00) | ((iA0C & 14) == 4);
                Object objA0G3 = C11000Sk.A0G(c11000Sk);
                if (zAEg || objA0G3 == C10950Sf.A00) {
                    objA0G3 = new C29705Dwy(j, objA00, 10);
                    C11000Sk.A0n(c11000Sk, objA0G3);
                }
                AbstractC57348Slo.A00(interfaceC10960Sg, uccDEr, (Function1) objA0G3, 0);
            } else {
                interfaceC10960Sg.DCf(-1045903984);
            }
            AbstractC56225RyY.A1H(interfaceC10960Sg);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U3W(function0, i, j, z));
        }
    }
}
