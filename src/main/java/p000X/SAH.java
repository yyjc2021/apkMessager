package p000X;

import android.net.Uri;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes11.dex */
public final class SAH extends C45I {

    /* renamed from: $t */
    public final int f3316$t;
    public final Object A00;
    public final Object A01;

    public SAH(Object obj, Object obj2, int i) {
        this.f3316$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00d9 A[PHI: r1 r4 r5
      0x00d9: PHI (r1v26 X.HT4) = (r1v16 X.HT4), (r1v28 X.HT4) binds: [B:53:0x00d7, B:42:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00d9: PHI (r4v4 X.UAF) = (r4v3 X.UAF), (r4v7 X.UAF) binds: [B:53:0x00d7, B:42:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00d9: PHI (r5v4 java.lang.String) = (r5v2 java.lang.String), (r5v7 java.lang.String) binds: [B:53:0x00d7, B:42:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        String strA0k;
        String strA0m;
        ImmutableList immutableListA0a;
        String strA0t;
        ImmutableList immutableListA0a2;
        String strA0t2;
        UAF uaf;
        String strA0t3;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        String strA0t4;
        String strA0t5;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        String strA0t6;
        String strA0t7;
        HT4 ht4 = (HT4) obj;
        switch (this.f3316$t) {
            case 0:
                TSA tsa = ((TAw) this.A00).A00;
                if (tsa.A08 != null) {
                    if (ht4 != null) {
                        tsa.A0B = ht4.A0k();
                        List list = tsa.A0D;
                        list.clear();
                        HT4 ht4A0J6 = C18N.A0J(ht4, C58462jc.class, -1249474914, -156769861);
                        if (ht4A0J6 != null) {
                            C4GG c4ggA0e = C18N.A0e(ht4A0J6.A0a(-389748053, C58462jc.class));
                            while (c4ggA0e.hasNext()) {
                                HT4 ht42 = (HT4) c4ggA0e.next();
                                C24750yX.A0F(ht42);
                                C24750yX.A0G(ht42, 0);
                                HT4 ht4A0J7 = C18N.A0J(ht42, C58462jc.class, 1854819208, 802898961);
                                if (ht4A0J7 != null && (strA0k = ht4A0J7.A0k()) != null && strA0k.length() > 0 && (strA0m = ht42.A0m()) != null) {
                                    ImmutableList.m410of();
                                    ImmutableList.m410of();
                                    HT4 ht4A0J8 = C18N.A0J(ht42, C58462jc.class, 987100247, -860530864);
                                    String strA0m2 = ht4A0J8 != null ? ht4A0J8.A0m() : null;
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    HT4 ht4A0J9 = C18N.A0J(ht42, C58462jc.class, 280750150, 868557263);
                                    if (ht4A0J9 != null && (immutableListA0a2 = ht4A0J9.A0a(-1371836776, C58462jc.class)) != null && !immutableListA0a2.isEmpty()) {
                                        C4GG c4ggA0e2 = C18N.A0e(immutableListA0a2);
                                        while (c4ggA0e2.hasNext()) {
                                            String strA0m3 = ((HT4) c4ggA0e2.next()).A0m();
                                            if (strA0m3 == null) {
                                                strA0m3 = "";
                                            }
                                            arrayListA0t.add(strA0m3);
                                        }
                                    }
                                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                                    C2N6.A07(immutableListCopyOf, "voterIds");
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    HT4 ht4A0J10 = C18N.A0J(ht42, C58462jc.class, 280750150, 868557263);
                                    if (ht4A0J10 != null && (immutableListA0a = ht4A0J10.A0a(-1371836776, C58462jc.class)) != null && !immutableListA0a.isEmpty()) {
                                        C4GG c4ggA0e3 = C18N.A0e(immutableListA0a);
                                        while (c4ggA0e3.hasNext()) {
                                            HT4 ht43 = (HT4) ((HT4) c4ggA0e3.next()).A0P(C119085j7.class, 537206042);
                                            if (ht43 == null || (strA0t = ht43.A0t(116076)) == null) {
                                                strA0t = "";
                                            }
                                            Uri uriA04 = null;
                                            try {
                                                uriA04 = C0C4.A04(strA0t);
                                            } catch (SecurityException | UnsupportedOperationException unused) {
                                            }
                                            if (uriA04 != null) {
                                                arrayListA0t2.add(uriA04);
                                            }
                                        }
                                    }
                                    ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0t2);
                                    C2N6.A07(immutableListCopyOf2, "voterUri");
                                    boolean booleanValue = ht42.getBooleanValue(-768777496);
                                    list.add(new PollingPublishedOption(immutableListCopyOf, immutableListCopyOf2, strA0m2, strA0m, strA0k, 0, booleanValue, booleanValue));
                                }
                            }
                        }
                        tsa.A0G = true;
                        tsa.A03();
                        break;
                    } else {
                        TSA.A00(tsa);
                        break;
                    }
                }
                break;
            case 1:
                strA0t2 = null;
                if (ht4 == null || ((ht4A0J3 = C18N.A0J(ht4, C58462jc.class, 1459818658, -1769186856)) != null && (((strA0t4 = ht4A0J3.A0t(-1938755376)) != null && strA0t4.length() != 0) || ((strA0t5 = ht4A0J3.A0t(-817778335)) != null && strA0t5.length() != 0)))) {
                    uaf = (UAF) this.A00;
                    if (ht4 == null || (ht4A0J2 = C18N.A0J(ht4, C58462jc.class, 1459818658, -1769186856)) == null) {
                        strA0t3 = null;
                        if (ht4 != null) {
                        }
                        uaf.Bz7(strA0t3, strA0t2);
                        break;
                    } else {
                        strA0t3 = ht4A0J2.A0t(-817778335);
                    }
                    ht4A0J = C18N.A0J(ht4, C58462jc.class, 1459818658, -1769186856);
                    if (ht4A0J != null) {
                        strA0t2 = ht4A0J.A0t(-1938755376);
                    }
                    uaf.Bz7(strA0t3, strA0t2);
                }
                ((UAF) this.A00).CYN();
                break;
            default:
                strA0t2 = null;
                if (ht4 == null || ((ht4A0J5 = C18N.A0J(ht4, C58462jc.class, 825086043, -1135129769)) != null && (((strA0t6 = ht4A0J5.A0t(-1938755376)) != null && strA0t6.length() != 0) || ((strA0t7 = ht4A0J5.A0t(-817778335)) != null && strA0t7.length() != 0)))) {
                    uaf = (UAF) this.A00;
                    if (ht4 == null || (ht4A0J4 = C18N.A0J(ht4, C58462jc.class, 825086043, -1135129769)) == null) {
                        strA0t3 = null;
                        if (ht4 != null) {
                        }
                        uaf.Bz7(strA0t3, strA0t2);
                        break;
                    } else {
                        strA0t3 = ht4A0J4.A0t(-817778335);
                    }
                    ht4A0J = C18N.A0J(ht4, C58462jc.class, 825086043, -1135129769);
                    if (ht4A0J != null) {
                    }
                    uaf.Bz7(strA0t3, strA0t2);
                }
                ((UAF) this.A00).CYN();
                break;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        if (this.f3316$t != 0) {
            C24750yX.A0G(th, 0);
            ((UAF) this.A00).onFailure(th);
            C273418w.A06(((C57160ShN) this.A01).A02).softReport("PollMutatorNoContext", th);
        } else {
            C24750yX.A0G(th, 0);
            C273418w.A06(((C57159ShM) this.A01).A02).softReport("PollLoader", th);
            TSA tsa = ((TAw) this.A00).A00;
            if (tsa.A08 != null) {
                TSA.A00(tsa);
            }
        }
    }
}
