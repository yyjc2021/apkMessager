package p000X;

import androidx.compose.foundation.BackgroundElement;
import androidx.compose.foundation.ClickableElement;
import androidx.compose.foundation.CombinedClickableElement;
import androidx.compose.foundation.HoverableElement;
import androidx.compose.foundation.HoverableNode;
import androidx.compose.foundation.IndicationModifierElement;
import androidx.compose.foundation.ScrollingContainerElement;
import androidx.compose.foundation.ScrollingLayoutElement;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.DraggableElement;
import androidx.compose.foundation.layout.AspectRatioElement;
import androidx.compose.foundation.layout.BoxChildDataElement;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.IntrinsicWidthElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetElement;
import androidx.compose.foundation.layout.PaddingElement;
import androidx.compose.foundation.layout.PaddingValuesElement;
import androidx.compose.foundation.layout.SizeElement;
import androidx.compose.foundation.layout.UnspecifiedConstraintsElement;
import androidx.compose.foundation.layout.WrapContentElement;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierElement;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifier;
import androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement;
import androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode;
import androidx.compose.foundation.selection.SelectableElement;
import androidx.compose.foundation.selection.ToggleableElement;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.p002ui.Alignment;
import androidx.compose.p002ui.ZIndexElement;
import androidx.compose.p002ui.draw.DrawBehindElement;
import androidx.compose.p002ui.draw.DrawWithContentElement;
import androidx.compose.p002ui.draw.PainterElement;
import androidx.compose.p002ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.p002ui.graphics.BlockGraphicsLayerElement;
import androidx.compose.p002ui.graphics.GraphicsLayerElement;
import androidx.compose.p002ui.input.key.KeyInputElement;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollElement;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.p002ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p002ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.p002ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.p002ui.layout.OnGloballyPositionedElement;
import androidx.compose.p002ui.layout.OnSizeChangedModifier;
import androidx.compose.p002ui.layout.RulerProviderModifierElement;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.p002ui.platform.AndroidComposeView$bringIntoViewNode$1;
import androidx.compose.p002ui.semantics.AppendedSemanticsElement;
import androidx.compose.p002ui.semantics.ClearAndSetSemanticsElement;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import com.meta.compose.material3.bottomsheet.DraggableAnchorsElement;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.TaC */
/* loaded from: classes11.dex */
public abstract class AbstractC58639TaC implements UCB {
    public static WrapContentElement A00(Integer num, Object obj, int i) {
        C59832TyO c59832TyO = new C59832TyO(obj, i);
        WrapContentElement wrapContentElement = new WrapContentElement();
        wrapContentElement.A00 = num;
        wrapContentElement.A02 = c59832TyO;
        wrapContentElement.A01 = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return wrapContentElement;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC58722TbZ A01() {
        Function1 function1A00;
        S43 s43;
        boolean z;
        Function1 function1;
        boolean z2;
        if (this instanceof DraggableAnchorsElement) {
            DraggableAnchorsElement draggableAnchorsElement = (DraggableAnchorsElement) this;
            AnchoredDraggableState anchoredDraggableState = draggableAnchorsElement.A01;
            Function2 function2 = draggableAnchorsElement.A02;
            EnumC56735STs enumC56735STs = draggableAnchorsElement.A00;
            C18Q.A0W(anchoredDraggableState, function2, enumC56735STs);
            S5t s5t = new S5t();
            s5t.A01 = anchoredDraggableState;
            s5t.A02 = function2;
            s5t.A00 = enumC56735STs;
            return s5t;
        }
        if (this instanceof ClearAndSetSemanticsElement) {
            function1 = ((ClearAndSetSemanticsElement) this).A00;
            z = false;
            z2 = true;
        } else {
            if (!(this instanceof AppendedSemanticsElement)) {
                if (this instanceof AndroidComposeView$bringIntoViewNode$1) {
                    AndroidComposeView androidComposeView = ((AndroidComposeView$bringIntoViewNode$1) this).A00;
                    S6N s6n = new S6N();
                    s6n.A00 = androidComposeView;
                    return s6n;
                }
                if (this instanceof RulerProviderModifierElement) {
                    RunnableC37414Hq7 runnableC37414Hq7 = ((RulerProviderModifierElement) this).A00;
                    S67 s67 = new S67();
                    s67.A00 = runnableC37414Hq7;
                    s67.A01 = new C43772Kku(4, s67, runnableC37414Hq7);
                    s43 = s67;
                } else {
                    if (this instanceof OnSizeChangedModifier) {
                        Function1 function12 = ((OnSizeChangedModifier) this).A00;
                        C56416S5k c56416S5k = new C56416S5k();
                        c56416S5k.A01 = function12;
                        c56416S5k.A00 = ((-2147483648L) << 32) | 2147483648L;
                        return c56416S5k;
                    }
                    if (this instanceof OnGloballyPositionedElement) {
                        Function1 function13 = ((OnGloballyPositionedElement) this).A00;
                        C56415S5j c56415S5j = new C56415S5j();
                        c56415S5j.A00 = function13;
                        return c56415S5j;
                    }
                    if (this instanceof SuspendPointerInputElement) {
                        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) this;
                        return new S6O(suspendPointerInputElement.A00, suspendPointerInputElement.A01);
                    }
                    if (this instanceof PointerHoverIconModifierElement) {
                        InterfaceC56034Rui interfaceC56034Rui = ((PointerHoverIconModifierElement) this).A00;
                        S6C s6c = new S6C();
                        s6c.A00 = interfaceC56034Rui;
                        return s6c;
                    }
                    if (!(this instanceof NestedScrollElement)) {
                        if (this instanceof KeyInputElement) {
                            Function1 function14 = ((KeyInputElement) this).A00;
                            C56409S5d c56409S5d = new C56409S5d();
                            c56409S5d.A00 = function14;
                            return c56409S5d;
                        }
                        if (this instanceof GraphicsLayerElement) {
                            GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) this;
                            float f = graphicsLayerElement.A02;
                            float f2 = graphicsLayerElement.A03;
                            float f3 = graphicsLayerElement.A00;
                            float f4 = graphicsLayerElement.A01;
                            long j = graphicsLayerElement.A07;
                            InterfaceC60085U7f interfaceC60085U7f = graphicsLayerElement.A08;
                            boolean z3 = graphicsLayerElement.A09;
                            long j2 = graphicsLayerElement.A05;
                            long j3 = graphicsLayerElement.A06;
                            int i = graphicsLayerElement.A04;
                            S64 s64 = new S64();
                            s64.A02 = f;
                            s64.A03 = f2;
                            s64.A00 = f3;
                            s64.A01 = f4;
                            s64.A07 = j;
                            s64.A08 = interfaceC60085U7f;
                            s64.A0A = z3;
                            s64.A05 = j2;
                            s64.A06 = j3;
                            s64.A04 = i;
                            s64.A09 = U3P.A00(s64, 9);
                            return s64;
                        }
                        if (this instanceof BlockGraphicsLayerElement) {
                            function1A00 = ((BlockGraphicsLayerElement) this).A00;
                        } else if (this instanceof ShadowGraphicsLayerElement) {
                            function1A00 = U3P.A00(this, 8);
                        } else {
                            if (this instanceof PainterElement) {
                                PainterElement painterElement = (PainterElement) this;
                                THC thc = painterElement.A03;
                                boolean z4 = painterElement.A05;
                                Alignment alignment = painterElement.A01;
                                UBR ubr = painterElement.A04;
                                float f5 = painterElement.A00;
                                AbstractC57097Sdo abstractC57097Sdo = painterElement.A02;
                                S60 s60 = new S60();
                                s60.A03 = thc;
                                s60.A05 = z4;
                                s60.A01 = alignment;
                                s60.A04 = ubr;
                                s60.A00 = f5;
                                s60.A02 = abstractC57097Sdo;
                                return s60;
                            }
                            if (this instanceof DrawWithContentElement) {
                                Function1 function15 = ((DrawWithContentElement) this).A00;
                                C56412S5g c56412S5g = new C56412S5g();
                                c56412S5g.A00 = function15;
                                return c56412S5g;
                            }
                            if (this instanceof DrawBehindElement) {
                                Function1 function16 = ((DrawBehindElement) this).A00;
                                C56411S5f c56411S5f = new C56411S5f();
                                c56411S5f.A00 = function16;
                                return c56411S5f;
                            }
                            if (this instanceof ZIndexElement) {
                                float f6 = ((ZIndexElement) this).A00;
                                C56423S5v c56423S5v = new C56423S5v();
                                c56423S5v.A00 = f6;
                                return c56423S5v;
                            }
                            if (this instanceof TextStringSimpleElement) {
                                TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) this;
                                String str = textStringSimpleElement.A06;
                                TNE tne = textStringSimpleElement.A04;
                                U6H u6h = textStringSimpleElement.A05;
                                int i2 = textStringSimpleElement.A02;
                                boolean z5 = textStringSimpleElement.A07;
                                int i3 = textStringSimpleElement.A00;
                                int i4 = textStringSimpleElement.A01;
                                U7d u7d = textStringSimpleElement.A03;
                                S65 s65 = new S65();
                                s65.A07 = str;
                                s65.A05 = tne;
                                s65.A06 = u6h;
                                s65.A02 = i2;
                                s65.A09 = z5;
                                s65.A00 = i3;
                                s65.A01 = i4;
                                s65.A04 = u7d;
                                return s65;
                            }
                            if (this instanceof TextAnnotatedStringElement) {
                                TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) this;
                                C59557TsM c59557TsM = textAnnotatedStringElement.A04;
                                TNE tne2 = textAnnotatedStringElement.A05;
                                U6H u6h2 = textAnnotatedStringElement.A06;
                                Function1 function17 = textAnnotatedStringElement.A0A;
                                int i5 = textAnnotatedStringElement.A02;
                                boolean z6 = textAnnotatedStringElement.A0B;
                                int i6 = textAnnotatedStringElement.A00;
                                int i7 = textAnnotatedStringElement.A01;
                                List list = textAnnotatedStringElement.A07;
                                Function1 function18 = textAnnotatedStringElement.A08;
                                U7d u7d2 = textAnnotatedStringElement.A03;
                                Function1 function19 = textAnnotatedStringElement.A09;
                                S66 s66 = new S66();
                                s66.A05 = c59557TsM;
                                s66.A06 = tne2;
                                s66.A07 = u6h2;
                                s66.A0B = function17;
                                s66.A02 = i5;
                                s66.A0D = z6;
                                s66.A00 = i6;
                                s66.A01 = i7;
                                s66.A08 = list;
                                s66.A09 = function18;
                                s66.A04 = u7d2;
                                s66.A0A = function19;
                                return s66;
                            }
                            if (this instanceof ToggleableElement) {
                                ToggleableElement toggleableElement = (ToggleableElement) this;
                                final boolean z7 = toggleableElement.A04;
                                boolean z8 = toggleableElement.A03;
                                boolean z9 = toggleableElement.A02;
                                TGG tgg = toggleableElement.A00;
                                final Function1 function110 = toggleableElement.A01;
                                S45 s45 = new S45(null, null, tgg, new Function0() { // from class: X.Tyf
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        function110.invoke(Boolean.valueOf(!z7));
                                        return C0Es.A00;
                                    }
                                }, z8, z9);
                                s45.A02 = z7;
                                s45.A01 = function110;
                                s45.A00 = C59819TyB.A00(s45, 19);
                                s43 = s45;
                            } else {
                                if (this instanceof SelectableElement) {
                                    SelectableElement selectableElement = (SelectableElement) this;
                                    boolean z10 = selectableElement.A02;
                                    S44 s44 = new S44(null, null, null, selectableElement.A00, selectableElement.A03, selectableElement.A01);
                                    s44.A00 = z10;
                                    return s44;
                                }
                                if (this instanceof TraversablePrefetchStateModifierElement) {
                                    TDQ tdq = ((TraversablePrefetchStateModifierElement) this).A00;
                                    TraversablePrefetchStateNode traversablePrefetchStateNode = new TraversablePrefetchStateNode();
                                    traversablePrefetchStateNode.A00 = tdq;
                                    return traversablePrefetchStateNode;
                                }
                                if (this instanceof LazyLayoutSemanticsModifier) {
                                    LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) this;
                                    Function0 function0 = lazyLayoutSemanticsModifier.A02;
                                    InterfaceC60060U5u interfaceC60060U5u = lazyLayoutSemanticsModifier.A01;
                                    EnumC56735STs enumC56735STs2 = lazyLayoutSemanticsModifier.A00;
                                    boolean z11 = lazyLayoutSemanticsModifier.A04;
                                    boolean z12 = lazyLayoutSemanticsModifier.A03;
                                    S6G s6g = new S6G();
                                    s6g.A02 = function0;
                                    s6g.A01 = interfaceC60060U5u;
                                    s6g.A00 = enumC56735STs2;
                                    s6g.A05 = z11;
                                    s6g.A04 = z12;
                                    s6g.A03 = C59831TyN.A00(s6g, 18);
                                    S6G.A00(s6g);
                                    s43 = s6g;
                                } else {
                                    if (this instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) {
                                        TS9 ts9 = ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) this).A00;
                                        C56414S5i c56414S5i = new C56414S5i();
                                        c56414S5i.A00 = ts9;
                                        return c56414S5i;
                                    }
                                    if (this instanceof LazyLayoutBeyondBoundsModifierElement) {
                                        LazyLayoutBeyondBoundsModifierElement lazyLayoutBeyondBoundsModifierElement = (LazyLayoutBeyondBoundsModifierElement) this;
                                        InterfaceC60056U5q interfaceC60056U5q = lazyLayoutBeyondBoundsModifierElement.A02;
                                        C58319T9l c58319T9l = lazyLayoutBeyondBoundsModifierElement.A01;
                                        boolean z13 = lazyLayoutBeyondBoundsModifierElement.A03;
                                        EnumC56735STs enumC56735STs3 = lazyLayoutBeyondBoundsModifierElement.A00;
                                        C56427S5z c56427S5z = new C56427S5z();
                                        c56427S5z.A02 = interfaceC60056U5q;
                                        c56427S5z.A01 = c58319T9l;
                                        c56427S5z.A03 = z13;
                                        c56427S5z.A00 = enumC56735STs3;
                                        return c56427S5z;
                                    }
                                    if (this instanceof WrapContentElement) {
                                        WrapContentElement wrapContentElement = (WrapContentElement) this;
                                        Integer num = wrapContentElement.A00;
                                        Function2 function22 = wrapContentElement.A02;
                                        C56421S5r c56421S5r = new C56421S5r();
                                        c56421S5r.A00 = num;
                                        c56421S5r.A01 = function22;
                                        return c56421S5r;
                                    }
                                    if (this instanceof UnspecifiedConstraintsElement) {
                                        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) this;
                                        float f7 = unspecifiedConstraintsElement.A01;
                                        float f8 = unspecifiedConstraintsElement.A00;
                                        S5q s5q = new S5q();
                                        s5q.A01 = f7;
                                        s5q.A00 = f8;
                                        return s5q;
                                    }
                                    if (this instanceof SizeElement) {
                                        SizeElement sizeElement = (SizeElement) this;
                                        float f9 = sizeElement.A03;
                                        float f10 = sizeElement.A02;
                                        float f11 = sizeElement.A01;
                                        float f12 = sizeElement.A00;
                                        boolean z14 = sizeElement.A05;
                                        C56426S5y c56426S5y = new C56426S5y();
                                        c56426S5y.A03 = f9;
                                        c56426S5y.A02 = f10;
                                        c56426S5y.A01 = f11;
                                        c56426S5y.A00 = f12;
                                        c56426S5y.A04 = z14;
                                        return c56426S5y;
                                    }
                                    if (this instanceof PaddingValuesElement) {
                                        UBB ubb = ((PaddingValuesElement) this).A00;
                                        C56420S5o c56420S5o = new C56420S5o();
                                        c56420S5o.A00 = ubb;
                                        return c56420S5o;
                                    }
                                    if (this instanceof PaddingElement) {
                                        PaddingElement paddingElement = (PaddingElement) this;
                                        float f13 = paddingElement.A02;
                                        float f14 = paddingElement.A03;
                                        float f15 = paddingElement.A01;
                                        float f16 = paddingElement.A00;
                                        boolean z15 = paddingElement.A04;
                                        C56422S5u c56422S5u = new C56422S5u();
                                        c56422S5u.A02 = f13;
                                        c56422S5u.A03 = f14;
                                        c56422S5u.A01 = f15;
                                        c56422S5u.A00 = f16;
                                        c56422S5u.A04 = z15;
                                        return c56422S5u;
                                    }
                                    if (this instanceof OffsetElement) {
                                        OffsetElement offsetElement = (OffsetElement) this;
                                        float f17 = offsetElement.A00;
                                        float f18 = offsetElement.A01;
                                        boolean z16 = offsetElement.A02;
                                        S5s s5s = new S5s();
                                        s5s.A00 = f17;
                                        s5s.A01 = f18;
                                        s5s.A02 = z16;
                                        return s5s;
                                    }
                                    if (this instanceof LayoutWeightElement) {
                                        LayoutWeightElement layoutWeightElement = (LayoutWeightElement) this;
                                        float f19 = layoutWeightElement.A00;
                                        boolean z17 = layoutWeightElement.A01;
                                        S6A s6a = new S6A();
                                        s6a.A00 = f19;
                                        s6a.A01 = z17;
                                        return s6a;
                                    }
                                    if (this instanceof IntrinsicWidthElement) {
                                        IntrinsicWidthElement intrinsicWidthElement = (IntrinsicWidthElement) this;
                                        EnumC56736STt enumC56736STt = intrinsicWidthElement.A00;
                                        boolean z18 = intrinsicWidthElement.A02;
                                        C56425S5x c56425S5x = new C56425S5x();
                                        c56425S5x.A00 = enumC56736STt;
                                        c56425S5x.A01 = z18;
                                        return c56425S5x;
                                    }
                                    if (this instanceof HorizontalAlignElement) {
                                        InterfaceC60084U7b interfaceC60084U7b = ((HorizontalAlignElement) this).A00;
                                        S69 s69 = new S69();
                                        s69.A00 = interfaceC60084U7b;
                                        return s69;
                                    }
                                    if (this instanceof FillElement) {
                                        FillElement fillElement = (FillElement) this;
                                        Integer num2 = fillElement.A01;
                                        float f20 = fillElement.A00;
                                        S5p s5p = new S5p();
                                        s5p.A01 = num2;
                                        s5p.A00 = f20;
                                        return s5p;
                                    }
                                    if (this instanceof BoxChildDataElement) {
                                        Alignment alignment2 = ((BoxChildDataElement) this).A00;
                                        S68 s68 = new S68();
                                        s68.A00 = alignment2;
                                        return s68;
                                    }
                                    if (this instanceof AspectRatioElement) {
                                        float f21 = ((AspectRatioElement) this).A00;
                                        C56424S5w c56424S5w = new C56424S5w();
                                        c56424S5w.A00 = f21;
                                        return c56424S5w;
                                    }
                                    if (this instanceof DraggableElement) {
                                        DraggableElement draggableElement = (DraggableElement) this;
                                        InterfaceC60045U5f interfaceC60045U5f = draggableElement.A00;
                                        Function1 function111 = DraggableElement.A06;
                                        EnumC56735STs enumC56735STs4 = draggableElement.A01;
                                        boolean z19 = draggableElement.A04;
                                        boolean z20 = draggableElement.A05;
                                        Function3 function3 = draggableElement.A02;
                                        Function3 function32 = draggableElement.A03;
                                        S49 s49 = new S49();
                                        ((DragGestureNode) s49).A01 = enumC56735STs4;
                                        ((DragGestureNode) s49).A04 = function111;
                                        ((DragGestureNode) s49).A06 = z19;
                                        ((DragGestureNode) s49).A02 = null;
                                        ((DragGestureNode) s49).A03 = C59831TyN.A00(s49, 5);
                                        ((DragGestureNode) s49).A00 = 0L;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        s49.A00 = interfaceC60045U5f;
                                        s49.A01 = enumC56735STs4;
                                        s49.A04 = z20;
                                        s49.A02 = function3;
                                        s49.A03 = function32;
                                        return s49;
                                    }
                                    if (this instanceof ScrollingLayoutElement) {
                                        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) this;
                                        C58593TYq c58593TYq = scrollingLayoutElement.A00;
                                        boolean z21 = scrollingLayoutElement.A01;
                                        S62 s62 = new S62();
                                        s62.A00 = c58593TYq;
                                        s62.A01 = z21;
                                        return s62;
                                    }
                                    if (this instanceof ScrollingContainerElement) {
                                        ScrollingContainerElement scrollingContainerElement = (ScrollingContainerElement) this;
                                        InterfaceC60138UAd interfaceC60138UAd = scrollingContainerElement.A03;
                                        EnumC56735STs enumC56735STs5 = scrollingContainerElement.A02;
                                        boolean z22 = scrollingContainerElement.A05;
                                        boolean z23 = scrollingContainerElement.A06;
                                        InterfaceC60047U5h interfaceC60047U5h = scrollingContainerElement.A01;
                                        InterfaceC60160UBq interfaceC60160UBq = scrollingContainerElement.A04;
                                        boolean z24 = scrollingContainerElement.A07;
                                        U7J u7j = scrollingContainerElement.A00;
                                        S75 s75 = new S75();
                                        s75.A07 = interfaceC60138UAd;
                                        s75.A05 = enumC56735STs5;
                                        s75.A0A = z22;
                                        s75.A0B = z23;
                                        s75.A04 = interfaceC60047U5h;
                                        s75.A08 = interfaceC60160UBq;
                                        s75.A03 = null;
                                        s75.A0D = z24;
                                        s75.A01 = u7j;
                                        return s75;
                                    }
                                    if (this instanceof IndicationModifierElement) {
                                        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) this;
                                        U6A u6aAIp = indicationModifierElement.A00.AIp(indicationModifierElement.A01);
                                        S71 s71 = new S71();
                                        s71.A00 = u6aAIp;
                                        s71.A0F(u6aAIp);
                                        return s71;
                                    }
                                    if (this instanceof HoverableElement) {
                                        InterfaceC60160UBq interfaceC60160UBq2 = ((HoverableElement) this).A00;
                                        HoverableNode hoverableNode = new HoverableNode();
                                        hoverableNode.A00 = interfaceC60160UBq2;
                                        return hoverableNode;
                                    }
                                    if (!(this instanceof CombinedClickableElement)) {
                                        if (this instanceof ClickableElement) {
                                            ClickableElement clickableElement = (ClickableElement) this;
                                            return new S42(null, null, clickableElement.A00, clickableElement.A01, clickableElement.A03, clickableElement.A02);
                                        }
                                        BackgroundElement backgroundElement = (BackgroundElement) this;
                                        long j4 = backgroundElement.A01;
                                        InterfaceC60085U7f interfaceC60085U7f2 = backgroundElement.A02;
                                        S6H s6h = new S6H();
                                        s6h.A00 = j4;
                                        s6h.A05 = interfaceC60085U7f2;
                                        s6h.A01 = 9205357640488583168L;
                                        return s6h;
                                    }
                                    CombinedClickableElement combinedClickableElement = (CombinedClickableElement) this;
                                    Function0 function02 = combinedClickableElement.A03;
                                    Function0 function03 = combinedClickableElement.A04;
                                    boolean z25 = combinedClickableElement.A06;
                                    InterfaceC60160UBq interfaceC60160UBq3 = combinedClickableElement.A01;
                                    S43 s432 = new S43(combinedClickableElement.A00, interfaceC60160UBq3, combinedClickableElement.A02, function02, combinedClickableElement.A07, combinedClickableElement.A05);
                                    s432.A02 = function03;
                                    s432.A03 = z25;
                                    C42161t3 c42161t3 = AbstractC42141sx.A00;
                                    C42161t3 c42161t32 = new C42161t3();
                                    long[] jArr = AbstractC42111su.A00;
                                    C42161t3.A02(c42161t32, 6);
                                    s432.A01 = c42161t32;
                                    C42161t3 c42161t33 = new C42161t3();
                                    C42161t3.A02(c42161t33, 6);
                                    s432.A00 = c42161t33;
                                    s43 = s432;
                                }
                            }
                        }
                        S63 s63 = new S63();
                        s63.A00 = function1A00;
                        return s63;
                    }
                    UAT uat = ((NestedScrollElement) this).A00;
                    NestedScrollNode nestedScrollNode = new NestedScrollNode();
                    nestedScrollNode.A00 = uat;
                    nestedScrollNode.A01 = new NestedScrollDispatcher();
                    nestedScrollNode.A03 = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
                    s43 = nestedScrollNode;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return s43;
            }
            AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) this;
            z = appendedSemanticsElement.A01;
            function1 = appendedSemanticsElement.A00;
            z2 = false;
        }
        S6D s6d = new S6D();
        s6d.A02 = z;
        s6d.A01 = z2;
        s6d.A00 = function1;
        return s6d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0395  */
    /* JADX WARN: Type inference failed for: r12v1, types: [X.S6H] */
    /* JADX WARN: Type inference failed for: r12v28, types: [X.Oao, X.S66, X.TbZ, X.U6A, X.UCW] */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30, types: [X.Oao, X.S65, X.TbZ, X.U6A, X.UCW] */
    /* JADX WARN: Type inference failed for: r12v34, types: [X.UCW] */
    /* JADX WARN: Type inference failed for: r12v35, types: [X.S60, X.U6A] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(AbstractC58722TbZ abstractC58722TbZ) {
        ?? r12;
        InterfaceC60159UBo interfaceC60159UBo;
        boolean z;
        boolean z2;
        TGG tgg;
        Function0 function0;
        boolean z3;
        SuspendingPointerInputModifierNode suspendingPointerInputModifierNode;
        boolean z4;
        S77 s77;
        boolean z5;
        boolean z6;
        TNE tne;
        boolean z7;
        TNE tne2;
        S63 s63;
        Function1 function1A00;
        S7C s7c;
        Function1 function1;
        S6D s6d;
        Function1 function12;
        if (this instanceof DraggableAnchorsElement) {
            DraggableAnchorsElement draggableAnchorsElement = (DraggableAnchorsElement) this;
            S5t s5t = (S5t) abstractC58722TbZ;
            C24750yX.A0G(s5t, 0);
            AnchoredDraggableState anchoredDraggableState = draggableAnchorsElement.A01;
            C24750yX.A0G(anchoredDraggableState, 0);
            s5t.A01 = anchoredDraggableState;
            Function2 function2 = draggableAnchorsElement.A02;
            C24750yX.A0G(function2, 0);
            s5t.A02 = function2;
            EnumC56735STs enumC56735STs = draggableAnchorsElement.A00;
            C24750yX.A0G(enumC56735STs, 0);
            s5t.A00 = enumC56735STs;
            return;
        }
        if (this instanceof ClearAndSetSemanticsElement) {
            s6d = (S6D) abstractC58722TbZ;
            function12 = ((ClearAndSetSemanticsElement) this).A00;
        } else {
            if (!(this instanceof AppendedSemanticsElement)) {
                if (this instanceof AndroidComposeView$bringIntoViewNode$1) {
                    ((S6N) abstractC58722TbZ).A00 = ((AndroidComposeView$bringIntoViewNode$1) this).A00;
                    return;
                }
                if (this instanceof RulerProviderModifierElement) {
                    S67 s67 = (S67) abstractC58722TbZ;
                    RunnableC37414Hq7 runnableC37414Hq7 = ((RulerProviderModifierElement) this).A00;
                    if (s67.A00 != runnableC37414Hq7) {
                        s67.A00 = runnableC37414Hq7;
                        C58734Tbl.A0C(TVU.A02(s67), false, true, true);
                        return;
                    }
                    return;
                }
                if (this instanceof OnSizeChangedModifier) {
                    C56416S5k c56416S5k = (C56416S5k) abstractC58722TbZ;
                    c56416S5k.A01 = ((OnSizeChangedModifier) this).A00;
                    c56416S5k.A00 = ((-2147483648L) << 32) | 2147483648L;
                    return;
                }
                if (this instanceof OnGloballyPositionedElement) {
                    ((C56415S5j) abstractC58722TbZ).A00 = ((OnGloballyPositionedElement) this).A00;
                    return;
                }
                if (this instanceof SuspendPointerInputElement) {
                    SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) this;
                    S6O s6o = (S6O) abstractC58722TbZ;
                    Object obj = suspendPointerInputElement.A01;
                    PointerInputEventHandler pointerInputEventHandler = suspendPointerInputElement.A00;
                    boolean z8 = !C24750yX.areEqual(s6o.A03, obj);
                    s6o.A03 = obj;
                    if (s6o.A02.getClass() != pointerInputEventHandler.getClass() || z8) {
                        s6o.Cs2();
                    }
                    s6o.A02 = pointerInputEventHandler;
                    return;
                }
                if (this instanceof PointerHoverIconModifierElement) {
                    S6C s6c = (S6C) abstractC58722TbZ;
                    InterfaceC56034Rui interfaceC56034Rui = ((PointerHoverIconModifierElement) this).A00;
                    if (C24750yX.areEqual(s6c.A00, interfaceC56034Rui)) {
                        return;
                    }
                    s6c.A00 = interfaceC56034Rui;
                    if (s6c.A01) {
                        C0BN c0bn = new C0BN();
                        c0bn.element = true;
                        AbstractC58545TNe.A02(s6c, U3P.A00(c0bn, 16));
                        if (c0bn.element) {
                            S6C.A00(s6c);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (this instanceof NestedScrollElement) {
                    NestedScrollNode nestedScrollNode = (NestedScrollNode) abstractC58722TbZ;
                    nestedScrollNode.A00 = ((NestedScrollElement) this).A00;
                    NestedScrollDispatcher nestedScrollDispatcher = nestedScrollNode.A01;
                    if (nestedScrollDispatcher.A01 == nestedScrollNode) {
                        nestedScrollDispatcher.A01 = null;
                    }
                    NestedScrollDispatcher nestedScrollDispatcher2 = new NestedScrollDispatcher();
                    nestedScrollNode.A01 = nestedScrollDispatcher2;
                    if (nestedScrollNode.A09) {
                        nestedScrollDispatcher2.A01 = nestedScrollNode;
                        nestedScrollDispatcher2.A00 = null;
                        nestedScrollNode.A02 = null;
                        nestedScrollDispatcher2.A02 = new C56252Rz4(nestedScrollNode, 2);
                        nestedScrollDispatcher2.A03 = nestedScrollNode.A07();
                        return;
                    }
                    return;
                }
                if (this instanceof KeyInputElement) {
                    ((C56409S5d) abstractC58722TbZ).A00 = ((KeyInputElement) this).A00;
                    return;
                }
                if (this instanceof GraphicsLayerElement) {
                    GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) this;
                    S64 s64 = (S64) abstractC58722TbZ;
                    s64.A02 = graphicsLayerElement.A02;
                    s64.A03 = graphicsLayerElement.A03;
                    s64.A00 = graphicsLayerElement.A00;
                    s64.A01 = graphicsLayerElement.A01;
                    s64.A07 = graphicsLayerElement.A07;
                    s64.A08 = graphicsLayerElement.A08;
                    s64.A0A = graphicsLayerElement.A09;
                    s64.A05 = graphicsLayerElement.A05;
                    s64.A06 = graphicsLayerElement.A06;
                    s64.A04 = graphicsLayerElement.A04;
                    s7c = TVU.A03(s64).A07;
                    if (s7c == null) {
                        return;
                    } else {
                        function1 = s64.A09;
                    }
                } else {
                    if (this instanceof BlockGraphicsLayerElement) {
                        s63 = (S63) abstractC58722TbZ;
                        function1A00 = ((BlockGraphicsLayerElement) this).A00;
                    } else {
                        if (!(this instanceof ShadowGraphicsLayerElement)) {
                            if (this instanceof PainterElement) {
                                PainterElement painterElement = (PainterElement) this;
                                r12 = (S60) abstractC58722TbZ;
                                boolean z9 = r12.A05;
                                boolean z10 = painterElement.A05;
                                boolean z11 = z9 != z10 || (z10 && r12.A03.A01() != painterElement.A03.A01());
                                r12.A03 = painterElement.A03;
                                r12.A05 = z10;
                                r12.A01 = painterElement.A01;
                                r12.A04 = painterElement.A04;
                                r12.A00 = painterElement.A00;
                                r12.A02 = painterElement.A02;
                                if (z11) {
                                    TVU.A07(r12);
                                }
                            } else {
                                if (this instanceof DrawWithContentElement) {
                                    ((C56412S5g) abstractC58722TbZ).A00 = ((DrawWithContentElement) this).A00;
                                    return;
                                }
                                if (this instanceof DrawBehindElement) {
                                    ((C56411S5f) abstractC58722TbZ).A00 = ((DrawBehindElement) this).A00;
                                    return;
                                }
                                if (this instanceof ZIndexElement) {
                                    ((C56423S5v) abstractC58722TbZ).A00 = ((ZIndexElement) this).A00;
                                    return;
                                }
                                if (this instanceof TextStringSimpleElement) {
                                    TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) this;
                                    r12 = (S65) abstractC58722TbZ;
                                    U7d u7d = textStringSimpleElement.A03;
                                    TNE tne3 = textStringSimpleElement.A04;
                                    boolean zAreEqual = C24750yX.areEqual(u7d, r12.A04);
                                    r12.A04 = u7d;
                                    z5 = (zAreEqual && (tne3 == (tne2 = r12.A05) || tne3.A02.A02(tne2.A02))) ? false : true;
                                    String str = textStringSimpleElement.A06;
                                    if (C24750yX.areEqual(r12.A07, str)) {
                                        z7 = false;
                                    } else {
                                        r12.A07 = str;
                                        r12.A03 = null;
                                        z7 = true;
                                    }
                                    int i = textStringSimpleElement.A01;
                                    int i2 = textStringSimpleElement.A00;
                                    boolean z12 = textStringSimpleElement.A07;
                                    U6H u6h = textStringSimpleElement.A05;
                                    int i3 = textStringSimpleElement.A02;
                                    boolean z13 = true;
                                    boolean z14 = !r12.A05.A00(tne3);
                                    r12.A05 = tne3;
                                    if (r12.A01 != i) {
                                        r12.A01 = i;
                                        z14 = true;
                                    }
                                    if (r12.A00 != i2) {
                                        r12.A00 = i2;
                                        z14 = true;
                                    }
                                    if (r12.A09 != z12) {
                                        r12.A09 = z12;
                                        z14 = true;
                                    }
                                    if (!C24750yX.areEqual(r12.A06, u6h)) {
                                        r12.A06 = u6h;
                                        z14 = true;
                                    }
                                    if (r12.A02 == i3) {
                                        z13 = z14;
                                    } else {
                                        r12.A02 = i3;
                                    }
                                    if (z7 || z13) {
                                        TUU.A03(S65.A01(r12), r12, r12.A07);
                                    }
                                    if (!r12.A09) {
                                        return;
                                    }
                                    if (z7 || (z5 && r12.A08 != null)) {
                                        AbstractC57412Smq.A00(r12);
                                        if (!z7) {
                                            if (z13) {
                                                TVU.A07(r12);
                                                AbstractC57407Sml.A00(r12);
                                            }
                                        }
                                    }
                                } else {
                                    if (!(this instanceof TextAnnotatedStringElement)) {
                                        if (this instanceof ToggleableElement) {
                                            ToggleableElement toggleableElement = (ToggleableElement) this;
                                            S45 s45 = (S45) abstractC58722TbZ;
                                            boolean z15 = toggleableElement.A04;
                                            interfaceC60159UBo = null;
                                            z = toggleableElement.A03;
                                            z2 = toggleableElement.A02;
                                            tgg = toggleableElement.A00;
                                            Function1 function13 = toggleableElement.A01;
                                            if (s45.A02 != z15) {
                                                s45.A02 = z15;
                                                AbstractC57412Smq.A00(s45);
                                            }
                                            s45.A01 = function13;
                                            function0 = s45.A00;
                                            s77 = s45;
                                        } else {
                                            if (this instanceof SelectableElement) {
                                                SelectableElement selectableElement = (SelectableElement) this;
                                                S44 s44 = (S44) abstractC58722TbZ;
                                                boolean z16 = selectableElement.A02;
                                                boolean z17 = selectableElement.A03;
                                                boolean z18 = selectableElement.A01;
                                                Function0 function02 = selectableElement.A00;
                                                if (s44.A00 != z16) {
                                                    s44.A00 = z16;
                                                    AbstractC57412Smq.A00(s44);
                                                }
                                                s44.A0J(null, null, null, function02, z17, z18);
                                                return;
                                            }
                                            if (this instanceof TraversablePrefetchStateModifierElement) {
                                                ((TraversablePrefetchStateNode) abstractC58722TbZ).A00 = ((TraversablePrefetchStateModifierElement) this).A00;
                                                return;
                                            }
                                            if (this instanceof LazyLayoutSemanticsModifier) {
                                                LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) this;
                                                S6G s6g = (S6G) abstractC58722TbZ;
                                                Function0 function03 = lazyLayoutSemanticsModifier.A02;
                                                InterfaceC60060U5u interfaceC60060U5u = lazyLayoutSemanticsModifier.A01;
                                                EnumC56735STs enumC56735STs2 = lazyLayoutSemanticsModifier.A00;
                                                boolean z19 = lazyLayoutSemanticsModifier.A04;
                                                boolean z20 = lazyLayoutSemanticsModifier.A03;
                                                s6g.A02 = function03;
                                                s6g.A01 = interfaceC60060U5u;
                                                if (s6g.A00 != enumC56735STs2) {
                                                    s6g.A00 = enumC56735STs2;
                                                    AbstractC57412Smq.A00(s6g);
                                                }
                                                if (s6g.A05 == z19 && s6g.A04 == z20) {
                                                    return;
                                                }
                                                s6g.A05 = z19;
                                                s6g.A04 = z20;
                                                S6G.A00(s6g);
                                                AbstractC57412Smq.A00(s6g);
                                                return;
                                            }
                                            if (this instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) {
                                                C56414S5i c56414S5i = (C56414S5i) abstractC58722TbZ;
                                                TS9 ts9 = ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) this).A00;
                                                if (C24750yX.areEqual(c56414S5i.A00, ts9) || !c56414S5i.A03.A09) {
                                                    return;
                                                }
                                                TS9 ts92 = c56414S5i.A00;
                                                TS9.A01(ts92);
                                                ts92.A00 = null;
                                                ts9.A01 = c56414S5i;
                                                c56414S5i.A00 = ts9;
                                                return;
                                            }
                                            if (this instanceof LazyLayoutBeyondBoundsModifierElement) {
                                                LazyLayoutBeyondBoundsModifierElement lazyLayoutBeyondBoundsModifierElement = (LazyLayoutBeyondBoundsModifierElement) this;
                                                C56427S5z c56427S5z = (C56427S5z) abstractC58722TbZ;
                                                InterfaceC60056U5q interfaceC60056U5q = lazyLayoutBeyondBoundsModifierElement.A02;
                                                C58319T9l c58319T9l = lazyLayoutBeyondBoundsModifierElement.A01;
                                                boolean z21 = lazyLayoutBeyondBoundsModifierElement.A03;
                                                EnumC56735STs enumC56735STs3 = lazyLayoutBeyondBoundsModifierElement.A00;
                                                c56427S5z.A02 = interfaceC60056U5q;
                                                c56427S5z.A01 = c58319T9l;
                                                c56427S5z.A03 = z21;
                                                c56427S5z.A00 = enumC56735STs3;
                                                return;
                                            }
                                            if (this instanceof WrapContentElement) {
                                                WrapContentElement wrapContentElement = (WrapContentElement) this;
                                                C56421S5r c56421S5r = (C56421S5r) abstractC58722TbZ;
                                                c56421S5r.A00 = wrapContentElement.A00;
                                                c56421S5r.A01 = wrapContentElement.A02;
                                                return;
                                            }
                                            if (this instanceof UnspecifiedConstraintsElement) {
                                                UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) this;
                                                S5q s5q = (S5q) abstractC58722TbZ;
                                                s5q.A01 = unspecifiedConstraintsElement.A01;
                                                s5q.A00 = unspecifiedConstraintsElement.A00;
                                                return;
                                            }
                                            if (this instanceof SizeElement) {
                                                SizeElement sizeElement = (SizeElement) this;
                                                C56426S5y c56426S5y = (C56426S5y) abstractC58722TbZ;
                                                c56426S5y.A03 = sizeElement.A03;
                                                c56426S5y.A02 = sizeElement.A02;
                                                c56426S5y.A01 = sizeElement.A01;
                                                c56426S5y.A00 = sizeElement.A00;
                                                c56426S5y.A04 = sizeElement.A05;
                                                return;
                                            }
                                            if (this instanceof PaddingValuesElement) {
                                                ((C56420S5o) abstractC58722TbZ).A00 = ((PaddingValuesElement) this).A00;
                                                return;
                                            }
                                            if (this instanceof PaddingElement) {
                                                PaddingElement paddingElement = (PaddingElement) this;
                                                C56422S5u c56422S5u = (C56422S5u) abstractC58722TbZ;
                                                c56422S5u.A02 = paddingElement.A02;
                                                c56422S5u.A03 = paddingElement.A03;
                                                c56422S5u.A01 = paddingElement.A01;
                                                c56422S5u.A00 = paddingElement.A00;
                                                c56422S5u.A04 = paddingElement.A04;
                                                return;
                                            }
                                            if (this instanceof OffsetElement) {
                                                OffsetElement offsetElement = (OffsetElement) this;
                                                S5s s5s = (S5s) abstractC58722TbZ;
                                                float f = offsetElement.A00;
                                                float f2 = offsetElement.A01;
                                                boolean z22 = offsetElement.A02;
                                                if (!C59565TsU.A01(s5s.A00, f) || !C59565TsU.A01(s5s.A01, f2) || s5s.A02 != z22) {
                                                    TVU.A02(s5s).A0d(false);
                                                }
                                                s5s.A00 = f;
                                                s5s.A01 = f2;
                                                s5s.A02 = z22;
                                                return;
                                            }
                                            if (this instanceof LayoutWeightElement) {
                                                LayoutWeightElement layoutWeightElement = (LayoutWeightElement) this;
                                                S6A s6a = (S6A) abstractC58722TbZ;
                                                s6a.A00 = layoutWeightElement.A00;
                                                s6a.A01 = layoutWeightElement.A01;
                                                return;
                                            }
                                            if (this instanceof IntrinsicWidthElement) {
                                                IntrinsicWidthElement intrinsicWidthElement = (IntrinsicWidthElement) this;
                                                C56425S5x c56425S5x = (C56425S5x) abstractC58722TbZ;
                                                c56425S5x.A00 = intrinsicWidthElement.A00;
                                                c56425S5x.A01 = intrinsicWidthElement.A02;
                                                return;
                                            }
                                            if (this instanceof HorizontalAlignElement) {
                                                ((S69) abstractC58722TbZ).A00 = ((HorizontalAlignElement) this).A00;
                                                return;
                                            }
                                            if (this instanceof FillElement) {
                                                FillElement fillElement = (FillElement) this;
                                                S5p s5p = (S5p) abstractC58722TbZ;
                                                s5p.A01 = fillElement.A01;
                                                s5p.A00 = fillElement.A00;
                                                return;
                                            }
                                            if (this instanceof BoxChildDataElement) {
                                                ((S68) abstractC58722TbZ).A00 = ((BoxChildDataElement) this).A00;
                                                return;
                                            }
                                            if (this instanceof AspectRatioElement) {
                                                ((C56424S5w) abstractC58722TbZ).A00 = ((AspectRatioElement) this).A00;
                                                return;
                                            }
                                            if (this instanceof DraggableElement) {
                                                DraggableElement draggableElement = (DraggableElement) this;
                                                S49 s49 = (S49) abstractC58722TbZ;
                                                InterfaceC60045U5f interfaceC60045U5f = draggableElement.A00;
                                                Function1 function14 = DraggableElement.A06;
                                                EnumC56735STs enumC56735STs4 = draggableElement.A01;
                                                boolean z23 = draggableElement.A04;
                                                boolean z24 = draggableElement.A05;
                                                Function3 function3 = draggableElement.A02;
                                                Function3 function32 = draggableElement.A03;
                                                if (C24750yX.areEqual(s49.A00, interfaceC60045U5f)) {
                                                    z4 = false;
                                                } else {
                                                    s49.A00 = interfaceC60045U5f;
                                                    z4 = true;
                                                }
                                                if (s49.A01 != enumC56735STs4) {
                                                    s49.A01 = enumC56735STs4;
                                                    z4 = true;
                                                }
                                                s49.A02 = function3;
                                                s49.A03 = function32;
                                                s49.A04 = z24;
                                                s49.A0J(enumC56735STs4, null, function14, z23, z4);
                                                return;
                                            }
                                            if (this instanceof ScrollingLayoutElement) {
                                                ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) this;
                                                S62 s62 = (S62) abstractC58722TbZ;
                                                s62.A00 = scrollingLayoutElement.A00;
                                                s62.A01 = scrollingLayoutElement.A01;
                                                return;
                                            }
                                            if (this instanceof ScrollingContainerElement) {
                                                ScrollingContainerElement scrollingContainerElement = (ScrollingContainerElement) this;
                                                ((S75) abstractC58722TbZ).A0H(scrollingContainerElement.A00, null, scrollingContainerElement.A01, scrollingContainerElement.A02, scrollingContainerElement.A03, scrollingContainerElement.A04, scrollingContainerElement.A07, scrollingContainerElement.A05, scrollingContainerElement.A06);
                                                return;
                                            }
                                            if (this instanceof IndicationModifierElement) {
                                                IndicationModifierElement indicationModifierElement = (IndicationModifierElement) this;
                                                S71 s71 = (S71) abstractC58722TbZ;
                                                U6A u6aAIp = indicationModifierElement.A00.AIp(indicationModifierElement.A01);
                                                s71.A0G(s71.A00);
                                                s71.A00 = u6aAIp;
                                                s71.A0F(u6aAIp);
                                                return;
                                            }
                                            if (this instanceof HoverableElement) {
                                                HoverableNode hoverableNode = (HoverableNode) abstractC58722TbZ;
                                                InterfaceC60160UBq interfaceC60160UBq = ((HoverableElement) this).A00;
                                                if (C24750yX.areEqual(hoverableNode.A00, interfaceC60160UBq)) {
                                                    return;
                                                }
                                                HoverableNode.A02(hoverableNode);
                                                hoverableNode.A00 = interfaceC60160UBq;
                                                return;
                                            }
                                            if (this instanceof CombinedClickableElement) {
                                                CombinedClickableElement combinedClickableElement = (CombinedClickableElement) this;
                                                S43 s43 = (S43) abstractC58722TbZ;
                                                s43.A03 = combinedClickableElement.A06;
                                                Function0 function04 = combinedClickableElement.A03;
                                                Function0 function05 = combinedClickableElement.A04;
                                                InterfaceC60160UBq interfaceC60160UBq2 = combinedClickableElement.A01;
                                                InterfaceC60159UBo interfaceC60159UBo2 = combinedClickableElement.A00;
                                                boolean z25 = combinedClickableElement.A07;
                                                boolean z26 = combinedClickableElement.A05;
                                                TGG tgg2 = combinedClickableElement.A02;
                                                if (AnonymousClass001.A1T(s43.A02) != AnonymousClass001.A1T(function05)) {
                                                    s43.A0H();
                                                    AbstractC57412Smq.A00(s43);
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                s43.A02 = function05;
                                                if (!AnonymousClass001.A1T(null)) {
                                                    z3 = true;
                                                }
                                                if (((S77) s43).A09 != z26) {
                                                    z3 = true;
                                                }
                                                s43.A0J(interfaceC60159UBo2, interfaceC60160UBq2, tgg2, function04, z25, z26);
                                                if (!z3 || (suspendingPointerInputModifierNode = ((S77) s43).A05) == null) {
                                                    return;
                                                }
                                                suspendingPointerInputModifierNode.Cs2();
                                                return;
                                            }
                                            if (this instanceof ClickableElement) {
                                                ClickableElement clickableElement = (ClickableElement) this;
                                                interfaceC60159UBo = null;
                                                z = clickableElement.A03;
                                                z2 = clickableElement.A02;
                                                tgg = clickableElement.A00;
                                                function0 = clickableElement.A01;
                                                s77 = (S77) abstractC58722TbZ;
                                            } else {
                                                BackgroundElement backgroundElement = (BackgroundElement) this;
                                                r12 = (S6H) abstractC58722TbZ;
                                                r12.A00 = backgroundElement.A01;
                                                r12.A05 = backgroundElement.A02;
                                            }
                                        }
                                        s77.A0J(interfaceC60159UBo, interfaceC60159UBo, tgg, function0, z, z2);
                                        return;
                                    }
                                    TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) this;
                                    r12 = (S66) abstractC58722TbZ;
                                    U7d u7d2 = textAnnotatedStringElement.A03;
                                    TNE tne4 = textAnnotatedStringElement.A05;
                                    boolean zAreEqual2 = C24750yX.areEqual(u7d2, r12.A04);
                                    r12.A04 = u7d2;
                                    z5 = (zAreEqual2 && (tne4 == (tne = r12.A06) || tne4.A02.A02(tne.A02))) ? false : true;
                                    C59557TsM c59557TsM = textAnnotatedStringElement.A04;
                                    boolean zAreEqual3 = C24750yX.areEqual(r12.A05.A00, c59557TsM.A00);
                                    boolean zAreEqual4 = C24750yX.areEqual(r12.A05.A01, c59557TsM.A01);
                                    if (zAreEqual3) {
                                        boolean z27 = false;
                                        if (!zAreEqual4) {
                                            z27 = true;
                                            r12.A05 = c59557TsM;
                                            if (!zAreEqual3) {
                                                r12.A03 = null;
                                            }
                                        }
                                        List list = textAnnotatedStringElement.A07;
                                        int i4 = textAnnotatedStringElement.A01;
                                        int i5 = textAnnotatedStringElement.A00;
                                        boolean z28 = textAnnotatedStringElement.A0B;
                                        U6H u6h2 = textAnnotatedStringElement.A06;
                                        int i6 = textAnnotatedStringElement.A02;
                                        boolean z29 = !r12.A06.A00(tne4);
                                        r12.A06 = tne4;
                                        if (!C24750yX.areEqual(r12.A08, list)) {
                                            r12.A08 = list;
                                            z29 = true;
                                        }
                                        if (r12.A01 != i4) {
                                            r12.A01 = i4;
                                            z29 = true;
                                        }
                                        if (r12.A00 != i5) {
                                            r12.A00 = i5;
                                            z29 = true;
                                        }
                                        if (r12.A0D != z28) {
                                            r12.A0D = z28;
                                            z29 = true;
                                        }
                                        if (!C24750yX.areEqual(r12.A07, u6h2)) {
                                            r12.A07 = u6h2;
                                            z29 = true;
                                        }
                                        int i7 = r12.A02;
                                        if (i7 != i6) {
                                            r12.A02 = i6;
                                            i7 = i6;
                                            z29 = true;
                                        }
                                        Function1 function15 = textAnnotatedStringElement.A0A;
                                        Function1 function16 = textAnnotatedStringElement.A08;
                                        Function1 function17 = textAnnotatedStringElement.A09;
                                        boolean z30 = true;
                                        if (r12.A0B != function15) {
                                            r12.A0B = function15;
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (r12.A09 != function16) {
                                            r12.A09 = function16;
                                            z6 = true;
                                        }
                                        if (r12.A0A != function17) {
                                            r12.A0A = function17;
                                        } else {
                                            z30 = z6;
                                        }
                                        if (z27 || z29 || z30) {
                                            S66.A00(r12).A03(r12.A05, r12.A06, r12.A07, r12.A08, i7, r12.A00, r12.A01, r12.A0D);
                                        }
                                        if (!r12.A09) {
                                            return;
                                        }
                                        if (z27 || (z5 && r12.A0C != null)) {
                                            AbstractC57412Smq.A00(r12);
                                            if (!z27) {
                                                if (z29 || z30) {
                                                    TVU.A07(r12);
                                                    AbstractC57407Sml.A00(r12);
                                                }
                                            }
                                        }
                                    }
                                }
                                if (!z5) {
                                    return;
                                }
                            }
                            AbstractC57407Sml.A00(r12);
                            return;
                        }
                        s63 = (S63) abstractC58722TbZ;
                        function1A00 = U3P.A00(this, 8);
                    }
                    s63.A00 = function1A00;
                    s7c = TVU.A03(s63).A07;
                    if (s7c == null) {
                        return;
                    } else {
                        function1 = s63.A00;
                    }
                }
                s7c.A0u(function1, true);
                return;
            }
            AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) this;
            s6d = (S6D) abstractC58722TbZ;
            s6d.A02 = appendedSemanticsElement.A01;
            function12 = appendedSemanticsElement.A00;
        }
        s6d.A00 = function12;
    }

    @Override // p000X.UCC
    public /* synthetic */ boolean A8A(Function1 function1) {
        return AbstractC165627oS.A1Z(this, function1);
    }

    @Override // p000X.UCC
    public /* synthetic */ Object AVB(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p000X.UCC
    public /* synthetic */ UCC DEr(UCC ucc) {
        return AbstractC57382SmM.A00(this, ucc);
    }

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
