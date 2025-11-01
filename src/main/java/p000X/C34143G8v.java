package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.G8v */
/* loaded from: classes7.dex */
public final class C34143G8v {
    public final C273418w A00 = C273518x.A00(16782);

    public final C35876H5o A00(Uri uri, ImmutableList immutableList) {
        C35876H5o c35876H5o;
        C24750yX.A0G(immutableList, 1);
        int size = immutableList.size();
        C51182Of c51182Of = (C51182Of) C273418w.A0D(this.A00);
        if (size >= 3) {
            ImmutableList immutableListSubList = immutableList.subList(0, 3);
            C24750yX.A0C(immutableListSubList);
            c35876H5o = new C35876H5o();
            c35876H5o.A01 = c51182Of;
            c35876H5o.A02 = immutableListSubList;
        } else {
            c35876H5o = new C35876H5o();
            c35876H5o.A01 = c51182Of;
            c35876H5o.A02 = immutableList;
        }
        c35876H5o.A00 = uri;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c35876H5o;
    }
}
