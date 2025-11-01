package p000X;

import android.net.Uri;

/* loaded from: classes8.dex */
public final class KBK implements InterfaceC44553KyZ {
    public Uri A00;
    public InterfaceC44572Kys A01;

    @Override // p000X.InterfaceC44553KyZ
    public InterfaceC44572Kys AsJ(int i) {
        if (i == 0) {
            return this.A01;
        }
        return null;
    }

    @Override // p000X.InterfaceC44553KyZ
    public InterfaceC44572Kys AsO(Uri uri) {
        if (uri.equals(this.A00)) {
            return this.A01;
        }
        return null;
    }

    @Override // p000X.InterfaceC44553KyZ
    public void close() {
        this.A01 = null;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC44553KyZ
    public int getCount() {
        return 1;
    }
}
