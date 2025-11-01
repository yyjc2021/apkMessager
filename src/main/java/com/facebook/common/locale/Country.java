package com.facebook.common.locale;

import android.os.Parcelable;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.ExecutionException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44810L6p;
import p000X.C0RU;
import p000X.LBK;

/* loaded from: classes9.dex */
public final class Country extends LocaleMember {
    public static final LBK A02 = new LBK(0);
    public static final Country A01 = A00(null, "US");
    public static final Country A00 = A00(null, "IN");
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(9);

    public static Country A00(Country country, String str) {
        LocaleMember localeMember;
        try {
            LBK lbk = A02;
            if (str != null) {
                int length = str.length();
                if (length == 2) {
                    try {
                        Object obj = lbk.A01.get(str);
                        if (obj == null) {
                            Preconditions.checkNotNull(obj);
                            throw C0RU.createAndThrow();
                        }
                        localeMember = (LocaleMember) obj;
                    } catch (ExecutionException e) {
                        Throwables.propagate(e);
                        throw C0RU.createAndThrow();
                    }
                } else if (length == 3) {
                    Object obj2 = lbk.A00.get();
                    Preconditions.checkNotNull(obj2);
                    localeMember = (LocaleMember) ((ImmutableMap) obj2).get(str);
                    if (localeMember == null) {
                        throw AbstractC10760Rg.A04("Not a legal code: ", str);
                    }
                }
                return (Country) localeMember;
            }
            throw AbstractC10760Rg.A04("Not a legal code: ", str);
        } catch (IllegalArgumentException e2) {
            if (country != null) {
                return country;
            }
            throw e2;
        }
    }
}
