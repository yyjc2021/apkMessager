package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class NjR implements C48Y {

    /* renamed from: $t */
    public final int f2875$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public NjR(FbUserSession fbUserSession, NNI nni, SettableFuture settableFuture, Collection collection, C0CN c0cn, int i) {
        this.f2875$t = i;
        this.A00 = collection;
        this.A01 = c0cn;
        this.A04 = nni;
        this.A03 = settableFuture;
        this.A02 = fbUserSession;
    }

    public static NNI A00(NjR njR, String str) {
        NNI nni = (NNI) njR.A04;
        NNI.A00(nni).A06(str, "fetch_failed");
        ((AbstractC62992t9) njR.A03).setException(new Throwable("unknown_block_store_error"));
        return nni;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0122 A[PHI: r2
      0x0122: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v9 java.lang.String), (r2v10 java.lang.String) binds: [B:29:0x010f, B:26:0x00ff, B:14:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0272 A[PHI: r2
      0x0272: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String), (r2v4 java.lang.String) binds: [B:59:0x025d, B:56:0x024d, B:44:0x01ba] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C48Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        String str;
        NNI nniA00;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        int i;
        String str2;
        String str3;
        NNI nniA002;
        AbstractC11950Wl abstractC11950Wl = (AbstractC11950Wl) obj;
        boolean z = abstractC11950Wl instanceof C0V9;
        switch (this.f2875$t) {
            case 0:
                str = "cloud_previously_authenticated_nonce";
                if (z) {
                    String strA0v = AbstractC44810L6p.A0v(((C0V9) abstractC11950Wl).A00);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    if (strA0v.length() != 0) {
                        arrayListA0t = AbstractC12100Xa.A0g(C18O.A0w(strA0v, "||", 0));
                    }
                    Iterator it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                        List listA0N = AbstractC18130li.A0N(AnonymousClass001.A0h(it), new String[]{"|"}, 3);
                        Object obj2 = listA0N.get(0);
                        Object obj3 = listA0N.get(1);
                        ((Collection) this.A00).add(AbstractC165637oT.A10("metadata", AbstractC93754aD.A0y("source_device_id", listA0N.get(2), C18N.A17("previously_authenticated_nonce", obj3)), C18N.A17("uid", obj2), C18N.A17("credential_type", "cloud_previously_authenticated_nonce"), C18N.A17("token", "")));
                        ((C0CN) this.A01).element++;
                    }
                    if (((C0CN) this.A01).element == 0) {
                        nniA00 = (NNI) this.A04;
                        NNI.A00(nniA00).A05(str);
                    } else {
                        nniA00 = (NNI) this.A04;
                        NNI.A00(nniA00).A04(str);
                    }
                    ECF.A1Z(this.A03, abstractC11950Wl);
                    quickPerformanceLoggerA0C = C273418w.A0C(nniA00.A0A);
                    i = 896612552;
                    str2 = "fetch_previously_authenticated_cloud_accounts_end";
                    break;
                } else {
                    if (!(abstractC11950Wl instanceof C11700Vi)) {
                        nniA00 = A00(this, "cloud_previously_authenticated_nonce");
                        quickPerformanceLoggerA0C = C273418w.A0C(nniA00.A0A);
                        i = 896612552;
                        str2 = "fetch_previously_authenticated_cloud_accounts_end";
                    }
                    nniA00 = (NNI) this.A04;
                    NNI.A00(nniA00).A04(str);
                    ECF.A1Z(this.A03, abstractC11950Wl);
                    quickPerformanceLoggerA0C = C273418w.A0C(nniA00.A0A);
                    i = 896612552;
                    str2 = "fetch_previously_authenticated_cloud_accounts_end";
                }
            case 1:
                str = "cloud_previously_authenticated_nonce";
                if (z) {
                    String strA0v2 = AbstractC44810L6p.A0v(((C0V9) abstractC11950Wl).A00);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    if (strA0v2.length() != 0) {
                        arrayListA0t2 = AbstractC12100Xa.A0g(C18O.A0w(strA0v2, "||", 0));
                    }
                    Iterator it2 = arrayListA0t2.iterator();
                    while (it2.hasNext()) {
                        List listA0N2 = AbstractC18130li.A0N(AnonymousClass001.A0h(it2), new String[]{"|"}, 3);
                        Object obj4 = listA0N2.get(0);
                        Object obj5 = listA0N2.get(1);
                        ((Collection) this.A00).add(AbstractC165637oT.A10("metadata", AbstractC93754aD.A0y("source_device_id", listA0N2.get(2), C18N.A17("previously_authenticated_nonce", obj5)), C18N.A17("uid", obj4), C18N.A17("credential_type", "cloud_previously_authenticated_nonce"), C18N.A17("token", "")));
                        ((C0CN) this.A01).element++;
                    }
                    if (((C0CN) this.A01).element == 0) {
                    }
                    ECF.A1Z(this.A03, abstractC11950Wl);
                    quickPerformanceLoggerA0C = C273418w.A0C(nniA00.A0A);
                    i = 896612552;
                    str2 = "fetch_previously_authenticated_cloud_accounts_end";
                    break;
                } else {
                    if (!(abstractC11950Wl instanceof C11700Vi)) {
                        nniA00 = A00(this, "cloud_previously_authenticated_nonce");
                        quickPerformanceLoggerA0C = C273418w.A0C(nniA00.A0A);
                        i = 896612552;
                        str2 = "fetch_previously_authenticated_cloud_accounts_end";
                    }
                    nniA00 = (NNI) this.A04;
                    NNI.A00(nniA00).A04(str);
                    ECF.A1Z(this.A03, abstractC11950Wl);
                    quickPerformanceLoggerA0C = C273418w.A0C(nniA00.A0A);
                    i = 896612552;
                    str2 = "fetch_previously_authenticated_cloud_accounts_end";
                }
                break;
            case 2:
                str3 = "facebook_cloud_nonce";
                if (z) {
                    String strA0v3 = AbstractC44810L6p.A0v(((C0V9) abstractC11950Wl).A00);
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    if (strA0v3.length() != 0) {
                        arrayListA0t3 = AbstractC12100Xa.A0g(C18O.A0w(strA0v3, "||", 0));
                    }
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    Iterator it3 = arrayListA0t3.iterator();
                    while (it3.hasNext()) {
                        List listA0N3 = AbstractC18130li.A0N(AnonymousClass001.A0h(it3), new String[]{"|"}, 2);
                        Object obj6 = listA0N3.get(0);
                        ((Collection) this.A00).add(AbstractC165637oT.A0z("token", listA0N3.get(1), C18N.A17("uid", obj6), C18N.A17("credential_type", "facebook_cloud_nonce")));
                        arrayListA0t4.add(obj6);
                        ((C0CN) this.A01).element++;
                    }
                    if (((C0CN) this.A01).element == 0) {
                        nniA002 = (NNI) this.A04;
                        NNI.A00(nniA002).A05(str3);
                    } else {
                        nniA002 = (NNI) this.A04;
                        NNI.A00(nniA002).A04(str3);
                    }
                    ECF.A1Z(this.A03, abstractC11950Wl);
                    quickPerformanceLoggerA0C = C273418w.A0C(nniA002.A0A);
                    i = 896612552;
                    str2 = "fetch_block_store_nonce_end";
                    break;
                } else {
                    if (!(abstractC11950Wl instanceof C11700Vi)) {
                        nniA002 = A00(this, "facebook_cloud_nonce");
                        quickPerformanceLoggerA0C = C273418w.A0C(nniA002.A0A);
                        i = 896612552;
                        str2 = "fetch_block_store_nonce_end";
                    }
                    nniA002 = (NNI) this.A04;
                    NNI.A00(nniA002).A04(str3);
                    ECF.A1Z(this.A03, abstractC11950Wl);
                    quickPerformanceLoggerA0C = C273418w.A0C(nniA002.A0A);
                    i = 896612552;
                    str2 = "fetch_block_store_nonce_end";
                }
            default:
                str3 = "facebook_cloud_nonce";
                if (z) {
                    String strA0v4 = AbstractC44810L6p.A0v(((C0V9) abstractC11950Wl).A00);
                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                    if (strA0v4.length() != 0) {
                        arrayListA0t5 = AbstractC12100Xa.A0g(C18O.A0w(strA0v4, "||", 0));
                    }
                    ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                    Iterator it4 = arrayListA0t5.iterator();
                    while (it4.hasNext()) {
                        List listA0N4 = AbstractC18130li.A0N(AnonymousClass001.A0h(it4), new String[]{"|"}, 2);
                        Object obj7 = listA0N4.get(0);
                        ((Collection) this.A00).add(AbstractC165637oT.A0z("token", listA0N4.get(1), C18N.A17("uid", obj7), C18N.A17("credential_type", "facebook_cloud_nonce")));
                        arrayListA0t6.add(obj7);
                        ((C0CN) this.A01).element++;
                    }
                    if (((C0CN) this.A01).element == 0) {
                    }
                    ECF.A1Z(this.A03, abstractC11950Wl);
                    quickPerformanceLoggerA0C = C273418w.A0C(nniA002.A0A);
                    i = 896612552;
                    str2 = "fetch_block_store_nonce_end";
                    break;
                } else {
                    if (!(abstractC11950Wl instanceof C11700Vi)) {
                        nniA002 = A00(this, "facebook_cloud_nonce");
                        quickPerformanceLoggerA0C = C273418w.A0C(nniA002.A0A);
                        i = 896612552;
                        str2 = "fetch_block_store_nonce_end";
                    }
                    nniA002 = (NNI) this.A04;
                    NNI.A00(nniA002).A04(str3);
                    ECF.A1Z(this.A03, abstractC11950Wl);
                    quickPerformanceLoggerA0C = C273418w.A0C(nniA002.A0A);
                    i = 896612552;
                    str2 = "fetch_block_store_nonce_end";
                }
                break;
        }
        quickPerformanceLoggerA0C.markerPoint(i, str2);
    }
}
