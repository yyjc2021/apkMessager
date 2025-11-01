package p000X;

import android.content.Context;
import android.widget.Toast;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.23a */
/* loaded from: classes2.dex */
public final class C465423a {
    public boolean A00;
    public final AnonymousClass033 A01;
    public final AnonymousClass033 A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final Context A08;

    public C465423a(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A05 = C273518x.A00(65892);
        this.A07 = C273518x.A00(65750);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A08 = contextA00;
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 68681);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 49471);
        this.A01 = new AnonymousClass033(10);
        this.A02 = new AnonymousClass033(10);
    }

    public static final C65M A00(C465423a c465423a, InboxAdsItem inboxAdsItem, C65I c65i, Integer num) {
        Object objA01 = C65L.A00.A01();
        C24750yX.A0C(objA01);
        C65M c65m = (C65M) objA01;
        String str = inboxAdsItem.A00.A0F;
        C24750yX.A0C(str);
        c65m.A07 = str;
        c65m.A04 = c65i.A03;
        String str2 = inboxAdsItem.A00.A0I;
        C24750yX.A0C(str2);
        c65m.A08 = str2;
        c65m.A05 = C273418w.A01(c465423a.A07);
        C24750yX.A0G(num, 0);
        c65m.A06 = num;
        c65m.A02 = inboxAdsItem.AxD().A01;
        c65m.A09 = !c465423a.A00;
        c65m.A03 = c65i.A01;
        return c65m;
    }

    @NeverInline
    public static final void A01(C465423a c465423a, String str, String str2, String str3) {
        Toast.makeText(c465423a.A08, AbstractC10760Rg.A12(str3, " ", str2, "\n", str), 0).show();
    }
}
