package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.72t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1514372t extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $enableGifRendering;
    public final /* synthetic */ boolean $isMediaBlurEnabled;
    public final /* synthetic */ C0K4 $mediaBlurTouchHandler;
    public final /* synthetic */ C140626hx $this_photoMessageFeature;
    public final /* synthetic */ boolean $isTextAttachmentsEnabled = true;
    public final /* synthetic */ boolean $areTextAttachmentsCornersOutlineEnabled = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1514372t(C140626hx c140626hx, C0K4 c0k4, boolean z, boolean z2) {
        super(1);
        this.$enableGifRendering = z;
        this.$this_photoMessageFeature = c140626hx;
        this.$isMediaBlurEnabled = z2;
        this.$mediaBlurTouchHandler = c0k4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C1508770g c1508770g = (C1508770g) obj;
        C24750yX.A0G(c1508770g, 0);
        if (this.$enableGifRendering) {
            AnonymousClass709 anonymousClass709 = AnonymousClass709.A0D;
            List listA1F = AbstractC16250gj.A1F(C186848qi.A01(EnumC149266xR.A0k, new C168177tn(), C168187to.A00));
            C140626hx c140626hx = this.$this_photoMessageFeature;
            Object objA08 = ((C186848qi) c140626hx).A00;
            if (objA08 == null) {
                objA08 = c140626hx.A08();
            }
            c1508770g.A01(anonymousClass709, AbstractC12100Xa.A0e(((InterfaceC22255Aib) objA08).AjL(), listA1F));
        }
        C168197tp c168197tp = new C168197tp(new C168167tm(), this.$isTextAttachmentsEnabled);
        C168197tp c168197tp2 = new C168197tp(c168197tp, this.$areTextAttachmentsCornersOutlineEnabled);
        C168197tp c168197tp3 = new C168197tp(new C149316xW(), this.$isMediaBlurEnabled);
        Object objA05 = AbstractC272018e.A05(68603);
        AnonymousClass709 anonymousClass7092 = AnonymousClass709.A0M;
        C140626hx c140626hx2 = this.$this_photoMessageFeature;
        EnumC149266xR enumC149266xR = EnumC149266xR.A0C;
        C149336xY c149336xYA01 = C186848qi.A01(enumC149266xR, c168197tp, new C186578qG(c140626hx2, 2));
        C149336xY c149336xYA012 = C186848qi.A01(enumC149266xR, c168197tp, new C186578qG(this.$this_photoMessageFeature, 3));
        C149336xY c149336xYA013 = C186848qi.A01(enumC149266xR, c168197tp2, new C186578qG(this.$this_photoMessageFeature, 4));
        EnumC149266xR enumC149266xR2 = EnumC149266xR.A0S;
        List listA0C = AbstractC061004r.A0C(new C149336xY[]{c149336xYA01, c149336xYA012, c149336xYA013, C186848qi.A01(enumC149266xR2, c168197tp3, new C186698qT(5, objA05, this.$mediaBlurTouchHandler))});
        C140626hx c140626hx3 = this.$this_photoMessageFeature;
        Object objA082 = ((C186848qi) c140626hx3).A00;
        if (objA082 == null) {
            objA082 = c140626hx3.A08();
        }
        c1508770g.A01(anonymousClass7092, AbstractC12100Xa.A0e(((InterfaceC22255Aib) objA082).B24(), listA0C));
        AnonymousClass709 anonymousClass7093 = AnonymousClass709.A0T;
        List listA0C2 = AbstractC061004r.A0C(new C149336xY[]{C186848qi.A01(enumC149266xR, c168197tp, new C186578qG(this.$this_photoMessageFeature, 5)), C186848qi.A01(enumC149266xR, c168197tp2, new C186578qG(this.$this_photoMessageFeature, 6)), C186848qi.A01(enumC149266xR2, c168197tp3, new C186698qT(6, objA05, this.$mediaBlurTouchHandler)), C186848qi.A01(EnumC149266xR.A0k, new C168177tn(), C168207tq.A00)});
        C140626hx c140626hx4 = this.$this_photoMessageFeature;
        Object objA083 = ((C186848qi) c140626hx4).A00;
        if (objA083 == null) {
            objA083 = c140626hx4.A08();
        }
        c1508770g.A01(anonymousClass7093, AbstractC12100Xa.A0e(((InterfaceC22255Aib) objA083).AjL(), listA0C2));
        return C0Es.A00;
    }
}
