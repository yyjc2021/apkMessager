package p000X;

import android.content.Context;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.avatar.viewer.event.AvatarStickerMenuLauncherEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DYl implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(AvatarStickerMenuLauncherEvent.class);
        this.A00 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AvatarStickerMenuLauncherPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws NumberFormatException {
        if (composerEvent instanceof AvatarStickerMenuLauncherEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            AvatarStickerMenuLauncherEvent avatarStickerMenuLauncherEvent = (AvatarStickerMenuLauncherEvent) composerEvent;
            boolean zA0Q = C24750yX.A0Q(0, c137236bs, avatarStickerMenuLauncherEvent);
            Context context = c137236bs.A00;
            C27055Co6 c27055Co6 = (C27055Co6) AbstractC272018e.A05(82813);
            String str = avatarStickerMenuLauncherEvent.A04;
            String str2 = avatarStickerMenuLauncherEvent.A01;
            C24750yX.A0G(str, 0);
            C24750yX.A0G(str2, zA0Q ? 1 : 0);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27055Co6.A00), C18M.A00(1021));
            if (c62112rgA0A.isSampled()) {
                C23237AzV c23237AzV = new C23237AzV();
                c23237AzV.A07("surface", str);
                AbstractC22356AkH.A19(c23237AzV, c62112rgA0A, "mechanism", str2);
                c62112rgA0A.Beo();
            }
            String str3 = avatarStickerMenuLauncherEvent.A00;
            String str4 = avatarStickerMenuLauncherEvent.A03;
            String str5 = avatarStickerMenuLauncherEvent.A02;
            C24750yX.A0G(str3, zA0Q ? 1 : 0);
            boolean zEquals = str3.equals(((FbUserSessionImpl) AbstractC93764aE.A08(context)).A00);
            if (str4 == null) {
                str4 = "";
            }
            if (str5 == null) {
                str5 = "";
            }
            Map mapA0D = C05A.A0D(AbstractC22357AkI.A13("is_self_profile", zEquals), C18N.A17("mechanism", str2), C18N.A17("sticker_id", str5), C18N.A17("sticker_image_url", str4), C18N.A17("surface", str), C18N.A17("user_id", Long.valueOf(Long.parseLong(str3))));
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Boolean boolValueOf = Boolean.valueOf(zA0Q);
            if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
                throw AbstractC165607oQ.A0z();
            }
            LinkedHashMap linkedHashMapA102 = C18N.A10();
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHE.A00);
            }
            C48944Ndo c48944Ndo = new C48944Ndo(boolValueOf, "com.bloks.www.avatar_bridges_viewer.sticker.menu.bottomsheet.screen_query", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 60L, zA0Q);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            HYA hyaA0u = AbstractC22362AkN.A0u(context);
            LG4 lg4A00 = L7U.A00(LG4.A0Y, LG4.A0a, LFq.A04, EnumC44982LFw.A09, null, EnumC39955Ixc.A02, C0RG.A0C, zA0Q, false, false);
            C24750yX.A0G(lg4A00, 2);
            c48944Ndo.A01(context, lg4A00, hyaA0u);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
