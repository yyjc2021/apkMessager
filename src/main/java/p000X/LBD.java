package p000X;

import android.os.Parcelable;
import com.facebook.common.locale.Country;
import com.google.common.base.Preconditions;
import java.util.Locale;

/* loaded from: classes9.dex */
public final class LBD extends C3Jf {

    /* renamed from: $t */
    public final int f2684$t;
    public final Object A00;

    public LBD(Object obj, int i) {
        this.f2684$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C3Jf
    public /* bridge */ /* synthetic */ Object A01(Object obj) {
        switch (this.f2684$t) {
            case 0:
                return new Locale("", (String) obj);
            case 1:
                Object obj2 = ((LBK) this.A00).A02.get(obj);
                if (obj2 != null) {
                    return new Country((Locale) obj2);
                }
                Preconditions.checkNotNull(obj2);
                throw C0RU.createAndThrow();
            default:
                return ((AbstractC864840v) ((ME0) this.A00).A01.get()).A00((Parcelable) obj).get();
        }
    }
}
