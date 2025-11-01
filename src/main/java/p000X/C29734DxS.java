package p000X;

import android.animation.AnimatorInflater;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01903;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxS */
/* loaded from: classes6.dex */
public final class C29734DxS extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $enableHighDensityGifPicker;
    public final /* synthetic */ List $gifCategoriesTabs;
    public final /* synthetic */ C1075453g $hasSearchText;
    public final /* synthetic */ C2JG $selectedTab;
    public final /* synthetic */ boolean $supportLongPressPreview;
    public final /* synthetic */ C2H4 $this_Row;
    public final /* synthetic */ C25226Bsd this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29734DxS(C2H4 c2h4, C1075453g c1075453g, C2JG c2jg, C25226Bsd c25226Bsd, List list, boolean z, boolean z2) {
        super(1);
        this.this$0 = c25226Bsd;
        this.$this_Row = c2h4;
        this.$hasSearchText = c1075453g;
        this.$enableHighDensityGifPicker = z;
        this.$supportLongPressPreview = z2;
        this.$selectedTab = c2jg;
        this.$gifCategoriesTabs = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C2QO c2qo = (C2QO) obj;
        C25226Bsd c25226Bsd = this.this$0;
        C2H4 c2h4 = this.$this_Row;
        FbUserSession fbUserSession = c25226Bsd.A01;
        Object obj2 = c2qo.A01;
        C24750yX.A0B(obj2);
        InterfaceC30059E6w interfaceC30059E6w = (InterfaceC30059E6w) obj2;
        int i = c2qo.A00;
        C1075453g c1075453g = this.$hasSearchText;
        boolean z = this.$enableHighDensityGifPicker;
        boolean z2 = this.$supportLongPressPreview;
        int iA08 = AbstractC165627oS.A08(this.$selectedTab);
        List list = this.$gifCategoriesTabs;
        C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, AbstractC22352AkD.A05(z ? 4 : 8));
        C41681s6 c41681s6 = c2h4.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean z3 = c25226Bsd.A07;
        return AbstractC22354AkF.A0d(AbstractC165617oR.A0J(new C38554IPv(fbUserSession, C53U.A00(10.0f), C61692qy.A01(AbstractC165627oS.A0Y(AbstractC22360AkL.A0W(C61692qy.A01(null, C0RG.A07, AnimatorInflater.loadStateListAnimator(c2h4A0V.A00.A0C, C01903.state_animator_media_touch), 2), new C29737DxV(c1075453g, c25226Bsd, interfaceC30059E6w, list, i, iA08, 0), 2), C0RG.A0Y, new C29737DxV(c1075453g, c25226Bsd, interfaceC30059E6w, list, i, iA08, 1)), C0RG.A03, z2 ? new DxZ(c2h4A0V, c1075453g, c25226Bsd, interfaceC30059E6w, list, i, iA08, z2) : null, 2), interfaceC30059E6w, -1, -1, z3), c41681s6, c2h4A0V, c29xA00), c2q5A0X);
    }
}
