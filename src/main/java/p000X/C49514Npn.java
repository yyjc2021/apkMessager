package p000X;

import com.facebook.abtest.p003qe.protocol.sync.SyncMultiQuickExperimentParams;
import com.facebook.abtest.p003qe.protocol.sync.SyncQuickExperimentParams;
import com.facebook.abtest.p003qe.protocol.sync.user.SyncMultiQuickExperimentUserInfoResult;
import com.facebook.abtest.p003qe.protocol.sync.user.SyncQuickExperimentUserInfoResult;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Npn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49514Npn implements InterfaceC93664a3 {
    public static final C28051Cd A05 = C18N.A0S(AbstractC28041Cc.A00, "qe_last_fetch_ids_hash");
    public static final String __redex_internal_original_name = "SyncMultiQuickExperimentUserInfoMethod";
    public String A00;
    public boolean A01;
    public final MaJ A02;
    public final C4BJ A03;
    public final FbSharedPreferences A04;

    public C49514Npn() {
        C4BJ c4bj = (C4BJ) C272118f.A01(66262);
        MaJ maJ = (MaJ) AbstractC272018e.A05(131973);
        FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
        this.A03 = c4bj;
        this.A02 = maJ;
        this.A04 = fbSharedPreferencesA0W;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c6  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String string;
        SyncMultiQuickExperimentParams syncMultiQuickExperimentParams = (SyncMultiQuickExperimentParams) obj;
        this.A00 = "";
        boolean z = syncMultiQuickExperimentParams.A02;
        this.A01 = z;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("member", syncMultiQuickExperimentParams.A01));
        C38941mF c38941mF = C38941mF.A00;
        C77173i9 c77173i9A0W = AbstractC44810L6p.A0W(c38941mF);
        C77173i9 c77173i9A0W2 = AbstractC44810L6p.A0W(c38941mF);
        C4GG it = syncMultiQuickExperimentParams.A00.iterator();
        while (it.hasNext()) {
            SyncQuickExperimentParams syncQuickExperimentParams = (SyncQuickExperimentParams) it.next();
            c77173i9A0W.A0i(StringFormatUtil.formatStrLocaleSafe("testexpt:qe:%s", syncQuickExperimentParams.A00));
            c77173i9A0W2.A0i(syncQuickExperimentParams.A01);
        }
        if (!this.A01) {
            C4BJ c4bj = this.A03;
            if (!c4bj.BYw() || c4bj.BZ1()) {
                arrayListA0t.add(new BasicNameValuePair("quick_experiment_ids", c77173i9A0W.toString()));
            } else {
                String strBGI = this.A04.BGI(A05, "");
                try {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-1").digest(c77173i9A0W.toString().getBytes("UTF-8"));
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    for (byte b : bArrDigest) {
                        sbA0k.append(StringFormatUtil.formatStrLocaleSafe("%02X", Byte.valueOf(b)));
                    }
                    string = sbA0k.toString();
                } catch (Exception unused) {
                    string = "";
                }
                this.A00 = string;
                if (!AbstractC29281Ij.A09(string)) {
                    String str = this.A00;
                    boolean zEqualsIgnoreCase = str.equalsIgnoreCase(strBGI);
                    arrayListA0t.add(new BasicNameValuePair("quick_experiment_ids_hash", str));
                    arrayListA0t.add(new BasicNameValuePair("suppress_http_code", ""));
                    if (!zEqualsIgnoreCase) {
                    }
                }
            }
        }
        arrayListA0t.add(new BasicNameValuePair("quick_experiment_hashes", c77173i9A0W2.toString()));
        String str2 = z ? "/sessionless_test_experiment_members" : "/test_experiment_members";
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        AbstractC44810L6p.A1F(c864640tA0G, "syncUserQE");
        ECH.A1H(c864640tA0G, str2, arrayListA0t);
        return c864640tA0G.A01();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) throws C79183m8 {
        AbstractC38141kx abstractC38141kxA0G;
        boolean zA0S;
        String strA0K;
        ImmutableMap immutableMapBuild;
        SyncMultiQuickExperimentParams syncMultiQuickExperimentParams = (SyncMultiQuickExperimentParams) obj;
        try {
            AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
            if (!this.A01) {
                String str = this.A00;
                C48c c48cEdit = this.A04.edit();
                c48cEdit.CkF(A05, str);
                c48cEdit.commit();
            }
            if (abstractC38141kxA01 == null) {
                return null;
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ImmutableList immutableList = syncMultiQuickExperimentParams.A00;
            for (int i = 0; i < abstractC38141kxA01.A08(); i++) {
                AbstractC38141kx abstractC38141kxA0E = abstractC38141kxA01.A0E(i);
                SyncQuickExperimentParams syncQuickExperimentParams = (SyncQuickExperimentParams) immutableList.get(i);
                SyncQuickExperimentUserInfoResult syncQuickExperimentUserInfoResult = null;
                if (abstractC38141kxA0E != null && syncQuickExperimentParams != null && (abstractC38141kxA0G = abstractC38141kxA0E.A0G("data")) != null) {
                    if (abstractC38141kxA0G.A0V()) {
                        if (abstractC38141kxA0G.A06() == 0) {
                            String str2 = syncQuickExperimentParams.A00;
                            strA0K = "";
                            immutableMapBuild = RegularImmutableMap.A03;
                            zA0S = false;
                            syncQuickExperimentUserInfoResult = new SyncQuickExperimentUserInfoResult();
                            syncQuickExperimentUserInfoResult.A01 = str2;
                            syncQuickExperimentUserInfoResult.A02 = "local_default_group";
                            syncQuickExperimentUserInfoResult.A04 = false;
                            syncQuickExperimentUserInfoResult.A05 = zA0S;
                            syncQuickExperimentUserInfoResult.A03 = strA0K;
                            syncQuickExperimentUserInfoResult.A00 = ImmutableMap.copyOf((Map) immutableMapBuild);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    } else if (abstractC38141kxA0G.A08() != 0) {
                        String strA0K2 = abstractC38141kxA0G.A0E(0).A0G("group").A0K();
                        if (strA0K2 == null) {
                            strA0K2 = "local_default_group";
                        }
                        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0G.A0E(0).A0G("params");
                        String str3 = syncQuickExperimentParams.A00;
                        zA0S = abstractC38141kxA0G.A0E(0).A0G("in_experiment").A0S();
                        boolean zA0S2 = abstractC38141kxA0G.A0E(0).A0G("in_deploy_group").A0S();
                        strA0K = abstractC38141kxA0G.A0E(0).A0G("hash").A0K();
                        ImmutableMap.Builder builderA0O = C18O.A0O();
                        Iterator itA0Q = abstractC38141kxA0G2.A0Q();
                        while (itA0Q.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
                            AbstractC38141kx abstractC38141kxA0G3 = ((AbstractC38141kx) entryA13.getValue()).A0G("type");
                            if (abstractC38141kxA0G3 != null && (abstractC38141kxA0G3.A06() == 1 || abstractC38141kxA0G3.A06() == 2)) {
                                builderA0O.put(entryA13.getKey(), ECG.A11((AbstractC38141kx) entryA13.getValue(), "value"));
                            }
                        }
                        immutableMapBuild = builderA0O.build();
                        syncQuickExperimentUserInfoResult = new SyncQuickExperimentUserInfoResult();
                        syncQuickExperimentUserInfoResult.A01 = str3;
                        syncQuickExperimentUserInfoResult.A02 = strA0K2;
                        syncQuickExperimentUserInfoResult.A04 = zA0S2;
                        syncQuickExperimentUserInfoResult.A05 = zA0S;
                        syncQuickExperimentUserInfoResult.A03 = strA0K;
                        syncQuickExperimentUserInfoResult.A00 = ImmutableMap.copyOf((Map) immutableMapBuild);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
                arrayListA0t.add(syncQuickExperimentUserInfoResult);
            }
            SyncMultiQuickExperimentUserInfoResult syncMultiQuickExperimentUserInfoResult = new SyncMultiQuickExperimentUserInfoResult();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                AbstractC93734aB.A1a(arrayListA0t2, it);
            }
            syncMultiQuickExperimentUserInfoResult.A00 = arrayListA0t2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return syncMultiQuickExperimentUserInfoResult;
        } catch (C79183m8 e) {
            if (!this.A01) {
                C48c c48cEdit2 = this.A04.edit();
                c48cEdit2.CkF(A05, "");
                c48cEdit2.commit();
            }
            throw e;
        }
    }
}
