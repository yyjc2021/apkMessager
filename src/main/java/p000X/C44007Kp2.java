package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kp2 */
/* loaded from: classes8.dex */
public final class C44007Kp2 extends C0RQ implements Function2 {
    public final /* synthetic */ InterfaceC44190KsY $c50GrowthUpsellHelper;
    public final /* synthetic */ Function1 $createImageClickedCallback;
    public final /* synthetic */ C29X $imageStyle;
    public final /* synthetic */ Map $itemStyles;
    public final /* synthetic */ C2JG $longPressedItem;
    public final /* synthetic */ Function1 $onCreateImageTileVisibleCallback;
    public final /* synthetic */ Function1 $onRestyleTileVisibleCallback;
    public final /* synthetic */ Function1 $restyleClickedCallback;
    public final /* synthetic */ Function3 $spotlightItemClickedCallback;
    public final /* synthetic */ IRA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44007Kp2(C2JG c2jg, C29X c29x, IRA ira, InterfaceC44190KsY interfaceC44190KsY, Map map, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function3 function3) {
        super(2);
        this.$longPressedItem = c2jg;
        this.this$0 = ira;
        this.$imageStyle = c29x;
        this.$itemStyles = map;
        this.$spotlightItemClickedCallback = function3;
        this.$createImageClickedCallback = function1;
        this.$restyleClickedCallback = function12;
        this.$onCreateImageTileVisibleCallback = function13;
        this.$onRestyleTileVisibleCallback = function14;
        this.$c50GrowthUpsellHelper = interfaceC44190KsY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x003d  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        INN inn;
        C120955my c120955my = (C120955my) obj;
        JWN jwn = (JWN) obj2;
        boolean zA0Q = C24750yX.A0Q(0, c120955my, jwn);
        boolean zA1S = AnonymousClass001.A1S(jwn.A00());
        boolean zA1S2 = AnonymousClass001.A1S(this.$longPressedItem.A00());
        Number number = (Number) this.$longPressedItem.A00();
        int i = jwn.A00;
        if (number != null) {
            z = number.intValue() == i;
        }
        if (zA1S && zA1S2) {
            z2 = true;
            if (z) {
            }
        } else {
            z2 = false;
        }
        if ((jwn instanceof C39505Iq8) || (jwn instanceof C39504Iq7)) {
            return IRA.A05(c120955my, this.$imageStyle, (C29X) AbstractC93744aC.A0h(this.$itemStyles, i), this.this$0, jwn, new C30002E4r(7, this.this$0, this.$longPressedItem, jwn), z2, false);
        }
        if (jwn instanceof C39502Iq5) {
            List list = ((C39502Iq5) jwn).A00;
            IRA ira = this.this$0;
            float f = ira.A02 == ImageAspectRatio.A02 ? 0.9f : 1.25f;
            Function3 function3 = this.$spotlightItemClickedCallback;
            Function2 function2 = ira.A0F;
            Function0 function0 = ira.A07;
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61672qw.A00(null, C0RG.A00, 100.0f, 0);
            AbstractC93764aE.A0k(zA0Q ? 1 : 0, list, function3, function2);
            IN9 in9 = new IN9();
            in9.A02 = list;
            in9.A00 = f;
            in9.A05 = function3;
            in9.A04 = function2;
            in9.A03 = function0;
            in9.A01 = c29xA00;
            inn = in9;
        } else if (jwn instanceof C39503Iq6) {
            C39503Iq6 c39503Iq6 = (C39503Iq6) jwn;
            String str = c39503Iq6.A01;
            String str2 = c39503Iq6.A00;
            C29Y c29y2 = C29X.A02;
            C29X c29xA0I = AbstractC22362AkN.A0I(C61672qw.A00(null, C0RG.A00, 100.0f, 0), 16.0d, 0);
            C24750yX.A0H(str, zA0Q ? 1 : 0, str2);
            C38443ILo c38443ILo = new C38443ILo();
            c38443ILo.A02 = str;
            c38443ILo.A01 = str2;
            c38443ILo.A00 = c29xA0I;
            inn = c38443ILo;
        } else {
            if (jwn instanceof C39501Iq4) {
                return new C25088BqH(EnumC40033Iyx.A2Q, EnumC40033Iyx.A0G, EnumC40028Iys.A13, this.$createImageClickedCallback, this.$restyleClickedCallback, this.$onCreateImageTileVisibleCallback, this.$onRestyleTileVisibleCallback);
            }
            if (!(jwn instanceof C39500Iq3)) {
                throw C18N.A16();
            }
            Function0 function02 = this.this$0.A05;
            AbstractC165607oQ.A1O(c120955my.A00);
            InterfaceC44190KsY interfaceC44190KsY = this.$c50GrowthUpsellHelper;
            IRA ira2 = this.this$0;
            HU8 hu8 = new HU8(48, interfaceC44190KsY, c120955my, ira2);
            HU8 hu82 = new HU8(49, interfaceC44190KsY, c120955my, ira2);
            AnonymousClass473 anonymousClass473 = ira2.A01;
            String strA08 = AbstractC480029j.A08(c120955my, 2132026358);
            C24750yX.A0G(anonymousClass473, 0);
            AnonymousClass473 anonymousClass4732 = this.this$0.A01;
            String strA082 = AbstractC480029j.A08(c120955my, 2132026357);
            C24750yX.A0G(anonymousClass4732, 0);
            AnonymousClass473 anonymousClass4733 = this.this$0.A01;
            String strA083 = AbstractC480029j.A08(c120955my, 2132026356);
            C24750yX.A0G(anonymousClass4733, 0);
            AnonymousClass473 anonymousClass4734 = this.this$0.A01;
            AbstractC480029j.A08(c120955my, 2132026355);
            C24750yX.A0G(anonymousClass4734, 0);
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1i;
            C24750yX.A0G(function02, zA0Q ? 1 : 0);
            INN inn2 = new INN();
            inn2.A05 = function02;
            inn2.A04 = hu8;
            inn2.A06 = hu82;
            inn2.A02 = strA08;
            inn2.A03 = strA082;
            inn2.A01 = strA083;
            inn2.A00 = enumC40032Iyw;
            inn = inn2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return inn;
    }
}
