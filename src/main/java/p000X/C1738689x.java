package p000X;

import android.content.Context;
import android.graphics.Point;
import android.view.WindowManager;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Set;

/* renamed from: X.89x */
/* loaded from: classes5.dex */
public final class C1738689x {
    public int A00;
    public final Context A01 = C18N.A0D();
    public final Set A02 = new C0SN(0);

    public static final Point A00(C1738689x c1738689x) {
        Point point = new Point();
        Context context = c1738689x.A01;
        Object systemService = context.getSystemService("window");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getSize(point);
        int i = point.x;
        c1738689x.A00 = i > 0 ? i / 2 : context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190148);
        return point;
    }

    public static final C84793wt A01(C84783ws c84783ws, ThreadKey threadKey, C1738689x c1738689x) {
        boolean zContains;
        Set set = c1738689x.A02;
        synchronized (set) {
            zContains = set.contains(threadKey);
            if (zContains) {
                set.remove(threadKey);
            }
        }
        int iA08 = zContains ? 0 : C18N.A08(C1CO.A08(), 36603596787227543L);
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        long j = iA08;
        c84793wtA00.A0C(j);
        if (!zContains) {
            c84793wtA00.A0B(j);
        }
        return c84793wtA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C64352vo A02(Point point, ThreadKey threadKey, C1738689x c1738689x, String str, String str2) {
        boolean z;
        AbstractC272018e.A05(147485);
        boolean zA1U = AnonymousClass001.A1U(C272118f.A01(131142));
        C64352vo c64352vo = new C64352vo(83);
        c64352vo.A08("cursor_id", str);
        c64352vo.A08("thread_id", C18O.A0g(threadKey));
        c64352vo.A09("fetch_size", 99);
        c64352vo.A09(Property.ICON_TEXT_FIT_WIDTH, point.x);
        c64352vo.A09(Property.ICON_TEXT_FIT_HEIGHT, point.y);
        c64352vo.A09(AbstractC93724aA.A00(478), c1738689x.A00);
        c64352vo.A08("media_type", str2);
        if (!C18N.A1X(C1CO.A08(), 36315627819902872L)) {
            z = zA1U;
        }
        c64352vo.A0B("is_shared_files_enabled", z);
        return c64352vo;
    }

    public final void A03(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        Set set = this.A02;
        synchronized (set) {
            set.add(threadKey);
        }
    }
}
