package p000X;

import android.util.Pair;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class CallableC62292rz implements Callable {

    /* renamed from: $t */
    public final int f149$t;
    public final Object A00;

    @NeverInline
    public CallableC62292rz(Function0 function0, int i) {
        this.f149$t = i;
        if (i != 0) {
            this.A00 = function0;
        } else {
            this.A00 = function0;
        }
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        boolean z;
        switch (this.f149$t) {
            case 0:
                return ((Function0) this.A00).invoke();
            case 1:
                return ((Supplier) this.A00).get();
            case 2:
                Map map = (Map) ((C03G) this.A00).element;
                LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), ((Future) entry.getValue()).get());
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (entry2.getValue() != null) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                return ImmutableMap.copyOf((Map) linkedHashMap2);
            case 3:
                C51442Pk c51442Pk = (C51442Pk) this.A00;
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378183852052191204L)) {
                    c51442Pk.A05.clear();
                }
                return true;
            case 4:
                ((Function0) this.A00).invoke();
                return C0Es.A00;
            case 5:
                C61352qL.A01((C61352qL) this.A00);
                return null;
            case 6:
                C61352qL c61352qL = (C61352qL) this.A00;
                try {
                    long jA0E = C18P.A0E(c61352qL.A02);
                    synchronized (C61352qL.A0G) {
                        if (jA0E - C61352qL.A06 > C61352qL.A05) {
                            C61352qL.A06 = jA0E;
                            if (C61352qL.A07 != null) {
                                UUID uuidA00 = AbstractC066106z.A00();
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(uuidA00);
                                sbA0k.append("-");
                                String strA0e = AnonymousClass001.A0e(C61352qL.A08, sbA0k);
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                sbA0k2.append(uuidA00);
                                sbA0k2.append("-");
                                String strA0e2 = AnonymousClass001.A0e(C61352qL.A09, sbA0k2);
                                C0M4 c0m4 = c61352qL.A01;
                                Future futureSubmit = ((ExecutorService) c0m4.get()).submit(new OHQ(strA0e, c61352qL, 6));
                                Future futureSubmit2 = ((ExecutorService) c0m4.get()).submit(new OHQ(strA0e2, c61352qL, 6));
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                Pair pair = (Pair) futureSubmit.get(5L, timeUnit);
                                Pair pair2 = (Pair) futureSubmit2.get(5L, timeUnit);
                                C68503Aj c68503Aj = C61352qL.A07;
                                String str = (String) pair.first;
                                String str2 = (String) pair.second;
                                String str3 = (String) pair2.first;
                                String str4 = (String) pair2.second;
                                C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c68503Aj.A00.get()), C1OD.A02, "netseer_ipaddr_assoc");
                                if (c62112rgA00.isSampled()) {
                                    c62112rgA00.A7f("target_hostname_v4", strA0e);
                                    c62112rgA00.A7f("target_hostname_v6", strA0e2);
                                    if (!str.equals("")) {
                                        c62112rgA00.A7f("client_public_ipv4", str);
                                    }
                                    if (!str2.equals("")) {
                                        c62112rgA00.A7f("server_ipv4", str2);
                                    }
                                    if (!str3.equals("")) {
                                        c62112rgA00.A7f("client_public_ipv6", str3);
                                    }
                                    if (!str4.equals("")) {
                                        c62112rgA00.A7f("server_ipv6", str4);
                                    }
                                    c62112rgA00.Beo();
                                }
                            }
                        }
                    }
                    z = true;
                } catch (InterruptedException | RuntimeException | ExecutionException | TimeoutException unused) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                return ((C59012lW) ((InterfaceC75703dU) ((C0M4) this.A00).get())).A08;
        }
    }

    public CallableC62292rz(Object obj, int i) {
        this.f149$t = i;
        this.A00 = obj;
    }
}
