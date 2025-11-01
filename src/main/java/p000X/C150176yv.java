package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.drawer.event.ActivateDrawerEvent;
import com.facebook.xapp.messaging.composer.emoji.event.ActivateEmoji;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.ActivateGalleryEvent;
import com.facebook.xapp.messaging.composer.gif.event.ActivateGif;
import com.facebook.xapp.messaging.composer.rowselector.event.ActivateRowSelectorPluginEvent;
import com.facebook.xapp.messaging.composer.sticker.event.ActivateStickers;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150176yv implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final FbUserSession A02;

    public C150176yv(C150166yu c150166yu) {
        FbUserSession fbUserSession = c150166yu.A00;
        if (fbUserSession == null) {
            Preconditions.checkNotNull(fbUserSession);
            throw C0RU.createAndThrow();
        }
        this.A02 = fbUserSession;
        this.A00 = null;
    }

    @NeverInline
    public static String A00(C1SJ c1sj, FbUserSession fbUserSession) {
        if (c1sj.A05() == null) {
            c1sj.A0C(fbUserSession, "tap_composer_list_item");
        }
        return "tap_composer_list_item";
    }

    @NeverInline
    public static void A01(C150176yv c150176yv) {
        if (c150176yv.A01) {
            return;
        }
        c150176yv.A01 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(ActivateGif.class, ActivateDrawerEvent.class, ActivateGalleryEvent.class, ActivateRowSelectorPluginEvent.class, ActivateStickers.class, ActivateEmoji.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "NavigationLoggingPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        C1SJ c1sjA0J;
        C35221fa c35221fa;
        String strA00;
        String str;
        if (composerEvent instanceof ActivateGalleryEvent) {
            A01(this);
            FbUserSession fbUserSession = this.A02;
            C70F c70f = (C70F) InterfaceC1518978u.A00(interfaceC1518978u, C70F.class);
            C18P.A1I(fbUserSession, c70f);
            C1SJ c1sjA0J2 = AbstractC93754aD.A0J();
            String strA002 = A00(c1sjA0J2, fbUserSession);
            if (c70f.A06) {
                C35221fa c35221fa2 = (C35221fa) C272118f.A01(16658);
                String str2 = C7NE.A00;
                if (str2.length() != 0 && !str2.equals("e2ee_swipeable_media_tray_popup")) {
                    c1sjA0J2.A0F(str2, null);
                }
                c1sjA0J2.A0G("e2ee_swipeable_media_tray_popup", null, false);
                c35221fa2.A07("click_point", strA002);
                c35221fa2.A09("e2ee_swipeable_media_tray_popup", C18M.A00(31));
                C7NE.A00 = "e2ee_swipeable_media_tray_popup";
                return;
            }
            c1sjA0J2.A0F("e2ee_swipeable_media_tray_popup", null);
            str = "";
        } else {
            if (composerEvent instanceof ActivateStickers) {
                A01(this);
                FbUserSession fbUserSession2 = this.A02;
                C70H c70h = (C70H) InterfaceC1518978u.A00(interfaceC1518978u, C70H.class);
                C18P.A1I(fbUserSession2, c70h);
                if (!c70h.A05) {
                    return;
                }
                c1sjA0J = AbstractC93754aD.A0J();
                c35221fa = (C35221fa) C272118f.A01(16658);
                strA00 = A00(c1sjA0J, fbUserSession2);
                str = "e2ee_sticker_keyboard_ls";
            } else if (composerEvent instanceof ActivateEmoji) {
                A01(this);
                FbUserSession fbUserSession3 = this.A02;
                C70D c70d = (C70D) InterfaceC1518978u.A00(interfaceC1518978u, C70D.class);
                C18P.A1I(fbUserSession3, c70d);
                if (!c70d.A03) {
                    return;
                }
                c1sjA0J = AbstractC93754aD.A0J();
                c35221fa = (C35221fa) C272118f.A01(16658);
                strA00 = A00(c1sjA0J, fbUserSession3);
                str = "e2ee_emoji_popup";
            } else if (composerEvent instanceof ActivateGif) {
                A01(this);
                FbUserSession fbUserSession4 = this.A02;
                C70E c70e = (C70E) InterfaceC1518978u.A00(interfaceC1518978u, C70E.class);
                C18P.A1I(fbUserSession4, c70e);
                if (!c70e.A00) {
                    return;
                }
                c1sjA0J = AbstractC93754aD.A0J();
                c35221fa = (C35221fa) C272118f.A01(16658);
                strA00 = A00(c1sjA0J, fbUserSession4);
                str = "e2ee_gif_keyboard";
            } else if (composerEvent instanceof ActivateRowSelectorPluginEvent) {
                A01(this);
                FbUserSession fbUserSession5 = this.A02;
                C70B c70b = (C70B) InterfaceC1518978u.A00(interfaceC1518978u, C70B.class);
                C18Q.A0W(fbUserSession5, composerEvent, c70b);
                c1sjA0J = AbstractC93754aD.A0J();
                strA00 = A00(c1sjA0J, fbUserSession5);
                if (false != c70b.A03) {
                    return;
                }
                c35221fa = (C35221fa) C272118f.A01(16658);
                str = "e2ee_keyboard_popup";
            } else {
                if (!(composerEvent instanceof ActivateDrawerEvent)) {
                    return;
                }
                A01(this);
                FbUserSession fbUserSession6 = this.A02;
                C1508870h c1508870h = (C1508870h) InterfaceC1518978u.A00(interfaceC1518978u, C1508870h.class);
                C18P.A1I(fbUserSession6, c1508870h);
                if (c1508870h.A01) {
                    return;
                }
                c1sjA0J = AbstractC93754aD.A0J();
                c35221fa = (C35221fa) C272118f.A01(16658);
                strA00 = A00(c1sjA0J, fbUserSession6);
                str = "e2ee_more_drawer_tray";
            }
            String str3 = C7NE.A00;
            if (str3.length() != 0 && !str3.equals(str)) {
                c1sjA0J.A0F(str3, null);
            }
            String strA003 = C18M.A00(31);
            AbstractC93754aD.A0J().A0G(str, null, false);
            c35221fa.A07("click_point", strA00);
            c35221fa.A09(str, strA003);
        }
        C7NE.A00 = str;
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
