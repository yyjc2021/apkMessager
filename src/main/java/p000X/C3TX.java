package p000X;

import android.content.Context;
import com.facebook.litho.ComponentHost;

/* renamed from: X.3TX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3TX implements C2K3 {
    public C2K5 A00;

    @Override // p000X.C2K3
    public Object A3l(C4E5 c4e5) {
        C2K5 c2k5 = this.A00;
        if (c2k5 != null) {
            return c2k5.A3l(c4e5);
        }
        return null;
    }

    @Override // p000X.C2K3
    public boolean BjV(Context context, C4E5 c4e5) {
        C2K5 c2k5 = this.A00;
        if (c2k5 != null) {
            return c2k5.BjV(context, c4e5);
        }
        return false;
    }

    @Override // p000X.C2K3
    public boolean Cmm(Object obj) {
        C2K5 c2k5 = this.A00;
        if (c2k5 == null || ((ComponentHost) obj).A0D) {
            return false;
        }
        return c2k5.Cmm(obj);
    }
}
