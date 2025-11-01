package p000X;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class P71 extends AbstractC52734PsS {
    public final InterfaceC55743Rnn A00;
    public final InterfaceC55743Rnn A01;
    public final EnumC39776Iuj A02;
    public final InputStream A03;
    public final OutputStream A04;
    public final Integer A05;
    public final String A06;
    public final UUID A07;
    public final UUID A08;

    public P71(AbstractC52734PsS abstractC52734PsS, InterfaceC55743Rnn interfaceC55743Rnn, InterfaceC55743Rnn interfaceC55743Rnn2, UUID uuid, UUID uuid2) {
        this.A08 = uuid;
        this.A07 = uuid2;
        this.A02 = abstractC52734PsS.A00();
        boolean z = abstractC52734PsS instanceof P70;
        this.A03 = z ? ((P70) abstractC52734PsS).A01 : ((P71) abstractC52734PsS).A03;
        this.A04 = z ? ((P70) abstractC52734PsS).A02 : ((P71) abstractC52734PsS).A04;
        this.A05 = z ? ((P70) abstractC52734PsS).A03 : ((P71) abstractC52734PsS).A05;
        this.A06 = z ? ((P70) abstractC52734PsS).A04 : ((P71) abstractC52734PsS).A06;
        this.A00 = interfaceC55743Rnn;
        this.A01 = interfaceC55743Rnn2;
    }
}
