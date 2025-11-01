package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.litho.ComponentsSystrace;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public final class Kb2 implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C58472je A02;
    public final /* synthetic */ C42010Jtj A03;
    public final /* synthetic */ L02 A04;
    public final /* synthetic */ C118825ig A05;
    public final /* synthetic */ List A06;
    public final /* synthetic */ List A07;

    public Kb2(C58472je c58472je, C42010Jtj c42010Jtj, L02 l02, C118825ig c118825ig, List list, List list2, int i, int i2) {
        this.A03 = c42010Jtj;
        this.A04 = l02;
        this.A05 = c118825ig;
        this.A06 = list;
        this.A07 = list2;
        this.A01 = i;
        this.A02 = c58472je;
        this.A00 = i2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C42010Jtj c42010Jtj = this.A03;
        L02 l02 = this.A04;
        C118825ig c118825ig = this.A05;
        List list = this.A06;
        List list2 = this.A07;
        int i = this.A01;
        C58472je c58472je = this.A02;
        int i2 = this.A00;
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            L00 l00A06 = AbstractC42032JuC.A06(c118825ig);
            String strBGC = l02.BGC(36, "");
            int iIndexOf = strBGC.indexOf(63);
            l00A06.ABK(AbstractC10760Rg.A0Z("NtAsyncActionQuery: ", iIndexOf >= 0 ? strBGC.substring(0, iIndexOf) : XplatRemoteAsset.UNKNOWN));
        }
        C64352vo c64352voA00 = C64352vo.A00(89);
        c64352voA00.A02(c58472je, "params");
        c64352voA00.A07(AbstractC22351AkC.A00(79), Integer.valueOf((AbstractC84813wv.A00() * 94) / 160));
        String strBGC2 = l02.BGC(49, "");
        if (!AbstractC29281Ij.A0A(strBGC2)) {
            c64352voA00.A08("feed_story_render_location", strBGC2);
            c64352voA00.A08("fb_shorts_location", strBGC2);
        }
        AbstractC36939Hfp.A00(c118825ig);
        c64352voA00.A06("include_image_ranges", AbstractC22353AkE.A0q(C18N.A1X(C1CO.A08(), 36313299947953160L)));
        c64352voA00.A06("fetch_messenger_contact", false);
        int i3 = l02.getInt(58, 0);
        int i4 = l02.getInt(59, 0);
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        String string = l02.getString(65);
        if (string != null && string.equals("graph_query")) {
            c84793wtA00.A08 = EnumC84823wx.A04;
        }
        if (i3 == 0 || i4 == 0) {
            c84793wtA00.A04 = 0L;
        } else {
            long j = i4;
            c84793wtA00.A0C(j);
            c84793wtA00.A0B(j);
        }
        AbstractC42032JuC.A01(c118825ig).A00(L6G.class);
        C42010Jtj.A00(c42010Jtj, l02, "query_start", i2);
        C85303yD c85303yDA03 = ((C1OB) C1C7.A04(AbstractC36939Hfp.A00(c118825ig), 16586)).A03(c84793wtA00);
        if (zBc3) {
            L00.A00(c118825ig);
        }
        C1E6.A0C(c42010Jtj.A0A, new KJV(c58472je, c42010Jtj, l02, c118825ig, list2, list, i2, l02.Aeo(), i), c85303yDA03);
        return c85303yDA03;
    }
}
