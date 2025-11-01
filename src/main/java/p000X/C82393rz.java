package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.UserKey;

/* renamed from: X.3rz */
/* loaded from: classes3.dex */
public final class C82393rz implements InterfaceC76163eb {
    @Override // p000X.InterfaceC76163eb
    public Integer AoW() {
        return C0RG.A0B;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x004a  */
    @Override // p000X.InterfaceC76163eb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double AoX(FbUserSession fbUserSession, String str, String... strArr) throws NumberFormatException {
        int i;
        C24750yX.A0I(fbUserSession, str);
        try {
            C64N c64n = (C64N) C1C7.A05(fbUserSession, 98407);
            long j = Long.parseLong(str);
            if (!((C57792iM) c64n.A02.get()).A04(String.valueOf(j))) {
                H98 h98A00 = C64N.A02(c64n).A00();
                try {
                    UserKey userKeyA00 = UserKey.A00(Long.valueOf(j));
                    C24750yX.A0F(userKeyA00);
                    MontageBucketPreview montageBucketPreviewA00 = C64N.A00(c64n, userKeyA00);
                    if (h98A00 != null) {
                        h98A00.close();
                    }
                    i = montageBucketPreviewA00 != null ? montageBucketPreviewA00.A00 : 100;
                } finally {
                }
            }
            return i;
        } catch (NumberFormatException unused) {
            return 100.0d;
        }
    }
}
