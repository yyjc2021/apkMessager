package p000X;

import android.net.Uri;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.xapp.messaging.powerups.composer.event.SendPowerUpEvent;
import com.facebook.xapp.messaging.powerups.events.PowerUpLoggingEvent;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class D2F {
    public static final String A00 = AbstractC147366u7.A00(C0RG.A02);

    public static final void A00(InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, AnonymousClass705 anonymousClass705, EBO ebo, SendPowerUpEvent sendPowerUpEvent) {
        C18Q.A0J(0, c137236bs, ebo, anonymousClass705, sendPowerUpEvent);
        C200949g7 c200949g7 = sendPowerUpEvent.A00;
        EnumC113145Sj enumC113145SjA00 = c200949g7.A00();
        C39274Il3 c39274Il3 = c200949g7 instanceof C39274Il3 ? (C39274Il3) c200949g7 : null;
        C131036Em c131036Em = new C131036Em(null, enumC113145SjA00);
        if (c39274Il3 == null) {
            COM com2 = COM.A02;
            ImmutableMap immutableMap = RegularImmutableMap.A03;
            C24750yX.A0C(immutableMap);
            C24750yX.A0G(enumC113145SjA00, 1);
            PowerUpLoggingEvent powerUpLoggingEvent = new PowerUpLoggingEvent();
            powerUpLoggingEvent.A01 = com2;
            powerUpLoggingEvent.A00 = enumC113145SjA00;
            powerUpLoggingEvent.A02 = immutableMap;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, powerUpLoggingEvent);
            interfaceC1518978u.Cvj(new C1509970v(c131036Em, null));
            HashSet hashSetA0x = AnonymousClass001.A0x();
            long jNowNanos = AwakeTimeSinceBootClock.INSTANCE.nowNanos();
            String str = A00;
            C2N6.A07(str, "messageSendTrigger");
            AbstractC167517se.A02(c137236bs, new C74n(null, str, null, null, AbstractC93764aE.A0e("messageSendTrigger", hashSetA0x, hashSetA0x), jNowNanos));
            return;
        }
        String strA0j = AbstractC93744aC.A0j();
        AnonymousClass813 anonymousClass813 = new AnonymousClass813();
        anonymousClass813.A03("image");
        anonymousClass813.A04(A00);
        AbstractC93764aE.A0z(c137236bs, anonymousClass813, strA0j);
        Uri uri = c39274Il3.A03;
        EnumC118355hZ enumC118355hZ = c39274Il3.A06;
        BTS bts = new BTS(uri, enumC118355hZ);
        EnumC113145Sj enumC113145Sj = c131036Em.A01;
        C24750yX.A0G(enumC113145Sj, 0);
        interfaceC1518978u.Cvj(new C1509970v(new C131036Em(bts, enumC113145Sj), AbstractC18130li.A0A(ebo.getText())));
        C130776Dg c130776Dg = new C130776Dg();
        c130776Dg.A0K = false;
        c130776Dg.A01(uri.toString());
        String str2 = enumC118355hZ.value;
        c130776Dg.A0F = str2;
        if (str2 == null) {
            C2N6.A07(str2, "mimeType");
            throw C0RU.createAndThrow();
        }
        Photo photo = new Photo(c130776Dg);
        C118365ha c118365ha = new C118365ha();
        c118365ha.A0A = strA0j;
        c118365ha.A00 = AbstractC93734aB.A0y(photo);
        AbstractC167517se.A02(c137236bs, AbstractC1519979g.A00(c118365ha, AbstractC147366u7.A00(C0RG.A00), null));
        ebo.D5M("");
        ebo.D4U(0, 0);
        C1510871g c1510871g = new C1510871g(anonymousClass705);
        c1510871g.A00("");
        interfaceC1518978u.Cvj(new AnonymousClass705(c1510871g));
    }
}
