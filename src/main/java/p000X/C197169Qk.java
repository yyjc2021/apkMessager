package p000X;

import android.content.Context;
import android.graphics.Point;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.sharedmedia.SharedMediaDataModel;
import com.facebook.messaging.data.repository.sharedmedia.ThreadKeyAndMedia;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.9Qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197169Qk extends AbstractC23113AxP {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    /* JADX WARN: Removed duplicated region for block: B:65:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(boolean z) {
        FbUserSession fbUserSession;
        ImmutableList immutableList;
        C208959wS c208959wS;
        ImmutableList immutableListA0c;
        SharedMediaDataModel sharedMediaDataModel = (SharedMediaDataModel) getValue();
        if (sharedMediaDataModel == null || sharedMediaDataModel.A03 != "LOADING") {
            ThreadKeyAndMedia threadKeyAndMedia = (ThreadKeyAndMedia) super.A01;
            ThreadKey threadKey = threadKeyAndMedia.A00;
            C24750yX.A0C(threadKey);
            String str = threadKeyAndMedia.A01;
            C24750yX.A0C(str);
            ((C208179uU) C273418w.A0D(this.A02)).A04 = new C208959wS(sharedMediaDataModel, this, str);
            C208179uU c208179uU = (C208179uU) C273418w.A0D(this.A02);
            if (!z) {
                boolean z2 = c208179uU.A0A;
                c208179uU = (C208179uU) C273418w.A0D(this.A02);
                fbUserSession = this.A01;
                if (!z2) {
                    C24750yX.A0G(fbUserSession, 0);
                    immutableList = (ImmutableList) c208179uU.A09.get(str);
                    if (immutableList == null || immutableList.isEmpty()) {
                        c208179uU.A08.put(str, "");
                    }
                }
                c208959wS = c208179uU.A04;
                if (c208959wS == null) {
                    c208959wS.A00(immutableList);
                    return;
                }
                return;
            }
            fbUserSession = this.A01;
            C24750yX.A0G(fbUserSession, 0);
            c208179uU.A07 = str;
            ((C1738589w) C273418w.A0D(c208179uU.A02)).A06 = str;
            Map map = c208179uU.A09;
            if (!map.containsKey(str) || !c208179uU.A08.containsKey(str)) {
                map.put(str, ImmutableList.m410of());
                c208179uU.A08.put(str, "");
            }
            if (!threadKey.equals(c208179uU.A05)) {
                c208179uU.A09.put(str, ImmutableList.m410of());
                c208179uU.A08.put(str, "");
                c208179uU.A05 = threadKey;
            } else if (c208179uU.A08.get(str) == null) {
                immutableList = (ImmutableList) c208179uU.A09.get(str);
                if (immutableList == null) {
                    return;
                }
                c208959wS = c208179uU.A04;
                if (c208959wS == null) {
                }
            }
            c208179uU.A00.A01();
            C208959wS c208959wS2 = c208179uU.A04;
            if (c208959wS2 != null) {
                C197169Qk c197169Qk = c208959wS2.A01;
                SharedMediaDataModel sharedMediaDataModel2 = c208959wS2.A00;
                if (sharedMediaDataModel2 == null || (immutableListA0c = sharedMediaDataModel2.A00) == null) {
                    immutableListA0c = C18N.A0c();
                }
                String str2 = c208959wS2.A02;
                C24750yX.A0G(immutableListA0c, 0);
                ImmutableList.m410of();
                c197169Qk.A00(new SharedMediaDataModel(immutableListA0c, str2, "LOADING"));
            }
            if (c208179uU.A05 != null) {
                Map map2 = c208179uU.A08;
                if (map2.get(c208179uU.A07) != null) {
                    C1738589w c1738589w = (C1738589w) C273418w.A0D(c208179uU.A02);
                    ThreadKey threadKey2 = c208179uU.A05;
                    if (threadKey2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Object obj = map2.get(c208179uU.A07);
                    if (obj == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String str3 = (String) obj;
                    c1738589w.A03 = new C21234ADp(fbUserSession, c208179uU);
                    String str4 = c1738589w.A06;
                    if (str4 != null && str4.equals("FILE") && ((GLG) c1738589w.A00.get()).A02()) {
                        c1738589w.A04.A03(threadKey2);
                    }
                    String str5 = c1738589w.A06;
                    if (str5 != null && str5.equals(AbstractC22351AkC.A00(43)) && C18N.A1X(C1CO.A08(), 36322121810463313L)) {
                        c1738589w.A04.A03(threadKey2);
                    }
                    C1738689x c1738689x = c1738589w.A04;
                    String str6 = c1738589w.A06;
                    C24750yX.A0G(str3, 2);
                    Point pointA00 = C1738689x.A00(c1738689x);
                    if (str3.equals("")) {
                        str3 = null;
                    }
                    c1738589w.A05.A08(new C9CM(threadKey2, c1738589w), threadKey2.A0z(), new HGI(9, c1738589w, fbUserSession, C1738689x.A01(C1738689x.A02(pointA00, threadKey2, c1738689x, str3, str6), threadKey2, c1738689x)));
                }
            }
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        A01(false);
    }
}
