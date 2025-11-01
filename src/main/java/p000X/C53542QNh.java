package p000X;

import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.QNh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53542QNh {
    public final Integer A00;
    public final Long A01;
    public final /* synthetic */ RBW A02;

    public C53542QNh(RBW rbw, Integer num, Long l) {
        C24750yX.A0G(num, 4);
        this.A02 = rbw;
        this.A01 = l;
        this.A00 = num;
    }

    public String toString() {
        Locale locale = Locale.US;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SeekInfo: internalSeekPositionUs=");
        sbA0k.append(this.A01);
        sbA0k.append(", internalSeekFraction=");
        sbA0k.append((Object) null);
        sbA0k.append(", seekReason=");
        return C18N.A0x(locale, AnonymousClass001.A0e(AbstractC53229Q8c.A00(this.A00), sbA0k), Arrays.copyOf(new Object[0], 0));
    }
}
