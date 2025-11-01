package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Locale;

/* renamed from: X.5ca */
/* loaded from: classes4.dex */
public final class C115825ca {
    public String A00;
    public String A01;
    public boolean A02;
    public ConnectivityManager A03;
    public final Context A04;
    public final boolean A05;
    public final boolean A06;

    public C115825ca(Context context, boolean z, boolean z2) {
        if (context == null) {
            C0OO.A00(context);
            throw C0RU.createAndThrow();
        }
        this.A04 = context;
        this.A05 = z;
        this.A06 = z2;
    }

    public ConnectivityManager A00() {
        if (this.A03 == null) {
            try {
                this.A03 = (ConnectivityManager) this.A04.getSystemService("connectivity");
            } catch (NullPointerException unused) {
            }
        }
        return this.A03;
    }

    public String A01() {
        NetworkInfo activeNetworkInfo;
        String typeName = this.A00;
        if (typeName == null) {
            ConnectivityManager connectivityManagerA00 = A00();
            if (connectivityManagerA00 == null || (activeNetworkInfo = connectivityManagerA00.getActiveNetworkInfo()) == null || (typeName = activeNetworkInfo.getTypeName()) == null) {
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
            if (this.A05) {
                this.A00 = typeName.toUpperCase(Locale.US);
            }
        }
        return typeName;
    }

    public boolean A02() {
        NetworkInfo activeNetworkInfo;
        String str = this.A00;
        if (str != null) {
            return str.equals("WIFI");
        }
        ConnectivityManager connectivityManagerA00 = A00();
        if (connectivityManagerA00 == null || (activeNetworkInfo = connectivityManagerA00.getActiveNetworkInfo()) == null) {
            return false;
        }
        return (AnonymousClass001.A1P(activeNetworkInfo.getType(), 9) && this.A06) || AnonymousClass001.A1P(activeNetworkInfo.getType(), 1);
    }
}
