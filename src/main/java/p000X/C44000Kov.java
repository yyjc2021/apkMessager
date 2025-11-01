package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kov, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44000Kov extends C0RQ implements Function2 {
    public final /* synthetic */ int $imageFullWidth;
    public final /* synthetic */ int $imageSize;
    public final /* synthetic */ int $itemCount;
    public final /* synthetic */ Drawable $scrimDrawable;
    public final /* synthetic */ C24313Bdm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44000Kov(Drawable drawable, C24313Bdm c24313Bdm, int i, int i2, int i3) {
        super(2);
        this.this$0 = c24313Bdm;
        this.$itemCount = i;
        this.$scrimDrawable = drawable;
        this.$imageFullWidth = i2;
        this.$imageSize = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C120955my c120955my = (C120955my) obj;
        C0BU c0bu = (C0BU) obj2;
        boolean zA0Q = C24750yX.A0Q(0, c120955my, c0bu);
        C40352JAv c40352JAv = (C40352JAv) c0bu.A01;
        int i = c0bu.A00;
        C24313Bdm c24313Bdm = this.this$0;
        int i2 = this.$itemCount;
        boolean z = true;
        if (i2 != zA0Q && (i2 != 3 || i != 0)) {
            z = false;
        }
        Drawable drawable = this.$scrimDrawable;
        int i3 = this.$imageFullWidth;
        int i4 = this.$imageSize;
        int i5 = i4;
        if (z) {
            i5 = i3;
        }
        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(c40352JAv.A09, null);
        C29Y c29y = C29X.A02;
        C29X c29xA0L = AbstractC22361AkM.A0L(null, zA0Q ? 1 : 0);
        C28u c28u = C28u.FLEX_END;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0a(c29xA0L, AbstractC165607oQ.A0t(num, c28u, zA0Q ? 1 : 0), num, 0), num, drawable, 2);
        C41681s6 c41681s6 = c120955my.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = c40352JAv.A08;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0A;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2J;
        long jA06 = AbstractC165617oR.A06();
        return new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iLA02, AbstractC165607oQ.A0Y(new IQY(null, C61682qx.A00(null, C0RG.A08, 0, jA06), EnumC65342xb.TEXT_START, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, str, null, null, null, 4, 0, false), c41681s6, c2h4A0V, c29xA01), AbstractC165637oT.A0O(AbstractC165637oT.A0J(null, i4, 0), num, i5, 0), interfaceC162197iLA02 != null ? KP0.A00 : C42877KOz.A00, null, null, null, C43763Kkl.A00(c40352JAv, c24313Bdm, 36), null, C43763Kkl.A00(c40352JAv, c24313Bdm, 37), null, MapboxConstants.ANIMATION_DURATION_SHORT, jA06, zA0Q, zA0Q);
    }
}
