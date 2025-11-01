package p000X;

import android.text.TextUtils;
import com.facebook.locationsharing.core.models.LiveLocationSharer;

/* loaded from: classes8.dex */
public final class KUV implements Runnable {
    public static final String __redex_internal_original_name = "LocationSharingMapViewHelper$5$1";
    public final /* synthetic */ C42516KAo A00;
    public final /* synthetic */ String A01;

    public KUV(C42516KAo c42516KAo, String str) {
        this.A00 = c42516KAo;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        C40617JLl c40617JLl = ((C42524KAw) this.A00.A00).A0I;
        String str = this.A01;
        C37744Hvw c37744Hvw = c40617JLl.A00.A06;
        if (((AbstractC40147J2l) c37744Hvw).A01) {
            C4GG it = C37744Hvw.A00(c37744Hvw).A09.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(((LiveLocationSharer) it.next()).A04, str)) {
                    AbstractC37745Hvx.A07(c37744Hvw, str, "SHARER_SELECTED");
                    return;
                }
            }
        }
    }
}
