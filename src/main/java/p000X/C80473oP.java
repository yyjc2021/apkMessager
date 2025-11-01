package p000X;

import android.app.Application;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.errorreporting.memory.heapsanitizer.HeapSanitizer;
import com.facebook.common.errorreporting.memory.providerhook.GeneratedMemoryManagerProvider;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.List;

/* renamed from: X.3oP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80473oP {
    public static volatile C80473oP A0a;
    public Application A00;
    public C80503oS A01;
    public C117965gi A02;
    public HeapSanitizer A03;
    public G7X A04;
    public C205479ov A05;
    public C205489ow A06;
    public List A07;
    public C118545i7 A08;
    public C80543oW A09;
    public C4ZS A0A;
    public C106724zn A0B;
    public C80433oK A0C;
    public final C80403oH A0D;
    public final C80403oH A0E;
    public final C80413oI A0F;
    public final List A0G;
    public final InterfaceC12750aj A0H;
    public final InterfaceC12750aj A0I;
    public final InterfaceC12750aj A0J;
    public final InterfaceC12750aj A0K;
    public final InterfaceC12750aj A0L;
    public final InterfaceC12750aj A0M;
    public final InterfaceC12750aj A0N;
    public final InterfaceC12750aj A0O;
    public final C80553oX A0P;
    public final InterfaceC93424Zc A0Q;
    public final InterfaceC12750aj A0R;
    public final InterfaceC12750aj A0S;
    public final InterfaceC12750aj A0T;
    public final InterfaceC12750aj A0U;
    public final InterfaceC12750aj A0V;
    public final InterfaceC12750aj A0W;
    public final InterfaceC12750aj A0X;
    public final InterfaceC12750aj A0Y;
    public final InterfaceC12750aj A0Z;

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C80473oP(C4ZW c4zw, InterfaceC93424Zc interfaceC93424Zc, C80403oH c80403oH, C80403oH c80403oH2, C80413oI c80413oI, List list, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, InterfaceC12750aj interfaceC12750aj3, InterfaceC12750aj interfaceC12750aj4, InterfaceC12750aj interfaceC12750aj5, InterfaceC12750aj interfaceC12750aj6, InterfaceC12750aj interfaceC12750aj7, InterfaceC12750aj interfaceC12750aj8, InterfaceC12750aj interfaceC12750aj9, InterfaceC12750aj interfaceC12750aj10, InterfaceC12750aj interfaceC12750aj11, InterfaceC12750aj interfaceC12750aj12, InterfaceC12750aj interfaceC12750aj13, InterfaceC12750aj interfaceC12750aj14, InterfaceC12750aj interfaceC12750aj15, InterfaceC12750aj interfaceC12750aj16, InterfaceC12750aj interfaceC12750aj17, InterfaceC12750aj interfaceC12750aj18, InterfaceC12750aj interfaceC12750aj19) {
        this.A0H = interfaceC12750aj;
        this.A0N = interfaceC12750aj15;
        this.A0I = interfaceC12750aj3;
        this.A0X = interfaceC12750aj12;
        this.A0K = interfaceC12750aj10;
        this.A0U = interfaceC12750aj9;
        this.A0O = interfaceC12750aj19;
        this.A0S = interfaceC12750aj5;
        this.A0J = interfaceC12750aj4;
        this.A0T = interfaceC12750aj8;
        this.A0Y = interfaceC12750aj14;
        this.A0V = interfaceC12750aj11;
        this.A0M = interfaceC12750aj13;
        this.A0L = interfaceC12750aj7;
        this.A0G = list;
        this.A0W = interfaceC12750aj6;
        this.A0R = interfaceC12750aj2;
        this.A0Z = interfaceC12750aj18;
        this.A0D = c80403oH;
        this.A0Q = interfaceC93424Zc;
        this.A0E = c80403oH2;
        this.A0F = c80413oI;
        C80433oK c80433oK = (C80433oK) interfaceC12750aj12.get();
        Application application = (Application) interfaceC12750aj.get();
        String str = (String) interfaceC12750aj19.get();
        String str2 = (String) interfaceC12750aj2.get();
        C80483oQ c80483oQ = (C80483oQ) interfaceC12750aj8.get();
        C80503oS c80503oS = (C80503oS) interfaceC12750aj3.get();
        C4ZS c4zs = (C4ZS) interfaceC12750aj9.get();
        interfaceC12750aj11.get();
        C80553oX c80553oX = new C80553oX(application, c80503oS, c4zw, interfaceC93424Zc, c4zs, c80413oI, c80483oQ, c80433oK, str, str2, (String) interfaceC12750aj17.get(), (String) interfaceC12750aj16.get());
        this.A0P = c80553oX;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875475210124L)) {
            synchronized (c80553oX) {
                C80433oK c80433oK2 = c80553oX.A0B;
                if (c80433oK2.A00()) {
                    boolean z = c80433oK2.A02();
                    C4ZW c4zw2 = c80553oX.A06;
                    StringBuilder sb = c80553oX.A0K;
                    boolean z2 = sb != null;
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
                    c4zw2.initialize(z, z2, (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350452964090L));
                    if (z) {
                        c4zw2.prepareForDump(c80553oX, c80553oX.A0I, c80553oX.A0H, sb, c80553oX.A0J);
                    }
                }
            }
        }
    }

    public static C80473oP A00() {
        return A0a != null ? A0a : (C80473oP) GeneratedMemoryManagerProvider.get();
    }

    public synchronized C118545i7 A01() {
        if (this.A08 == null) {
            InterfaceC12750aj interfaceC12750aj = this.A0W;
            AbstractC11170Te.A02("MemoryManager.getOmuraMetricsReporter", 688268340);
            this.A08 = (C118545i7) interfaceC12750aj.get();
            AbstractC11170Te.A00(824899295);
        }
        return this.A08;
    }

    public synchronized C80553oX A02() {
        return this.A0P;
    }

    public synchronized C80543oW A03() {
        if (this.A09 == null) {
            InterfaceC12750aj interfaceC12750aj = this.A0V;
            AbstractC11170Te.A02("MemoryManager.getMemoryMetricsManager", -177547454);
            this.A09 = (C80543oW) interfaceC12750aj.get();
            AbstractC11170Te.A00(1502549100);
        }
        return this.A09;
    }

    public synchronized C4ZS A04() {
        if (this.A0A == null) {
            AbstractC11170Te.A02("MemoryManager.getMemoryDumpMetadataStore", 1817358961);
            this.A0A = (C4ZS) this.A0U.get();
            AbstractC11170Te.A00(-1331028697);
        }
        return this.A0A;
    }

    public synchronized C106724zn A05() {
        if (this.A0B == null) {
            AbstractC11170Te.A02("MemoryManager.getMemoryMetricsManager", 302857392);
            this.A0B = (C106724zn) this.A0Y.get();
            AbstractC11170Te.A00(385021668);
        }
        return this.A0B;
    }

    public synchronized C80433oK A06() {
        if (this.A0C == null) {
            AbstractC11170Te.A02("MemoryManager.getMemoryLeakConfig", 32869045);
            this.A0C = (C80433oK) this.A0X.get();
            AbstractC11170Te.A00(-2021131311);
        }
        return this.A0C;
    }
}
