package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.Ok7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51101Ok7 {
    public float A00;
    public float A01;
    public final float A02;
    public final float A03;
    public final int A04;
    public final int A05;
    public final long A06;
    public final C7B3 A07;
    public final C7B3 A08;
    public final C7B3 A09;
    public final ImmutableList A0A;

    public C51101Ok7(C50966Ohm c50966Ohm, long j, long j2) {
        this.A06 = j;
        this.A04 = c50966Ohm.A00;
        this.A05 = c50966Ohm.A01;
        this.A02 = c50966Ohm.A04 / 1000.0f;
        this.A07 = c50966Ohm.A05;
        this.A08 = c50966Ohm.A06;
        this.A09 = c50966Ohm.A07;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c50966Ohm.A0D);
        C24750yX.A0C(immutableListCopyOf);
        this.A0A = immutableListCopyOf;
        float f = 0.0f;
        if (!immutableListCopyOf.isEmpty()) {
            while (C18N.A0e(immutableListCopyOf).hasNext()) {
                f += ((C7B3) r4.next()).A01;
            }
            this.A00 = f;
            if (((C7B3) C18N.A0p(this.A0A)).A03 < j2) {
                f -= (j2 - r1) / 1000.0f;
            }
        }
        this.A01 = f;
        this.A03 = c50966Ohm.A02 / 1000.0f;
    }
}
