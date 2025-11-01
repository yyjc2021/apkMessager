package com.facebook.android.instantexperiences.autofill.model;

import android.os.Parcelable;
import java.util.Set;
import p000X.C48760NRu;
import p000X.OL2;

/* loaded from: classes9.dex */
public final class AddressAutofillData extends BrowserExtensionsAutofillData {
    public static final Set A00 = new OL2(0);
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(89);

    public static final boolean A00(String str, StringBuilder sb) {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (sb.length() > 0) {
            sb.append(" ");
        }
        sb.append(str);
        return true;
    }
}
