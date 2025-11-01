package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.b2pcallconsent.threadsettings.B2PCallConsentThreadSettingsRow;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.MtX, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48093MtX {
    public FbUserSession A00;
    public C273418w A01;
    public Map A02;
    public Set A03;

    public static final void A00(C48093MtX c48093MtX, Boolean bool, String str) {
        Iterator it = c48093MtX.A03.iterator();
        while (it.hasNext()) {
            String str2 = ((C47755Mne) it.next()).A00;
            if (str.equals(str2)) {
                B2PCallConsentThreadSettingsRow.A00.put(str2, bool);
            }
        }
    }
}
