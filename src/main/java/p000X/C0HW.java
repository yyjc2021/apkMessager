package p000X;

import android.content.Context;
import android.util.Pair;

/* renamed from: X.0HW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0HW implements InterfaceC13230bV {
    public final Context A00;
    public final Integer A01;
    public final String A02;

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        Pair pairA00;
        C19610oM c19610oM;
        synchronized (this) {
            pairA00 = AbstractC058703i.A00(this.A00, this.A02);
        }
        if (pairA00 != null) {
            if (this.A01.intValue() != 0) {
                c19700oY.A09(AbstractC19630oQ.A38, (Long) pairA00.first);
                c19610oM = AbstractC19630oQ.A3A;
            } else {
                c19700oY.A09(AbstractC19630oQ.A3k, (Long) pairA00.first);
                c19610oM = AbstractC19630oQ.A3l;
            }
            c19700oY.A09(c19610oM, (Long) pairA00.second);
        }
    }

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0d;
    }

    public C0HW(Context context, Integer num, String str) {
        this.A00 = context;
        this.A01 = num;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
