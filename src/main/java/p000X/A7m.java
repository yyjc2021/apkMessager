package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.EffectImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.userstateupdate.UserStateUpdateImplementation;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes5.dex */
public final class A7m implements View.OnClickListener {

    /* renamed from: $t */
    public final int f727$t;
    public final Object A00;
    public final String A01;

    public A7m(String str, Object obj, int i) {
        this.f727$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        String str;
        if (this.f727$t != 0) {
            iA05 = C0DX.A05(-256545056);
            ((C1915490r) C273418w.A0D(((C200299dz) C273418w.A0D(((UserStateUpdateImplementation) this.A00).A04)).A01)).A01(C24750yX.A07(this.A01));
            i = -2033989462;
        } else {
            iA05 = C0DX.A05(197459231);
            EffectImplementation effectImplementation = (EffectImplementation) this.A00;
            C1919092h c1919092h = (C1919092h) C273418w.A0D(effectImplementation.A08);
            FbUserSession fbUserSession = effectImplementation.A02;
            String str2 = this.A01;
            C24750yX.A0G(fbUserSession, 0);
            InterfaceC76673fl interfaceC76673fl = c1919092h.A03.A00.A00;
            EffectItem effectItemA04 = ((C8HU) C1C7.A03(interfaceC76673fl, fbUserSession, 66018)).A04(str2);
            C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSession, 67691);
            if (effectItemA04 == null || !((C175488Hc) c29931Lm.get()).A0C(effectItemA04)) {
                ((C35261ff) C273418w.A0D(c1919092h.A04)).A01("rtc_coex_interactive_effect_download_notification.on_click_missing_effect");
            } else {
                InteractiveEffectMetadata interactiveEffectMetadata = effectItemA04.A0F;
                String str3 = null;
                if (interactiveEffectMetadata != null && (str = interactiveEffectMetadata.A00) != null) {
                    str3 = str;
                }
                C209659yG c209659yG = (C209659yG) c1919092h.A02.get();
                if (!c209659yG.A06()) {
                    InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) C1C7.A03(c209659yG.A03, fbUserSession, 65971);
                    ((C35261ff) C272118f.A01(16661)).A01(AbstractC10760Rg.A0Z("rtc_notification_click.", "INTERACTIVE_EFFECT_PEER_DOWNLOAD_COMPLETE"));
                    if (str3 == null) {
                        str3 = StrictModeDI.empty;
                    }
                    AbstractC165637oT.A0n().A01(((C191188zH) interfaceC22288Aj8).A01, new AGJ(AbstractC185028n2.A00("name", str3), "NOTIFICATION_CLICK_"), AbstractC10760Rg.A0Z("NOTIFICATION_CLICK_", "INTERACTIVE_EFFECT_PEER_DOWNLOAD_COMPLETE"));
                }
                ((C8HY) C1C7.A03(interfaceC76673fl, fbUserSession, 67687)).A02(new A26(C186998qy.A00(effectItemA04)));
            }
            i = 1519252922;
        }
        C0DX.A0B(i, iA05);
    }
}
