package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.api.model.NoteWithUserInfo;

/* renamed from: X.2uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC63882uw {
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(C41681s6 c41681s6, C36251hR c36251hR, MontageBucketPreview montageBucketPreview, NoteWithUserInfo noteWithUserInfo) {
        int i;
        String strA0P;
        if (!C18N.A1X(c36251hR.A00, 36322959329218092L) || C18N.A1X(C1CO.A03(), 72340576557274678L)) {
            if (c36251hR.A00()) {
                if (montageBucketPreview == null && C18N.A1X(C1CO.A03(), 72340576557733434L)) {
                    if (noteWithUserInfo != null) {
                        InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                        C78543ks c78543ks = (C78543ks) C272118f.A01(32777);
                        long j = noteWithUserInfo.A00.A04;
                        if (j <= interfaceC17960lNA0P.now() + ((long) ((MobileConfigUnsafeContext) C1CO.A03()).AkJ(73185001487925441L))) {
                            String strA0U = c78543ks.A0U(C0RG.A0P, j);
                            C24750yX.A0C(strA0U);
                            strA0P = c41681s6.A0Q(2132032799, strA0U);
                        }
                    }
                } else {
                    strA0P = c41681s6.A0P(2132020541);
                }
                C24750yX.A0F(strA0P);
                return strA0P;
            }
            i = noteWithUserInfo != null ? 2132029286 : 2132029285;
        } else if (montageBucketPreview == null) {
            i = 2132033574;
            if (C18N.A1X(C1CO.A03(), 72341328169278241L)) {
                i = 2132033575;
            }
        }
        return c41681s6.A0P(i);
    }
}
