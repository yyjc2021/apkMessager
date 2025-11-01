package p000X;

import android.net.Uri;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.2F8 */
/* loaded from: classes2.dex */
public final class C2F8 {
    public static final Set A0L = new HashSet();
    public int A01;
    public InterfaceC90054Ia A09;
    public Uri A02 = null;
    public EnumC49242Fa A0B = EnumC49242Fa.FULL_FETCH;
    public int A00 = 0;
    public C78303kQ A06 = null;
    public C49272Fd A07 = null;
    public C2C8 A04 = C2C8.A0E;
    public EnumC49252Fb A0A = EnumC49252Fb.DEFAULT;
    public boolean A0J = C2CJ.A0R.A00;
    public boolean A0K = false;
    public boolean A0I = false;
    public boolean A0H = false;
    public EnumC49262Fc A05 = EnumC49262Fc.A02;
    public C4ZN A0C = null;
    public Boolean A0D = null;
    public C3La A03 = null;
    public Boolean A0F = null;
    public EnumC48592Cb A08 = null;
    public String A0G = null;
    public Boolean A0E = false;

    public static C2F8 A00(int i) {
        Uri uriA00 = C0CP.A00(i);
        C2F8 c2f8 = new C2F8();
        if (uriA00 != null) {
            c2f8.A02 = uriA00;
            return c2f8;
        }
        C0CO.A02(uriA00);
        throw C0RU.createAndThrow();
    }

    public static C2F8 A01(Uri uri) {
        C2F8 c2f8 = new C2F8();
        if (uri != null) {
            c2f8.A02 = uri;
            return c2f8;
        }
        C0CO.A02(uri);
        throw C0RU.createAndThrow();
    }

    public static C2F8 A02(C2CD c2cd) {
        Uri uri = c2cd.A05;
        C2F8 c2f8 = new C2F8();
        if (uri == null) {
            C0CO.A02(uri);
            throw C0RU.createAndThrow();
        }
        c2f8.A02 = uri;
        c2f8.A04 = c2cd.A07;
        c2f8.A03 = c2cd.A06;
        EnumC49252Fb enumC49252Fb = c2cd.A0D;
        c2f8.A0A = enumC49252Fb;
        c2f8.A0I = c2cd.A0K;
        c2f8.A0H = c2cd.A03();
        c2f8.A0B = c2cd.A0E;
        c2f8.A00 = c2cd.A00;
        if (enumC49252Fb != EnumC49252Fb.DYNAMIC) {
            c2f8.A0G = null;
        }
        c2f8.A0C = c2cd.A0F;
        c2f8.A0J = c2cd.A0L;
        c2f8.A05 = c2cd.A08;
        c2f8.A06 = c2cd.A09;
        c2f8.A09 = c2cd.A0C;
        c2f8.A07 = c2cd.A0A;
        c2f8.A0D = c2cd.A0G;
        c2f8.A01 = c2cd.A03;
        c2f8.A0G = c2cd.A0J;
        c2f8.A08 = c2cd.A0B;
        c2f8.A0F = c2cd.A0I;
        c2f8.A0E = c2cd.A0H;
        c2f8.A0K = c2cd.A0M;
        return c2f8;
    }

    public static boolean A03(Uri uri) {
        Set set = A0L;
        if (uri == null) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(uri.getScheme())) {
                return true;
            }
        }
        return false;
    }

    public C2CD A04() {
        Uri uri = this.A02;
        if (uri == null) {
            throw new AWQ("Source must be set!");
        }
        Uri uri2 = C0CP.A00;
        if ("res".equals(uri.getScheme())) {
            if (!this.A02.isAbsolute()) {
                throw new AWQ("Resource URI path must be absolute.");
            }
            if (this.A02.getPath().isEmpty()) {
                throw new AWQ("Resource URI must not be empty");
            }
            try {
                Integer.parseInt(this.A02.getPath().substring(1));
            } catch (NumberFormatException unused) {
                throw new AWQ("Resource URI path must be a resource id.");
            }
        }
        Uri uri3 = this.A02;
        if (!"asset".equals(uri3 == null ? null : uri3.getScheme()) || this.A02.isAbsolute()) {
            return new C2CD(this);
        }
        throw new AWQ("Asset URI path must be absolute.");
    }
}
