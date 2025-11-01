package p000X;

import android.net.Uri;
import com.facebook.litho.annotations.Comparable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class IX7 extends AbstractC64162vT {

    @Comparable(type = 13)
    public Uri A00;

    @Comparable(type = 13)
    public InterfaceC17960lN A01;

    @Comparable(type = 13)
    public InterfaceC76143eZ A02;

    @Comparable(type = 13)
    public AnonymousClass432 A03;

    @Comparable(type = 13)
    public C41589Jk5 A04;

    @Comparable(type = 13)
    public AbstractC36459HTy A05;

    @Comparable(type = 13)
    public C45441zC A06;

    @Comparable(type = 13)
    public C39139IhB A07;

    @Comparable(type = 13)
    public C39136Ih8 A08;

    @Comparable(type = 13)
    public C39138IhA A09;

    @Comparable(type = 13)
    public C39137Ih9 A0A;

    @Comparable(type = 13)
    public AtomicBoolean A0B;

    @Comparable(type = 13)
    public AtomicBoolean A0C;

    @Comparable(type = 13)
    public AtomicBoolean A0D;

    @Comparable(type = 13)
    public AtomicBoolean A0E;

    @Comparable(type = 13)
    public AtomicBoolean A0F;

    @Comparable(type = 13)
    public AtomicBoolean A0G;

    @Comparable(type = 13)
    public AtomicBoolean A0H;

    @Comparable(type = 13)
    public AtomicLong A0I;

    @Comparable(type = 13)
    public AtomicReference A0J;

    @Comparable(type = 13)
    public AtomicReference A0K;

    @Comparable(type = 3)
    public boolean A0L;

    @Comparable(type = 3)
    public boolean A0M;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A0M = AbstractC36438HSt.A0o().A06("reels_interstitial");
            return;
        }
        if (i == 1) {
            AtomicBoolean atomicBoolean = this.A0F;
            if (atomicBoolean != null) {
                atomicBoolean.set(true);
            }
            this.A0F = atomicBoolean;
            return;
        }
        if (i == 2) {
            AtomicBoolean atomicBoolean2 = this.A0B;
            if (atomicBoolean2 != null) {
                atomicBoolean2.set(true);
            }
            this.A0B = atomicBoolean2;
        }
    }
}
