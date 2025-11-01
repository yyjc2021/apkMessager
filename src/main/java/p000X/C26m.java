package p000X;

import android.net.Uri;
import android.provider.BaseColumns;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.26m */
/* loaded from: classes2.dex */
public final class C26m {
    public static final ImmutableSet A09 = ImmutableSet.A05("PHONE_E164", "PHONE_LOCAL", "PHONE_NATIONAL", "PHONE_VERIFIED");
    public final Uri A00;
    public final C27Z A01;
    public final C27Q A02;
    public final C27T A03;
    public final C27W A04;
    public final C27V A05;
    public final ImmutableSet A06 = ImmutableSet.A06("NAME", "PHONE_E164", "PHONE_NATIONAL", "PHONE_LOCAL", "USERNAME");
    public final ImmutableSet A07 = ImmutableSet.A03("NAME", "USERNAME");
    public final String A08;

    public C26m() {
        String strA0k = AbstractC10760Rg.A0k((FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getPackageName(), ".", "contacts");
        this.A08 = strA0k;
        this.A00 = C0C4.A04(AbstractC10760Rg.A0Z("content://", strA0k));
        this.A02 = new C27Q(this);
        this.A03 = new BaseColumns() { // from class: X.27T
            public final Uri A00;

            public C27T() {
                this.A00 = Uri.withAppendedPath(this.A01.A00, "favorites");
            }
        };
        this.A05 = new BaseColumns() { // from class: X.27V
            public final Uri A00;

            public C27V() {
                this.A00 = Uri.withAppendedPath(this.A01.A00, "sms_favorites");
            }
        };
        this.A04 = new C27W(this);
        this.A01 = new BaseColumns() { // from class: X.27Z
            public final Uri A00;

            public C27Z() {
                this.A00 = Uri.withAppendedPath(this.A01.A00, "contact_index");
            }
        };
    }
}
