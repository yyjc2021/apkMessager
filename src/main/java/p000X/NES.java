package p000X;

import android.content.Context;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.pushlite.persistence.PushNotificationsDatabase;
import com.facebook.pushlite.suppression.SuppressionUtils$insertThreadLastMessageTimestamp$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NES {
    public static final NES A00 = new NES();

    public final boolean A00(Context context, C186418px c186418px, C110965Ii c110965Ii, PushInfraMetaData pushInfraMetaData) {
        C24750yX.A0G(c110965Ii, 3);
        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) c186418px.A01;
        C24750yX.A0K(abstractC38141kx, AbstractC93724aA.A00(46));
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("params");
        if (abstractC38141kxA0G != null) {
            String strA0J = C0FA.A0J(abstractC38141kx.A0G("type"), null);
            String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0G, AbstractC93744aC.A02(abstractC38141kxA0G, "g", 0) == 1 ? "f" : "t_k", null);
            Context contextA08 = AbstractC22353AkE.A08(context);
            C47884Mpu c47884Mpu = C47884Mpu.A02;
            if (c47884Mpu == null) {
                synchronized (C47884Mpu.A01) {
                    c47884Mpu = C47884Mpu.A02;
                    if (c47884Mpu == null) {
                        Context contextA082 = AbstractC22353AkE.A08(contextA08);
                        c47884Mpu = new C47884Mpu();
                        PushNotificationsDatabase pushNotificationsDatabase = PushNotificationsDatabase.A01;
                        if (pushNotificationsDatabase == null) {
                            synchronized (PushNotificationsDatabase.A00) {
                                C102094pi c102094piA00 = AbstractC102074pg.A00(AbstractC22353AkE.A08(contextA082), PushNotificationsDatabase.class, "push_notifications");
                                c102094piA00.A0B.add(new LMH());
                                pushNotificationsDatabase = (PushNotificationsDatabase) c102094piA00.A01();
                                PushNotificationsDatabase.A01 = pushNotificationsDatabase;
                            }
                        }
                        c47884Mpu.A00 = pushNotificationsDatabase;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C47884Mpu.A02 = c47884Mpu;
                    }
                }
            }
            MPL mpl = new MPL();
            mpl.A00 = c47884Mpu;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0G, "n", null);
            if (strA0q2 != null && strA0q != null) {
                if (!NotificationType.A4g.A00(strA0J) && !NotificationType.A4B.A00(strA0J) && !NotificationType.A4u.A00(strA0J)) {
                    List<BSl> list = (List) DBUtil__DBUtil_androidKt.A02(mpl.A00.A00.A0I().A01, new C44820L7b(strA0q, 13), true, false);
                    ArrayList arrayListA1S = AnonymousClass177.A1S(list);
                    for (BSl bSl : list) {
                        AbstractC22356AkH.A1V(bSl.A01, Long.valueOf(bSl.A00), arrayListA1S);
                    }
                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA1S);
                    Iterator it = arrayListA1S.iterator();
                    while (it.hasNext()) {
                        arrayListA1S2.add(AbstractC22353AkE.A12(it).first);
                    }
                    String str = AbstractC12100Xa.A0x(arrayListA1S2).contains(strA0q2) ? "revoke_message" : "out_of_order_message";
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    linkedHashMapA10.put("suppressionReason", str);
                    C110965Ii.A00(c110965Ii, pushInfraMetaData, AbstractC76793hO.A00(194), "FCM", linkedHashMapA10);
                    return true;
                }
                AbstractC42681u7.A02(null, null, new C50311OLj(mpl, strA0q2, strA0q, null, 1, System.currentTimeMillis()), AbstractC93754aD.A10(), 3);
            }
            long jA03 = C0FA.A03(abstractC38141kxA0G.A0G(MDp.__redex_internal_original_name), 0L);
            if (strA0q != null && jA03 != 0 && (NotificationType.A5e.A00(strA0J) || NotificationType.A3o.A00(strA0J) || NotificationType.A65.A00(strA0J))) {
                C46109LqY c46109LqY = (C46109LqY) DBUtil__DBUtil_androidKt.A02(mpl.A00.A00.A0H().A02, new C44820L7b(strA0q, 12), true, false);
                if (c46109LqY != null) {
                    long j = c46109LqY.A00;
                    if (Long.valueOf(j) != null && jA03 < j) {
                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                        linkedHashMapA102.put("suppressionReason", str);
                        C110965Ii.A00(c110965Ii, pushInfraMetaData, AbstractC76793hO.A00(194), "FCM", linkedHashMapA102);
                        return true;
                    }
                }
                AbstractC42681u7.A02(null, null, new SuppressionUtils$insertThreadLastMessageTimestamp$1(mpl, strA0q, null, jA03), AbstractC93754aD.A10(), 3);
            }
        }
        return false;
    }
}
