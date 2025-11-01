package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.montagemetadata.MontageActorInfo;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.2QS */
/* loaded from: classes2.dex */
public final class C2QS {
    public static final Integer A00(MontageBucketPreview montageBucketPreview) {
        if (montageBucketPreview.A0D) {
            if (montageBucketPreview.A00()) {
                return C0RG.A0N;
            }
            if (montageBucketPreview.A04.A02 == 3) {
                return C0RG.A0Y;
            }
        } else if (montageBucketPreview.A0B) {
            return C0RG.A0C;
        }
        return C0RG.A01;
    }

    public final String A01(Context context, FbUserSession fbUserSession, MontageBucketPreview montageBucketPreview) {
        List listA0p;
        MontageActorInfo montageActorInfo;
        if (montageBucketPreview.A0D) {
            return context.getString(2132027610);
        }
        User userA00 = ((C48332Ba) C1C7.A01(null, null, fbUserSession, 65744)).A00(montageBucketPreview.A06);
        if (userA00 != null) {
            Name name = userA00.A0a;
            String str = name.firstName;
            if (str != null && !AbstractC18130li.A0Q(str)) {
                return str;
            }
            String strA00 = name.A00();
            if (strA00 != null && !AbstractC18130li.A0Q(strA00)) {
                return strA00;
            }
        }
        MontageCard montageCard = montageBucketPreview.A04;
        MontageMetadata montageMetadata = montageCard.A0A;
        if (montageMetadata != null && (montageActorInfo = montageMetadata.A04) != null) {
            return montageActorInfo.A03;
        }
        MontageUser montageUser = montageCard.A08;
        if (montageUser == null) {
            return null;
        }
        String str2 = montageUser.A02;
        C24750yX.A0C(str2);
        if (AbstractC18130li.A0Q(str2)) {
            return null;
        }
        int length = str2.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            int i2 = length;
            if (!z) {
                i2 = i;
            }
            boolean z2 = C24750yX.A00(str2.charAt(i2), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        List listA04 = new C03L(" ").A04(str2.subSequence(i, length + 1).toString(), 0);
        if (listA04.isEmpty()) {
            listA0p = C17700kr.A00;
        } else {
            ListIterator listIterator = listA04.listIterator(listA04.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listA0p = C17700kr.A00;
        }
        return ((String[]) listA0p.toArray(new String[0]))[0];
    }
}
