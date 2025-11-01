package p000X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TNq {
    public static final Tg6 A00(Point point, Rect rect) {
        int i = point.x;
        int i2 = point.y;
        Tg6 tg6 = new Tg6();
        tg6.A02 = 8;
        tg6.A06 = false;
        tg6.A05 = false;
        tg6.A01 = i;
        tg6.A00 = i2;
        tg6.A04 = rect;
        tg6.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tg6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC22257Aid A01(Context context, Rect rect, Rect rect2, FbUserSession fbUserSession, int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        Tg6 tg6;
        C24750yX.A0G(fbUserSession, 9);
        if (i > 8) {
            i = 8;
        }
        if (z2) {
            C58978Tg5 c58978Tg5 = new C58978Tg5();
            c58978Tg5.A03 = fbUserSession;
            c58978Tg5.A02 = i;
            c58978Tg5.A04 = z;
            c58978Tg5.A01 = i2;
            c58978Tg5.A00 = i3;
            tg6 = c58978Tg5;
        } else if (z3) {
            C56570SIc c56570SIc = new C56570SIc();
            ((Tg6) c56570SIc).A02 = i;
            ((Tg6) c56570SIc).A06 = z;
            ((Tg6) c56570SIc).A05 = true;
            ((Tg6) c56570SIc).A01 = i2;
            ((Tg6) c56570SIc).A00 = i3;
            ((Tg6) c56570SIc).A04 = rect;
            ((Tg6) c56570SIc).A03 = rect2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c56570SIc.A05 = fbUserSession;
            c56570SIc.A07 = z;
            c56570SIc.A01 = i2;
            c56570SIc.A00 = i3;
            c56570SIc.A04 = rect;
            c56570SIc.A03 = rect2;
            c56570SIc.A02 = context;
            c56570SIc.A06 = AbstractC29061Hl.A02(fbUserSession, 67894);
            tg6 = c56570SIc;
        } else {
            Tg6 tg62 = new Tg6();
            tg62.A02 = i;
            tg62.A06 = z;
            tg62.A05 = false;
            tg62.A01 = i2;
            tg62.A00 = i3;
            tg62.A04 = rect;
            tg62.A03 = rect2;
            tg6 = tg62;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tg6;
    }
}
