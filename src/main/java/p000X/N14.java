package p000X;

import android.os.Bundle;
import com.facebook.browser.lite.crossapp.BrowserMobileConfigFactory;
import com.facebook.browser.lite.extensions.moreinfo.MoreInfoStore$MoreInfoCallbackHandler;
import com.facebook.browser.lite.ipc.MoreInfoCallback;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes9.dex */
public final class N14 {
    public Bundle A00;
    public String A01;
    public boolean A03;
    public boolean A04;
    public final NOT A05;
    public final OZQ A06;
    public final boolean A0A;
    public final C47661Mm7 A0B;
    public final MoreInfoCallback A07 = new MoreInfoStore$MoreInfoCallbackHandler(this);
    public final ArrayList A08 = AnonymousClass001.A0t();
    public HashSet A02 = AnonymousClass001.A0x();
    public final HashSet A09 = AnonymousClass001.A0x();

    public N14(NOT not, OZQ ozq, String str) {
        this.A05 = not;
        this.A06 = ozq;
        this.A0A = AnonymousClass001.A1T(str);
        new BrowserMobileConfigFactory(C18N.A0G());
        this.A0B = new C47661Mm7();
        if (str == null) {
            this.A04 = false;
        }
    }

    public boolean A00() {
        return (this.A04 || !this.A03 || this.A01 == null) ? false : true;
    }
}
