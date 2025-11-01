package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0Dk */
/* loaded from: classes.dex */
public final class C08050Dk {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Fragment A05;
    public Lifecycle.State A06;
    public Lifecycle.State A07;
    public boolean A08;

    @NeverInline
    public C08050Dk(Fragment fragment, int i, boolean z) {
        this.A00 = i;
        this.A05 = fragment;
        this.A08 = true;
        Lifecycle.State state = Lifecycle.State.RESUMED;
        this.A07 = state;
        this.A06 = state;
    }

    public C08050Dk(C08050Dk c08050Dk) {
        this.A00 = c08050Dk.A00;
        this.A05 = c08050Dk.A05;
        this.A08 = c08050Dk.A08;
        this.A01 = c08050Dk.A01;
        this.A02 = c08050Dk.A02;
        this.A03 = c08050Dk.A03;
        this.A04 = c08050Dk.A04;
        this.A07 = c08050Dk.A07;
        this.A06 = c08050Dk.A06;
    }

    public C08050Dk(Fragment fragment, int i) {
        this.A00 = i;
        this.A05 = fragment;
        this.A08 = false;
        Lifecycle.State state = Lifecycle.State.RESUMED;
        this.A07 = state;
        this.A06 = state;
    }

    public C08050Dk(Fragment fragment, Lifecycle.State state) {
        this.A00 = 10;
        this.A05 = fragment;
        this.A08 = false;
        this.A07 = fragment.mMaxState;
        this.A06 = state;
    }

    public C08050Dk() {
    }
}
