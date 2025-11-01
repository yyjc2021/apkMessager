package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.Comparator;
import redex.C$StoreFenceHelper;

/* renamed from: X.JlL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41662JlL {
    public static final Comparator A01 = C43202Kak.A00;
    public final Context A00 = C18N.A0D();

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(Uri uri, FbUserSession fbUserSession, CallerContext callerContext, C40924JYd c40924JYd, C127185yz c127185yz, C37159Hjd c37159Hjd, int i, int i2, int i3, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        int i4 = c40924JYd.A01;
        if (i4 < 0 || i4 > c37159Hjd.length()) {
            return;
        }
        C53G c53gA0Q = AbstractC165627oS.A0Q();
        ((HTF) c53gA0Q).A05 = AbstractC1282962h.A01(c127185yz, false);
        ((HTF) c53gA0Q).A04 = AbstractC1282962h.A00(c127185yz);
        if (z) {
            c37159Hjd.insert(i4, "\u200c ");
        }
        Context context = this.A00;
        InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uri, null);
        C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0Q);
        int i5 = i4 + c40924JYd.A00;
        int i6 = i2;
        if (i != -1) {
            i6 = i;
        }
        boolean zA1U = AbstractC93754aD.A1U(i2, -1);
        if (i5 < c37159Hjd.length()) {
            C7n7 c7n7 = (C7n7) C1075053c.A01().AK9("textspan");
            Drawable drawable = (Drawable) c7n7;
            if (drawable.getBounds().isEmpty()) {
                drawable.setBounds(0, 0, i6, i2);
            }
            Resources resources = context.getResources();
            C36587HZx c36587HZx = new C36587HZx(drawable, i3);
            C42111Jve c42111Jve = c37159Hjd.A02;
            C18P.A1I(resources, c7n7);
            C37190Hk8 c37190Hk8 = new C37190Hk8();
            c37190Hk8.A00 = resources;
            c37190Hk8.A03 = c7n7;
            c37190Hk8.A04 = c36587HZx;
            c37190Hk8.A01 = c42111Jve;
            if (c42111Jve == null) {
                c42111Jve = c37190Hk8;
            }
            drawable.setCallback(c42111Jve);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c37159Hjd.A03.add(c37190Hk8);
            AbstractC40408JCz.A00(null, new AnonymousClass547(new Hz1(c37159Hjd, c37190Hk8, i2, zA1U)), c53fA0G, interfaceC162197iLA01, c37190Hk8, callerContext, false);
            c37159Hjd.setSpan(c37190Hk8, i4, i5 + 1, 33);
        }
    }
}
