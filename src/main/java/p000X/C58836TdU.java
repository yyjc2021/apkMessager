package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channellist.categoryitemsupplier.CategoryItemSupplierImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.TdU */
/* loaded from: classes11.dex */
public final class C58836TdU implements InterfaceC89644Gd {
    public CategoryItemSupplierImplementation A01;
    public Object A02;
    public String[] A03;
    public final Context A04;
    public final FbUserSession A05;
    public final AbstractC90674Kz A07;
    public final C35611gH A08;
    public final C35641gK A09;
    public final C4H2 A06 = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0A = C1YE.A01;

    @NeverInline
    public C58836TdU(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C35611gH c35611gH, C35641gK c35641gK) {
        this.A04 = context;
        this.A05 = fbUserSession;
        this.A07 = abstractC90674Kz;
        this.A08 = c35611gH;
        this.A09 = c35641gK;
    }

    private boolean A00() {
        Object obj;
        String str;
        if (this.A02 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("messaging.communitymessaging.channellist.categoryitemsupplier.CategoryItemSupplierImplementation");
            try {
                try {
                    if (C18Q.A0e(this.A06, c1ye, atomicIntegerA15)) {
                        C35641gK c35641gK = this.A09;
                        FbUserSession fbUserSession = this.A05;
                        C35611gH c35611gH = this.A08;
                        Context context = this.A04;
                        C18Q.A0J(1, c35641gK, fbUserSession, c35611gH, context);
                        CategoryItemSupplierImplementation categoryItemSupplierImplementation = new CategoryItemSupplierImplementation();
                        categoryItemSupplierImplementation.A07 = c35641gK;
                        categoryItemSupplierImplementation.A03 = fbUserSession;
                        categoryItemSupplierImplementation.A06 = c35611gH;
                        categoryItemSupplierImplementation.A00 = context;
                        categoryItemSupplierImplementation.A0B = C18N.A0c();
                        categoryItemSupplierImplementation.A09 = EnumC37081iu.A05;
                        ThreadKey threadKey = c35641gK.A02;
                        categoryItemSupplierImplementation.A08 = threadKey;
                        C273418w c273418wA00 = C273518x.A00(82456);
                        categoryItemSupplierImplementation.A05 = c273418wA00;
                        categoryItemSupplierImplementation.A04 = C273318u.A00(82774);
                        categoryItemSupplierImplementation.A02 = new C56255Rz7(categoryItemSupplierImplementation, 8);
                        if (threadKey != null && (str = c35641gK.A05) != null) {
                            C273418w.A0G(c273418wA00);
                            categoryItemSupplierImplementation.A01 = C34240GEj.A00(fbUserSession, null, threadKey, str, false, true);
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = categoryItemSupplierImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A02 = obj;
                } catch (Exception e) {
                    this.A02 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A02 != C1Y5.A03;
    }

    @Override // p000X.InterfaceC89644Gd
    public ImmutableList Asn(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
        try {
            if (!str.equals("COMMUNITY_CATEGORY_MANAGEMENT") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.communitymessaging.channellist.categoryitemsupplier.CategoryItemSupplierImplementation", "getInboxItems");
            try {
                try {
                    CategoryItemSupplierImplementation categoryItemSupplierImplementation = this.A01;
                    return ((C22806As0) C273418w.A0D(categoryItemSupplierImplementation.A04)).A00(categoryItemSupplierImplementation.A00, categoryItemSupplierImplementation.A03, categoryItemSupplierImplementation.A09, AbstractC07670Bu.A00(categoryItemSupplierImplementation.A0B), categoryItemSupplierImplementation.A07.A04);
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.InterfaceC89644Gd
    public String[] B1f() {
        String[] strArr = this.A03;
        if (strArr == null) {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            strArr = new String[i2];
            if (A00()) {
                strArr[0] = "COMMUNITY_CATEGORY_MANAGEMENT";
            }
            this.A03 = strArr;
        }
        return strArr;
    }

    @Override // p000X.InterfaceC89644Gd
    public void BCN(C478428q c478428q) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.channellist.categoryitemsupplier.CategoryItemSupplierImplementation", "getSecondaryData");
                try {
                    try {
                        CategoryItemSupplierImplementation categoryItemSupplierImplementation = this.A01;
                        C24750yX.A0G(c478428q, 0);
                        String str = categoryItemSupplierImplementation.A0A;
                        if (str != null) {
                            c478428q.A03(new ENH(null, null, str, -1, false));
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89644Gd
    public void Bdk() {
        C18N.A19();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC89644Gd
    public void Bdl() {
        C18N.A19();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC89644Gd
    public void Bdm(String str) {
        C18N.A19();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC89644Gd
    public void CXX() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.channellist.categoryitemsupplier.CategoryItemSupplierImplementation", "onSubscribe");
                try {
                    try {
                        CategoryItemSupplierImplementation categoryItemSupplierImplementation = this.A01;
                        LiveData liveData = categoryItemSupplierImplementation.A01;
                        if (liveData != null) {
                            liveData.observeForever(categoryItemSupplierImplementation.A02);
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89644Gd
    public void CcC() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.channellist.categoryitemsupplier.CategoryItemSupplierImplementation", "onUnsubscribe");
                try {
                    try {
                        CategoryItemSupplierImplementation categoryItemSupplierImplementation = this.A01;
                        LiveData liveData = categoryItemSupplierImplementation.A01;
                        if (liveData != null) {
                            liveData.removeObserver(categoryItemSupplierImplementation.A02);
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89644Gd
    public void Clw() {
        C18N.A19();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "refreshOnUserRequest");
        c1ye.A00();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.InterfaceC89644Gd
    public boolean[] DB7(C35641gK c35641gK, C35641gK c35641gK2) {
        C18N.A19();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "skipRecreation");
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            return new boolean[i2];
        } finally {
            c1ye.A00();
        }
    }
}
