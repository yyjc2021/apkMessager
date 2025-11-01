package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import java.util.Collection;

/* renamed from: X.3Ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C69973Ik {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final long A06;
    public final ImmutableList A07;
    public final ImmutableListMultimap A08;

    public C69973Ik(C3Im c3Im) {
        this.A06 = c3Im.A07;
        this.A02 = c3Im.A03;
        this.A05 = c3Im.A06;
        this.A00 = c3Im.A00;
        this.A04 = c3Im.A05;
        this.A01 = c3Im.A01;
        this.A03 = c3Im.A04;
        this.A08 = ImmutableListMultimap.A02(c3Im.A08);
        this.A07 = ImmutableList.copyOf((Collection) c3Im.A09);
    }
}
