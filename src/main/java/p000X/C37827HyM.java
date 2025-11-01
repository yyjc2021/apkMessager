package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.ArtItem;
import java.util.ArrayList;

/* renamed from: X.HyM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37827HyM extends C36821iQ {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C44C A01;
    public final /* synthetic */ C37528HsN A02;

    public C37827HyM(C44C c44c, C37528HsN c37528HsN, int i) {
        this.A02 = c37528HsN;
        this.A00 = i;
        this.A01 = c44c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    @Override // p000X.C36821iQ, p000X.C4G2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        J2A j2a = (J2A) obj;
        ArtItem artItem = (ArtItem) obj2;
        C24750yX.A0I(j2a, artItem);
        if (artItem.A02 != null) {
            C37528HsN c37528HsN = this.A02;
            FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c37528HsN.A00);
            if (!AbstractC40428JDx.A00(artItem) || AbstractC1277960g.A00(fbUserSessionA0G)) {
                c37528HsN.A08.put(j2a.A00, artItem);
                C40763JRi c40763JRi = artItem.A02;
                if (c40763JRi != null) {
                    C37528HsN.A00(this.A01, c40763JRi);
                }
            } else {
                int i = this.A00;
                ArrayList arrayList = c37528HsN.A07;
                if (i < arrayList.size()) {
                    arrayList.remove(i);
                }
            }
            c37528HsN.A07();
        }
    }
}
