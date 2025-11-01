package p000X;

import android.net.Uri;
import com.google.common.base.Optional;

/* renamed from: X.3zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C86223zt {
    public final int A00;
    public final int A01;
    public final long A02;
    public final Uri A03;
    public final Optional A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final boolean A0F;

    public C86223zt(Uri uri, Optional optional, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2, long j, boolean z) {
        this.A03 = uri;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A0F = z;
        this.A06 = str;
        this.A08 = str2;
        this.A05 = str3;
        this.A09 = str4;
        this.A0A = str5;
        this.A07 = str6;
        this.A04 = optional;
        this.A0C = str7;
        this.A0D = str8;
        this.A0E = str9;
        this.A0B = str10;
    }

    public int hashCode() {
        return this.A03.hashCode();
    }
}
