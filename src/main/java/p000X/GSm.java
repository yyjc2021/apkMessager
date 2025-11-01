package p000X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class GSm {
    public static final AtomicLong A02 = new AtomicLong(0);
    public final C78773lK A01 = (C78773lK) C272118f.A01(81983);
    public final PackageManager A00 = (PackageManager) C272118f.A01(131194);

    private final PendingIntent A00(Context context) {
        Intent launchIntentForPackage = this.A00.getLaunchIntentForPackage(FbInjector.A00().getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setFlags(67174400);
        }
        C072409y c072409y = new C072409y();
        c072409y.A0C(launchIntentForPackage);
        return c072409y.A01(context, (int) System.currentTimeMillis(), 134217728);
    }

    public static final C1518078k A01(Context context, GSm gSm) throws JSONException, NumberFormatException {
        int iA01 = gSm.A01.A01();
        String strA02 = A02(context);
        C1518078k c1518078k = new C1518078k(context, strA02);
        c1518078k.A03 = -1;
        c1518078k.A0J("");
        c1518078k.A08(iA01);
        c1518078k.A0R = "service";
        c1518078k.A0e = true;
        c1518078k.A0M(true);
        if (strA02 != null) {
            c1518078k.A0S = strA02;
        }
        PendingIntent pendingIntentA00 = gSm.A00(context);
        if (pendingIntentA00 != null) {
            c1518078k.A0A(pendingIntentA00);
            c1518078k.A0G(new C125735vu(pendingIntentA00, (IconCompat) null, C18O.A0f(context, AbstractC22360AkL.A0q(context), 2132025420)));
        }
        return c1518078k;
    }

    public static final String A02(Context context) throws JSONException, NumberFormatException {
        C78753lI c78753lI = (C78753lI) C272118f.A01(68123);
        String strA05 = c78753lI.A05(20043);
        NotificationChannel notificationChannelA0D = ((C40341pU) C272118f.A01(66069)).A0D(c78753lI.A05(20043));
        context.getSystemService("notification");
        return (notificationChannelA0D == null || notificationChannelA0D.getId() == null) ? strA05 : notificationChannelA0D.getId();
    }

    public static final String A03(Context context, EnumC55002cn enumC55002cn, int i) throws Resources.NotFoundException {
        Resources resources;
        int i2;
        int iOrdinal = enumC55002cn.ordinal();
        if (iOrdinal != 2) {
            resources = context.getResources();
            i2 = R.plurals._name_removed__res_0x7f12006f;
            if (iOrdinal != 4) {
                i2 = R.plurals._name_removed__res_0x7f120068;
            }
        } else {
            resources = context.getResources();
            i2 = R.plurals._name_removed__res_0x7f12006b;
        }
        String quantityString = resources.getQuantityString(i2, i);
        C24750yX.A0C(quantityString);
        return quantityString;
    }

    public static final String A04(Context context, EnumC55002cn enumC55002cn, int i) throws Resources.NotFoundException {
        Resources resources;
        int i2;
        int iOrdinal = enumC55002cn.ordinal();
        if (iOrdinal != 2) {
            resources = context.getResources();
            i2 = R.plurals._name_removed__res_0x7f120072;
            if (iOrdinal != 4) {
                i2 = R.plurals._name_removed__res_0x7f12006a;
            }
        } else {
            resources = context.getResources();
            i2 = R.plurals._name_removed__res_0x7f12006e;
        }
        String quantityString = resources.getQuantityString(i2, i, AbstractC22360AkL.A0q(context));
        C24750yX.A0C(quantityString);
        return quantityString;
    }

    public final Notification A05(Context context, String str, int i) {
        int iA01 = this.A01.A01();
        C1518078k c1518078k = new C1518078k(context, A02(context));
        c1518078k.A03 = -1;
        c1518078k.A0K(str);
        c1518078k.A08(iA01);
        c1518078k.A0R = "service";
        c1518078k.A0e = true;
        c1518078k.A05 = 100;
        c1518078k.A04 = i;
        c1518078k.A0f = false;
        c1518078k.A09(0L);
        PendingIntent pendingIntentA00 = A00(context);
        if (pendingIntentA00 != null) {
            c1518078k.A0A(pendingIntentA00);
            c1518078k.A0G(new C125735vu(pendingIntentA00, (IconCompat) null, C18O.A0f(context, AbstractC22360AkL.A0q(context), 2132025420)));
        }
        return ECG.A04(c1518078k);
    }
}
