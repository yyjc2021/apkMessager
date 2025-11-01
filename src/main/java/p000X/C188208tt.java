package p000X;

import android.net.Uri;

/* renamed from: X.8tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188208tt implements InterfaceC162707jE {
    public final /* synthetic */ C2CD A00;
    public final /* synthetic */ C6BA A01;
    public final /* synthetic */ InterfaceC22177Ah5 A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C188208tt(C2CD c2cd, C6BA c6ba, InterfaceC22177Ah5 interfaceC22177Ah5, String str, String str2) {
        this.A03 = str;
        this.A01 = c6ba;
        this.A00 = c2cd;
        this.A02 = interfaceC22177Ah5;
        this.A04 = str2;
    }

    @Override // p000X.InterfaceC162707jE
    public /* bridge */ /* synthetic */ Object get() {
        C2CD c2cdA04;
        int i;
        String str = this.A03;
        if (str != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(AbstractC165607oQ.A18(this.A01, str));
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c2cdA04 = C2CD.A00(uriA04);
            if (c2cdA04 == null) {
                throw AnonymousClass001.A0O();
            }
        } else {
            C2CD c2cd = this.A00;
            if (c2cd != null) {
                return c2cd;
            }
            InterfaceC22177Ah5 interfaceC22177Ah5 = this.A02;
            C6BA c6ba = this.A01;
            String str2 = this.A04;
            C44301x5 c44301x5 = new C44301x5();
            interfaceC22177Ah5.CDq(c44301x5, 0, 0);
            String strAMf = c6ba.AMf(str2);
            Uri uriA042 = null;
            try {
                uriA042 = C0C4.A04(strAMf);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            C2F8 c2f8A01 = C2F8.A01(uriA042);
            c2f8A01.A0I = true;
            c2f8A01.A0J = true;
            C2CA c2ca = new C2CA();
            c2ca.A0A = false;
            c2ca.A07 = false;
            c2f8A01.A04 = new C2C8(c2ca);
            int i2 = c44301x5.A01;
            c2f8A01.A06 = (i2 <= 0 || (i = c44301x5.A00) <= 0) ? null : new C78303kQ(i2, i, 2048.0f, 0.6666667f);
            c2cdA04 = c2f8A01.A04();
        }
        C24750yX.A0F(c2cdA04);
        return c2cdA04;
    }
}
