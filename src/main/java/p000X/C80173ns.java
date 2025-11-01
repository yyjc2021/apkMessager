package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.3ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80173ns {
    public final C80003nb A00;
    public final Map A01;
    public final Map A02;
    public final Map A03;
    public final Executor A04;

    public C80173ns(C80003nb c80003nb, Executor executor) {
        C24750yX.A0G(executor, 1);
        this.A04 = executor;
        this.A00 = c80003nb;
        this.A03 = new LinkedHashMap();
        this.A02 = new LinkedHashMap();
        this.A01 = new LinkedHashMap();
    }

    public static final Object A00(InterfaceC881448s interfaceC881448s, C80023nd c80023nd, Class cls) {
        Object objA05;
        C02M.A05("SubscriptionManager.getRsysOrSharedModel", -329391408);
        try {
            if (interfaceC881448s == null) {
                objA05 = c80023nd.A00(cls);
            } else {
                AbstractC186988qx abstractC186988qx = c80023nd.A00;
                objA05 = abstractC186988qx != null ? abstractC186988qx.A05(interfaceC881448s) : null;
            }
            C02M.A00(1234572049);
            return objA05;
        } catch (Throwable th) {
            C02M.A00(-2009592058);
            throw th;
        }
    }
}
