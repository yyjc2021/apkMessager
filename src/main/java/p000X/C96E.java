package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.96E, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C96E extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Uri A00;

    public C96E() {
        super("ThreadViewPhotoProgressComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        Boolean bool;
        C96B c96b = (C96B) obj;
        Uri uri = this.A00;
        C24750yX.A0G(c96b, 1);
        C96X c96x = C96X.A01;
        Object obj2 = C18O.A0w(String.valueOf(uri), "?", 0).get(0);
        synchronized (c96x) {
            C24750yX.A0G(obj2, 0);
            bool = (Boolean) C96X.A00.get(obj2);
        }
        if (C18O.A1Y(bool, true)) {
            c96b.A03 = true;
            C96B.A00(c96b);
        }
        c96b.A00 = uri;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                Uri uri = this.A00;
                Uri uri2 = ((C96E) c1gb).A00;
                if (uri != null) {
                    if (!uri.equals(uri2)) {
                    }
                } else if (uri2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new C96B(context);
    }
}
