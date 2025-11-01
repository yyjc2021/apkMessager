package p000X;

import android.text.TextUtils;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.graphservice.interfaces.PaginableList;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.NqF */
/* loaded from: classes9.dex */
public final class C49538NqF implements InterfaceC44612KzW {
    public final C0M4 A00 = AbstractC93744aC.A0G();
    public final C0M4 A01 = C271918d.A00(115328);
    public final Map A03 = AnonymousClass001.A0w();
    public final Map A02 = AnonymousClass001.A0w();
    public final AtomicReference A07 = new AtomicReference("");
    public final AtomicBoolean A05 = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A06 = AbstractC36435HSq.A1K(false);
    public final AtomicReference A08 = new AtomicReference(MFM.INITIAL);
    public final String A04 = C18O.A0e();

    public static C40910JXn A00(C49538NqF c49538NqF) {
        return (C40910JXn) c49538NqF.A01.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0035 A[Catch: all -> 0x008b, TryCatch #0 {, blocks: (B:40:0x0001, B:42:0x000d, B:44:0x000f, B:46:0x0013, B:47:0x0016, B:49:0x001c, B:51:0x0024, B:52:0x0030, B:53:0x0033, B:55:0x0035, B:57:0x003d, B:59:0x004a), top: B:73:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C44101wk c44101wk, C49538NqF c49538NqF, C48162Muw c48162Muw, MI5 mi5, String str, String str2) {
        Map map;
        int iIntValue;
        C40910JXn c40910JXnA00;
        Integer num;
        synchronized (c49538NqF) {
            Map map2 = c49538NqF.A03;
            if (((MI5) map2.get(str2)) != mi5.mPrevState) {
                return;
            }
            if (mi5.mEndState) {
                map2.remove(str2);
            } else {
                map2.put(str2, mi5);
            }
            if (!TextUtils.isEmpty(str)) {
                map = c49538NqF.A02;
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)).intValue() + 1;
                } else {
                    map = c49538NqF.A02;
                    iIntValue = map.containsKey(str2) ? ((Integer) map.get(str2)).intValue() : 0;
                }
            }
            C18N.A1N(str2, map, iIntValue);
            c48162Muw.A01 = C38747IXk.A01(c44101wk);
            c48162Muw.A00 = iIntValue;
            switch (mi5.ordinal()) {
                case 1:
                    c40910JXnA00 = A00(c49538NqF);
                    num = C0RG.A00;
                    break;
                case 2:
                case 4:
                case 7:
                default:
                    return;
                case 3:
                case 6:
                    c40910JXnA00 = A00(c49538NqF);
                    num = C0RG.A0C;
                    break;
                case 5:
                    c40910JXnA00 = A00(c49538NqF);
                    num = C0RG.A01;
                    break;
                case 8:
                    c40910JXnA00 = A00(c49538NqF);
                    num = C0RG.A0j;
                    break;
                case 9:
                    c40910JXnA00 = A00(c49538NqF);
                    num = C0RG.A1G;
                    break;
            }
            c48162Muw.A03 = num;
            c40910JXnA00.A00(new NN3(c48162Muw));
        }
    }

    public static void A02(C44101wk c44101wk, C49538NqF c49538NqF, MI5 mi5, String str, String str2) {
        C48162Muw c48162Muw = new C48162Muw();
        c48162Muw.A05 = str2;
        A01(c44101wk, c49538NqF, c48162Muw, mi5, str, str2);
    }

    @Override // p000X.InterfaceC44612KzW
    public boolean ADX() {
        return false;
    }

    @Override // p000X.InterfaceC44612KzW
    public MI5 B4J(EnumC39723Its enumC39723Its) {
        Object obj;
        MI5 mi5;
        if (enumC39723Its == EnumC39723Its.NEXT && (obj = this.A07.get()) != null && !"".equals(obj)) {
            synchronized (this) {
                mi5 = (MI5) this.A03.get(obj);
            }
            if (mi5 != null) {
                return mi5;
            }
        }
        return MI5.A0B;
    }

    @Override // p000X.InterfaceC44612KzW
    public void BfN(C44101wk c44101wk, C49363Nmn c49363Nmn, EnumC39723Its enumC39723Its) {
        if (AbstractC44812L6r.A1Y(this.A05)) {
            String str = c49363Nmn == null ? this.A04 : (String) this.A07.get();
            Number numberA0m = C18N.A0m(str, this.A02);
            A00(this).A00(new NN3(C38747IXk.A01(c44101wk), C0RG.A0N, null, str, (c49363Nmn == null || numberA0m == null) ? -1 : numberA0m.intValue()));
        }
    }

    @Override // p000X.InterfaceC44612KzW
    public void BjP(C44101wk c44101wk, C49363Nmn c49363Nmn, int i, int i2, int i3) {
        String str = (String) this.A07.get();
        AtomicBoolean atomicBoolean = this.A06;
        if (atomicBoolean.get() || "".equals(str) || i2 + 1 != i3) {
            return;
        }
        NN3.A01(C38747IXk.A01(c44101wk), A00(this), C0RG.A0Y, null, str);
        atomicBoolean.set(true);
    }

    @Override // p000X.InterfaceC44612KzW
    public void Bjg(C44101wk c44101wk) {
        C89744Gn c89744GnA01;
        if (C1GT.A00(this.A08, MFM.INITIAL, MFM.ON) && C18N.A1X(C1CO.A08(), 36315962828401130L) && (c89744GnA01 = C38747IXk.A01(c44101wk)) != null) {
            NN3.A01(c89744GnA01, A00(this), C0RG.A00, null, this.A04);
        }
    }

    @Override // p000X.InterfaceC44612KzW
    public void C06(C44101wk c44101wk) {
        ImmutableList immutableListCopyOf;
        C89744Gn c89744GnA01 = C38747IXk.A01(c44101wk);
        if (this.A08.get() == MFM.ON) {
            NN3.A01(c89744GnA01, A00(this), C0RG.A15, "navigation", this.A04);
        }
        synchronized (this) {
            Map map = this.A03;
            immutableListCopyOf = ImmutableList.copyOf((Collection) map.keySet());
            this.A07.set("");
            map.clear();
        }
        C4GG it = immutableListCopyOf.iterator();
        while (it.hasNext()) {
            NN3.A01(c89744GnA01, A00(this), C0RG.A15, "navigation", AnonymousClass001.A0h(it));
        }
    }

    @Override // p000X.InterfaceC44612KzW
    public void C2s(C44101wk c44101wk) {
        String strA0e = (String) this.A07.get();
        if (strA0e == null) {
            strA0e = C18O.A0e();
        }
        NN3.A01(C38747IXk.A01(c44101wk), A00(this), C0RG.A1G, null, strA0e);
    }

    @Override // p000X.InterfaceC44612KzW
    public void C5K(C44101wk c44101wk, C49363Nmn c49363Nmn, int i, int i2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AtomicReference atomicReference = this.A07;
        if (!"".equals(atomicReference.get()) || c49363Nmn == null) {
            return;
        }
        PaginableList paginableList = c49363Nmn.A03;
        if (!paginableList.hasNextPage || paginableList.isLoadingNext) {
            return;
        }
        ReqContext reqContextA04 = C03H.A04("DispatchEventPaginationController", ReqContextTypeResolver.resolveName(AnonymousClass000.A00(74)));
        try {
            String str = c49363Nmn.A03.nextPageUUID;
            if (str == null) {
                str = "";
            }
            String strA0e = C18O.A0e();
            atomicReference.set(strA0e);
            A02(c44101wk, this, MI5.A0A, str, strA0e);
            if (!c49363Nmn.A00(new C49537NqE(c44101wk, this, strA0e, 0), strA0e, i, i2)) {
                A02(c44101wk, this, MI5.A02, str, strA0e);
                atomicReference.set("");
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    @Override // p000X.InterfaceC44612KzW
    public void C5L(C44101wk c44101wk, C49363Nmn c49363Nmn, int i, int i2) {
    }

    @Override // p000X.InterfaceC44612KzW
    public void COc(C44101wk c44101wk, C49363Nmn c49363Nmn, int i, int i2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.A07.set("");
        C5K(c44101wk, c49363Nmn, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0053  */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.google.common.collect.ImmutableList] */
    @Override // p000X.InterfaceC44612KzW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CPE(C45201yg c45201yg, C44101wk c44101wk, C49363Nmn c49363Nmn, int i, int i2, int i3) {
        ?? A0t;
        Iterator it;
        if (c49363Nmn != null) {
            PaginableList paginableList = c49363Nmn.A03;
            String str = paginableList.nextPageUUID;
            if (str == null) {
                str = "";
            }
            if (paginableList.isLoadingNext) {
                return;
            }
            if (c45201yg == null) {
                A0t = ImmutableList.m410of();
            } else {
                if (i < 0) {
                    i = 0;
                }
                int i4 = i + i3;
                if (i2 < 0) {
                    i2 = 0;
                }
                int i5 = i3 + i2;
                A0t = AnonymousClass001.A0t();
                List list = c45201yg.A00;
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    C2Q9 c2q9 = (C2Q9) list.get(i6);
                    if (Math.max(i4, c2q9.A01) <= Math.min(i5, (c2q9.A00 + r1) - 1)) {
                        A0t.add(c2q9);
                    }
                }
            }
            Iterator it2 = A0t.iterator();
            while (it2.hasNext()) {
                int i7 = ((C2Q9) it2.next()).A03;
                if (i7 == 1 || i7 == -1) {
                    A00(this).A01(new NN3(c44101wk.A0V() == null ? null : ((C38747IXk) c44101wk.A0V()).A09, C0RG.A00, null, str, -1));
                    it = (c45201yg != null ? ImmutableList.m410of() : c45201yg.A00).iterator();
                    while (it.hasNext()) {
                        int i8 = ((C2Q9) it.next()).A03;
                        if (i8 == 1 || i8 == -1) {
                            this.A05.set(false);
                            this.A06.set(false);
                            C89744Gn c89744GnA01 = C38747IXk.A01(c44101wk);
                            boolean zEquals = str.equals("");
                            NN3.A00(this.A01, c89744GnA01, zEquals ? this.A04 : str, zEquals ? 1 : 0);
                            A02(c44101wk, this, MI5.A0C, null, str);
                        }
                    }
                    A02(c44101wk, this, MI5.A0C, null, str);
                }
            }
            it = (c45201yg != null ? ImmutableList.m410of() : c45201yg.A00).iterator();
            while (it.hasNext()) {
            }
            A02(c44101wk, this, MI5.A0C, null, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x003d  */
    @Override // p000X.InterfaceC44612KzW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CPF(C44101wk c44101wk, C49363Nmn c49363Nmn) {
        boolean z;
        MI5 mi5;
        if (c49363Nmn == null) {
            if (this.A08.get() == MFM.ON) {
                NN3.A01(C38747IXk.A01(c44101wk), A00(this), C0RG.A0j, null, this.A04);
                return;
            }
            return;
        }
        PaginableList paginableList = c49363Nmn.A03;
        String str = paginableList.nextPageUUID;
        if (str == null) {
            str = "";
        }
        if (paginableList.isLoadingNext) {
            return;
        }
        boolean zA0A = AbstractC29281Ij.A0A(str);
        AtomicReference atomicReference = this.A07;
        boolean zEquals = str.equals(atomicReference.get());
        if (!zA0A) {
            z = zEquals;
        }
        int iOrdinal = B4J(EnumC39723Its.NEXT).ordinal();
        if (iOrdinal == 3) {
            mi5 = MI5.A03;
        } else if (iOrdinal != 5) {
            return;
        } else {
            mi5 = MI5.A0F;
        }
        A02(c44101wk, this, mi5, null, str);
        atomicReference.set(z ? "" : atomicReference.get());
    }
}
