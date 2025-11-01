package p000X;

import android.text.TextUtils;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.PaginableList;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.NqG */
/* loaded from: classes9.dex */
public final class C49539NqG implements InterfaceC44612KzW {
    public final C0M4 A00 = AbstractC93744aC.A0G();
    public final C0M4 A01 = C271918d.A00(115328);
    public final Map A03 = AnonymousClass001.A0w();
    public final Map A05 = AnonymousClass001.A0w();
    public final Map A02 = AnonymousClass001.A0w();
    public final Map A04 = AnonymousClass001.A0w();
    public final AtomicReference A06 = new AtomicReference("");
    public final AtomicReference A07 = new AtomicReference("");
    public final AtomicReference A08 = new AtomicReference("");
    public final AtomicBoolean A0A = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A0C = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A0B = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A0D = AbstractC36435HSq.A1K(false);
    public final AtomicReference A0E = new AtomicReference(MFM.INITIAL);
    public final String A09 = C18O.A0e();

    public static C40910JXn A00(C49539NqG c49539NqG) {
        return (C40910JXn) c49539NqG.A01.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0035 A[Catch: all -> 0x005c, TryCatch #0 {, blocks: (B:35:0x0001, B:37:0x000d, B:39:0x000f, B:41:0x0013, B:42:0x0016, B:44:0x001c, B:46:0x0024, B:47:0x0030, B:48:0x0033, B:50:0x0035, B:52:0x003d, B:54:0x004a), top: B:62:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C44101wk c44101wk, C49539NqG c49539NqG, C48162Muw c48162Muw, MI5 mi5, String str, String str2) {
        Map map;
        int iIntValue;
        synchronized (c49539NqG) {
            Map map2 = c49539NqG.A03;
            if (((MI5) map2.get(str2)) != mi5.mPrevState) {
                return;
            }
            if (mi5.mEndState) {
                map2.remove(str2);
            } else {
                map2.put(str2, mi5);
            }
            if (!TextUtils.isEmpty(str)) {
                map = c49539NqG.A02;
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)).intValue() + 1;
                } else {
                    map = c49539NqG.A02;
                    iIntValue = map.containsKey(str2) ? ((Integer) map.get(str2)).intValue() : 0;
                }
            }
            C18N.A1N(str2, map, iIntValue);
            C89744Gn c89744GnA01 = C38747IXk.A01(c44101wk);
            if (c89744GnA01 != null) {
                c48162Muw.A01 = c89744GnA01;
                c48162Muw.A00 = iIntValue;
                A06(c49539NqG, c48162Muw, mi5);
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.NqG) */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0054 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #1 {, blocks: (B:56:0x004e, B:58:0x0054, B:62:0x005e, B:37:0x0001, B:39:0x000d, B:41:0x0011, B:42:0x0014, B:44:0x001b, B:46:0x0023, B:48:0x002b, B:49:0x0031, B:50:0x0035, B:52:0x003d, B:54:0x0045, B:55:0x004a), top: B:66:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A02(C44101wk c44101wk, C49539NqG c49539NqG, C48162Muw c48162Muw, MI5 mi5, String str, String str2) {
        Map map;
        Integer num;
        C89744Gn c89744GnA01;
        synchronized (c49539NqG) {
            Map map2 = c49539NqG.A05;
            if (((MI5) map2.get(str2)) == mi5.mPrevState) {
                if (mi5.mEndState) {
                    map2.remove(str2);
                } else {
                    map2.put(str2, mi5);
                }
                int iIntValue = 0;
                if (!TextUtils.isEmpty(str)) {
                    map = c49539NqG.A04;
                    if (map.containsKey(str)) {
                        Integer num2 = (Integer) map.get(str);
                        if (num2 != null) {
                            iIntValue = num2.intValue() - 1;
                        }
                    }
                    C18N.A1N(str2, map, iIntValue);
                    c89744GnA01 = C38747IXk.A01(c44101wk);
                    if (c89744GnA01 != null) {
                        c48162Muw.A01 = c89744GnA01;
                        c48162Muw.A00 = iIntValue;
                        A06(c49539NqG, c48162Muw, mi5);
                    }
                }
                map = c49539NqG.A04;
                if (map.containsKey(str2) && (num = (Integer) map.get(str2)) != null) {
                    iIntValue = num.intValue();
                }
                C18N.A1N(str2, map, iIntValue);
                c89744GnA01 = C38747IXk.A01(c44101wk);
                if (c89744GnA01 != null) {
                }
            }
        }
    }

    public static void A03(C44101wk c44101wk, C49539NqG c49539NqG, MI5 mi5, String str, String str2) {
        C48162Muw c48162Muw = new C48162Muw();
        c48162Muw.A05 = str2;
        A01(c44101wk, c49539NqG, c48162Muw, mi5, str, str2);
    }

    public static void A04(C44101wk c44101wk, C49539NqG c49539NqG, MI5 mi5, String str, String str2) {
        C48162Muw c48162Muw = new C48162Muw();
        c48162Muw.A05 = str2;
        A02(c44101wk, c49539NqG, c48162Muw, mi5, str, str2);
    }

    private void A05(C44101wk c44101wk, EnumC39723Its enumC39723Its, MI5 mi5, MI5 mi52, String str, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, boolean z) {
        MI5 mi53;
        C89744Gn c89744Gn;
        if (z) {
            if (c44101wk.A0V() != null && (c89744Gn = ((C38747IXk) c44101wk.A0V()).A09) != null) {
                A00(this).A01(new NN3(c89744Gn, C0RG.A00, null, AbstractC29281Ij.A0A(str) ? "" : str, -1));
            }
            atomicBoolean.set(false);
            atomicBoolean2.set(false);
            C89744Gn c89744GnA01 = C38747IXk.A01(c44101wk);
            if (c89744GnA01 != null) {
                boolean zEquals = str.equals("");
                NN3.A00(this.A01, c89744GnA01, zEquals ? this.A09 : str, zEquals ? 1 : 0);
            }
        }
        if (AbstractC29281Ij.A0A(str)) {
            return;
        }
        synchronized (this) {
            Map map = this.A03;
            if (map.get(str) != null) {
                mi53 = (MI5) map.get(str);
            } else {
                Map map2 = this.A05;
                mi53 = map2.get(str) != null ? (MI5) map2.get(str) : MI5.A0B;
            }
        }
        if (mi53 == mi5) {
            if (enumC39723Its.ordinal() != 0) {
                A04(c44101wk, this, mi52, null, str);
            } else {
                A03(c44101wk, this, mi52, null, str);
            }
        }
    }

    public static void A06(C49539NqG c49539NqG, C48162Muw c48162Muw, MI5 mi5) {
        C40910JXn c40910JXnA00;
        Integer num;
        switch (mi5.ordinal()) {
            case 1:
            case 2:
                c40910JXnA00 = A00(c49539NqG);
                num = C0RG.A00;
                break;
            case 3:
            case 4:
            case 6:
            case 11:
                c40910JXnA00 = A00(c49539NqG);
                num = C0RG.A0C;
                break;
            case 5:
            case 10:
                c40910JXnA00 = A00(c49539NqG);
                num = C0RG.A01;
                break;
            case 7:
            case 12:
            default:
                return;
            case 8:
            case 13:
                c40910JXnA00 = A00(c49539NqG);
                num = C0RG.A0j;
                break;
            case 9:
            case 14:
                C0M4 c0m4 = c49539NqG.A01;
                C40910JXn c40910JXn = (C40910JXn) c0m4.get();
                c48162Muw.A03 = C0RG.A0u;
                c40910JXn.A00(new NN3(c48162Muw));
                c40910JXnA00 = (C40910JXn) c0m4.get();
                num = C0RG.A1G;
                break;
        }
        c48162Muw.A03 = num;
        c40910JXnA00.A00(new NN3(c48162Muw));
    }

    @Override // p000X.InterfaceC44612KzW
    public boolean ADX() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0041 A[RETURN] */
    @Override // p000X.InterfaceC44612KzW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MI5 B4J(EnumC39723Its enumC39723Its) {
        MI5 mi5;
        if (enumC39723Its.ordinal() != 0) {
            Object obj = this.A08.get();
            if (obj != null && !"".equals(obj)) {
                synchronized (this) {
                    mi5 = (MI5) this.A05.get(obj);
                }
                if (mi5 != null) {
                    return mi5;
                }
            }
        } else {
            Object obj2 = this.A07.get();
            if (obj2 != null && !"".equals(obj2)) {
                synchronized (this) {
                    mi5 = (MI5) this.A03.get(obj2);
                }
                if (mi5 != null) {
                }
            }
        }
        return MI5.A0B;
    }

    @Override // p000X.InterfaceC44612KzW
    public void BfN(C44101wk c44101wk, C49363Nmn c49363Nmn, EnumC39723Its enumC39723Its) {
        String str;
        Integer num;
        int iOrdinal = enumC39723Its.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                num = null;
                str = null;
            } else {
                if (!this.A0B.compareAndSet(false, true)) {
                    return;
                }
                str = c49363Nmn == null ? this.A09 : (String) this.A08.get();
                synchronized (this) {
                    num = (Integer) this.A04.get(str);
                }
            }
        } else {
            if (!this.A0A.compareAndSet(false, true)) {
                return;
            }
            str = c49363Nmn == null ? this.A09 : (String) this.A07.get();
            synchronized (this) {
                num = (Integer) this.A02.get(str);
            }
        }
        int iIntValue = (c49363Nmn == null || num == null) ? -1 : num.intValue();
        C89744Gn c89744GnA01 = C38747IXk.A01(c44101wk);
        if (c89744GnA01 == null || str == null) {
            return;
        }
        A00(this).A00(new NN3(c89744GnA01, C0RG.A0N, null, str, iIntValue));
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0067  */
    @Override // p000X.InterfaceC44612KzW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BjP(C44101wk c44101wk, C49363Nmn c49363Nmn, int i, int i2, int i3) {
        boolean z;
        String str;
        AtomicBoolean atomicBoolean;
        if (i2 >= 0) {
            z = i2 + 1 == i3;
        }
        if (z) {
            str = (String) this.A07.get();
            if (str == null) {
                return;
            } else {
                atomicBoolean = this.A0C;
            }
        } else if (i != 0 || (str = (String) this.A08.get()) == null) {
            return;
        } else {
            atomicBoolean = this.A0D;
        }
        if (atomicBoolean.get() || "".equals(str)) {
            return;
        }
        if (i2 + 1 == i3) {
            String str2 = c49363Nmn.A03.nextPageUUID;
            if (str2 == null) {
                str2 = "";
            }
            if (!str.equals(str2)) {
            }
        } else {
            if (i != 0) {
                return;
            }
            String str3 = c49363Nmn.A03.previousPageUUID;
            if (str3 == null) {
                str3 = "";
            }
            if (!str.equals(str3)) {
                return;
            }
        }
        C89744Gn c89744GnA01 = C38747IXk.A01(c44101wk);
        if (c89744GnA01 != null) {
            NN3.A01(c89744GnA01, A00(this), C0RG.A0Y, null, str);
        }
        atomicBoolean.set(true);
    }

    @Override // p000X.InterfaceC44612KzW
    public void Bjg(C44101wk c44101wk) {
        C89744Gn c89744GnA01;
        if (C1GT.A00(this.A0E, MFM.INITIAL, MFM.ON) && C18N.A1X(C1CO.A08(), 36315962828401130L) && (c89744GnA01 = C38747IXk.A01(c44101wk)) != null) {
            NN3.A01(c89744GnA01, A00(this), C0RG.A00, null, this.A09);
        }
    }

    @Override // p000X.InterfaceC44612KzW
    public void C06(C44101wk c44101wk) {
        ImmutableList immutableListA02;
        C89744Gn c89744GnA01 = C38747IXk.A01(c44101wk);
        if (this.A0E.get() == MFM.ON) {
            NN3.A01(c89744GnA01, A00(this), C0RG.A15, "navigation", this.A09);
        }
        synchronized (this) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            Map map = this.A03;
            builderA0x.addAll(map.keySet());
            Map map2 = this.A05;
            immutableListA02 = C1C4.A02(builderA0x, map2.keySet());
            this.A06.set("");
            this.A07.set("");
            this.A08.set("");
            map.clear();
            map2.clear();
        }
        C4GG it = immutableListA02.iterator();
        while (it.hasNext()) {
            NN3.A01(c89744GnA01, A00(this), C0RG.A15, "navigation", AnonymousClass001.A0h(it));
        }
    }

    @Override // p000X.InterfaceC44612KzW
    public void C2s(C44101wk c44101wk) {
    }

    @Override // p000X.InterfaceC44612KzW
    public void C5K(C44101wk c44101wk, C49363Nmn c49363Nmn, int i, int i2) {
        AtomicReference atomicReference = this.A07;
        if (!"".equals(atomicReference.get()) || c49363Nmn == null) {
            return;
        }
        PaginableList paginableList = c49363Nmn.A03;
        if (!paginableList.hasNextPage || paginableList.isLoadingNext) {
            return;
        }
        String str = paginableList.nextPageUUID;
        if (str == null) {
            str = "";
        }
        String strA0e = C18O.A0e();
        AtomicReference atomicReference2 = this.A06;
        atomicReference2.set(strA0e);
        atomicReference.set(strA0e);
        A03(c44101wk, this, MI5.A0A, str, strA0e);
        if (c49363Nmn.A00(new C49537NqE(c44101wk, this, strA0e, 1), strA0e, i, i2)) {
            return;
        }
        A03(c44101wk, this, MI5.A02, str, strA0e);
        atomicReference2.set("");
        atomicReference.set("");
    }

    @Override // p000X.InterfaceC44612KzW
    public void C5L(C44101wk c44101wk, C49363Nmn c49363Nmn, int i, int i2) {
        AtomicReference atomicReference = this.A08;
        if (!"".equals(atomicReference.get()) || c49363Nmn == null) {
            return;
        }
        PaginableList paginableList = c49363Nmn.A03;
        if (!paginableList.hasPreviousPage || paginableList.isLoadingPrevious) {
            return;
        }
        String str = paginableList.nextPageUUID;
        if (str == null) {
            str = "";
        }
        String strA0e = C18O.A0e();
        AtomicReference atomicReference2 = this.A06;
        atomicReference2.set(strA0e);
        atomicReference.set(strA0e);
        A04(c44101wk, this, MI5.A08, str, strA0e);
        C49536NqD c49536NqD = new C49536NqD(AbstractC22358AkJ.A0N(c44101wk.A0C), c44101wk, this, strA0e);
        PaginableList paginableList2 = c49363Nmn.A03;
        GraphQLService graphQLServiceA01 = (GraphQLService) C1C7.A04(c49363Nmn.A01, 131257);
        if (c49363Nmn.A02 != null) {
            graphQLServiceA01 = ((C99584kx) c49363Nmn.A05.get()).A01(c49363Nmn, GraphServiceAsset.getDefaultConfigName());
        }
        C48022MsF c48022MsF = new C48022MsF();
        c48022MsF.A01 = i;
        c48022MsF.A00 = i2;
        c48022MsF.A02 = new No9(c49363Nmn, c49536NqD);
        Executor executorA14 = C18N.A14(c49363Nmn.A04);
        String str2 = strA0e;
        if (strA0e == null) {
            str2 = "";
        }
        if (paginableList2.loadPreviousPageWithService(graphQLServiceA01, c48022MsF, executorA14, str2) == null) {
            A04(c44101wk, this, MI5.A05, str, strA0e);
            atomicReference2.set("");
            atomicReference.set("");
        }
    }

    @Override // p000X.InterfaceC44612KzW
    public void COc(C44101wk c44101wk, C49363Nmn c49363Nmn, int i, int i2) {
        this.A06.set("");
        this.A07.set("");
        this.A08.set("");
        C5K(c44101wk, c49363Nmn, i, i2);
    }

    @Override // p000X.InterfaceC44612KzW
    public void CPE(C45201yg c45201yg, C44101wk c44101wk, C49363Nmn c49363Nmn, int i, int i2, int i3) {
        boolean z;
        boolean z2;
        if (c49363Nmn != null) {
            PaginableList paginableList = c49363Nmn.A03;
            String str = paginableList.nextPageUUID;
            if (str == null) {
                str = "";
            }
            String str2 = paginableList.previousPageUUID;
            if (str2 == null) {
                str2 = "";
            }
            Iterator it = (c45201yg == null ? ImmutableList.m410of() : c45201yg.A00).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                C2Q9 c2q9 = (C2Q9) it.next();
                int i4 = c2q9.A03;
                z = true;
                if (i4 == 1 || i4 == -1) {
                    if (c2q9.A01 > 0) {
                        break;
                    }
                }
            }
            Iterator it2 = (c45201yg == null ? ImmutableList.m410of() : c45201yg.A00).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                }
                C2Q9 c2q92 = (C2Q9) it2.next();
                int i5 = c2q92.A03;
                z2 = true;
                if (i5 == 1 || i5 == -1) {
                    if (c2q92.A01 == 0) {
                        break;
                    }
                }
            }
            if (!c49363Nmn.A03.isLoadingNext) {
                A05(c44101wk, EnumC39723Its.NEXT, MI5.A0F, MI5.A0C, str, this.A0A, this.A0C, z);
            }
            if (c49363Nmn.A03.isLoadingPrevious) {
                return;
            }
            A05(c44101wk, EnumC39723Its.PREVIOUS, MI5.A0E, MI5.A0D, str2, this.A0B, this.A0D, z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0098  */
    @Override // p000X.InterfaceC44612KzW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CPF(C44101wk c44101wk, C49363Nmn c49363Nmn) {
        MI5 mi5;
        int iOrdinal;
        MI5 mi52;
        C89744Gn c89744GnA01;
        if (c49363Nmn == null) {
            if (this.A0E.get() != MFM.ON || (c89744GnA01 = C38747IXk.A01(c44101wk)) == null) {
                return;
            }
            NN3.A01(c89744GnA01, A00(this), C0RG.A0j, null, this.A09);
            return;
        }
        PaginableList paginableList = c49363Nmn.A03;
        String str = paginableList.previousPageUUID;
        if (str == null) {
            str = "";
        }
        String str2 = paginableList.nextPageUUID;
        if (str2 == null) {
            str2 = "";
        }
        AtomicReference atomicReference = this.A07;
        boolean zEquals = str2.equals(atomicReference.get());
        AtomicReference atomicReference2 = this.A08;
        boolean zEquals2 = str.equals(atomicReference2.get());
        MI5 mi5B4J = B4J(EnumC39723Its.NEXT);
        MI5 mi5B4J2 = B4J(EnumC39723Its.PREVIOUS);
        int iOrdinal2 = mi5B4J.ordinal();
        if (iOrdinal2 != 3) {
            if (iOrdinal2 == 5) {
                mi5 = MI5.A0F;
            }
            iOrdinal = mi5B4J2.ordinal();
            if (iOrdinal != 4) {
                mi52 = MI5.A06;
            } else if (iOrdinal != 10) {
                return;
            } else {
                mi52 = MI5.A0E;
            }
            A04(c44101wk, this, mi52, null, str);
            AtomicReference atomicReference3 = this.A06;
            atomicReference3.set(zEquals2 ? "" : atomicReference3.get());
            atomicReference2.set(zEquals2 ? "" : atomicReference2.get());
        }
        mi5 = MI5.A03;
        A03(c44101wk, this, mi5, null, str2);
        AtomicReference atomicReference4 = this.A06;
        atomicReference4.set(zEquals ? "" : atomicReference4.get());
        atomicReference.set(zEquals ? "" : atomicReference.get());
        iOrdinal = mi5B4J2.ordinal();
        if (iOrdinal != 4) {
        }
        A04(c44101wk, this, mi52, null, str);
        AtomicReference atomicReference32 = this.A06;
        atomicReference32.set(zEquals2 ? "" : atomicReference32.get());
        atomicReference2.set(zEquals2 ? "" : atomicReference2.get());
    }
}
