package p000X;

import android.net.Uri;

/* renamed from: X.AFj, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21280AFj implements InterfaceC162707jE {

    /* renamed from: $t */
    public final int f802$t;
    public final Object A00;
    public final Object A01;

    public C21280AFj(Uri uri, C6BA c6ba, int i) {
        this.f802$t = i;
        if (i != 0) {
            this.A01 = c6ba;
            this.A00 = uri;
        } else {
            this.A00 = c6ba;
            this.A01 = uri;
        }
    }

    @Override // p000X.InterfaceC162707jE
    public /* bridge */ /* synthetic */ Object get() {
        if (this.f802$t == 0) {
            String strA0Z = AbstractC10760Rg.A0Z("VideoMessagePlayerParamsFactory_client_generated_", Integer.toHexString(AbstractC165607oQ.A18((C6BA) this.A00, this.A01.toString()).hashCode()));
            C24750yX.A0C(strA0Z);
            return strA0Z;
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(((C6BA) this.A01).AMf(this.A00.toString()));
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        C2CD c2cdA00 = C2CD.A00(uriA04);
        if (c2cdA00 == null) {
            throw AnonymousClass001.A0O();
        }
        return c2cdA00;
    }
}
