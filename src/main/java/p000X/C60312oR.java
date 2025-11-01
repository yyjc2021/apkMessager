package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.2oR */
/* loaded from: classes2.dex */
public final class C60312oR extends AbstractC68693Cq {
    public C59992nu A00;
    public C60322oT A01;
    public final Context A02;
    public final C60172oC A03;
    public final AnonymousClass027 A04;
    public final AbstractC19810oj A05;
    public final C08240Eg A06;
    public final String A07;
    public final Map A08;
    public final Executor A09;
    public final AtomicBoolean A0A;
    public final boolean A0B;

    public C60312oR(Context context, C60172oC c60172oC, AnonymousClass027 anonymousClass027, AbstractC19810oj abstractC19810oj, C08240Eg c08240Eg, Executor executor) {
        Object systemService;
        C24750yX.A0G(abstractC19810oj, 2);
        C24750yX.A0G(c60172oC, 3);
        C24750yX.A0G(anonymousClass027, 4);
        C24750yX.A0G(c08240Eg, 5);
        C24750yX.A0G(executor, 6);
        this.A0A = new AtomicBoolean(false);
        this.A08 = new HashMap();
        this.A07 = "Facebook";
        this.A02 = context;
        this.A09 = executor;
        this.A05 = abstractC19810oj;
        this.A03 = c60172oC;
        this.A04 = anonymousClass027;
        this.A06 = c08240Eg;
        this.A0B = true;
        Throwable th = null;
        try {
            systemService = context.getSystemService("connectivity");
        } catch (Throwable th2) {
            th = th2;
        }
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            throw C0RU.createAndThrow();
        }
        if (((ConnectivityManager) systemService) == null) {
            if (th != null) {
                C18960nH.A0J("FacebookVoltronDownloader", "Failed to get ConnectivityManager", th);
            } else {
                C18960nH.A0G("FacebookVoltronDownloader", "Failed to get ConnectivityManager");
            }
        }
    }
}
