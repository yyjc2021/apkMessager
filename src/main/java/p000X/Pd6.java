package p000X;

import java.io.IOException;

/* loaded from: classes10.dex */
public class Pd6 extends IOException {
    public InterfaceC56188Rxm zza;

    public Pd6(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.zza = null;
    }

    public static PND A00() {
        return new PND();
    }

    public static Pd6 A01() {
        return new Pd6("Protocol message contained an invalid tag (zero).");
    }

    public static Pd6 A02() {
        return new Pd6("Protocol message had invalid UTF-8.");
    }

    public static Pd6 A03() {
        return new Pd6("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static Pd6 A04() {
        return new Pd6("Failed to parse the message.");
    }

    public static Pd6 A05() {
        return new Pd6("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final void A06(InterfaceC56188Rxm interfaceC56188Rxm) {
        this.zza = interfaceC56188Rxm;
    }

    public Pd6(String str) {
        super(str);
        this.zza = null;
    }
}
