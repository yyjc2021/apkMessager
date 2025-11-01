package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H8J implements C4LW {
    public String A00;
    public final FbUserSession A01;
    public final C30280EGi A02;
    public final /* synthetic */ EH2 A03;

    public H8J(FbUserSession fbUserSession, C30280EGi c30280EGi, EH2 eh2) {
        C24750yX.A0G(c30280EGi, 2);
        this.A03 = eh2;
        this.A01 = fbUserSession;
        this.A02 = c30280EGi;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C30280EGi c30280EGi = this.A02;
        String str = this.A00;
        synchronized (c30280EGi) {
            if (C30280EGi.A02(c30280EGi, str)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("markerPoint is called with invalid data ");
                AbstractC30340EIw.A00(c30280EGi, sbA0k, AnonymousClass001.A1T(c30280EGi.A00));
                C18960nH.A0F("MontageViewerLoadTTRCTracker", AnonymousClass001.A0e("step=story_load_failed", sbA0k));
            } else {
                c30280EGi.A0C(str, AbstractC22351AkC.A00(748), th.getMessage());
            }
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C30280EGi c30280EGiA0R;
        String strValueOf;
        String str;
        MontageBucket montageBucket;
        Map map = (Map) obj;
        if (map == null) {
            this.A02.A06(this.A00, 0, 0);
            return;
        }
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            MontageBucketInfo montageBucketInfo = (MontageBucketInfo) itA0v.next();
            C24750yX.A0G(montageBucketInfo, 0);
            Object obj2 = map.get(montageBucketInfo);
            if (obj2 == null) {
                throw AnonymousClass001.A0O();
            }
            ImmutableList immutableList = (ImmutableList) obj2;
            long j = montageBucketInfo.A01;
            EH2 eh2 = this.A03;
            FbUserSession fbUserSession = this.A01;
            if (immutableList != null && !immutableList.isEmpty()) {
                int iA00 = AbstractC139246fZ.A00(immutableList);
                if (iA00 < 0 || iA00 >= immutableList.size()) {
                    iA00 = 0;
                }
                while (iA00 < immutableList.size()) {
                    int i = iA00 + 1;
                    MontageCard montageCardA0s = ECF.A0s(immutableList, iA00);
                    C191088z6 c191088z6 = (C191088z6) AbstractC29061Hl.A06(fbUserSession, 69454);
                    C24750yX.A0F(montageCardA0s);
                    if (c191088z6.A00(montageCardA0s, true)) {
                        break;
                    } else {
                        iA00 = i;
                    }
                }
            }
            EH5 eh5 = eh2.A01;
            if (eh5 != null) {
                MontageViewerFragment montageViewerFragment = eh5.A00;
                C30294EGz c30294EGz = montageViewerFragment.A0E;
                if (c30294EGz == null || (montageBucket = c30294EGz.A03) == null || j != montageBucket.A01.A00) {
                    c30280EGiA0R = ECI.A0R(montageViewerFragment);
                    strValueOf = String.valueOf(j);
                    str = "omni_load_end";
                } else {
                    c30280EGiA0R = ECI.A0R(montageViewerFragment);
                    strValueOf = String.valueOf(j);
                    str = "omni_load_current_end";
                }
                c30280EGiA0R.A0A(strValueOf, str);
            }
            eh2.A0G.A0C(EnumC30319EIa.A03, immutableList, j, true);
        }
        this.A02.A06(this.A00, map.size(), map.size());
    }
}
