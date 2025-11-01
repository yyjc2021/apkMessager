package p000X;

import androidx.compose.foundation.CombinedClickableElement;
import androidx.compose.p002ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p002ui.input.pointer.SuspendPointerInputElement;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U45 extends C0RQ implements Function2 {
    public final /* synthetic */ SZ0 $border = null;
    public final /* synthetic */ long $color;
    public final /* synthetic */ Function2 $content;
    public final /* synthetic */ float $elevation;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ InterfaceC60043U5d $indication;
    public final /* synthetic */ InterfaceC60160UBq $interactionSource;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ Function0 $onClick;
    public final /* synthetic */ Function0 $onLongClick;
    public final /* synthetic */ InterfaceC60085U7f $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U45(InterfaceC60043U5d interfaceC60043U5d, InterfaceC60160UBq interfaceC60160UBq, UCC ucc, InterfaceC60085U7f interfaceC60085U7f, Function0 function0, Function0 function02, Function2 function2, float f, long j, boolean z) {
        super(2);
        this.$modifier = ucc;
        this.$elevation = f;
        this.$shape = interfaceC60085U7f;
        this.$color = j;
        this.$onClick = function0;
        this.$interactionSource = interfaceC60160UBq;
        this.$indication = interfaceC60043U5d;
        this.$enabled = z;
        this.$onLongClick = function02;
        this.$content = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        UCC uccA0X;
        UCC uccA02;
        InterfaceC60159UBo interfaceC60159UBo;
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
        if (AbstractC22355AkG.A02(obj2) == 2 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            UCC ucc = this.$modifier;
            float f = this.$elevation;
            int iCompare = Float.compare(f, 0.0f);
            C58641TaE c58641TaE = UCC.A00;
            C58641TaE c58641TaE2 = c58641TaE;
            if (iCompare > 0) {
                InterfaceC60085U7f interfaceC60085U7f = this.$shape;
                long j = AbstractC57759Suh.A00;
                ShadowGraphicsLayerElement shadowGraphicsLayerElement = new ShadowGraphicsLayerElement();
                shadowGraphicsLayerElement.A00 = f;
                shadowGraphicsLayerElement.A03 = interfaceC60085U7f;
                shadowGraphicsLayerElement.A01 = j;
                shadowGraphicsLayerElement.A02 = j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c58641TaE2 = shadowGraphicsLayerElement;
            }
            UCC uccA00 = AbstractC57347Sln.A00(ucc.DEr(c58641TaE2).DEr(c58641TaE), this.$shape, this.$color);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            Object obj3 = C10950Sf.A00;
            if (objA0G == obj3) {
                objA0G = U3J.A00;
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            UCC uccA002 = AbstractC57385SmP.A00(AbstractC58484TIv.A00(uccA00, (Function1) objA0G, false), this.$shape);
            if (this.$onClick != null) {
                interfaceC10960Sg.DCf(-447800285);
                Object objA0G2 = C11000Sk.A0G(c11000Sk);
                if (objA0G2 == obj3) {
                    objA0G2 = U3K.A00;
                    C11000Sk.A0n(c11000Sk, objA0G2);
                }
                UCC uccA003 = AbstractC58484TIv.A00(c58641TaE, (Function1) objA0G2, true);
                InterfaceC60160UBq interfaceC60160UBq = this.$interactionSource;
                InterfaceC60043U5d interfaceC60043U5d = this.$indication;
                boolean z = this.$enabled;
                TGG tgg = new TGG(0);
                Function0 function0 = this.$onLongClick;
                Function0 function02 = this.$onClick;
                if (interfaceC60043U5d instanceof InterfaceC60159UBo) {
                    interfaceC60159UBo = (InterfaceC60159UBo) interfaceC60043U5d;
                } else if (interfaceC60043U5d == null) {
                    interfaceC60159UBo = null;
                } else {
                    if (interfaceC60160UBq != null) {
                        uccA02 = TIY.A00(interfaceC60043U5d, interfaceC60160UBq, c58641TaE).DEr(new CombinedClickableElement(null, interfaceC60160UBq, tgg, function02, function0, false, z));
                    } else {
                        uccA02 = TNd.A02(c58641TaE, AbstractC57772Suu.A00, new C59876Tz7(interfaceC60043U5d, tgg, function02, function0, z));
                    }
                    uccA0X = uccA003.DEr(uccA02);
                }
                uccA02 = new CombinedClickableElement(interfaceC60159UBo, interfaceC60160UBq, tgg, function02, function0, false, z);
                uccA0X = uccA003.DEr(uccA02);
            } else {
                interfaceC10960Sg.DCf(-447295853);
                Object objA0G3 = C11000Sk.A0G(c11000Sk);
                if (objA0G3 == obj3) {
                    objA0G3 = U3L.A00;
                    C11000Sk.A0n(c11000Sk, objA0G3);
                }
                UCC uccA004 = AbstractC58484TIv.A00(c58641TaE, (Function1) objA0G3, false);
                C0Es c0Es = C0Es.A00;
                Object objA0G4 = C11000Sk.A0G(c11000Sk);
                if (objA0G4 == obj3) {
                    objA0G4 = C58680Tas.A00;
                    C11000Sk.A0n(c11000Sk, objA0G4);
                }
                TCs tCs = AbstractC57763Sul.A00;
                SuspendPointerInputElement suspendPointerInputElement = new SuspendPointerInputElement();
                suspendPointerInputElement.A01 = c0Es;
                suspendPointerInputElement.A00 = (PointerInputEventHandler) objA0G4;
                uccA0X = AbstractC56225RyY.A0X(uccA004, suspendPointerInputElement);
            }
            C11000Sk.A0p(c11000Sk, false);
            UCC uccDEr = uccA002.DEr(uccA0X);
            Function2 function2 = this.$content;
            InterfaceC60140UAg interfaceC60140UAgA01 = AbstractC58569TUj.A01(C58514TKj.A0C, true);
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccDEr);
            Function0 function03 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function03);
            TNb.A01(interfaceC10960Sg, interfaceC60140UAgA01, ue0A09);
            Function2 function22 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function22, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA01);
            AbstractC56224RyX.A1L(interfaceC10960Sg, function2, 0);
            C11000Sk.A0p(c11000Sk, true);
        }
        return C0Es.A00;
    }
}
