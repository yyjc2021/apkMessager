package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import java.util.Set;

/* renamed from: X.9tI */
/* loaded from: classes5.dex */
public final class C207639tI {
    public FbUserSession A00;
    public C273418w A01;
    public Map A02;
    public Set A03;

    public static final void A00(C207639tI c207639tI, String str, boolean z) {
        Boolean bool = (Boolean) c207639tI.A02.get(str);
        if (bool != null) {
            z = bool.booleanValue();
        }
        for (C206779rM c206779rM : c207639tI.A03) {
            if (str.equals(c206779rM.A01)) {
                c206779rM.A00.A03.A03(Boolean.valueOf(z), "BUSINESS_AI_BOT_THREAD_HANDLED");
            }
        }
    }
}
