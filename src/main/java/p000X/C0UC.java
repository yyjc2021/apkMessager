package p000X;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import com.mapbox.mapboxsdk.style.layers.Property;
import redex.C$StoreFenceHelper;

/* renamed from: X.0UC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0UC implements C0UA {
    public int A00;
    public int A01;
    public ClipData A02;
    public Uri A03;
    public Bundle A04;

    @Override // p000X.C0UA
    public C0UG ACP() {
        C0UF c0uf = new C0UF();
        ClipData clipData = this.A02;
        C06D.A02(clipData);
        c0uf.A02 = clipData;
        int i = this.A01;
        C06D.A01(i, 0, 5, Property.SYMBOL_Z_ORDER_SOURCE);
        c0uf.A01 = i;
        int i2 = this.A00;
        if ((i2 & 1) != i2) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Requested flags 0x", Integer.toHexString(i2), ", but only 0x", Integer.toHexString(1), " are allowed"));
        }
        c0uf.A00 = i2;
        c0uf.A03 = this.A03;
        c0uf.A04 = this.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0UG c0ug = new C0UG();
        c0ug.A00 = c0uf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0ug;
    }

    @Override // p000X.C0UA
    public void CxL(ClipData clipData) {
        this.A02 = clipData;
    }

    @Override // p000X.C0UA
    public void Cz6(int i) {
        this.A00 = i;
    }

    @Override // p000X.C0UA
    public void D0e(Uri uri) {
        this.A03 = uri;
    }

    @Override // p000X.C0UA
    public void setExtras(Bundle bundle) {
        this.A04 = bundle;
    }
}
