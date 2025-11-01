package p000X;

import android.os.Bundle;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Td0, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58807Td0 implements U9O {
    public final /* synthetic */ int A00;
    public final /* synthetic */ TVm A01;
    public final /* synthetic */ C58409TDo A02;
    public final /* synthetic */ List A03;

    public C58807Td0(TVm tVm, C58409TDo c58409TDo, List list, int i) {
        this.A01 = tVm;
        this.A03 = list;
        this.A02 = c58409TDo;
        this.A00 = i;
    }

    @Override // p000X.U9O
    public /* bridge */ /* synthetic */ void CYH(Bundle bundle, Object obj) throws NumberFormatException {
        C58355TBh c58355TBh = (C58355TBh) obj;
        TVm tVm = this.A01;
        List listUnmodifiableList = Collections.unmodifiableList(this.A03);
        C58462jc c58462jc = c58355TBh.A00;
        Preconditions.checkNotNull(c58462jc);
        if (c58462jc.A0t(1661853540) != null) {
            tVm.A0K = c58462jc.A0t(1661853540);
            C57218Sj3 c57218Sj3 = tVm.A06;
            HT4 ht4A0J = C18N.A0J(c58355TBh.A01, C58462jc.class, 1333734487, 1921750813);
            TreeJNI treeJNIA0L = ht4A0J == null ? null : ht4A0J.A0L(1985941072, C58462jc.class, 1305285468);
            Preconditions.checkNotNull(treeJNIA0L);
            c57218Sj3.A00 = treeJNIA0L.getIntValue(-268093978);
            c57218Sj3.A01 = treeJNIA0L.getIntValue(-654564965);
            c57218Sj3.A02 = treeJNIA0L.getIntValue(-1148771353);
            c57218Sj3.A03 = treeJNIA0L.getIntValue(248341298);
            c57218Sj3.A04 = treeJNIA0L.getIntValue(-698730173);
            boolean booleanValue = c58462jc.getBooleanValue(-614258180);
            if (!tVm.A0O && !booleanValue) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                ImmutableList immutableListA0c = c58462jc.A0c(-1251596361, C58462jc.class, -18982915);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                C4GG it = immutableListA0c.iterator();
                while (it.hasNext()) {
                    HT4 ht4 = (HT4) it.next();
                    arrayListA0t2.add(new C58356TBi(ht4.A0t(3195150), ht4.A0t(993548233)));
                }
                Iterator it2 = arrayListA0t2.iterator();
                while (it2.hasNext()) {
                    C58356TBi c58356TBi = (C58356TBi) it2.next();
                    String str = c58356TBi.A01;
                    String str2 = c58356TBi.A00;
                    if (str != null && !str.isEmpty() && !hashSetA0x.contains(str)) {
                        hashSetA0x.add(str);
                        long j = Long.parseLong(str);
                        SgB sgB = new SgB();
                        sgB.A00 = j;
                        sgB.A02 = str2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        sgB.A01 = C0RG.A00;
                        arrayListA0t.add(sgB);
                    }
                }
                C57235SjM c57235SjM = tVm.A0F;
                c57235SjM.A00.AFS();
                c57235SjM.A00(arrayListA0t);
            }
            Bundle bundleA0G = C18N.A0G();
            if (bundle != null) {
                bundleA0G.putParcelable("matched_contact", bundle.getParcelable("matched_contact"));
            }
            bundleA0G.putBoolean("in_sync", booleanValue);
            bundleA0G.putBoolean("full_upload", tVm.A0O);
            Sl5 sl5 = tVm.A0D;
            bundleA0G.putString("root_hash", sl5.A01());
            bundleA0G.putInt(AbstractC44809L6o.A00(MapboxConstants.ANIMATION_DURATION_SHORT), tVm.A00);
            bundleA0G.putLong("last_upload_success_time", sl5.A00());
            AbstractC56226RyZ.A18(bundleA0G, tVm);
            bundleA0G.putInt("num_of_retries", tVm.A01);
            bundleA0G.putString("ccu_session_id", tVm.A0K);
            C57233SjK c57233SjK = tVm.A07;
            bundleA0G.putString("family_device_id", c57233SjK.A00() == null ? c57233SjK.A00() : null);
            Iterator it3 = tVm.A0A.A01.iterator();
            while (it3.hasNext()) {
                ((UB2) it3.next()).Byi(bundleA0G);
            }
            tVm.A0F.A00(listUnmodifiableList);
        } else {
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putString("failure_reason", "create_session_fail");
            bundleA0G2.putInt("num_of_retries", tVm.A01);
            bundleA0G2.putString("failure_message", "create session result is null");
            TGX tgx = tVm.A0A;
            TVm.A01(bundleA0G2, tVm);
            Iterator it4 = tgx.A01.iterator();
            while (it4.hasNext()) {
                ((UB2) it4.next()).Byh(bundleA0G2);
            }
            tVm.A0C.A02(false, "create_session_invalid_response");
        }
        TVm.A04(tVm);
    }

    @Override // p000X.U9O
    public void onFailure(Throwable th) {
        Bundle bundleA0G = C18N.A0G();
        AbstractC56225RyY.A1A(bundleA0G, "failure_reason", "create_session_fail", th);
        TVm tVm = this.A01;
        bundleA0G.putBoolean("full_upload", tVm.A0O);
        bundleA0G.putInt("num_of_retries", tVm.A01);
        C57233SjK c57233SjK = tVm.A07;
        bundleA0G.putString("family_device_id", c57233SjK.A00() != null ? c57233SjK.A00() : null);
        TGX tgx = tVm.A0A;
        TVm.A01(bundleA0G, tVm);
        Iterator it = tgx.A01.iterator();
        while (it.hasNext()) {
            ((UB2) it.next()).Byh(bundleA0G);
        }
        int i = tVm.A01 - 1;
        tVm.A01 = i;
        if (i >= 0) {
            TVm.A05(tVm, this.A02, this.A03, this.A00);
        } else {
            tVm.A0C.A01("failure_reason", AbstractC10760Rg.A1C("Session create failed with ", th));
            TVm.A04(tVm);
        }
    }
}
