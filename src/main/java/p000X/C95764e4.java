package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.systrace.Systrace;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;

/* renamed from: X.4e4 */
/* loaded from: classes4.dex */
public final class C95764e4 {
    public C51176Olb A00;
    public String A01;

    public final synchronized C51176Olb A00() {
        return this.A00;
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v35, types: [boolean, int] */
    public final synchronized C51176Olb A01() {
        C51176Olb c51176Olb;
        String str;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        c51176Olb = null;
        if (AbstractC95784e6.A00(contextA00)) {
            FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
            if (!C24750yX.areEqual(fbUserSessionA02, C19p.A07)) {
                String str2 = ((FbUserSessionImpl) fbUserSessionA02).A00;
                C51176Olb c51176Olb2 = this.A00;
                if (c51176Olb2 == null || (str = this.A01) == null || !str.equals(str2)) {
                    if (c51176Olb2 != null) {
                        c51176Olb2.A03();
                    }
                    C51176Olb c51176OlbA00 = C51176Olb.A00(FbInjector.A00(), fbUserSessionA02);
                    this.A00 = c51176OlbA00;
                    C1918792e c1918792e = c51176OlbA00.A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c1918792e.A04;
                    c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "initialize");
                    try {
                        int i = c1918792e.A00;
                        int i2 = i;
                        if (i == -1) {
                            ?? A1N = AnonymousClass001.A1N(C1918792e.A00(c1918792e) ? 1 : 0);
                            c1918792e.A00 = A1N;
                            i2 = A1N;
                        }
                        ArrayList arrayList = new ArrayList(i2);
                        if (C1918792e.A00(c1918792e)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.wearable.hera.impl.HeraMessengerPluginImplementation", "initialize");
                            try {
                                try {
                                    HeraMessengerPluginImplementation heraMessengerPluginImplementation = c1918792e.A05;
                                    C42701u9 c42701u9A02 = AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A00), new C22556Anb(fbUserSessionA02, heraMessengerPluginImplementation, (InterfaceC09350Kg) null, 37), heraMessengerPluginImplementation.A0c, 2);
                                    CompletableFuture completableFuture = new CompletableFuture();
                                    completableFuture.handle((BiFunction) new C51177Olc(new C51178Old(c42701u9A02)));
                                    c42701u9A02.BUu(new S1O(completableFuture, 5));
                                    arrayList.add(completableFuture);
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        }
                        while (true) {
                            int size = arrayList.size();
                            int i3 = c1918792e.A00;
                            int i4 = i3;
                            if (i3 == -1) {
                                ?? A1N2 = AnonymousClass001.A1N(C1918792e.A00(c1918792e) ? 1 : 0);
                                c1918792e.A00 = A1N2;
                                i4 = A1N2;
                            }
                            if (size >= i4) {
                                break;
                            }
                            arrayList.add(null);
                        }
                        c1ye.A00();
                        this.A01 = str2;
                        c51176Olb = this.A00;
                    } catch (Throwable th2) {
                        c1ye.A00();
                        throw th2;
                    }
                } else {
                    c51176Olb = c51176Olb2;
                }
            }
        } else {
            C18960nH.A0F("WARP.MessengerPluginManager", AbstractC10760Rg.A1A("WARP is not enabled isReleaseBuild:", " mobileConfigEnabled:", false, false));
            if (this.A00 != null) {
                C18960nH.A0F("WARP.MessengerPluginManager", "Release existing WARP plugin");
                C51176Olb c51176Olb3 = this.A00;
                if (c51176Olb3 != null) {
                    c51176Olb3.A03();
                }
                this.A00 = null;
            }
        }
        return c51176Olb;
    }
}
