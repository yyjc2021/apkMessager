package p000X;

import com.facebook.bmopbuyerviewfeaturecapabilities.mca.MailboxBMOPBuyerViewFeatureCapabilitiesJNI;
import com.facebook.memberrequests.mca.MailboxMemberRequestsJNI;
import com.facebook.threadtheme.mca.MailboxThreadThemeJNI;
import java.util.List;

/* renamed from: X.8ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187448ro extends L7B {

    /* renamed from: $t */
    public final int f502$t;

    public C187448ro(int i) {
        this.f502$t = i;
    }

    @Override // p000X.L7B
    public List A01() {
        switch (this.f502$t) {
            case 0:
                return MailboxBMOPBuyerViewFeatureCapabilitiesJNI.getHeaderFields();
            case 1:
                return MailboxMemberRequestsJNI.getHeaderFields();
            case 2:
                return MailboxThreadThemeJNI.getHeaderFields();
            default:
                return null;
        }
    }
}
