package p000X;

import android.content.pm.PackageManager;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.TcZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58781TcZ implements InterfaceC161947hw {
    public static final Map A01;
    public final PackageManager A00 = FbInjector.A00().getPackageManager();

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        builder.put("350685531728", "com.facebook.katana");
        builder.put("256002347743983", "com.facebook.orca");
        builder.put("121876164619130", "com.facebook.pages.app");
        builder.put("306069495113", "com.whatsapp");
        builder.put("567067343352427", "com.instagram.android");
        builder.put("3419628305025917", "com.instagram.barcelona");
        builder.put("295940867235646", "com.instagram.bolt");
        builder.put("881555691867714", "com.instagram.layout");
        builder.put("358698234273213", "com.facebook.groups");
        builder.put("794956213882720", "com.facebook.moments");
        builder.put("255620677933453", "com.facebook.slingshot");
        builder.put("1548792348668883", "com.oculus.home");
        builder.put("1437758943160428", "com.oculus.horizon");
        builder.put("1753649448247858", "com.facebook.flash");
        builder.put("275254692598279", "com.facebook.lite");
        builder.put("243085373308503", "com.facebook.study");
        builder.put("257637621624717", "com.facebook.viewpoints");
        builder.put("388177446008673", "com.facebook.stella");
        A01 = ECF.A16(builder, "624536201004543", "com.oculus.twilight");
    }

    @NeverInline
    public C58781TcZ() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean] */
    @Override // p000X.InterfaceC161947hw
    public C2R7 AVk(String str, long j) {
        C2R7 c2r7 = new C2R7(C18M.A00(944));
        Map map = A01;
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            String strA0c = AnonymousClass001.A0c(strA0h, map);
            PackageManager packageManager = this.A00;
            int i = 0;
            if (packageManager != null) {
                try {
                    i = packageManager.getApplicationInfo(strA0c, 0).enabled;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
            }
            c2r7.A0C(strA0h, i);
        }
        return c2r7;
    }
}
