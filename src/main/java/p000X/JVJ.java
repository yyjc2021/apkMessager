package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.orca.R;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class JVJ {
    public final Context A00 = C18N.A0D();

    public final String A00(long j) throws Resources.NotFoundException {
        String string;
        Resources resources;
        int i;
        int i2;
        Object[] objArrA1a;
        Long lValueOf;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long hours = timeUnit.toHours(j);
        long minutes = timeUnit.toMinutes(j - TimeUnit.HOURS.toMillis(hours));
        Context context = this.A00;
        if (hours > 0) {
            resources = context.getResources();
            if (minutes > 0) {
                i = R.plurals._name_removed__res_0x7f12005f;
                i2 = (int) hours;
                objArrA1a = AbstractC93754aD.A1a(hours, minutes);
                string = resources.getQuantityString(i, i2, objArrA1a);
                C24750yX.A0C(string);
                return string;
            }
            i = R.plurals._name_removed__res_0x7f12005e;
            i2 = (int) hours;
            objArrA1a = new Object[1];
            lValueOf = Long.valueOf(hours);
        } else {
            if (minutes <= 0) {
                string = context.getResources().getString(2132024759);
                C24750yX.A0C(string);
                return string;
            }
            resources = context.getResources();
            i = R.plurals._name_removed__res_0x7f120060;
            i2 = (int) minutes;
            objArrA1a = new Object[1];
            lValueOf = Long.valueOf(minutes);
        }
        objArrA1a[0] = lValueOf;
        string = resources.getQuantityString(i, i2, objArrA1a);
        C24750yX.A0C(string);
        return string;
    }
}
