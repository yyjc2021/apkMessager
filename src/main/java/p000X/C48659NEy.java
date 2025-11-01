package p000X;

import android.net.Uri;
import com.facebook.common.dextricks.DexStore;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;

/* renamed from: X.NEy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48659NEy {
    public static final C0HY A02;
    public final InterfaceC12540aG A00;
    public final QuickPerformanceLogger A01;

    static {
        C0HX c0hx = new C0HX();
        c0hx.A03 = true;
        c0hx.A03(new String[][]{new String[]{"^(?!account_id$|profile_id$).*", ".*"}});
        c0hx.A02 = true;
        c0hx.A01(".*", ".*", ".*");
        A02 = c0hx.A00();
    }

    public C48659NEy(AnonymousClass473 anonymousClass473) {
        C24750yX.A0G(anonymousClass473, 1);
        InterfaceC12540aG interfaceC12540aG = JJP.A00;
        C24750yX.A0C(interfaceC12540aG);
        this.A00 = interfaceC12540aG;
        this.A01 = JGR.A00();
    }

    public final void A00(Uri uri, Uri uri2, EnumC46651MKd enumC46651MKd, EnumC46651MKd enumC46651MKd2, MKY mky, String str, String str2, Map map) {
        C18P.A1K(enumC46651MKd, enumC46651MKd2);
        C62112rg c62112rgA0A = C18O.A0A(this.A00, C18M.A00(1345));
        if (AbstractC18130li.A0Q("xepf") || !c62112rgA0A.isSampled()) {
            return;
        }
        c62112rgA0A.A5q(mky, "event");
        c62112rgA0A.A7f("entry_point", str);
        c62112rgA0A.A7f("x_app_session_id", str2);
        c62112rgA0A.A7f("timestamp", String.valueOf(this.A01.currentMonotonicTimestamp()));
        String strA03 = C24750yX.A03(uri);
        C0Ha c0Ha = new C0Ha();
        C0HY c0hy = A02;
        String strA00 = AnonymousClass089.A00(c0Ha.A03(C0C4.A04(strA03), c0hy));
        C24750yX.A0C(strA00);
        c62112rgA0A.A7f("deeplink_base_uri", strA00);
        c62112rgA0A.A5q(enumC46651MKd, AbstractC36434HSp.A00(129));
        c62112rgA0A.A5q(enumC46651MKd2, "initiator_app");
        String strA002 = AnonymousClass089.A00(new C0Ha().A03(C0C4.A04(C24750yX.A03(uri2)), c0hy));
        C24750yX.A0C(strA002);
        c62112rgA0A.A7f("destination_base_uri", strA002);
        c62112rgA0A.A6Z(DexStore.CONFIG_FILENAME, map);
        c62112rgA0A.Beo();
    }
}
