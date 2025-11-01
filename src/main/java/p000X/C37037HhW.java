package p000X;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.HhW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37037HhW extends ContentObserver {

    /* renamed from: $t */
    public final int f2198$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37037HhW(Handler handler, Object obj, int i) {
        super(handler);
        this.f2198$t = i;
        this.A00 = obj;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        if (this.f2198$t != 0) {
            super.onChange(z, uri);
        } else {
            ((InterfaceC89424Fb) this.A00).DGA(C0Es.A00);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        switch (this.f2198$t) {
            case 1:
                super.onChange(z);
                C37807Hxp c37807Hxp = (C37807Hxp) this.A00;
                C37807Hxp.A04(c37807Hxp);
                C37807Hxp.A03(c37807Hxp);
                break;
            case 2:
                super.onChange(z);
                C41999JtV c41999JtV = (C41999JtV) this.A00;
                FbUserSession fbUserSession = c41999JtV.A07;
                c41999JtV.A0c = true;
                c41999JtV.A08(fbUserSession);
                break;
            case 3:
                super.onChange(z);
                C41768JnD.A00((C41768JnD) this.A00);
                break;
            default:
                super.onChange(z);
                break;
        }
    }
}
