package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.7du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159527du implements InterfaceC163157jz {
    public static final C159527du A00 = new C159527du();

    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    @Override // p000X.InterfaceC163157jz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List Cj5(Context context, InterfaceC21890AcA interfaceC21890AcA, C6D4 c6d4, List list) {
        C6FX c6fx;
        Long l = c6d4.A0B;
        String strA0t = C18N.A0t(context, 2132031167);
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C6FX c6fx2 = new C6FX(C35811gf.A02(), strA0t, null, null, 0);
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                c6fx = new C6FX(C35811gf.A02(), C7BR.A00(context, (int) jLongValue), null, null, 1);
            } else {
                c6fx = null;
            }
        }
        return AbstractC93734aB.A1E(new C6FX[]{c6fx2, c6fx});
    }
}
