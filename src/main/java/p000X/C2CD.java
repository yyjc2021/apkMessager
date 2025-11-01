package p000X;

import android.net.Uri;
import android.os.Build;
import com.facebook.proxygen.TraceFieldType;
import java.io.File;

/* renamed from: X.2CD */
/* loaded from: classes2.dex */
public class C2CD {
    public static boolean A0Q;
    public static boolean A0R;
    public static final C2CE A0S = new Object() { // from class: X.2CE
    };
    public int A00;
    public int A01;
    public File A02;
    public final int A03;
    public final int A04;
    public final Uri A05;
    public final C3La A06;
    public final C2C8 A07;
    public final EnumC49262Fc A08;
    public final C78303kQ A09;
    public final C49272Fd A0A;
    public final EnumC48592Cb A0B;
    public final InterfaceC90054Ia A0C;
    public final EnumC49252Fb A0D;
    public final EnumC49242Fa A0E;
    public final C4ZN A0F;
    public final Boolean A0G;
    public final Boolean A0H;
    public final Boolean A0I;
    public final String A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;

    /* JADX WARN: Removed duplicated region for block: B:84:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2CD(C2F8 c2f8) {
        this.A0D = c2f8.A0A;
        Uri uri = c2f8.A02;
        this.A05 = uri;
        int i = -1;
        if (uri != null) {
            if (C0CP.A04(uri)) {
                i = 0;
            } else if (uri.getPath() != null && C0CP.A03(uri)) {
                String strA00 = C53W.A00(uri.getPath());
                if (strA00 != null) {
                    i = 2;
                    if (!strA00.startsWith("video/")) {
                        i = 3;
                    }
                }
            } else if (C0CP.A02(uri)) {
                i = 4;
            } else if ("asset".equals(uri.getScheme())) {
                i = 5;
            } else if ("res".equals(uri.getScheme())) {
                i = 6;
            } else if ("data".equals(uri.getScheme())) {
                i = 7;
            } else if ("android.resource".equals(uri.getScheme())) {
                i = 8;
            }
        }
        this.A04 = i;
        this.A0L = c2f8.A0J;
        this.A0M = c2f8.A0K;
        this.A0K = c2f8.A0I;
        this.A0P = c2f8.A0H;
        this.A07 = c2f8.A04;
        this.A09 = c2f8.A06;
        C49272Fd c49272Fd = c2f8.A07;
        this.A0A = c49272Fd == null ? C49272Fd.A02 : c49272Fd;
        this.A06 = c2f8.A03;
        this.A08 = c2f8.A05;
        this.A0E = c2f8.A0B;
        boolean z = (c2f8.A00 & 48) == 0 && (C0CP.A04(c2f8.A02) || C2F8.A03(c2f8.A02));
        this.A0N = z;
        int i2 = c2f8.A00;
        this.A00 = z ? i2 : i2 | 48;
        this.A0O = (i2 & 15) == 0;
        this.A0G = c2f8.A0D;
        this.A0F = c2f8.A0C;
        this.A0C = c2f8.A09;
        this.A0I = c2f8.A0F;
        this.A0B = c2f8.A08;
        this.A03 = c2f8.A01;
        this.A0J = c2f8.A0G;
        this.A0H = c2f8.A0E;
    }

    public static C2CD A00(Uri uri) {
        if (uri == null) {
            return null;
        }
        C2F8 c2f8 = new C2F8();
        c2f8.A02 = uri;
        return c2f8.A04();
    }

    public static C2CD A01(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return A00(Uri.parse(str));
    }

    public synchronized File A02() {
        File file;
        file = this.A02;
        if (file == null) {
            Uri uri = this.A05;
            String path = uri.getPath();
            if (path == null) {
                C0CO.A02(path);
                throw C0RU.createAndThrow();
            }
            file = new File(uri.getPath());
            this.A02 = file;
        }
        return file;
    }

    public boolean A03() {
        return Build.VERSION.SDK_INT >= 29 && this.A0P;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (obj instanceof C2CD) {
            C2CD c2cd = (C2CD) obj;
            if (A0R) {
                int i = this.A01;
                int i2 = c2cd.A01;
                if (i == 0 || i2 == 0 || i == i2) {
                    if (this.A0K == c2cd.A0K && this.A0N == c2cd.A0N && this.A0O == c2cd.A0O && AbstractC54002ao.A01(this.A05, c2cd.A05) && AbstractC54002ao.A01(this.A0D, c2cd.A0D) && AbstractC54002ao.A01(this.A0J, c2cd.A0J) && AbstractC54002ao.A01(this.A02, c2cd.A02) && AbstractC54002ao.A01(this.A06, c2cd.A06) && AbstractC54002ao.A01(this.A07, c2cd.A07) && AbstractC54002ao.A01(this.A09, c2cd.A09) && AbstractC54002ao.A01(this.A08, c2cd.A08) && AbstractC54002ao.A01(this.A0E, c2cd.A0E) && AbstractC54002ao.A01(Integer.valueOf(this.A00), Integer.valueOf(c2cd.A00)) && AbstractC54002ao.A01(this.A0G, c2cd.A0G) && AbstractC54002ao.A01(this.A0I, c2cd.A0I) && AbstractC54002ao.A01(this.A0B, c2cd.A0B) && AbstractC54002ao.A01(this.A0A, c2cd.A0A) && this.A0P == c2cd.A0P && this.A0H == c2cd.A0H) {
                        C4ZN c4zn = this.A0F;
                        InterfaceC90034Hy interfaceC90034HyB6l = c4zn != null ? c4zn.B6l() : null;
                        C4ZN c4zn2 = c2cd.A0F;
                        if (AbstractC54002ao.A01(interfaceC90034HyB6l, c4zn2 != null ? c4zn2.B6l() : null) && this.A03 == c2cd.A03) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int iA00;
        boolean z = A0Q;
        if (!z || (iA00 = this.A01) == 0) {
            C4ZN c4zn = this.A0F;
            InterfaceC90034Hy interfaceC90034HyB6l = c4zn != null ? c4zn.B6l() : null;
            EnumC49252Fb enumC49252Fb = this.A0D;
            iA00 = AnonymousClass542.A00(this.A0H, AnonymousClass542.A00(Boolean.valueOf(this.A0P), AnonymousClass542.A00(Integer.valueOf(this.A03), AnonymousClass542.A00(this.A0B, AnonymousClass542.A00(this.A0I, AnonymousClass542.A00(interfaceC90034HyB6l, AnonymousClass542.A00(this.A0A, AnonymousClass542.A00(this.A09, AnonymousClass542.A00(this.A0G, AnonymousClass542.A00(this.A07, AnonymousClass542.A00(Boolean.valueOf(this.A0O), AnonymousClass542.A00(Boolean.valueOf(this.A0N), AnonymousClass542.A00(Integer.valueOf(this.A00), AnonymousClass542.A00(this.A0E, AnonymousClass542.A00(this.A08, AnonymousClass542.A00(this.A06, AnonymousClass542.A00(Boolean.valueOf(this.A0K), AnonymousClass542.A00(this.A05, enumC49252Fb != null ? enumC49252Fb.hashCode() : 0))))))))))))))))));
            if (z) {
                this.A01 = iA00;
            }
        }
        return iA00;
    }

    public String toString() {
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        C82733sb.A00(c82733sbA00, this.A05, TraceFieldType.Uri);
        C82733sb.A00(c82733sbA00, this.A0D, "cacheChoice");
        C82733sb.A00(c82733sbA00, this.A07, "decodeOptions");
        C82733sb.A00(c82733sbA00, this.A0F, AbstractC76793hO.A00(620));
        C82733sb.A00(c82733sbA00, this.A08, "priority");
        C82733sb.A00(c82733sbA00, this.A09, "resizeOptions");
        C82733sb.A00(c82733sbA00, this.A0A, "rotationOptions");
        C82733sb.A00(c82733sbA00, this.A06, "bytesRange");
        C82733sb.A00(c82733sbA00, this.A0I, "resizingAllowedOverride");
        C82733sb.A00(c82733sbA00, this.A0B, AbstractC93724aA.A00(1112));
        c82733sbA00.A01("progressiveRenderingEnabled", this.A0L);
        c82733sbA00.A01(AbstractC93724aA.A00(1285), this.A0K);
        c82733sbA00.A01(AbstractC93724aA.A00(1284), this.A0P);
        C82733sb.A00(c82733sbA00, this.A0E, "lowestPermittedRequestLevel");
        C82733sb.A00(c82733sbA00, String.valueOf(this.A00), "cachesDisabled");
        c82733sbA00.A01("isDiskCacheEnabled", this.A0N);
        c82733sbA00.A01("isMemoryCacheEnabled", this.A0O);
        C82733sb.A00(c82733sbA00, this.A0G, "decodePrefetches");
        C82733sb.A00(c82733sbA00, String.valueOf(this.A03), "delayMs");
        C82733sb.A00(c82733sbA00, this.A0H, AbstractC93724aA.A00(1228));
        return c82733sbA00.toString();
    }
}
