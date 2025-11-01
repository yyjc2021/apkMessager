package p000X;

import android.net.Uri;
import com.facebook.messaging.communitymessaging.model.Community;

/* renamed from: X.DLr */
/* loaded from: classes6.dex */
public final class C28097DLr implements InterfaceC36285HMl {

    /* renamed from: $t */
    public final int f1242$t;
    public final Object A00;

    public C28097DLr(Object obj, int i) {
        this.f1242$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36285HMl
    public final void CQG(Community community) {
        if (this.f1242$t != 0) {
            if (community != null) {
                AbstractC22352AkD.A1V(this.A00, community);
                return;
            }
            return;
        }
        if (community != null) {
            C23334B4e c23334B4e = (C23334B4e) this.A00;
            if (c23334B4e.A07 == null) {
                String str = community.A0U;
                C24750yX.A0C(str);
                c23334B4e.A07 = C18O.A0c(str);
            }
            String str2 = community.A0W;
            c23334B4e.A0D = str2;
            c23334B4e.A0A = str2;
            String str3 = community.A0R;
            c23334B4e.A0C = str3;
            c23334B4e.A09 = str3;
            String str4 = community.A0X;
            try {
                Uri uriA04 = C0C4.A04(str4);
                if (uriA04 != null) {
                    c23334B4e.A00 = uriA04;
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c23334B4e.A0B = str4;
            C23334B4e.A01(c23334B4e.A00, c23334B4e);
        }
    }
}
