package p000X;

import com.facebook.messaging.notify.minos.plugins.pushdatahandler.MessengerMinosPushDataHandlerImpl;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import java.util.Map;

/* renamed from: X.Nrw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49636Nrw implements MailboxCallback {

    /* renamed from: $t */
    public final int f2909$t;
    public final Object A00;
    public final String A01;

    public C49636Nrw(String str, Object obj, int i) {
        this.f2909$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f2909$t != 0) {
            C46973MYs c46973MYs = (C46973MYs) this.A00;
            String str = this.A01;
            synchronized (c46973MYs) {
                c46973MYs.A01.remove(str);
            }
            return;
        }
        Number number = (Number) ((MailboxNullable) obj).value;
        if (number != null) {
            C48650NEo c48650NEoA00 = MessengerMinosPushDataHandlerImpl.A00((MessengerMinosPushDataHandlerImpl) this.A00);
            String str2 = this.A01;
            int iIntValue = number.intValue();
            Number numberA0m = C18N.A0m(str2, c48650NEoA00.A01);
            if (numberA0m != null) {
                AbstractC93744aC.A0O(c48650NEoA00.A00).flowAnnotate(numberA0m.longValue(), "message_type", iIntValue);
            }
        }
        C48650NEo c48650NEoA002 = MessengerMinosPushDataHandlerImpl.A00((MessengerMinosPushDataHandlerImpl) this.A00);
        String str3 = this.A01;
        Map map = c48650NEoA002.A01;
        Number numberA0m2 = C18N.A0m(str3, map);
        if (numberA0m2 != null) {
            map.remove(str3);
            AbstractC93744aC.A0O(c48650NEoA002.A00).flowEndSuccess(numberA0m2.longValue());
        }
    }
}
