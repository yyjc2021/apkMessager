package p000X;

import android.content.ContentProvider;
import android.util.Log;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

/* renamed from: X.0Rg */
/* loaded from: classes.dex */
public abstract class AbstractC10760Rg {
    public static String A08(char c, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        sb.append(i);
        return sb.toString();
    }

    public static String A09(char c, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String A0A(char c, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(c);
        sb.append(i2);
        return sb.toString();
    }

    public static String A0B(int i, int i2, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        return sb.toString();
    }

    public static String A0C(int i, int i2, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        return sb.toString();
    }

    public static String A0D(int i, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String A0F(int i, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String A0H(int i, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        return sb.toString();
    }

    public static String A0I(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static String A0J(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        sb.append(str4);
        return sb.toString();
    }

    public static String A0K(long j, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String A0M(String str, char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static String A0N(String str, char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        sb.append(str);
        return sb.toString();
    }

    public static String A0O(String str, char c, char c2) {
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        sb.append(str);
        sb.append(c2);
        return sb.toString();
    }

    public static String A0P(String str, char c, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(c);
        sb.append(i);
        return sb.toString();
    }

    public static String A0R(String str, char c, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String A0S(String str, char c, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(j);
        sb.append(c);
        return sb.toString();
    }

    public static String A0T(String str, char c, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    public static String A0U(String str, float f) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(f);
        return sb.toString();
    }

    public static String A0V(String str, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    public static String A0W(String str, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(j);
        return sb.toString();
    }

    public static String A0X(String str, long j, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(j);
        sb.append(str2);
        return sb.toString();
    }

    public static String A0Y(String str, long j, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(j);
        return sb.toString();
    }

    public static String A0Z(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String A0a(String str, String str2, char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(c);
        return sb.toString();
    }

    public static String A0b(String str, String str2, char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(c);
        sb.append(str2);
        return sb.toString();
    }

    public static String A0c(String str, String str2, char c, char c2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(c);
        sb.append(str2);
        sb.append(c2);
        return sb.toString();
    }

    public static String A0e(String str, String str2, char c, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(c);
        sb.append(i);
        sb.append(str2);
        return sb.toString();
    }

    public static String A0f(String str, String str2, char c, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(c);
        sb.append(str2);
        sb.append(i);
        return sb.toString();
    }

    public static String A0g(String str, String str2, char c, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(c);
        return sb.toString();
    }

    public static String A0h(String str, String str2, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(i);
        return sb.toString();
    }

    public static String A0i(String str, String str2, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        return sb.toString();
    }

    public static String A0j(String str, String str2, long j, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(j);
        sb.append(str2);
        sb.append(j2);
        return sb.toString();
    }

    public static String A0k(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String A0l(String str, String str2, String str3, char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(c);
        return sb.toString();
    }

    public static String A0m(String str, String str2, String str3, char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(c);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String A0n(String str, String str2, String str3, char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(c);
        sb.append(str3);
        return sb.toString();
    }

    public static String A0o(String str, String str2, String str3, char c, char c2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(c);
        sb.append(str2);
        sb.append(c2);
        sb.append(str3);
        return sb.toString();
    }

    public static String A0q(String str, String str2, String str3, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb.toString();
    }

    public static String A0r(String str, String str2, String str3, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(i);
        sb.append(str3);
        sb.append(i2);
        return sb.toString();
    }

    public static String A0s(String str, String str2, String str3, int i, int i2, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        sb.append(i3);
        return sb.toString();
    }

    public static String A0t(String str, String str2, String str3, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(j);
        return sb.toString();
    }

    public static String A0u(String str, String str2, String str3, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(j);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String A0v(String str, String str2, String str3, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(j);
        sb.append(str3);
        return sb.toString();
    }

    public static String A0w(String str, String str2, String str3, long j, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(j);
        sb.append(str2);
        sb.append(j2);
        sb.append(str3);
        return sb.toString();
    }

    public static String A0x(String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static String A0y(String str, String str2, String str3, String str4, char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(c);
        return sb.toString();
    }

    public static String A10(String str, String str2, String str3, String str4, int i, int i2, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        sb.append(i3);
        sb.append(str4);
        return sb.toString();
    }

    public static String A12(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb.toString();
    }

    public static String A13(String str, String str2, String str3, String str4, String str5, String str6) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        sb.append(str6);
        return sb.toString();
    }

    public static String A15(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        sb.append(str6);
        sb.append(str7);
        return sb.toString();
    }

    public static String A16(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        sb.append(str6);
        sb.append(str7);
        sb.append(str8);
        return sb.toString();
    }

    public static String A18(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        sb.append(str6);
        sb.append(str7);
        sb.append(str8);
        sb.append(str9);
        return sb.toString();
    }

    public static String A1A(String str, String str2, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(z);
        sb.append(str2);
        sb.append(z2);
        return sb.toString();
    }

    public static String A1D(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(z);
        return sb.toString();
    }

    @NeverInline
    public static C11920Wh A00(String str, String str2, Throwable th) {
        return new C11920Wh(A0k("Unable to instantiate fragment ", str, str2), th);
    }

    public static SecurityException A07(ContentProvider contentProvider, String str, String str2) {
        return new SecurityException(A0x(str, str2, ". Called by: ", contentProvider.getCallingPackage()));
    }

    public static String A17(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AnonymousClass001.A1F(str, str2, str3, sbA0k);
        AnonymousClass001.A1F(str4, str5, str6, sbA0k);
        sbA0k.append(str7);
        sbA0k.append(str8);
        return AnonymousClass001.A0g(sbA0k, ')');
    }

    public static String A1B(String str, String str2, boolean z, boolean z2) {
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(z);
        sbA0n.append(str2);
        sbA0n.append(z2);
        return AnonymousClass001.A0g(sbA0n, ')');
    }

    public static File A01(String str, String str2, File file) {
        return new File(file, A0Z(str, str2));
    }

    @NeverInline
    public static IOException A02(String str, String str2, String str3) {
        return new IOException(A0k(str, str2, str3));
    }

    @NeverInline
    public static IllegalArgumentException A03(String str, int i) {
        return new IllegalArgumentException(A0V(str, i));
    }

    @NeverInline
    public static IllegalArgumentException A04(String str, String str2) {
        return new IllegalArgumentException(A0Z(str, str2));
    }

    @NeverInline
    public static IllegalArgumentException A05(String str, String str2, int i) {
        return new IllegalArgumentException(A0i(str, str2, i));
    }

    @NeverInline
    public static RuntimeException A06(String str, String str2) {
        return new RuntimeException(A0Z(str, str2));
    }

    @NeverInline
    public static String A0E(int i, String str, String str2) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(i);
        sbA0k.append(str);
        return AnonymousClass001.A0e(str2, sbA0k);
    }

    public static String A0G(int i, String str, String str2, String str3) {
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(str2);
        sbA0n.append(i);
        return AnonymousClass001.A0e(str3, sbA0n);
    }

    @NeverInline
    public static String A0L(Object obj, String str, String str2, String str3) {
        return A0x(str, str2, str3, obj.toString());
    }

    public static String A0Q(String str, char c, int i) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(i);
        sbA0k.append(c);
        return AnonymousClass001.A0e(str, sbA0k);
    }

    public static String A0d(String str, String str2, char c, float f, float f2) {
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(f);
        sbA0n.append(str2);
        sbA0n.append(f2);
        return AnonymousClass001.A0g(sbA0n, c);
    }

    public static String A0p(String str, String str2, String str3, char c, int i) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AnonymousClass001.A1F(str, str2, str3, sbA0k);
        sbA0k.append(i);
        return AnonymousClass001.A0g(sbA0k, c);
    }

    public static String A0z(String str, String str2, String str3, String str4, char c, int i, int i2, int i3, int i4) {
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(i);
        sbA0n.append(str2);
        sbA0n.append(i2);
        sbA0n.append(str3);
        sbA0n.append(i3);
        sbA0n.append(str4);
        sbA0n.append(i4);
        return AnonymousClass001.A0g(sbA0n, c);
    }

    public static String A11(String str, String str2, String str3, String str4, long j) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AnonymousClass001.A1F(str, str2, str3, sbA0k);
        sbA0k.append(j);
        return AnonymousClass001.A0e(str4, sbA0k);
    }

    public static String A14(String str, String str2, String str3, String str4, String str5, String str6, char c) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AnonymousClass001.A1F(str, str2, str3, sbA0k);
        AnonymousClass001.A1F(str4, str5, str6, sbA0k);
        return AnonymousClass001.A0g(sbA0k, c);
    }

    public static String A19(String str, String str2, boolean z) {
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(z);
        return AnonymousClass001.A0e(str2, sbA0n);
    }

    @NeverInline
    public static String A1C(String str, Throwable th) {
        return A0Z(str, th.getMessage());
    }

    public static void A1E(PrintWriter printWriter, String str, String str2) {
        printWriter.println(A0Z(str, str2));
    }

    @NeverInline
    public static void A1F(String str, String str2, String str3) {
        Log.w(str3, A0Z(str, str2));
    }
}
