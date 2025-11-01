package p000X;

import android.util.SparseArray;

/* renamed from: X.1Ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C29771Ks {
    public final SparseArray A00;
    public final C1KQ A01;
    public final C29781Kt A02;
    public final C1KR A03;
    public final C1KO A04;
    public final C1KL A05;
    public final C1KU A06;
    public final C1KS A07;
    public volatile boolean A09 = false;
    public volatile boolean A08 = false;

    public C29771Ks(SparseArray sparseArray, C1KQ c1kq, C1KR c1kr, C1KL c1kl, C1KU c1ku, C1KS c1ks) {
        this.A05 = c1kl;
        this.A04 = c1kl.A0C;
        this.A03 = c1kr;
        this.A01 = c1kq;
        this.A07 = c1ks;
        this.A06 = c1ku;
        this.A02 = new C29781Kt(c1ku, c1ks);
        this.A00 = sparseArray;
    }
}
