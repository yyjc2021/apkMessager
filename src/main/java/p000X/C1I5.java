package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;

/* renamed from: X.1I5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1I5 implements CallerContextable {
    public static final String __redex_internal_original_name = "FetchFileExecutorImpl";
    public final Context A00;
    public final C4E9 A01;
    public final C0M4 A02;
    public volatile L79 A03;

    public C1I5(Context context, C4E9 c4e9) {
        this.A01 = c4e9;
        c4e9.A00(0);
        this.A00 = context;
        this.A02 = C273518x.A00(16397);
    }

    public static C54912ca A00(C54642c5 c54642c5, C1I5 c1i5) {
        try {
            Uri uriA04 = C0C4.A04(c54642c5.A02);
            C24750yX.A0G(uriA04, 0);
            CallerContext callerContextA06 = CallerContext.A06(C1I5.class);
            ImmutableMap immutableMap = C112425Or.A06;
            return (C54912ca) ((C60262oM) C28231Dh.A01(c1i5.A00, 100913)).A02(new C112425Or(uriA04, callerContextA06, new L8N(c54642c5, c1i5)));
        } catch (IOException unused) {
            return null;
        }
    }
}
