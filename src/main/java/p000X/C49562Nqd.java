package p000X;

import com.facebook.messaging.business.plugins.marketingmessaging.threadsettings.MarketingMessagesStatusHubThreadSettingsRow;

/* renamed from: X.Nqd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49562Nqd implements InterfaceC21948Ad7 {
    public final /* synthetic */ String A00;

    public C49562Nqd(String str) {
        this.A00 = str;
    }

    @Override // p000X.InterfaceC21948Ad7
    public void CWT(String str, Boolean bool) {
        String str2 = this.A00;
        if (str.equals(str2)) {
            MarketingMessagesStatusHubThreadSettingsRow.A00.put(str2, bool);
        }
    }
}
