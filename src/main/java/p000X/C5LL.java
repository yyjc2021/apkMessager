package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5LL */
/* loaded from: classes4.dex */
public abstract class C5LL {
    public static boolean A01;
    public static Function1 A00 = C5LM.A00;
    public static final AnonymousClass540 A02 = new AnonymousClass540("emptySource()");
    public static final AnonymousClass540 A03 = new AnonymousClass540("forUri(null)");

    public static final InterfaceC162197iL A00(Uri uri, Uri uri2) {
        return uri == null ? A01(uri2, null) : new C1076953w(A01(uri, null), A01(uri2, null), null);
    }

    public static final InterfaceC162197iL A01(final Uri uri, Map map) {
        InterfaceC162197iL c1078054i;
        if (uri == null) {
            c1078054i = A03;
        } else if (A01 && C24750yX.areEqual(uri.getScheme(), "res")) {
            String lastPathSegment = uri.getLastPathSegment();
            c1078054i = new C1078054i(lastPathSegment != null ? Integer.parseInt(lastPathSegment) : 0);
        } else {
            C0GK c0gk = new C0GK();
            if (map != null) {
                c0gk.putAll(map);
            }
            c0gk.put("uri_source", uri);
            final C0GK c0gkA06 = c0gk.A06();
            c1078054i = new InterfaceC1077253z(uri, c0gkA06) { // from class: X.5LN
                public final Uri A00;
                public final Uri A01;
                public final Map A02;

                {
                    this.A01 = uri;
                    this.A02 = c0gkA06;
                    this.A00 = uri;
                }

                @Override // p000X.InterfaceC162197iL
                public String Aei() {
                    return "SingleImageSource";
                }

                @Override // p000X.InterfaceC165267ne
                public Map Anh() {
                    return this.A02;
                }

                @Override // p000X.InterfaceC165267ne
                public Uri AsZ() {
                    return this.A00;
                }

                @Override // p000X.InterfaceC1077253z
                public Uri BME() {
                    return this.A01;
                }

                public boolean equals(Object obj) {
                    if (this != obj) {
                        if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.fresco.vito.source.SingleImageSourceImpl");
                            C5LN c5ln = (C5LN) obj;
                            if (!C24750yX.areEqual(this.A00, c5ln.A00) || !C24750yX.areEqual(this.A02, c5ln.A02)) {
                            }
                        }
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return (this.A00.hashCode() * 31) + this.A02.hashCode();
                }

                public String toString() {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("SingleImageSourceImpl(uri=");
                    sbA0k.append(this.A01);
                    sbA0k.append(", extras=");
                    return AnonymousClass001.A0a(this.A02, sbA0k);
                }
            };
        }
        return c1078054i;
    }

    public static final InterfaceC162197iL A02(String str, Map map) {
        return A01(str != null ? (Uri) A00.invoke(str) : null, map);
    }

    public static final C1076953w A03(InterfaceC162197iL interfaceC162197iL, InterfaceC162197iL interfaceC162197iL2) {
        C24750yX.A0G(interfaceC162197iL, 0);
        C24750yX.A0G(interfaceC162197iL2, 1);
        return new C1076953w(interfaceC162197iL, interfaceC162197iL2, null);
    }

    @NeverInline
    public static final C1076953w A04(InterfaceC162197iL interfaceC162197iL, InterfaceC162197iL interfaceC162197iL2, Map map) {
        C24750yX.A0G(interfaceC162197iL, 0);
        C24750yX.A0G(interfaceC162197iL2, 1);
        return new C1076953w(interfaceC162197iL, interfaceC162197iL2, map);
    }
}
