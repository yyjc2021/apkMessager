package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.TMd */
/* loaded from: classes11.dex */
public final class C58533TMd {
    public C0M4 A00;
    public InterfaceC76673fl A01;
    public Map A02;
    public volatile boolean A03;

    @NeverInline
    public static final C58533TMd A00(C45U c45u) {
        C58533TMd c58533TMd = new C58533TMd();
        c58533TMd.A00 = new C271918d((InterfaceC76673fl) null, 66026);
        c58533TMd.A02 = new C06A(0);
        c58533TMd.A03 = false;
        c58533TMd.A01 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58533TMd;
    }

    public static String A01(TNC tnc, String str, String str2, boolean z) {
        String str3;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        boolean z2 = true;
        switch (tnc.A01.intValue()) {
            case 1:
                str3 = "SUCCESSFULLY_FETCHED";
                break;
            case 2:
                str3 = "INITIAL_FETCH_FAILED";
                break;
            case 3:
                str3 = "DESTROYED";
                break;
            default:
                str3 = "NEVER_FETCHED";
                break;
        }
        sbA0k.append(String.format("Location not found: %s in session %s status=%s chunks=[", str, str2, str3));
        SZG szg = tnc.A00;
        C4GG it = (szg == null ? ImmutableList.m410of() : ((SAj) szg).A04).iterator();
        while (it.hasNext()) {
            SgC sgC = (SgC) it.next();
            if (z2) {
                z2 = false;
            } else {
                AnonymousClass001.A1G(sbA0k);
            }
            sbA0k.append((z ? sgC.A01 : sgC.A02).A01);
        }
        return AnonymousClass001.A0g(sbA0k, ']');
    }

    @Deprecated
    public synchronized C57180Si2 A02(TN2 tn2, Integer num) {
        Iterator itA0v = C18O.A0v(this.A02);
        while (itA0v.hasNext()) {
            C57180Si2 c57180Si2 = (C57180Si2) itA0v.next();
            if (c57180Si2.A01 == tn2 && c57180Si2.A02 == num) {
                return c57180Si2;
            }
        }
        return null;
    }

    @Deprecated
    public synchronized void A03() {
        Map map = this.A02;
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            entryA13.getKey();
            C475727j c475727j = (C475727j) entryA13.getValue();
            if (c475727j != null) {
                c475727j.A00(true);
            }
        }
        map.clear();
    }
}
