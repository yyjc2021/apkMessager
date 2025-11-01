package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.EffectImplementation;
import java.util.List;

/* loaded from: classes5.dex */
public final class ARU implements Runnable {
    public static final String __redex_internal_original_name = "EffectRemoteDownloadNotificationManager$notifyListeners$1";
    public final /* synthetic */ C1919092h A00;
    public final /* synthetic */ String A01;

    public ARU(C1919092h c1919092h, String str) {
        this.A00 = c1919092h;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        C209659yG c209659yG;
        String str;
        InteractiveEffectMetadata interactiveEffectMetadata;
        for (C1919292o c1919292o : this.A00.A07) {
            String str2 = this.A01;
            C24750yX.A0G(str2, 0);
            EffectImplementation effectImplementation = c1919292o.A00;
            C1919092h c1919092h = (C1919092h) C273418w.A0D(effectImplementation.A08);
            FbUserSession fbUserSession = effectImplementation.A02;
            C24750yX.A0G(fbUserSession, 0);
            EffectItem effectItemA04 = ((C8HU) AbstractC93754aD.A0m(c1919092h.A03, fbUserSession, 66018)).A04(str2);
            String str3 = (effectItemA04 == null || (interactiveEffectMetadata = effectItemA04.A0F) == null) ? null : interactiveEffectMetadata.A00;
            if (str3 == null || str3.length() == 0) {
                c209659yG = (C209659yG) C273418w.A0D(effectImplementation.A0E);
                str = "MISSING_EFFECT_NAME";
                c209659yG.A05("INTERACTIVE_EFFECT_PEER_DOWNLOAD_COMPLETE", str);
            } else {
                C0M4 c0m4 = effectImplementation.A07.A00;
                String strA0l = AbstractC93744aC.A0l(((C205389om) c0m4.get()).A00.getResources(), str3, 2132032100);
                String string = ((C205389om) c0m4.get()).A00.getResources().getString(2132032099);
                if (strA0l == null || strA0l.length() == 0 || string == null || string.length() == 0) {
                    c209659yG = (C209659yG) C273418w.A0D(effectImplementation.A0E);
                    str = "MISSING_NOTIFICATION_TEXT";
                    c209659yG.A05("INTERACTIVE_EFFECT_PEER_DOWNLOAD_COMPLETE", str);
                } else {
                    ((C209659yG) C273418w.A0D(effectImplementation.A0E)).A04(fbUserSession, "INTERACTIVE_EFFECT_PEER_DOWNLOAD_COMPLETE", str3);
                    List listA07 = C8R2.A07(AbstractC186988qx.A00(effectImplementation.A0D.A00));
                    C8KB c8kb = ((AbstractC199529br) effectImplementation).A00;
                    if (c8kb != null) {
                        c8kb.A03(new C194939Hi(null, new A7m(str2, effectImplementation, 0), null, EnumC45771zl.SIZE_32, null, null, C9Z8.A0n, strA0l, string, listA07, 0, 0, effectImplementation.A00, false));
                    }
                }
            }
        }
    }
}
