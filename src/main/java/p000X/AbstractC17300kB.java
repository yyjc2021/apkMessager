package p000X;

import android.util.Log;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0kB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17300kB {
    public static InterfaceC17310kC A00 = new InterfaceC17310kC() { // from class: X.0kD
        public int A00 = 5;

        @Override // p000X.InterfaceC17310kC
        public void DMl(String str, String str2) {
            A00(6, str, str2);
        }

        @Override // p000X.InterfaceC17310kC
        public void DMm(String str, String str2, Throwable th) {
            A01(str, str2, th, 6);
        }

        @Override // p000X.InterfaceC17310kC
        /* renamed from: d */
        public void mo0d(String str, String str2) {
            A00(3, str, str2);
        }

        @Override // p000X.InterfaceC17310kC
        /* renamed from: e */
        public void mo2e(String str, String str2, Throwable th) {
            A01(str, str2, th, 6);
        }

        @Override // p000X.InterfaceC17310kC
        /* renamed from: i */
        public void mo3i(String str, String str2) {
            A00(4, str, str2);
        }

        @Override // p000X.InterfaceC17310kC
        /* renamed from: w */
        public void mo5w(String str, String str2, Throwable th) {
            A01(str, str2, th, 5);
        }

        private void A00(int i, String str, String str2) {
            Log.println(i, AbstractC10760Rg.A0k(XplatRemoteAsset.UNKNOWN, ":", str), str2);
        }

        private void A01(String str, String str2, Throwable th, int i) {
            Log.println(i, AbstractC10760Rg.A0k(XplatRemoteAsset.UNKNOWN, ":", str), AbstractC10760Rg.A0b(str2, th == null ? "" : Log.getStackTraceString(th), '\n'));
        }

        @Override // p000X.InterfaceC17310kC
        public int B0a() {
            return this.A00;
        }

        @Override // p000X.InterfaceC17310kC
        public boolean BYv(int i) {
            return this.A00 <= i;
        }

        @Override // p000X.InterfaceC17310kC
        public void Bep(int i, String str, String str2) {
            A00(i, str, str2);
        }

        @Override // p000X.InterfaceC17310kC
        public void D1O(int i) {
            this.A00 = i;
        }

        @Override // p000X.InterfaceC17310kC
        /* renamed from: e */
        public void mo1e(String str, String str2) {
            A00(6, str, str2);
        }

        @Override // p000X.InterfaceC17310kC
        /* renamed from: w */
        public void mo4w(String str, String str2) {
            A00(5, str, str2);
        }
    };

    @NeverInline
    public static void A03(Class cls, String str, Throwable th, Object... objArr) {
        if (A00.BYv(5)) {
            A02(cls, AnonymousClass002.A08(str, objArr), th);
        }
    }

    @NeverInline
    public static void A00(Class cls, String str) {
        InterfaceC17310kC interfaceC17310kC = A00;
        if (interfaceC17310kC.BYv(6)) {
            interfaceC17310kC.mo1e(cls.getSimpleName(), str);
        }
    }

    @NeverInline
    public static void A01(Class cls, String str) {
        InterfaceC17310kC interfaceC17310kC = A00;
        if (interfaceC17310kC.BYv(6)) {
            interfaceC17310kC.DMl(cls.getSimpleName(), str);
        }
    }

    public static void A02(Class cls, String str, Throwable th) {
        InterfaceC17310kC interfaceC17310kC = A00;
        if (interfaceC17310kC.BYv(5)) {
            interfaceC17310kC.mo5w(cls.getSimpleName(), str, th);
        }
    }

    @NeverInline
    public static void A04(Class cls, String str, Object... objArr) {
        InterfaceC17310kC interfaceC17310kC = A00;
        if (interfaceC17310kC.BYv(5)) {
            interfaceC17310kC.mo4w(cls.getSimpleName(), String.format(null, str, objArr));
        }
    }

    @NeverInline
    public static void A05(String str, String str2) {
        InterfaceC17310kC interfaceC17310kC = A00;
        if (interfaceC17310kC.BYv(6)) {
            interfaceC17310kC.mo1e(str, str2);
        }
    }

    public static void A06(String str, String str2) {
        InterfaceC17310kC interfaceC17310kC = A00;
        if (interfaceC17310kC.BYv(5)) {
            interfaceC17310kC.mo4w(str, str2);
        }
    }

    @NeverInline
    public static void A07(String str, String str2) {
        InterfaceC17310kC interfaceC17310kC = A00;
        if (interfaceC17310kC.BYv(6)) {
            interfaceC17310kC.DMl(str, str2);
        }
    }

    @NeverInline
    public static void A08(String str, String str2, Throwable th) {
        InterfaceC17310kC interfaceC17310kC = A00;
        if (interfaceC17310kC.BYv(6)) {
            interfaceC17310kC.mo2e(str, str2, th);
        }
    }

    public static void A09(String str, String str2, Throwable th) {
        InterfaceC17310kC interfaceC17310kC = A00;
        if (interfaceC17310kC.BYv(6)) {
            interfaceC17310kC.DMm(str, str2, th);
        }
    }

    @NeverInline
    public static void A0A(String str, String str2, Object... objArr) {
        InterfaceC17310kC interfaceC17310kC = A00;
        if (interfaceC17310kC.BYv(6)) {
            interfaceC17310kC.mo1e(str, AnonymousClass002.A08(str2, objArr));
        }
    }

    @NeverInline
    public static void A0B(String str, String str2, Object... objArr) {
        InterfaceC17310kC interfaceC17310kC = A00;
        if (interfaceC17310kC.BYv(5)) {
            interfaceC17310kC.mo4w(str, String.format(null, str2, objArr));
        }
    }

    @NeverInline
    public static void A0C(String str, String str2, Object... objArr) {
        InterfaceC17310kC interfaceC17310kC = A00;
        if (interfaceC17310kC.BYv(6)) {
            interfaceC17310kC.DMl(str, AnonymousClass002.A08(str2, objArr));
        }
    }
}
