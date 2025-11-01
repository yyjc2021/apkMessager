package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1wW */
/* loaded from: classes2.dex */
public final class C43971wW {
    public Context A00;
    public FbUserSession A01;
    public C44001wZ A02;
    public C44061wg A03;
    public MigColorScheme A04;
    public C43961wV A05;
    public String A06;
    public String A07;
    public C1GB A08;
    public final C273418w A09 = C273318u.A00(69067);
    public final C273418w A0D = C273318u.A00(67229);
    public final C273418w A0C = C273318u.A00(67228);
    public final C273418w A0B = C273318u.A00(148209);
    public final C273418w A0A = C273318u.A00(67987);
    public final C273418w A0E = C273518x.A00(68136);
    public final C273418w A0F = C273518x.A00(16426);
    public final C43981wX A0H = new C43981wX();
    public final InterfaceC88964Cw A0G = new InterfaceC88964Cw() { // from class: X.1wY
        public C43991wY() {
        }

        @Override // p000X.InterfaceC88964Cw
        public void Br8(String str) {
            C43971wW c43971wW = this.A00;
            if (AbstractC18140lj.A0c(c43971wW.A06, str, false)) {
                C43961wV c43961wV = c43971wW.A05;
                if (c43961wV != null) {
                    if (c43961wV.A06()) {
                        C43961wV c43961wV2 = c43971wW.A05;
                        if (c43961wV2 != null) {
                            c43961wV2.A03();
                        }
                    }
                    C43971wW.A00(c43971wW);
                    return;
                }
                C24750yX.A0O("stickyBannerViewHolder");
                throw C0RU.createAndThrow();
            }
        }

        @Override // p000X.InterfaceC88964Cw
        public boolean CrY(final String str, final String str2, boolean z) {
            final C43971wW c43971wW = this.A00;
            if (!C43971wW.A02(c43971wW) || AbstractC18140lj.A0c(c43971wW.A06, str, false)) {
                if (c43971wW.A01 != null) {
                    C43971wW.A01(c43971wW, str, str2);
                    return true;
                }
            } else {
                if (!z) {
                    return false;
                }
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C273418w.A0D(c43971wW.A0F);
                Runnable runnable = new Runnable() { // from class: X.3Z5
                    public static final String __redex_internal_original_name = "InboxPromotionController$promotionBannerCallback$1$requestShowBanner$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C43971wW c43971wW2 = c43971wW;
                        if (c43971wW2.A01 == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        C43971wW.A01(c43971wW2, str, str2);
                    }
                };
                C273418w.A0G(c43971wW.A0A);
                if (c43971wW.A01 != null) {
                    scheduledExecutorService.schedule(runnable, C18N.A0B(C1CO.A08(), 36606427170611136L), TimeUnit.MILLISECONDS);
                    return true;
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
    };

    @NeverInline
    public static final void A00(C43971wW c43971wW) {
        if (c43971wW.A08 != null) {
            c43971wW.A08 = null;
            C43981wX c43981wX = c43971wW.A0H;
            c43981wX.A00 = null;
            C2Rp c2Rp = c43981wX.A01;
            if (c2Rp != null) {
                c2Rp.A00.A05(new C22370AkW(null, 47));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C43971wW c43971wW, String str, String str2) {
        String str3;
        C39J c39j;
        String str4;
        Preconditions.checkState(AnonymousClass001.A1S(c43971wW.A00), C3c8.A00);
        c43971wW.A06 = str;
        c43971wW.A07 = str2;
        boolean zA02 = A02(c43971wW);
        Context context = c43971wW.A00;
        if (context == null) {
            str3 = "context";
        } else {
            C41681s6 c41681s6 = new C41681s6(context);
            C44061wg c44061wg = c43971wW.A03;
            str3 = "promotionBannerInterface";
            if (c44061wg != null) {
                MigColorScheme migColorScheme = c43971wW.A04;
                if (migColorScheme == null) {
                    str3 = "colorScheme";
                } else {
                    C1GB c1gbAb9 = c44061wg.A00.A00.Ab9(c41681s6, migColorScheme, str);
                    if (c1gbAb9 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C53379QEq c53379QEq = (C53379QEq) C273418w.A0D(c43971wW.A0B);
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_banner_impression_event");
                    if (c62112rgA0A.isSampled()) {
                        B0G b0g = new B0G();
                        b0g.A01(C2KN.A0C, "major_surface");
                        b0g.A01(C2KO.A0N, "minor_surface");
                        b0g.A01(EnumC131656Hr.A0C, "entry_point");
                        B0I b0i = new B0I();
                        b0i.A01(C2KS.A04, "type");
                        B0H b0h = new B0H();
                        C273418w.A0G(c53379QEq.A00);
                        switch (str.hashCode()) {
                            case -2024725276:
                                if (str.equals("messaging_ads_quick_promotion_banner")) {
                                    c39j = C39J.A0G;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case -1633388485:
                                if (str.equals(AbstractC22351AkC.A00(54))) {
                                    c39j = C39J.A09;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case -1262866579:
                                if (str.equals("high_messages_per_second_quick_promotion_banner")) {
                                    c39j = C39J.A0D;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case -905318929:
                                if (str.equals("biim_private_replies_promotion_banner")) {
                                    c39j = C39J.A04;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case -807329097:
                                if (str.equals("biim_faq_quick_promotion_banner")) {
                                    c39j = C39J.A03;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case -590021523:
                                if (str.equals(AbstractC44809L6o.A00(358))) {
                                    c39j = C39J.A06;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 208382119:
                                if (str.equals("biim_chat_heads_promotion_banner")) {
                                    c39j = C39J.A02;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 272452392:
                                if (str.equals("tools_tab_quick_promotion_banner")) {
                                    c39j = C39J.A0K;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 342311736:
                                if (str.equals(AbstractC22351AkC.A00(53))) {
                                    c39j = C39J.A05;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 431625638:
                                if (str.equals("STORAGE_MANAGEMENT_UPSELL_BANNER")) {
                                    c39j = C39J.A0J;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 474317439:
                                if (str.equals("ENCRYPTED_BACKUPS_INBOX_RESTORE_BANNER")) {
                                    c39j = C39J.A0B;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 1052560930:
                                if (str.equals("ENCRYPTED_BACKUPS_INBOX_RESTORING_BANNER")) {
                                    c39j = C39J.A0C;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 1052993115:
                                if (str.equals("aggregated_reminder_notification_quick_promotion_banner")) {
                                    c39j = C39J.A01;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 1087073156:
                                if (str.equals("MESSAGE_EXPIRATION_LOW_DISK_SPACE_BANNER")) {
                                    c39j = C39J.A0F;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 1118992850:
                                str4 = "msys_quick_promotion";
                                if (str.equals(str4)) {
                                    c39j = C39J.A0I;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 1227151216:
                                if (str.equals(AbstractC44809L6o.A00(359))) {
                                    c39j = C39J.A07;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 1692162257:
                                str4 = "quick_promotion";
                                if (str.equals(str4)) {
                                }
                                break;
                            case 1718822776:
                                if (str.equals(AbstractC44809L6o.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH))) {
                                    c39j = C39J.A08;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 1914770703:
                                if (str.equals("ENCRYPTED_BACKUPS_NETWORK_VERIFICATION_INBOX_BANNER")) {
                                    c39j = C39J.A0A;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                            case 1944091220:
                                if (str.equals("MESSAGE_EXPIRATION_EB_UPSELL_BANNER")) {
                                    c39j = C39J.A0E;
                                    b0h.A01(c39j, "type");
                                    b0h.A07("instance", str2);
                                    b0i.A02(b0h, "banner");
                                    c62112rgA0A.A0B();
                                    C62112rg.A01(b0g, b0i, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                    break;
                                }
                                break;
                        }
                    }
                    C44061wg c44061wg2 = c43971wW.A03;
                    if (c44061wg2 != null) {
                        if (c44061wg2.A00.A00.BVa(str)) {
                            A00(c43971wW);
                            C43961wV c43961wV = c43971wW.A05;
                            str3 = "stickyBannerViewHolder";
                            if (c43961wV != null) {
                                LithoView lithoView = (LithoView) c43961wV.A01();
                                AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                                anonymousClass273A00.A2A("column_key");
                                anonymousClass273A00.A2P(c1gbAb9);
                                lithoView.A10(anonymousClass273A00.A00);
                                C43961wV c43961wV2 = c43971wW.A05;
                                if (c43961wV2 != null) {
                                    c43961wV2.A04();
                                    if (zA02) {
                                        return;
                                    }
                                    C3J9 c3j9 = (C3J9) C273418w.A0D(c43971wW.A09);
                                    C43961wV c43961wV3 = c43971wW.A05;
                                    if (c43961wV3 != null) {
                                        View viewA01 = c43961wV3.A01();
                                        C24750yX.A0C(viewA01);
                                        c3j9.A00(viewA01, c43971wW.A02);
                                        return;
                                    }
                                }
                            }
                        } else {
                            C43961wV c43961wV4 = c43971wW.A05;
                            str3 = "stickyBannerViewHolder";
                            if (c43961wV4 != null) {
                                if (c43961wV4.A06()) {
                                    C43961wV c43961wV5 = c43971wW.A05;
                                    if (c43961wV5 != null) {
                                        c43961wV5.A03();
                                    }
                                }
                                c43971wW.A08 = c1gbAb9;
                                C43981wX c43981wX = c43971wW.A0H;
                                c43981wX.A00 = c1gbAb9;
                                C2Rp c2Rp = c43981wX.A01;
                                if (c2Rp != null) {
                                    c2Rp.A00.A05(new C22370AkW(c1gbAb9, 47));
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str3);
        throw C0RU.createAndThrow();
    }

    public static final boolean A02(C43971wW c43971wW) {
        C43961wV c43961wV = c43971wW.A05;
        if (c43961wV != null) {
            return c43961wV.A06() || c43971wW.A08 != null;
        }
        C24750yX.A0O("stickyBannerViewHolder");
        throw C0RU.createAndThrow();
    }
}
