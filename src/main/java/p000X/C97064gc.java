package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.4gc */
/* loaded from: classes4.dex */
public final class C97064gc {
    public static final String A06 = AbstractC10760Rg.A0Z(C97064gc.class.getCanonicalName(), ".USER_ENTERED_DEVICE");
    public static final String A07 = AbstractC10760Rg.A0Z(C97064gc.class.getCanonicalName(), ".USER_LEFT_DEVICE");
    public Context A00;
    public final C49Y A01;
    public final C97074gd A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public volatile long A05;

    public C97064gc() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A01 = (C49Y) AbstractC93734aB.A12(contextA00);
        this.A04 = AbstractC93744aC.A0H();
        this.A03 = C271818c.A00(65617);
        C97074gd c97074gd = (C97074gd) C272118f.A01(49159);
        this.A02 = c97074gd;
        c97074gd.A00(AbstractC93734aB.A0I(this.A03), new C34689Gdh(this, 0));
    }
}
