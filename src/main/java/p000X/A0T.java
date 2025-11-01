package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.Name;
import java.util.Collection;

/* loaded from: classes5.dex */
public final class A0T {
    public final Context A00 = C18N.A0D();

    public static final String A00(FbUserSession fbUserSession) {
        Collection collectionValues = ((C8JU) C1C7.A05(fbUserSession, 66083)).A01().values();
        C24750yX.A0C(collectionValues);
        Name name = ((Name[]) collectionValues.toArray(new Name[0]))[0];
        C24750yX.A0K(name, "null cannot be cast to non-null type com.facebook.user.model.Name");
        String strA03 = name.A03();
        C24750yX.A0C(strA03);
        return strA03;
    }
}
