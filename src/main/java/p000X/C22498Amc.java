package p000X;

import android.animation.Animator;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Amc */
/* loaded from: classes6.dex */
public final class C22498Amc extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f954$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22498Amc(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        super(0);
        this.f954$t = i;
        this.A04 = obj;
        this.A00 = obj2;
        this.A03 = obj3;
        this.A08 = obj4;
        this.A01 = obj5;
        this.A05 = obj6;
        this.A02 = obj7;
        this.A06 = obj8;
        this.A07 = obj9;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC22077AfD anonymousClass853;
        Function1 c43991Kom;
        switch (this.f954$t) {
            case 0:
                return new DUH((C2JG) this.A01, (C2JG) this.A02, (C2JG) this.A06, (C2JG) this.A05, (C2JG) this.A00, (C120855mo) this.A03, (C25174Brf) this.A08, (MusicStickerPickerUiState) this.A04, (C27547CxE) this.A07);
            case 1:
                C140626hx c140626hx = (C140626hx) this.A08;
                InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
                InterfaceC147926v3 interfaceC147926v3AyX = c140626hx.AyX();
                InterfaceC22151Agb interfaceC22151Agb = (InterfaceC22151Agb) AbstractC165607oQ.A14(this.A00);
                AnonymousClass713 anonymousClass713 = (AnonymousClass713) AbstractC165607oQ.A14(this.A03);
                InterfaceC22278Aiy interfaceC22278AiyAqS = c140626hx.AqS();
                C0K4 c0k4 = (C0K4) this.A01;
                C7t9 c7t9 = c0k4 != null ? (C7t9) c0k4.getValue() : null;
                C0K4 c0k42 = (C0K4) this.A07;
                if (c0k42 == null || (anonymousClass853 = (InterfaceC22077AfD) c0k42.getValue()) == null) {
                    anonymousClass853 = new AnonymousClass853();
                }
                return new AnonymousClass854(c7t9, anonymousClass713, interfaceC22278AiyAqS, interfaceC22348Ak9Af7, interfaceC22151Agb, (InterfaceC22189AhI) this.A04, (InterfaceC22076AfC) this.A05, anonymousClass853, interfaceC147926v3AyX, (Function1) this.A02, AbstractC144746pK.A01, (C08Q) this.A06);
            case 2:
                C59H c59h = C22515Amt.A0H;
                return null;
            default:
                long jNow = ((C0Js) this.A04).now();
                C1075453g c1075453g = (C1075453g) this.A00;
                if (!AbstractC22360AkL.A1X(c1075453g) && AnonymousClass001.A07(AbstractC22354AkF.A0w(this.A03)) + 3750 < jNow) {
                    IOU iou = (IOU) this.A08;
                    String str = iou.A00;
                    C2JG c2jg = (C2JG) this.A01;
                    C2JG c2jg2 = (C2JG) this.A05;
                    C45441zC c45441zC = (C45441zC) this.A02;
                    C45441zC c45441zC2 = (C45441zC) this.A06;
                    if (!C24750yX.areEqual(str, C18N.A00(c45441zC.A00) < C18N.A00(c45441zC2.A00) ? c2jg.A00() : c2jg2.A00())) {
                        if (C18N.A00(c45441zC.A00) < C18N.A00(c45441zC2.A00)) {
                            c43991Kom = new C43983Koa(iou, 49);
                        } else {
                            c2jg2 = c2jg;
                            c43991Kom = new C43991Kom(iou, 0);
                        }
                        c2jg2.A05(c43991Kom);
                        c1075453g.A00();
                        C0ID.A00((Animator) AbstractC22354AkF.A0w(this.A07));
                    }
                }
                return AbstractC22352AkD.A0K(new C43749KkX(this.A07, 3));
        }
    }
}
