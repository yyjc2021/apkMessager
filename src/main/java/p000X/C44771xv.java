package p000X;

import android.content.Context;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.1xv */
/* loaded from: classes2.dex */
public final class C44771xv implements C4A8 {
    public boolean A00;
    public final AnonymousClass033 A01;
    public final FbUserSession A02;
    public final C44751xt A03;
    public final Set A04;
    public final Set A05;
    public final C0K4 A06;
    public final C0K4 A07;

    public C44771xv(Context context, FbUserSession fbUserSession, C44751xt c44751xt, EnumC35341fo enumC35341fo) {
        C24750yX.A0G(enumC35341fo, 2);
        C24750yX.A0G(fbUserSession, 4);
        this.A03 = c44751xt;
        this.A02 = fbUserSession;
        this.A01 = new AnonymousClass033(10);
        this.A04 = C273318u.A08(context, MinidumpReader.MODULE_FULL_SIZE);
        Set setA06 = C1C7.A06(context, null, fbUserSession, 95);
        C24750yX.A0C(setA06);
        this.A05 = setA06;
        this.A07 = AnonymousClass016.A01(new C2r6(this, 46));
        this.A06 = AnonymousClass016.A01(new C61922rM(0, context, enumC35341fo, this));
    }

    @Override // p000X.C4A8
    public void Bhh(List list) {
        ReqContext reqContextA04 = C03H.A04("InboxCustomizedImpressionTracker", 0);
        try {
            C23U c23u = (C23U) this.A06.getValue();
            if (c23u != null) {
                c23u.A00.A00.Bhi(AbstractC12100Xa.A0m(list));
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }

    @Override // p000X.C4A8
    public void Bm2(C51802Rf c51802Rf) {
        ReqContext reqContextA04 = C03H.A04("InboxCustomizedImpressionTracker", 0);
        try {
            C23U c23u = (C23U) this.A06.getValue();
            if (c23u != null) {
                c23u.A00.A00.Bm3();
            }
            for (C4GD c4gd : (Set) this.A07.getValue()) {
                C29L c29lAsm = c4gd.Asm();
                InboxTrackableItem inboxTrackableItem = (InboxTrackableItem) c51802Rf.A05;
                if (c29lAsm == (inboxTrackableItem != null ? inboxTrackableItem.A06 : null)) {
                    c4gd.Bm1(this.A02, c51802Rf);
                }
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }

    @Override // p000X.C4A8
    public void Bm4(C51802Rf c51802Rf) {
        ReqContext reqContextA04 = C03H.A04("InboxCustomizedImpressionTracker", 0);
        try {
            C23U c23u = (C23U) this.A06.getValue();
            if (c23u != null) {
                c23u.A00.A00.Bm5();
            }
            for (C4GD c4gd : (Set) this.A07.getValue()) {
                C29L c29lAsm = c4gd.Asm();
                InboxTrackableItem inboxTrackableItem = (InboxTrackableItem) c51802Rf.A05;
                if (c29lAsm == (inboxTrackableItem != null ? inboxTrackableItem.A06 : null)) {
                    c4gd.Bm4(c51802Rf);
                }
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }

    @Override // p000X.C4A8
    public void D0Q(boolean z) {
        ReqContext reqContextA04 = C03H.A04("InboxCustomizedImpressionTracker", 0);
        try {
            C23U c23u = (C23U) this.A06.getValue();
            if (c23u != null) {
                c23u.A00.A00.D0R();
            }
            Iterator it = ((Set) this.A07.getValue()).iterator();
            while (it.hasNext()) {
                ((C4GD) it.next()).D0Q(z);
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }

    @Override // p000X.C4A8
    public void DII(AnonymousClass033 anonymousClass033, boolean z) {
        int i;
        InboxTrackableItem inboxTrackableItem;
        Long lValueOf;
        InboxTrackableItem inboxTrackableItem2;
        C24750yX.A0G(anonymousClass033, 0);
        ReqContext reqContextA04 = C03H.A04("InboxCustomizedImpressionTracker", 0);
        try {
            if (z != this.A00) {
                this.A00 = z;
                C23U c23u = (C23U) this.A06.getValue();
                if (c23u != null) {
                    c23u.A00.A00.DIJ();
                }
                int iA01 = anonymousClass033.A01();
                for (int i2 = 0; i2 < iA01; i2++) {
                    Object objA05 = anonymousClass033.A05(i2);
                    if (objA05 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C51802Rf c51802Rf = (C51802Rf) objA05;
                    for (C4GD c4gd : (Set) this.A07.getValue()) {
                        C29L c29lAsm = c4gd.Asm();
                        InboxTrackableItem inboxTrackableItem3 = (InboxTrackableItem) c51802Rf.A05;
                        if (c29lAsm == (inboxTrackableItem3 != null ? inboxTrackableItem3.A06 : null)) {
                            c4gd.DIH(c51802Rf, z);
                        }
                    }
                }
                if (this.A00) {
                    int iA012 = anonymousClass033.A01();
                    for (int i3 = 0; i3 < iA012; i3++) {
                        C51802Rf c51802Rf2 = (C51802Rf) anonymousClass033.A05(i3);
                        if (c51802Rf2 != null && (inboxTrackableItem2 = (InboxTrackableItem) c51802Rf2.A05) != null) {
                            this.A01.A0D(inboxTrackableItem2.A04, Long.valueOf(c51802Rf2.A02));
                        }
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    int iA013 = anonymousClass033.A01();
                    for (int i4 = 0; i4 < iA013; i4++) {
                        C51802Rf c51802Rf3 = (C51802Rf) anonymousClass033.A05(i4);
                        if (c51802Rf3 != null && (inboxTrackableItem = (InboxTrackableItem) c51802Rf3.A05) != null && (lValueOf = Long.valueOf(inboxTrackableItem.A04)) != null) {
                            Long l = (Long) this.A01.A06(lValueOf.longValue());
                            long j = c51802Rf3.A02;
                            if (l == null) {
                                if (j > 0) {
                                    arrayList.add(c51802Rf3);
                                }
                            } else if (l.longValue() < j) {
                                arrayList.add(c51802Rf3);
                            }
                        }
                    }
                    this.A01.A08();
                    C44751xt c44751xt = this.A03;
                    C0SN c0sn = new C0SN(0);
                    Iterator it = arrayList.iterator();
                    int iMin = Integer.MAX_VALUE;
                    while (it.hasNext()) {
                        InboxTrackableItem inboxTrackableItem4 = (InboxTrackableItem) ((C51802Rf) it.next()).A05;
                        if (inboxTrackableItem4 != null && (i = inboxTrackableItem4.A01) != -1) {
                            c0sn.add(Integer.valueOf(i));
                            iMin = Math.min(iMin, inboxTrackableItem4.A01);
                        }
                    }
                    C2R7 c2r7 = new C2R7("inbox2_vr");
                    c2r7.A0E("pigeon_reserved_keyword_module", "messenger_inbox_ads");
                    c2r7.A0C(MDo.__redex_internal_original_name, iMin);
                    c2r7.A0C("n", c0sn.size());
                    C120315lk.A00((C35291fi) c44751xt.A03.A00.get()).A03(c2r7);
                }
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }
}
