package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.service.ChatHeadService;

/* renamed from: X.17X, reason: invalid class name */
/* loaded from: classes.dex */
public final class C17X implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f37$t;
    public final Object A00;
    public final Object A01;

    public C17X(Object obj, Object obj2, int i) {
        this.f37$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC09450Kv
    public final void CO9(Context context, Intent intent, C0NL c0nl) {
        switch (this.f37$t) {
            case 0:
                ((ChatHeadService) this.A00).A1I((FbUserSession) this.A01);
                break;
            case 1:
                ((ChatHeadService) this.A00).A1J((FbUserSession) this.A01);
                break;
            case 2:
                ((ChatHeadService) this.A00).A1L((FbUserSession) this.A01, intent);
                break;
            case 3:
                ((ChatHeadService) this.A00).A1K((FbUserSession) this.A01);
                break;
            default:
                int iA00 = C0D8.A00(-1908167240);
                String dataString = intent.getDataString();
                C072109v c072109v = ((C0HU) this.A00).A01;
                if (AbstractC072309x.A01(c072109v.A00, c072109v.A01, dataString)) {
                    ((C15Q) this.A01).Csz(((C19p) C272118f.A01(66011)).A02());
                }
                C0D8.A01(324140484, iA00);
                break;
        }
    }
}
