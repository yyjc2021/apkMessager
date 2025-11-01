package p000X;

import android.net.Uri;
import com.google.common.base.Optional;

/* renamed from: X.2iT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57852iT {
    public final int A00;
    public final long A01;
    public final Uri A02;
    public final Optional A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;

    public C57852iT(Uri uri, Optional optional, String str, String str2, String str3, int i, long j, boolean z, boolean z2) {
        this.A02 = uri;
        this.A00 = i;
        this.A01 = j;
        this.A03 = optional;
        this.A08 = z;
        this.A07 = z2;
        this.A05 = str;
        this.A04 = str2;
        this.A06 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57852iT) {
                C57852iT c57852iT = (C57852iT) obj;
                if (!C24750yX.areEqual(this.A02, c57852iT.A02) || this.A00 != c57852iT.A00 || this.A01 != c57852iT.A01 || !C24750yX.areEqual(this.A03, c57852iT.A03) || this.A08 != c57852iT.A08 || this.A07 != c57852iT.A07 || !C24750yX.areEqual(this.A05, c57852iT.A05) || !C24750yX.areEqual(this.A04, c57852iT.A04) || !C24750yX.areEqual(this.A06, c57852iT.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A02.hashCode();
    }
}
