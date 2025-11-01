package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.facebook.fbservice.service.ServiceException;

/* loaded from: classes7.dex */
public final class GRP {
    public final int A00;
    public final Activity A01;
    public final DialogInterface.OnClickListener A02;
    public final ServiceException A03;
    public final String A04;
    public final String A05;

    public GRP(GD1 gd1) {
        this.A05 = gd1.A05;
        this.A04 = gd1.A04;
        this.A03 = gd1.A03;
        this.A02 = gd1.A02;
        this.A01 = gd1.A01;
        this.A00 = gd1.A00;
    }

    public GRP(Activity activity, DialogInterface.OnClickListener onClickListener, ServiceException serviceException, String str, String str2, int i) {
        this.A05 = str2;
        this.A04 = str;
        this.A03 = serviceException;
        this.A02 = onClickListener;
        this.A01 = activity;
        this.A00 = i;
    }

    public static GD1 A00(Context context) {
        return new GD1(context.getResources());
    }

    public static void A01(GD1 gd1, C125865w9 c125865w9) {
        c125865w9.A02(new GRP(gd1));
    }
}
