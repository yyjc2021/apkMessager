package p000X;

import android.content.ContentResolver;
import android.content.Context;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fblibraries.fblogin.SsoSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.MqQ */
/* loaded from: classes9.dex */
public final class C47915MqQ {
    public ContentResolver A00;
    public List A01;

    public static FirstPartySsoSessionInfo A00(Context context, C47915MqQ c47915MqQ) {
        FirstPartySsoSessionInfo firstPartySsoSessionInfo;
        Iterator it = c47915MqQ.A01.iterator();
        while (it.hasNext()) {
            ArrayList arrayListA02 = C56X.A02(c47915MqQ.A00, context, new SsoSource(0, AnonymousClass001.A0h(it)));
            if (!arrayListA02.isEmpty() && (firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) arrayListA02.get(0)) != null) {
                return firstPartySsoSessionInfo;
            }
        }
        return null;
    }
}
