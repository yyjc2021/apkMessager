package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes6.dex */
public final class DJP implements C4FC {
    public final /* synthetic */ C27541Cwy A00;
    public final /* synthetic */ C1075453g A01;
    public final /* synthetic */ C1075453g A02;
    public final /* synthetic */ C25176Brh A03;
    public final /* synthetic */ List A04;

    @NeverInline
    public DJP(C27541Cwy c27541Cwy, C1075453g c1075453g, C1075453g c1075453g2, C25176Brh c25176Brh, List list) {
        this.A03 = c25176Brh;
        this.A04 = list;
        this.A02 = c1075453g;
        this.A00 = c27541Cwy;
        this.A01 = c1075453g2;
    }

    @Override // p000X.C4FC
    public final C44141wo AKn(Context context, int i, boolean z, boolean z2) {
        C25176Brh c25176Brh = this.A03;
        List list = this.A04;
        return new C25646Bzy(context, this.A00, this.A02, this.A01, c25176Brh, list, i, z, z2);
    }
}
