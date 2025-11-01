package p000X;

/* renamed from: X.SjD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57226SjD {
    public EnumC56720STd A00() {
        if (this instanceof C56462S9a) {
            return EnumC56720STd.A07;
        }
        if (this instanceof S9Z) {
            return EnumC56720STd.A05;
        }
        if (this instanceof C56468S9g) {
            return EnumC56720STd.A09;
        }
        if (this instanceof C56467S9f) {
            return EnumC56720STd.A06;
        }
        if (this instanceof C56464S9c) {
            C56464S9c c56464S9c = (C56464S9c) this;
            int i = c56464S9c.A00;
            if (i == 32) {
                return EnumC56720STd.A04;
            }
            if (i == 64) {
                return EnumC56720STd.A00;
            }
            throw AnonymousClass002.A05(c56464S9c, "only 8, 16, 32, 64 supported: ", AnonymousClass001.A0k());
        }
        if (!(this instanceof C56463S9b)) {
            return this instanceof C56466S9e ? EnumC56720STd.A01 : EnumC56720STd.A08;
        }
        C56463S9b c56463S9b = (C56463S9b) this;
        int iOrdinal = c56463S9b.A00.ordinal();
        if (iOrdinal == 0) {
            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(c56463S9b, "NYI: ", AnonymousClass001.A0k()));
        }
        if (iOrdinal == 1) {
            return EnumC56720STd.A02;
        }
        if (iOrdinal == 2) {
            return EnumC56720STd.A03;
        }
        throw AnonymousClass002.A05(c56463S9b, "unknown precision: ", AnonymousClass001.A0k());
    }
}
