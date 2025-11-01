package p000X;

import android.os.Build;
import android.view.Surface;

/* renamed from: X.6Pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133586Pj {
    public R9I A00;
    public boolean A01;
    public boolean A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final C51016Oia A06;
    public final R9J A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final boolean A0E;
    public final boolean A0F;

    public C133586Pj(C51016Oia c51016Oia, R9J r9j, String str, String str2, String str3, String str4, String str5, String str6, int i, long j, long j2, boolean z, boolean z2, boolean z3) {
        this.A04 = j;
        this.A06 = c51016Oia;
        this.A07 = r9j;
        this.A08 = str;
        this.A0D = str2;
        this.A09 = str3;
        this.A0A = str4;
        this.A0B = str5;
        this.A0E = z;
        this.A0F = z2;
        this.A02 = z3;
        this.A03 = i;
        this.A05 = j2;
        this.A0C = str6;
    }

    public Surface A00() {
        R9J r9j;
        C51016Oia c51016Oia = this.A06;
        if (c51016Oia != null) {
            return c51016Oia.A00;
        }
        R9I r9i = this.A00;
        if (r9i != null) {
            return r9i.A01;
        }
        if (Build.VERSION.SDK_INT < 29 || (r9j = this.A07) == null) {
            return null;
        }
        return r9j.A00();
    }

    public void A01() {
        C51016Oia c51016Oia = this.A06;
        if (c51016Oia != null) {
            c51016Oia.release();
        }
        R9I r9i = this.A00;
        if (r9i != null) {
            r9i.A01.release();
            r9i.A00.release();
        }
        R9J r9j = this.A07;
        if (r9j == null || Build.VERSION.SDK_INT < 29) {
            return;
        }
        r9j.A02();
    }
}
