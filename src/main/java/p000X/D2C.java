package p000X;

import android.webkit.MimeTypeMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class D2C {
    public static final String A00 = AbstractC10760Rg.A0a("mime_type!='", MimeTypeMap.getSingleton().getMimeTypeFromExtension("gif"), '\'');

    public static final C28445Daq A00(EB8 eb8) {
        C24750yX.A0G(eb8, 0);
        C28443Dao c28443Dao = new C28443Dao();
        C28445Daq c28445Daq = new C28445Daq();
        c28445Daq.A01 = eb8;
        c28445Daq.A00 = c28443Dao;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c28445Daq;
    }
}
