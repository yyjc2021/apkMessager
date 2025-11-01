package p000X;

import java.util.Map;

/* renamed from: X.3RC */
/* loaded from: classes2.dex */
public final class C3RC implements InterfaceC75743dY {
    public final Integer A00;
    public final Object A01;

    public C3RC(Integer num, Object obj) {
        C24750yX.A0G(num, 1);
        this.A00 = num;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC75743dY
    public void A92(AnonymousClass205 anonymousClass205, C41681s6 c41681s6) {
        C24750yX.A0G(anonymousClass205, 1);
        int iIntValue = this.A00.intValue();
        Object obj = this.A01;
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.rendercore.RenderUnit.DelegateBinder<kotlin.Any, kotlin.Any, kotlin.Any>");
        C49452Fw c49452Fw = (C49452Fw) obj;
        C24750yX.A0G(c49452Fw, 0);
        if (iIntValue != 0) {
            C2G8 c2g8A01 = AnonymousClass205.A01(anonymousClass205);
            Map mapA10 = c2g8A01.A0L;
            if (mapA10 == null) {
                mapA10 = C18N.A10();
            }
            mapA10.put(c49452Fw.A00.Aux(), c49452Fw);
            c2g8A01.A0L = mapA10;
            return;
        }
        C2G8 c2g8A012 = AnonymousClass205.A01(anonymousClass205);
        Map mapA102 = c2g8A012.A0K;
        if (mapA102 == null) {
            mapA102 = C18N.A10();
        }
        mapA102.put(c49452Fw.A00.Aux(), c49452Fw);
        c2g8A012.A0K = mapA102;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3RC) {
                C3RC c3rc = (C3RC) obj;
                if (this.A00 != c3rc.A00 || !C24750yX.areEqual(this.A01, c3rc.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A00.intValue();
        return C18N.A07(this.A01, ((iIntValue != 0 ? "VIEW_MOUNT_BINDER" : "MOUNT_BINDER").hashCode() + iIntValue) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ObjectStyleItem(field=");
        sbA0k.append(this.A00.intValue() != 0 ? "VIEW_MOUNT_BINDER" : "MOUNT_BINDER");
        sbA0k.append(", value=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
