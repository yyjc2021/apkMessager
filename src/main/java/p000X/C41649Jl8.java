package p000X;

import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.Jl8 */
/* loaded from: classes8.dex */
public final class C41649Jl8 {
    public static final C41649Jl8 A00 = new C41649Jl8();

    public final void A00(Context context, EnumC39826IvX enumC39826IvX, String str, String str2, String str3) {
        boolean zA0V = C24750yX.A0V(context, str);
        C24750yX.A0G(str3, 4);
        Object systemService = context.getSystemService("download");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
        DownloadManager downloadManager = (DownloadManager) systemService;
        Uri uriA0F = AbstractC93734aB.A0F(str2);
        if ("data".equalsIgnoreCase(uriA0F.getScheme())) {
            long j = Long.parseLong(str);
            C43773Kkv c43773Kkv = new C43773Kkv(str3, context, 2);
            context.getResources().getDisplayMetrics();
            C1076553s c1076553sA03 = C1075053c.A03();
            c1076553sA03.A01(null, c1076553sA03.A05(C18N.A0F(context), C5LL.A02(str2, null)), null, CallerContext.A0B("ImagineNetworkService"), j).DDv(new IE6(c43773Kkv, 3), C1E5.A01);
            return;
        }
        if ("http".equalsIgnoreCase(uriA0F.getScheme()) || "https".equalsIgnoreCase(uriA0F.getScheme())) {
            String str4 = enumC39826IvX == EnumC39826IvX.A07 ? ".mp4" : ".jpg";
            DownloadManager.Request request = new DownloadManager.Request(uriA0F);
            request.setTitle(str3).setAllowedNetworkTypes(3).setNotificationVisibility(zA0V ? 1 : 0);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, AbstractC10760Rg.A0Z(str3, str4));
            downloadManager.enqueue(request);
        }
    }
}
