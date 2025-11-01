package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.orca.R;
import java.util.Iterator;

/* renamed from: X.1c4 */
/* loaded from: classes2.dex */
public final class C33461c4 {
    public C1920993o A00;
    public C067607w A01;
    public C3GJ A02;
    public boolean A03;
    public final Context A04;

    public C33461c4(Context context) {
        C24750yX.A0G(context, 1);
        this.A04 = context;
    }

    public static final boolean A00(C33461c4 c33461c4) throws Resources.NotFoundException {
        Object next;
        if (c33461c4.A00 == null) {
            return false;
        }
        boolean z = c33461c4.A04.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
        C1920993o c1920993o = c33461c4.A00;
        if (c1920993o != null) {
            Iterator it = c1920993o.A00.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (!(next instanceof InterfaceC22292AjF));
            if ((next instanceof InterfaceC22292AjF) && next != null) {
                return false;
            }
        }
        return !z;
    }

    public final void A01(boolean z) {
        this.A03 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A02(int i) {
        if (i > 0) {
            return true;
        }
        C067607w c067607w = this.A01;
        if (c067607w != null) {
            C1BN.A0C();
            if (!c067607w.A00.A0J()) {
                C067607w c067607w2 = this.A01;
                if (c067607w2 == null || !c067607w2.A00() || !A00(this)) {
                    return true;
                }
            }
        }
        return false;
    }
}
