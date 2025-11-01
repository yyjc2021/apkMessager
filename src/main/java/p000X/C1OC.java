package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Locale;

/* renamed from: X.1OC */
/* loaded from: classes2.dex */
public final class C1OC {
    public final C273418w A01 = C273518x.A00(131128);
    public final C273418w A00 = C273518x.A00(16518);

    public final void A00(Integer num, String str, Throwable th, Locale locale, boolean z) {
        C24750yX.A0G(num, 2);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "fbresources_loading_failure");
        if (c62112rgA0A.isSampled()) {
            if (locale != null) {
                c62112rgA0A.A7f("locale", locale.toString());
            }
            c62112rgA0A.A7f("file_format", AbstractC55142dL.A00(num));
            c62112rgA0A.A5N("is_from_waiting_activity_screen", Boolean.valueOf(z));
            c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str);
            if (th != null) {
                c62112rgA0A.A7f("error", th.toString());
            }
            c62112rgA0A.Beo();
        }
    }
}
