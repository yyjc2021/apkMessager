package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.D4s */
/* loaded from: classes6.dex */
public final class C27797D4s {
    public Map A00 = new C06A(0);

    public C27797D4s() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static ParcelableSecondaryData A00(Parcelable parcelable, C27797D4s c27797D4s) {
        c27797D4s.A02(parcelable);
        return c27797D4s.A01();
    }

    public ParcelableSecondaryData A01() {
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(this.A00);
        ParcelableSecondaryData parcelableSecondaryData = new ParcelableSecondaryData();
        parcelableSecondaryData.A00 = immutableMapCopyOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return parcelableSecondaryData;
    }

    public void A02(Parcelable parcelable) {
        C18N.A1M(parcelable, this.A00, ParcelableSecondaryData.A00(parcelable.getClass(), null));
    }
}
