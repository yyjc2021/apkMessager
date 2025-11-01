package p000X;

import android.content.Context;
import android.graphics.Paint;
import redex.C$StoreFenceHelper;

/* renamed from: X.KFu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42651KFu implements InterfaceC90334Jk {
    public final /* synthetic */ C49352Fl A00;

    public C42651KFu(C49352Fl c49352Fl) {
        this.A00 = c49352Fl;
    }

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C37326Hnd c37326Hnd = new C37326Hnd(AbstractC480329m.A00(this.A00), null, 0);
        c37326Hnd.A0B = C18N.A11();
        c37326Hnd.A07 = 20;
        Paint paintA0U = AbstractC36435HSq.A0U();
        AbstractC36437HSs.A18(-1, paintA0U);
        paintA0U.setAntiAlias(true);
        c37326Hnd.A0A = paintA0U;
        c37326Hnd.A05 = 1.0f;
        c37326Hnd.A06 = 1;
        c37326Hnd.A00 = 0.5f;
        c37326Hnd.A03 = 0.6f;
        c37326Hnd.A0D = AnonymousClass001.A0t();
        c37326Hnd.A0C = AnonymousClass001.A0t();
        c37326Hnd.A0F = new float[]{1.0f};
        c37326Hnd.A04 = 1.0f;
        c37326Hnd.setOrientation(0);
        c37326Hnd.setGravity(17);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37326Hnd;
    }
}
