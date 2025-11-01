package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.inbox.impressiontracker.model.InboxSourceLoggingData;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* renamed from: X.1xt */
/* loaded from: classes2.dex */
public final class C44751xt implements C4M3 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final InboxSourceLoggingData A04;

    public C44751xt(FbUserSession fbUserSession, InboxSourceLoggingData inboxSourceLoggingData) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = inboxSourceLoggingData;
        this.A03 = C273518x.A00(65723);
        this.A01 = C273318u.A00(98420);
        this.A02 = C273318u.A00(66458);
    }

    private final void A00(InboxTrackableItem inboxTrackableItem, C2L6 c2l6) throws NumberFormatException {
        if (C18960nH.A01.BYv(2)) {
            c2l6.A0r("u", inboxTrackableItem.A0D);
        }
        c2l6.A0r("id", inboxTrackableItem.A0A);
        c2l6.A0n(MDo.__redex_internal_original_name, inboxTrackableItem.A01);
        c2l6.A0n("rp", inboxTrackableItem.A02);
        c2l6.A0n("up", inboxTrackableItem.A03);
        int i = inboxTrackableItem.A00;
        if (i > -1) {
            c2l6.A0n("anrp", i);
        }
        String str = inboxTrackableItem.A0C;
        if (str != null && str.length() != 0) {
            c2l6.A0r("ulg", str);
        }
        String str2 = inboxTrackableItem.A09;
        if (str2 != null && str2.length() != 0) {
            c2l6.A0r("ilg", str2);
        }
        A01(inboxTrackableItem, c2l6);
    }

    public static final void A01(InboxTrackableItem inboxTrackableItem, C2L6 c2l6) throws NumberFormatException {
        for (Map.Entry entry : inboxTrackableItem.A08.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (c2l6.A0d(str)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Item of type ");
                sbA0k.append(inboxTrackableItem.A06);
                sbA0k.append(" provides a logging extra for a duplicate param (");
                sbA0k.append(str);
                throw AnonymousClass001.A0L(C18P.A0o(sbA0k));
            }
            if ((C24750yX.areEqual(str, "an") || C24750yX.areEqual(str, "item_type")) && str2 != null) {
                Integer numValueOf = Integer.valueOf(str2);
                C24750yX.A0C(numValueOf);
                c2l6.A0n(str, numValueOf.intValue());
            } else {
                c2l6.A0r(str, str2);
            }
        }
    }

    public static final void A02(C2L6 c2l6, String str, List list) {
        C77173i9 c77173i9 = new C77173i9(c2l6._nodeFactory);
        c2l6._children.put(str, c77173i9);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            c77173i9._children.add(number == null ? C105504xM.A00 : new C2L9(number.longValue()));
        }
    }

    private final void A03(Object obj) {
        if (C18960nH.A01.BYv(2)) {
            try {
                C38851m6 c38851m6 = new C38851m6();
                C47P c47p = (C47P) C273418w.A0D(this.A01);
                new C82973t2(c38851m6, c47p, c47p._serializationConfig).A03(obj);
            } catch (AbstractC79203mA e) {
                AbstractC19000nL.A04("InboxViewLogger", "Failed to serialize object for verbose logging", e);
            }
        }
    }

    public final void A04(InboxTrackableItem inboxTrackableItem, String str, Map map) throws NumberFormatException {
        C24750yX.A0G(inboxTrackableItem, 0);
        C2L6 c2l6 = new C2L6(C38941mF.A00);
        A00(inboxTrackableItem, c2l6);
        if (str != null && str.length() != 0) {
            c2l6.A0r("ct", str);
        }
        this.A04.A01(c2l6);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                c2l6.A0r((String) entry.getKey(), (String) entry.getValue());
            }
        }
        A03(c2l6);
        C2R7 c2r7 = new C2R7("inbox2_click");
        c2r7.A0E("pigeon_reserved_keyword_module", "inbox2");
        c2r7.A09(c2l6, "i");
        C120315lk.A00((C35291fi) this.A03.A00.get()).A03(c2r7);
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0164  */
    @Override // p000X.C4M3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bhg(Collection collection) throws NumberFormatException {
        C29L c29l;
        InboxTrackableItem inboxTrackableItem;
        Bundle bundle;
        InboxTrackableItem inboxTrackableItem2;
        ImmutableMap immutableMap;
        String str;
        ImmutableMap immutableMap2;
        C24750yX.A0G(collection, 0);
        collection.size();
        if (collection.isEmpty()) {
            return;
        }
        if (C18960nH.A01.BYv(2)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        C38941mF c38941mF = C38941mF.A00;
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        HashMultimap hashMultimap = new HashMultimap();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            C51802Rf c51802Rf = (C51802Rf) it2.next();
            InboxTrackableItem inboxTrackableItem3 = (InboxTrackableItem) c51802Rf.A05;
            Object obj = null;
            if (inboxTrackableItem3 != null && (immutableMap2 = inboxTrackableItem3.A08) != null) {
                obj = immutableMap2.get("f");
            }
            if (obj == "community" && (inboxTrackableItem2 = (InboxTrackableItem) c51802Rf.A05) != null && (immutableMap = inboxTrackableItem2.A08) != null && (str = (String) immutableMap.get("thread_id")) != null) {
                long j = Long.parseLong(str);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_community_item_event");
                if (c62112rgA0A.isSampled()) {
                    C127065yn c127065yn = new C127065yn();
                    c127065yn.A01(C2KN.A0C, "major_surface");
                    c127065yn.A01(C2KO.A0O, "minor_surface");
                    C127075yo c127075yo = new C127075yo();
                    c127075yo.A06("id", Long.valueOf(j));
                    C127085yp c127085yp = new C127085yp();
                    c127085yp.A02(c127075yo, "community");
                    c62112rgA0A.A0B();
                    C62112rg.A01(c127065yn, c127085yp, c62112rgA0A);
                    c62112rgA0A.Beo();
                }
            }
            InboxTrackableItem inboxTrackableItem4 = (InboxTrackableItem) c51802Rf.A05;
            if (inboxTrackableItem4 == null) {
                c29l = null;
            } else if (!inboxTrackableItem4.A0E) {
                c29l = inboxTrackableItem4.A06;
            } else {
                C2L6 c2l6 = new C2L6(c38941mF);
                inboxTrackableItem = (InboxTrackableItem) c51802Rf.A05;
                if (inboxTrackableItem != null) {
                    A00(inboxTrackableItem, c2l6);
                }
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%.3f", Float.valueOf(c51802Rf.A02 / 1000.0f));
                C24750yX.A0C(strLocaleSafe);
                c2l6.A0r("t", strLocaleSafe);
                c2l6.A0n("h", c51802Rf.A00);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314141761216633L)) {
                    A02(c2l6, "its", c51802Rf.A06);
                    A02(c2l6, "vts", c51802Rf.A07);
                }
                this.A04.A01(c2l6);
                c77173i9.A0h(c2l6);
            }
            if (c29l == C29L.A1N) {
                EnumC35341fo enumC35341fo = EnumC35341fo.A0A;
                if (inboxTrackableItem4 != null && (bundle = inboxTrackableItem4.A05) != null && enumC35341fo == bundle.getSerializable("surface_type")) {
                    C122975qf c122975qf = (C122975qf) C273418w.A0D(this.A02);
                    if (C18N.A1X(C273418w.A09(c122975qf.A00), 36313252703050626L)) {
                        if (((Random) C273418w.A0D(c122975qf.A01)).nextDouble() * C18N.A0B(C1CO.A08(), 36594727679822260L) >= 1.0d) {
                            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314141761216633L)) {
                                InboxTrackableItem inboxTrackableItem5 = (InboxTrackableItem) c51802Rf.A05;
                                hashMultimap.Cjv(inboxTrackableItem5 != null ? inboxTrackableItem5.A0D : null, c51802Rf);
                            }
                        }
                    }
                }
                C2L6 c2l62 = new C2L6(c38941mF);
                inboxTrackableItem = (InboxTrackableItem) c51802Rf.A05;
                if (inboxTrackableItem != null) {
                }
                String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("%.3f", Float.valueOf(c51802Rf.A02 / 1000.0f));
                C24750yX.A0C(strLocaleSafe2);
                c2l62.A0r("t", strLocaleSafe2);
                c2l62.A0n("h", c51802Rf.A00);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314141761216633L)) {
                }
                this.A04.A01(c2l62);
                c77173i9.A0h(c2l62);
            }
        }
        for (Collection<C51802Rf> collection2 : hashMultimap.AA8().values()) {
            if (collection2 == null) {
                C24750yX.A08();
            } else {
                boolean z = !collection2.isEmpty();
                if (z) {
                    int iMin = Integer.MAX_VALUE;
                    long j2 = 0;
                    InboxTrackableItem inboxTrackableItem6 = null;
                    for (C51802Rf c51802Rf2 : collection2) {
                        inboxTrackableItem6 = (InboxTrackableItem) c51802Rf2.A05;
                        iMin = Math.min(iMin, inboxTrackableItem6 != null ? inboxTrackableItem6.A01 : iMin);
                        j2 += c51802Rf2.A02;
                    }
                    long size = j2 / collection2.size();
                    if (inboxTrackableItem6 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C2L6 c2l63 = new C2L6(c38941mF);
                    if (C18960nH.A01.BYv(2)) {
                        c2l63.A0r("u", inboxTrackableItem6.A0D);
                    }
                    c2l63.A0r("id", inboxTrackableItem6.A0B);
                    c2l63.A0n(MDo.__redex_internal_original_name, iMin);
                    c2l63.A0n("up", inboxTrackableItem6.A03);
                    String str2 = inboxTrackableItem6.A0C;
                    if (str2 != null && str2.length() != 0) {
                        c2l63.A0r("ulg", str2);
                    }
                    String strLocaleSafe3 = StringFormatUtil.formatStrLocaleSafe("%.3f", Float.valueOf(size / 1000.0f));
                    C24750yX.A0C(strLocaleSafe3);
                    c2l63.A0r("t", strLocaleSafe3);
                    c2l63.A0n("n", collection2.size());
                    this.A04.A01(c2l63);
                    A01(inboxTrackableItem6, c2l63);
                    c77173i9.A0h(c2l63);
                } else {
                    Preconditions.checkArgument(z);
                }
            }
            throw C0RU.createAndThrow();
        }
        A03(c77173i9);
        C2R7 c2r7 = new C2R7("inbox2_vpv");
        c2r7.A0E("pigeon_reserved_keyword_module", "inbox2");
        c2r7.A09(c77173i9, "is");
        C120315lk.A00((C35291fi) this.A03.A00.get()).A03(c2r7);
    }
}
