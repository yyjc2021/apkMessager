package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.icu.text.DateFormat;
import java.text.Format;

/* loaded from: classes6.dex */
public final class D4B {
    public static final D4B A00 = new D4B();
    public static final C74573bP A01 = new ThreadLocal() { // from class: X.3bP
        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMd, yyyy");
            C24750yX.A0C(instanceForSkeleton);
            return instanceForSkeleton;
        }
    };

    public final String A00(Context context, long j) {
        long j2;
        long j3;
        Integer num;
        int i;
        int i2;
        int i3;
        C24750yX.A0G(context, 1);
        long jNow = C18P.A0P().now() - j;
        Resources resources = context.getResources();
        synchronized (this) {
            j2 = jNow / 3600000;
            j3 = jNow / 86400000;
            num = jNow < 60000 ? C0RG.A00 : jNow < 3600000 ? C0RG.A01 : jNow < 86400000 ? C0RG.A0C : j2 < 48 ? C0RG.A0N : j2 < 168 ? C0RG.A0Y : j2 < 336 ? C0RG.A0j : j3 < 30 ? C0RG.A0u : j3 < 60 ? C0RG.A15 : j3 < 90 ? C0RG.A1G : C0RG.A1O;
        }
        switch (num.intValue()) {
            case 0:
                i = 2132018547;
                return resources.getString(i);
            case 1:
                i2 = (int) (jNow / 60000);
                i3 = 2132018548;
                return resources.getString(i3, AnonymousClass001.A1Z(i2));
            case 2:
                i2 = (int) j2;
                i3 = 2132018546;
                return resources.getString(i3, AnonymousClass001.A1Z(i2));
            case 3:
                i = 2132018542;
                return resources.getString(i);
            case 4:
                i2 = (int) j3;
                i3 = 2132018545;
                return resources.getString(i3, AnonymousClass001.A1Z(i2));
            case 5:
                i = 2132018544;
                return resources.getString(i);
            case 6:
                i2 = (int) (jNow / 604800000);
                i3 = 2132018550;
                return resources.getString(i3, AnonymousClass001.A1Z(i2));
            case 7:
                i = 2132018543;
                return resources.getString(i);
            case 8:
                i2 = (int) (jNow / 2592000000L);
                i3 = 2132018549;
                return resources.getString(i3, AnonymousClass001.A1Z(i2));
            default:
                Format format = (Format) A01.get();
                if (format != null) {
                    return format.format(Long.valueOf(j));
                }
                return null;
        }
    }
}
