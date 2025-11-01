package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.4Qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C91774Qf extends AbstractC82143rW {
    public final long A00;
    public final long A01;

    public /* synthetic */ C91774Qf(String str, String str2, Map map, long j, long j2) {
        String name = Thread.currentThread().getName();
        C1HA c1ha = C1HA.A02;
        C24750yX.A0G(str, 3);
        C18P.A1K(str2, name);
        C0GK c0gk = new C0GK();
        c0gk.put("timestamp", Long.valueOf(j));
        C52845PuP c52845PuP = new C52845PuP();
        c52845PuP.A00 = j2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0gk.put(TraceFieldType.Duration, c52845PuP);
        c0gk.putAll(map);
        super(c1ha, str, str2, name, c0gk.A06());
        this.A01 = j;
        this.A00 = j2;
    }
}
