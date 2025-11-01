package p000X;

import kotlin.Deprecated;

@Deprecated(message = "Providing `OverscrollConfiguration` through `LocalOverscrollConfiguration` to disable / configure overscroll has been replaced with `LocalOverscrollFactory` and `rememberPlatformOverscrollFactory`. To disable overscroll, instead of `LocalOverscrollConfiguration provides null`, use `LocalOverscrollFactory provides null`. To change the glow color / padding, instead of `LocalOverscrollConfiguration provides OverscrollConfiguration(myColor, myPadding)`, use `LocalOverscrollFactory provides rememberPlatformOverscrollFactory(myColor, myPadding)`")
/* renamed from: X.Sky */
/* loaded from: classes11.dex */
public final class C57310Sky {
    public long A00;
    public UBB A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
                C57310Sky c57310Sky = (C57310Sky) obj;
                long j = this.A00;
                long j2 = c57310Sky.A00;
                long j3 = TVs.A01;
                if (j != j2 || !C24750yX.areEqual(this.A01, c57310Sky.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A00;
        long j2 = TVs.A01;
        return C18N.A07(this.A01, AbstractC22358AkJ.A03(j));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OverscrollConfiguration(glowColor=");
        AbstractC56225RyY.A18(this.A00, sbA0k);
        sbA0k.append(", drawPadding=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
