package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class OF8 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverWebviewService$useNativeShortcutFlow$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C47979MrU A01;
    public final /* synthetic */ QuicksilverWebviewService A02;
    public final /* synthetic */ Integer A03;

    public OF8(FbUserSession fbUserSession, C47979MrU c47979MrU, QuicksilverWebviewService quicksilverWebviewService, Integer num) {
        this.A02 = quicksilverWebviewService;
        this.A00 = fbUserSession;
        this.A03 = num;
        this.A01 = c47979MrU;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        String str3;
        String str4;
        QuicksilverWebviewService quicksilverWebviewService = this.A02;
        C48201Mvq c48201Mvq = quicksilverWebviewService.A0M;
        if (c48201Mvq != null) {
            FbUserSession fbUserSession = this.A00;
            Integer num = this.A03;
            C47979MrU c47979MrU = this.A01;
            C48291Myi c48291Myi = new C48291Myi(quicksilverWebviewService);
            C24750yX.A0G(fbUserSession, 0);
            c48201Mvq.A00 = c47979MrU;
            c48201Mvq.A01 = c48291Myi;
            c48201Mvq.A03 = C18O.A0e();
            c48201Mvq.A02 = num;
            NH0 nh0 = c48201Mvq.A08;
            C48215Mw4 c48215Mw4 = nh0.A09;
            Uri uriA04 = (c48215Mw4 == null || (str4 = c48215Mw4.A0i) == null) ? null : C0C4.A04(str4);
            NP2 np2 = (NP2) c48201Mvq.A0A.get();
            C273418w.A0G(c48201Mvq.A07);
            String str5 = "";
            if (NPR.A05()) {
                C49777Nyg c49777Nyg = new C49777Nyg(fbUserSession, np2, c48201Mvq);
                C51332Ox c51332OxA0F = ((C36571hz) C1C7.A02(null, fbUserSession, 16670)).A0F(uriA04, AnonymousClass001.A0t());
                C48177MvN c48177MvN = new C48177MvN();
                C45008LJq c45008LJq = c48201Mvq.A09;
                c48177MvN.A00 = c45008LJq.getContext();
                c48177MvN.A02 = c51332OxA0F;
                Resources resources = c45008LJq.getResources();
                c48177MvN.A06 = resources.getString(2132023583);
                C48215Mw4 c48215Mw42 = nh0.A09;
                if (c48215Mw42 != null && (str3 = c48215Mw42.A0g) != null) {
                    str5 = str3;
                }
                c48177MvN.A03 = AbstractC93744aC.A0l(resources, str5, 2132023582);
                c48177MvN.A05 = resources.getString(2132021148);
                c48177MvN.A04 = resources.getString(2132031289);
                c48177MvN.A01 = c49777Nyg;
                ((JWG) C273418w.A0D(c48201Mvq.A06)).A00(c48177MvN);
            } else {
                C45008LJq c45008LJq2 = c48201Mvq.A09;
                ImageView imageView = c45008LJq2.A03;
                if (imageView != null) {
                    C53G c53gA0Q = AbstractC165627oS.A0Q();
                    c53gA0Q.A04(C01872._name_removed__res_0x7f18025c);
                    ((HTF) c53gA0Q).A05 = C53V.A05;
                    ((HTF) c53gA0Q).A04 = new JZA(c45008LJq2.getResources().getDimension(C01882._name_removed__res_0x7f190019), 0.0f, c45008LJq2.getContext().getColor(C01872._name_removed__res_0x7f180003), false);
                    AbstractC1286864n.A01(uriA04, imageView, new C53F(c53gA0Q), C45008LJq.A05);
                }
                Resources resources2 = c45008LJq2.getResources();
                C48215Mw4 c48215Mw43 = nh0.A09;
                if (c48215Mw43 != null && (str = c48215Mw43.A0g) != null) {
                    str5 = str;
                }
                String strA0l = AbstractC93744aC.A0l(resources2, str5, 2132021149);
                TextView textView = c45008LJq2.A04;
                if (textView != null) {
                    textView.setText(strA0l);
                }
                C273418w.A0G(c48201Mvq.A05);
                C41880Jr0.A00(c45008LJq2, null);
            }
            np2.A0B(EnumC46668MKu.A11, c48201Mvq.A02, c48201Mvq.A03);
            NjB njB = (NjB) c48201Mvq.A04.get();
            C48215Mw4 c48215Mw44 = njB.A06.A09;
            if (c48215Mw44 == null || (str2 = c48215Mw44.A0f) == null) {
                return;
            }
            C18N.A1I(C273418w.A0A(njB.A04), C18O.A0K(AbstractC47627MlW.A06, str2), true);
        }
    }
}
