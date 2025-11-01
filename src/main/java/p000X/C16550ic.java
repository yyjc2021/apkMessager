package p000X;

import android.net.Uri;
import java.lang.ref.WeakReference;

/* renamed from: X.0ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16550ic {
    public Uri A00;
    public AbstractC12350Yt A01;
    public C0XS A02;
    public String A03;
    public WeakReference A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C16550ic) {
                C16550ic c16550ic = (C16550ic) obj;
                if (!C24750yX.areEqual(this.A04, c16550ic.A04) || !C24750yX.areEqual(this.A01, c16550ic.A01) || !C24750yX.areEqual(this.A00, c16550ic.A00) || this.A02 != c16550ic.A02 || !C24750yX.areEqual(this.A03, c16550ic.A03) || this.A05 != c16550ic.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, this.A04.hashCode() * 31)) + AnonymousClass001.A00(this.A02)) * 31;
        String str = this.A03;
        return ((iA03 + (str != null ? str.hashCode() : 0)) * 31) + (this.A05 ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FileReceivingParams(context=");
        sbA0k.append(this.A04);
        sbA0k.append(", scope=");
        sbA0k.append(this.A01);
        sbA0k.append(", uri=");
        sbA0k.append(this.A00);
        sbA0k.append(", forcedDestination=");
        sbA0k.append(this.A02);
        sbA0k.append(", inboundPrefix=");
        sbA0k.append(this.A03);
        sbA0k.append(", preferCacheIfInternal=");
        sbA0k.append(this.A05);
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
