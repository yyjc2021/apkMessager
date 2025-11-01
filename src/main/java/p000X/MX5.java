package p000X;

import android.net.Uri;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MX5 {
    public Uri A00;
    public boolean A01;

    public final MBH A00(String str, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        MBH mbh = new MBH();
        mbh.A03 = -1;
        if (this.A00 == null) {
            throw AnonymousClass001.A0L("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        mbh.A00 = this;
        mbh.A02 = str;
        mbh.A01 = boolValueOf;
        mbh.A04 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mbh;
    }
}
