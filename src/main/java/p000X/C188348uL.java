package p000X;

import android.net.Uri;

/* renamed from: X.8uL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188348uL implements InterfaceC162707jE {

    /* renamed from: $t */
    public final int f561$t;
    public final Object A00;
    public final String A01;

    public C188348uL(String str, Object obj, int i) {
        this.f561$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC162707jE
    public /* bridge */ /* synthetic */ Object get() {
        boolean zA1V;
        switch (this.f561$t) {
            case 0:
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(AbstractC165607oQ.A18((C6BA) this.A00, this.A01));
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (!C0CP.A03(uriA04) || uriA04 == null || uriA04.getPath() == null) {
                    zA1V = false;
                } else {
                    String path = uriA04.getPath();
                    if (path == null) {
                        throw C18N.A0j();
                    }
                    zA1V = AnonymousClass001.A1V(path);
                }
                return Boolean.valueOf(zA1V);
            case 1:
                return AbstractC165607oQ.A18(((C9X3) this.A00).A07, this.A01);
            default:
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(AbstractC165607oQ.A18((C6BA) this.A00, this.A01));
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                C24750yX.A0C(uriA042);
                return uriA042;
        }
    }
}
