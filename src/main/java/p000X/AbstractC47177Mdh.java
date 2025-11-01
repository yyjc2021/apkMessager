package p000X;

import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;

/* renamed from: X.Mdh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47177Mdh {
    public static boolean A00(FirstPartySsoSessionInfo firstPartySsoSessionInfo) {
        if (AbstractC29281Ij.A0A(firstPartySsoSessionInfo.A05)) {
            return (AbstractC29281Ij.A0A(firstPartySsoSessionInfo.A00("secret")) || AbstractC29281Ij.A0A(firstPartySsoSessionInfo.A00("machine_id"))) ? false : true;
        }
        return true;
    }
}
