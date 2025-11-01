package p000X;

import android.os.Parcel;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyAudienceMember;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.MgO, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47336MgO {
    public static ImmutableList A00(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iA09 = 0;
        while (iA09 < i) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            UAFPrivacyAudienceMember uAFPrivacyAudienceMember = new UAFPrivacyAudienceMember();
            uAFPrivacyAudienceMember.typeName = string;
            uAFPrivacyAudienceMember.f3809id = string2;
            uAFPrivacyAudienceMember.name = string3;
            iA09 = ECK.A09(uAFPrivacyAudienceMember, arrayListA0t, iA09);
        }
        return C18N.A0d(arrayListA0t);
    }
}
