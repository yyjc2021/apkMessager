package p000X;

import android.content.Intent;
import com.facebook.rti.push.service.FbnsServiceDelegate;
import java.util.HashMap;

/* renamed from: X.15q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C265615q extends AbstractC259413e {
    public FbnsServiceDelegate A00;

    @Override // p000X.AbstractC259413e
    public void A05(Intent intent, C11L c11l, String str, String str2) {
        FbnsServiceDelegate fbnsServiceDelegate = this.A00;
        String str3 = intent.getPackage();
        fbnsServiceDelegate.A03.Bes(AbstractC10760Rg.A0x("Redeliver Notif: notifId = ", str, "; target = ", str3));
        HashMap mapA0w = AnonymousClass001.A0w();
        C11L.A02(c11l, mapA0w);
        mapA0w.put("src", str2);
        FbnsServiceDelegate.A0B(fbnsServiceDelegate, "redeliver", str, str3, null, mapA0w, 0L);
    }

    @Override // p000X.AbstractC259413e
    public void A06(C11E c11e, String str, String str2) {
        FbnsServiceDelegate fbnsServiceDelegate = this.A00;
        String strA0b = str;
        if (str2 != null) {
            strA0b = AbstractC10760Rg.A0b(str, str2, '_');
        }
        C11L c11lA0o = fbnsServiceDelegate.A0o(strA0b, str2);
        if (!c11lA0o.A04()) {
            c11lA0o = A02(str2).A02(str);
        }
        if (c11lA0o.A04()) {
            fbnsServiceDelegate.A0p(c11e, (C257312j) c11lA0o.A03(), str, str2);
        }
    }

    @Override // p000X.AbstractC259413e
    public void A07(String str, String str2) {
        this.A00.A08.A01("ack_failures", new String[]{str, str2}, 1L);
    }

    @Override // p000X.AbstractC259413e
    public boolean A08(C259613g c259613g) {
        Intent intent = c259613g.A02;
        C11E c11eA00 = A00(intent, c259613g.A04, this, c259613g.A0A);
        C0Cy c0Cy = c11eA00.A00;
        if (c0Cy.A00()) {
            A06(c11eA00, c259613g.A09, intent.getPackage());
        } else if (!c0Cy.A01()) {
            String str = intent.getPackage();
            FbnsServiceDelegate fbnsServiceDelegate = this.A00;
            FbnsServiceDelegate fbnsServiceDelegate2 = FbnsServiceDelegate.A0E;
            C16L c16l = fbnsServiceDelegate.A08;
            if (c16l != null) {
                c16l.A01("notifications", new String[]{"intermittent_fail", str}, 1L);
            }
        }
        return c0Cy.A01();
    }

    @Override // p000X.AbstractC259413e
    public boolean A09(String str, String str2) {
        FbnsServiceDelegate fbnsServiceDelegate = this.A00;
        String strA0b = str;
        if (str2 != null) {
            strA0b = AbstractC10760Rg.A0b(str, str2, '_');
        }
        C11L c11lA0o = fbnsServiceDelegate.A0o(strA0b, str2);
        if (!c11lA0o.A04()) {
            c11lA0o = A02(str2).A02(str);
        }
        if (!c11lA0o.A04()) {
            return false;
        }
        C257312j c257312j = (C257312j) c11lA0o.A03();
        C16L c16l = fbnsServiceDelegate.A08;
        String strA02 = AbstractC09830Mx.A02(fbnsServiceDelegate);
        long j = c257312j.A00;
        c16l.A01("fbns_latency", new String[]{"acknowledge", strA02, str2}, j);
        C11L c11l = c257312j.A03;
        if (c11l.A04()) {
            C11N c11nA01 = C11L.A01(Long.valueOf(System.currentTimeMillis() - AnonymousClass001.A07(c11l.A03())));
            fbnsServiceDelegate.A08.A01("fbns_e2e_latency", new String[]{"acknowledge", AbstractC09830Mx.A02(fbnsServiceDelegate), str2}, AnonymousClass001.A07(c11nA01.A03()));
        }
        C265515p c265515p = fbnsServiceDelegate.A03;
        StringBuilder sbA0o = AnonymousClass001.A0o("ACK from ");
        sbA0o.append(str2);
        sbA0o.append(": notifId = ");
        sbA0o.append(str);
        sbA0o.append("; delay = ");
        sbA0o.append(j);
        c265515p.Bes(sbA0o.toString());
        HashMap mapA0w = AnonymousClass001.A0w();
        C11L.A02(c257312j.A01, mapA0w);
        mapA0w.put("src", c257312j.A06);
        FbnsServiceDelegate.A0B(fbnsServiceDelegate, "acknowledge", str, str2, null, mapA0w, j);
        return true;
    }

    public static C11E A00(Intent intent, C11L c11l, C265615q c265615q, String str) {
        String str2 = intent.getPackage();
        if (str2 == null) {
            str2 = "";
        }
        if (!AnonymousClass001.A1W("com.facebook.rti.fbns.intent.RECEIVE", intent) && !AnonymousClass001.A1W("com.facebook.rti.fbns.intent.RECEIVE_RTC", intent) && !AnonymousClass001.A1W("com.facebook.rti.fbns.intent.RECEIVE_VR", intent)) {
            return new C11E(C0Cy.DATA_INVALID, C11L.A01(AbstractC10760Rg.A0Z("Invalid action ", intent.getAction())));
        }
        intent.addFlags(32);
        FbnsServiceDelegate fbnsServiceDelegate = c265615q.A00;
        FbnsServiceDelegate fbnsServiceDelegate2 = FbnsServiceDelegate.A0E;
        C072109v c072109v = c265615q.A05;
        c072109v.A02(intent);
        C11E c11e = new C11E(AbstractC072209w.A01(intent, c072109v, str2), C072009u.A00);
        if (!c11e.A00.A01()) {
            fbnsServiceDelegate.A0q(c11l, str2, "secure broadcast failed", null, "Error: secure-broadcast failed", str);
        }
        return c11e;
    }
}
