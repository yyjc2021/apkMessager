package p000X;

import java.time.Instant;
import kotlinx.datetime.Instant$Companion;
import kotlinx.serialization.Serializable;

@Serializable(with = C55075RZo.class)
/* renamed from: X.5HX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5HX implements Comparable {
    public static final C5HX A01;
    public static final C5HX A02;
    public static final C5HX A03;
    public static final C5HX A04;
    public static final Instant$Companion Companion = new Instant$Companion();
    public final Instant A00;

    static {
        Instant instantOfEpochSecond = Instant.ofEpochSecond(-3217862419201L, 999999999L);
        C24750yX.A0C(instantOfEpochSecond);
        A04 = new C5HX(instantOfEpochSecond);
        Instant instantOfEpochSecond2 = Instant.ofEpochSecond(3093527980800L, 0L);
        C24750yX.A0C(instantOfEpochSecond2);
        A03 = new C5HX(instantOfEpochSecond2);
        Instant instant = Instant.MIN;
        C24750yX.A0D(instant);
        A02 = new C5HX(instant);
        Instant instant2 = Instant.MAX;
        C24750yX.A0D(instant2);
        A01 = new C5HX(instant2);
    }

    public C5HX(Instant instant) {
        this.A00 = instant;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C5HX c5hx = (C5HX) obj;
        C24750yX.A0G(c5hx, 0);
        return this.A00.compareTo(c5hx.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C5HX) && C24750yX.areEqual(this.A00, ((C5HX) obj).A00);
        }
        return true;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return C24750yX.A03(this.A00);
    }
}
