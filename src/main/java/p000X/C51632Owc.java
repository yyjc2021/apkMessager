package p000X;

import java.util.ArrayList;

/* renamed from: X.Owc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51632Owc extends OGP {
    public static final String __redex_internal_original_name = "TiledMapDrawable$1$1";
    public final /* synthetic */ C51633Owd A00;
    public final /* synthetic */ C53997QlF A01;
    public final /* synthetic */ boolean A02;

    public C51632Owc(C51633Owd c51633Owd, C53997QlF c53997QlF, boolean z) {
        this.A00 = c51633Owd;
        this.A01 = c53997QlF;
        this.A02 = z;
    }

    @Override // p000X.OGP, java.lang.Runnable
    public void run() {
        int i;
        C51633Owd c51633Owd = this.A00;
        AbstractC51615OwL abstractC51615OwL = c51633Owd.A04;
        int i2 = ((AbstractC53782Qb4) abstractC51615OwL).A08.A0E.A0H;
        C53997QlF c53997QlF = this.A01;
        if (c53997QlF == null) {
            int i3 = c51633Owd.A00;
            if (i3 <= 0 || !((i = c51633Owd.A03) == -1 || i == i2)) {
                c51633Owd.A05.A04();
                return;
            } else {
                abstractC51615OwL.A0B(c51633Owd.A01, c51633Owd.A02, i, i3 - 1);
                return;
            }
        }
        abstractC51615OwL.A04.A03(c53997QlF);
        if (this.A02 || c51633Owd.A03 > i2 + 1) {
            return;
        }
        abstractC51615OwL.A03();
        ArrayList arrayList = AbstractC51615OwL.A0C;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((AbstractC53782Qb4) arrayList.get(i4)).A03();
        }
        arrayList.clear();
    }
}
