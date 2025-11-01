package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.xapp.messaging.composer.sticker.event.UpdateFavoriteTab;

/* renamed from: X.ALf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21399ALf implements OV3 {

    /* renamed from: $t */
    public final int f822$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C21399ALf(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f822$t = i;
        this.A03 = obj4;
        this.A02 = obj2;
        this.A00 = obj3;
        this.A01 = obj;
    }

    @Override // p000X.OV3
    public final void CGb(boolean z) {
        EBH ebh;
        if (this.f822$t != 0) {
            if (!z) {
                return;
            }
            C159507ds c159507ds = (C159507ds) this.A03;
            AbstractC36441HSw.A0L((Context) this.A01, (View) this.A02, (InterfaceC22548AnS) this.A00, 2132033520);
            c159507ds.A01.A02();
            ebh = c159507ds.A02;
        } else {
            if (!z) {
                return;
            }
            C159517dt c159517dt = (C159517dt) this.A03;
            AbstractC36441HSw.A0L((Context) this.A01, (View) this.A02, (InterfaceC22548AnS) this.A00, 2132033519);
            c159517dt.A01.A01();
            ebh = c159517dt.A02;
        }
        if (ebh != null) {
            ebh.ARc(new UpdateFavoriteTab());
        }
    }
}
