package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class T88 {
    public static final T88 A00;

    static {
        if (!"".isEmpty()) {
            throw C18O.A0W("Missing required properties:", "");
        }
        SRG srg = new SRG();
        srg.A04 = 10485760L;
        srg.A01 = 200;
        srg.A00 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        srg.A03 = 604800000L;
        srg.A02 = 81920;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = srg;
    }
}
