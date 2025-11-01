package com.facebook.messaging.liteprovider;

import android.content.Context;
import android.content.UriMatcher;
import android.database.MatrixCursor;
import android.net.Uri;
import p000X.AbstractC23540vI;
import p000X.AbstractC253710x;
import p000X.AnonymousClass001;
import p000X.C0QR;
import p000X.C14O;
import p000X.C23930wc;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public final class FamilyAppsUserValuesLiteProvider extends AbstractC23540vI {
    public final UriMatcher A00;

    @Override // p000X.AbstractC23530vH
    public MatrixCursor A06(Uri uri, String str) {
        MatrixCursor matrixCursor;
        if (this.A00.match(uri) != 1) {
            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(uri, "Unsupported uri: ", AnonymousClass001.A0k()));
        }
        MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{"name", "value"});
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 217257341) {
                if (iHashCode != 730983340) {
                    if (iHashCode == 1063606563 && str.equals("name='saved_session_info'")) {
                        matrixCursor = new MatrixCursor(new String[]{"name", "value"});
                        String name = C23930wc.class.getName();
                        C24750yX.A0C(name);
                        Context context = getContext();
                        String[] strArrA00 = context != null ? C23930wc.A00(context, name, "account_switcher_data") : new String[0];
                        for (String str2 : strArrA00) {
                            matrixCursor.addRow(new String[]{"name='saved_session_info'", str2});
                        }
                        return matrixCursor;
                    }
                } else if (str.equals("name='active_session_info'")) {
                    matrixCursor = new MatrixCursor(new String[]{"name", "value"});
                    String name2 = C23930wc.class.getName();
                    C24750yX.A0C(name2);
                    Context context2 = getContext();
                    String[] strArrA002 = context2 != null ? C23930wc.A00(context2, name2, "sso_data") : new String[0];
                    for (String str3 : strArrA002) {
                        matrixCursor.addRow(new String[]{"name='active_session_info'", str3});
                    }
                    return matrixCursor;
                }
            } else if (str.equals("name='all_session_info'")) {
                matrixCursor = new MatrixCursor(new String[]{"name", "value"});
                String name3 = C23930wc.class.getName();
                C24750yX.A0C(name3);
                Context context3 = getContext();
                for (String str4 : context3 != null ? (String[]) C14O.A0T(C23930wc.A00(context3, name3, "sso_data"), C23930wc.A00(context3, name3, "account_switcher_data")) : new String[0]) {
                    matrixCursor.addRow(new String[]{"name='all_session_info'", str4});
                }
                return matrixCursor;
            }
        }
        return matrixCursor2;
    }

    @Override // p000X.AbstractC23530vH
    public void A07() {
        this.A00.addURI("com.facebook.orca.liteprovider.FamilyAppsUserValuesLiteProvider", "user_values", 1);
    }

    @Override // p000X.AbstractC23540vI
    public final AbstractC253710x A08() {
        C0QR c0qr = new C0QR();
        c0qr.A00 = "com.facebook.katana.fbpermission.LITE_PROVIDER_ACCESS";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0qr;
    }

    @Override // p000X.AbstractC23540vI
    public final AbstractC253710x A09() {
        C0QR c0qr = new C0QR();
        c0qr.A00 = "com.facebook.katana.fbpermission.LITE_PROVIDER_ACCESS";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0qr;
    }

    public FamilyAppsUserValuesLiteProvider(int i) {
    }

    public FamilyAppsUserValuesLiteProvider() {
        this.A00 = new UriMatcher(-1);
    }
}
