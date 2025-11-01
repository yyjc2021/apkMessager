package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.ALg, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21400ALg implements OV3 {

    /* renamed from: $t */
    public final int f823$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C21400ALg(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f823$t = i;
        this.A03 = obj2;
        this.A00 = obj5;
        this.A01 = obj;
        this.A04 = obj4;
        this.A02 = obj3;
    }

    @Override // p000X.OV3
    public final void CGb(boolean z) {
        if (this.f823$t != 0) {
            if (z) {
                ((C93834aM) AbstractC165617oR.A0o(this.A02)).A03((View) this.A03, (MigColorScheme) this.A00, C18N.A0t((Context) this.A01, 2132033520));
                ((C41710JmF) C273418w.A0D(((C21241ADw) this.A04).A02)).A02();
                return;
            }
            return;
        }
        if (z) {
            ((C93834aM) AbstractC165617oR.A0o(this.A02)).A03((View) this.A03, (MigColorScheme) this.A00, C18N.A0t((Context) this.A01, 2132033519));
            ((C41710JmF) C273418w.A0D(((C21240ADv) this.A04).A02)).A01();
        }
    }
}
