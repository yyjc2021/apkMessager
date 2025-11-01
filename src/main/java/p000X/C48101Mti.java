package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.marketplace.plugins.calling.threadsettingsrow.MarketplaceCallingThreadSettingsRow;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Mti, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48101Mti {
    public FbUserSession A00;
    public C273418w A01;
    public Map A02;
    public Set A03;

    public static final void A00(C48101Mti c48101Mti, Boolean bool, String str) {
        Iterator it = c48101Mti.A03.iterator();
        while (it.hasNext()) {
            String str2 = ((C47777Mo1) it.next()).A00;
            if (str.equals(str2)) {
                MarketplaceCallingThreadSettingsRow.A00.put(str2, bool);
            }
        }
    }
}
