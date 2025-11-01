package p000X;

import androidx.core.app.NotificationCompat$MessagingStyle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function3;

/* loaded from: classes7.dex */
public final class HLW extends C0RQ implements Function3 {
    public static final HLW A00 = new HLW();

    public HLW() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        BTO bto;
        String str2 = (String) obj;
        List<C46095Lq4> list = (List) obj2;
        Boolean bool = (Boolean) obj3;
        boolean zBooleanValue = bool.booleanValue();
        C24750yX.A0I(str2, list);
        try {
            C46095Lq4 c46095Lq4 = (C46095Lq4) AbstractC12100Xa.A0X(list);
            if (c46095Lq4 == null || (bto = (BTO) c46095Lq4.A01) == null || (str = bto.A01) == null) {
                str = str2;
            }
            NotificationCompat$MessagingStyle notificationCompat$MessagingStyle = new NotificationCompat$MessagingStyle(new C125715vs(null, str, null, null, false, false));
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            for (C46095Lq4 c46095Lq42 : list) {
                BTO bto2 = (BTO) c46095Lq42.A01;
                arrayListA1R.add(new C63O(new C125715vs((IconCompat) bto2.A00, bto2.A01, bto2.A02, null, false, false), c46095Lq42.A02, c46095Lq42.A00));
            }
            Iterator it = arrayListA1R.iterator();
            while (it.hasNext()) {
                notificationCompat$MessagingStyle.A0A((C63O) it.next());
            }
            if (zBooleanValue) {
                notificationCompat$MessagingStyle.A00 = bool;
                notificationCompat$MessagingStyle.A01 = str2;
            }
            return notificationCompat$MessagingStyle;
        } catch (IllegalArgumentException unused) {
            C18960nH.A0G("NotificationEngineMessagingStyleFactory.createMessagingStyle", "Unable to create messaging notification style due to null or empty sender name");
            return null;
        }
    }
}
