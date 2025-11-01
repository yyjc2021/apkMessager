package p000X;

import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IMP extends C1H4 {
    public int A00;
    public C29X A01;
    public ImagineSuggestion A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ImagineSuggestion imagineSuggestion = this.A02;
        String str = imagineSuggestion.A07;
        String str2 = imagineSuggestion.A05;
        KKY kky = new KKY(C0RG.A0C, null, 1.0f, 0.98f, false);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(str, null);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        C29Y c29y = C29X.A02;
        c2h4A0V.A00(new C38594IRl(null, null, null, scaleType, null, null, interfaceC162197iLA02, null, C61672qw.A00(C61672qw.A00(null, C0RG.A00, 40.0f, 0), C0RG.A0Y, 1.0f, 1), "StickerSuggestionComponent", MapboxConstants.ANIMATION_DURATION_SHORT, false, true));
        String strA0O = AbstractC10760Rg.A0O(str2, '\"', '\"');
        EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A06;
        return AbstractC36435HSq.A16(AbstractC165607oQ.A0a(new IQY(null, AbstractC22362AkN.A0X(null, AbstractC22353AkE.A0n(0, AbstractC165627oS.A0E()), 0, AbstractC165617oR.A05()), enumC65342xb, null, EnumC40033Iyx.A2w, enumC40028Iys, C39687ItF.A00, strA0O, null, null, null, 0, 0, false), c41681s6, c2h4A0V, c29x), c29y, kky, C43743KkR.A00(this, 43), null);
    }
}
