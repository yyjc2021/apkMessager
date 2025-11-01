package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.push.constants.PushProperty;

/* renamed from: X.5Ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111565Ky {
    public static final C111565Ky A00 = new C111565Ky();

    public static final String A00(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC10760Rg.A0V("open-", i));
        if (str != null && str.length() != 0) {
            sb.append(AbstractC10760Rg.A0N(str, '-'));
        }
        if (C24750yX.areEqual(str2, "GROUP")) {
            sb.append(AbstractC10760Rg.A0O(C24750yX.A04("GROUP"), '[', ']'));
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String A01(MessagingNotification messagingNotification) {
        NewMessageNotification newMessageNotification;
        ThreadKey threadKeyA04;
        C2M9 c2m9;
        Long lB9d;
        PushProperty pushProperty = messagingNotification.A03;
        String str = null;
        if ((pushProperty != null ? pushProperty.A04 : null) == EnumC110885Ia.A03) {
            if ((messagingNotification instanceof InterfaceC163677kq) && (lB9d = ((InterfaceC163677kq) messagingNotification).B9d()) != null) {
                iLongValue = (int) lB9d.longValue();
            }
            return AbstractC10760Rg.A0V("e2ee-", iLongValue);
        }
        if (pushProperty != null) {
            String str2 = pushProperty.A09;
            iLongValue = str2 != null ? Integer.parseInt(str2) : -1;
            str = pushProperty.A0I;
        }
        String strName = null;
        if ((messagingNotification instanceof NewMessageNotification) && (newMessageNotification = (NewMessageNotification) messagingNotification) != null && (threadKeyA04 = newMessageNotification.A04()) != null && (c2m9 = threadKeyA04.A06) != null) {
            strName = c2m9.name();
        }
        return A00(iLongValue, str, strName);
    }
}
