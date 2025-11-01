package p000X;

import android.util.Pair;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.msys.mca.MailboxNullable;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class GFF {
    public static final EnumC110885Ia A00(C32268F8t c32268F8t, int i) {
        int integer = c32268F8t.mResultSet.getInteger(i, 0);
        if (integer == 10 || integer == 11) {
            return EnumC110885Ia.A0H;
        }
        if (integer == 15 || integer == 16) {
            return EnumC110885Ia.A03;
        }
        throw new C36181HHu(StringFormatUtil.formatStrLocaleSafe("Unsupported thread type: %d", Integer.valueOf(integer)));
    }

    public static final ArrayList A01(MailboxNullable mailboxNullable, Map map) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ECS ecs = (ECS) mailboxNullable.value;
        if (ecs != null && C18N.A04(ecs) >= 1) {
            int iA04 = C18N.A04(ecs);
            for (int i = 0; i < iA04; i++) {
                String strA0o = AbstractC22357AkI.A0o(ecs, i);
                try {
                    C24750yX.A0F(strA0o);
                    Long lA0c = C18O.A0c(strA0o);
                    if (map.containsKey(lA0c)) {
                        arrayListA0t.add(new Pair(Integer.valueOf(i), map.get(lA0c)));
                    }
                } catch (NumberFormatException unused) {
                    C18960nH.A0E("MsysPushNotificationHandler", "Cannot convert message PK to Long");
                }
            }
        }
        return arrayListA0t;
    }
}
