package com.facebook.messaging.search.repository;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.repository.local.contacts.ContactsMailboxFetcher;
import com.facebook.messaging.search.repository.local.threads.ThreadsMailboxFetcher;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC62092re;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C1070651d;
import p000X.C1070751e;
import p000X.C123125qv;
import p000X.C123255rC;
import p000X.C186438pz;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DM;
import p000X.C22471AmB;
import p000X.C23951BSo;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C28995Dkl;
import p000X.C29007Dkx;
import p000X.C31754Es1;
import p000X.C31756Es3;
import p000X.C31767EsJ;
import p000X.C31777EtC;
import p000X.C31778EtD;
import p000X.C32671FVa;
import p000X.C32826Fct;
import p000X.C33904Fxt;
import p000X.C34437GRw;
import p000X.C36154HGs;
import p000X.C42811uK;
import p000X.C48c;
import p000X.C50307OLc;
import p000X.ECH;
import p000X.ECr;
import p000X.EDK;
import p000X.EEI;
import p000X.FVb;
import p000X.FVc;
import p000X.FY1;
import p000X.FY2;
import p000X.Ff5;
import p000X.GL1;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes7.dex */
public final class SearchPersistentStoreSync {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public volatile Integer A08;

    public static final C34437GRw A00(SearchPersistentStoreSync searchPersistentStoreSync) {
        return (C34437GRw) C273418w.A0D(searchPersistentStoreSync.A06);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(SearchPersistentStoreSync searchPersistentStoreSync, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        if (C28995Dkl.A00(8, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(searchPersistentStoreSync, interfaceC09350Kg, 8);
            }
        }
        Object objA0F = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        boolean z = true;
        if (i2 == 0) {
            C0AX.A01(objA0F);
            C34437GRw c34437GRwA00 = A00(searchPersistentStoreSync);
            C273418w.A0C(c34437GRwA00.A01).markerPoint(628368671, "sync_request_id_start");
            C34437GRw.A01(c34437GRwA00);
            FVc fVc = (FVc) C273418w.A0D(searchPersistentStoreSync.A03);
            c28995Dkl.A01 = searchPersistentStoreSync;
            c28995Dkl.A00 = 1;
            C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c28995Dkl);
            C1070651d c1070651d = (C1070651d) C273418w.A0D(fVc.A01);
            ECr eCrA00 = ECr.A00(c42811uKA0w, 89);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1070651d.mMailboxApiHandleMetaProvider.ARm(0);
            C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
            int iA00 = AbstractC62092re.A00(eCrA00, c1070751eA07, "loadQueryKeyPressRankRequestId");
            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new EEI(c1070751eA07, c1070651d, iA00, 8), false), iA00);
            objA0F = c42811uKA0w.A0F();
            if (objA0F == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            searchPersistentStoreSync = (SearchPersistentStoreSync) c28995Dkl.A01;
            C0AX.A01(objA0F);
        }
        String str = (String) objA0F;
        C32826Fct c32826Fct = (C32826Fct) C273418w.A0D(searchPersistentStoreSync.A05);
        C24750yX.A0G(str, 0);
        C33904Fxt c33904Fxt = (C33904Fxt) C273418w.A0D(c32826Fct.A0A);
        C28051Cd c28051Cd = C1DM.A4T;
        C48c c48cA0A = C273418w.A0A(c33904Fxt.A00);
        c48cA0A.CkF(c28051Cd, str);
        c48cA0A.commit();
        C34437GRw c34437GRwA002 = A00(searchPersistentStoreSync);
        C273418w.A0C(c34437GRwA002.A01).markerPoint(628368671, "sync_request_id_end");
        C34437GRw.A01(c34437GRwA002);
        int length = str.length();
        if (length != 0) {
            if (length <= 0) {
            }
            return Boolean.valueOf(z);
        }
        C273418w.A0C(A00(searchPersistentStoreSync).A01).markerAnnotate(628368671, "fail_reason", "request_id_failed");
        z = false;
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(SearchPersistentStoreSync searchPersistentStoreSync, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        List<C31767EsJ> list;
        SearchPersistentStoreSync searchPersistentStoreSync2 = searchPersistentStoreSync;
        if (C29007Dkx.A03(41, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(searchPersistentStoreSync2, interfaceC09350Kg, 41);
            }
        }
        Object objA0F = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA0F);
            C34437GRw c34437GRwA00 = A00(searchPersistentStoreSync2);
            C273418w.A0C(c34437GRwA00.A01).markerPoint(628368671, "sync_scores_start");
            C34437GRw.A01(c34437GRwA00);
            FY2 fy2 = (FY2) C273418w.A0D(searchPersistentStoreSync2.A04);
            c29007Dkx.A01 = searchPersistentStoreSync2;
            c29007Dkx.A00 = 1;
            C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c29007Dkx);
            ((C1070651d) C273418w.A0D(fy2.A01)).A08(EDK.A01(c42811uKA0w, fy2, 56), 0);
            objA0F = c42811uKA0w.A0F();
            if (objA0F == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                list = (List) c29007Dkx.A02;
                searchPersistentStoreSync2 = (SearchPersistentStoreSync) c29007Dkx.A01;
                C0AX.A01(objA0F);
                C34437GRw c34437GRwA002 = A00(searchPersistentStoreSync2);
                int iA05 = AbstractC22359AkK.A05(list);
                C273418w.A0C(c34437GRwA002.A01).markerPoint(628368671, "sync_scores_end");
                C273418w.A0C(c34437GRwA002.A01).markerAnnotate(628368671, "scores_result_count", iA05);
                C34437GRw.A01(c34437GRwA002);
                return Boolean.valueOf(list != null);
            }
            searchPersistentStoreSync2 = (SearchPersistentStoreSync) c29007Dkx.A01;
            C0AX.A01(objA0F);
        }
        list = (List) objA0F;
        if (list != null) {
            C32826Fct c32826Fct = (C32826Fct) C273418w.A0D(searchPersistentStoreSync2.A05);
            C29007Dkx.A00(searchPersistentStoreSync2, list, c29007Dkx, 2);
            C273418w.A0G(c32826Fct.A04);
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            for (C31767EsJ c31767EsJ : list) {
                arrayListA1R.add(new C31767EsJ(c31767EsJ.A01, c31767EsJ.A00, c31767EsJ.A02, 0, c31767EsJ.A03));
            }
            FVb fVb = c32826Fct.A0D;
            Object objA00 = DBUtil__DBUtil_androidKt.A00(fVb.A01, c29007Dkx, new C36154HGs(arrayListA1R, fVb, 3));
            if (objA00 != c0ay) {
                objA00 = C0Es.A00;
            }
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            C273418w.A0C(A00(searchPersistentStoreSync2).A01).markerAnnotate(628368671, "fail_reason", "scores_failed");
        }
        C34437GRw c34437GRwA0022 = A00(searchPersistentStoreSync2);
        int iA052 = AbstractC22359AkK.A05(list);
        C273418w.A0C(c34437GRwA0022.A01).markerPoint(628368671, "sync_scores_end");
        C273418w.A0C(c34437GRwA0022.A01).markerAnnotate(628368671, "scores_result_count", iA052);
        C34437GRw.A01(c34437GRwA0022);
        return Boolean.valueOf(list != null);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(SearchPersistentStoreSync searchPersistentStoreSync, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        List<C123255rC> list;
        SearchPersistentStoreSync searchPersistentStoreSync2 = searchPersistentStoreSync;
        if (C29007Dkx.A03(42, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(searchPersistentStoreSync2, interfaceC09350Kg, 42);
            }
        }
        Object objA01 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C34437GRw c34437GRwA00 = A00(searchPersistentStoreSync2);
            C273418w.A0C(c34437GRwA00.A01).markerPoint(628368671, "sync_contacts_start");
            C34437GRw.A01(c34437GRwA00);
            ContactsMailboxFetcher contactsMailboxFetcher = (ContactsMailboxFetcher) C273418w.A0D(searchPersistentStoreSync2.A01);
            c29007Dkx.A01 = searchPersistentStoreSync2;
            c29007Dkx.A00 = 1;
            objA01 = contactsMailboxFetcher.A01(c29007Dkx);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                list = (List) c29007Dkx.A02;
                searchPersistentStoreSync2 = (SearchPersistentStoreSync) c29007Dkx.A01;
                C0AX.A01(objA01);
                C34437GRw c34437GRwA002 = A00(searchPersistentStoreSync2);
                int iA05 = AbstractC22359AkK.A05(list);
                C273418w.A0C(c34437GRwA002.A01).markerPoint(628368671, "sync_contacts_end");
                C273418w.A0C(c34437GRwA002.A01).markerAnnotate(628368671, "contacts_result_count", iA05);
                C34437GRw.A01(c34437GRwA002);
                return Boolean.valueOf(list != null);
            }
            searchPersistentStoreSync2 = (SearchPersistentStoreSync) c29007Dkx.A01;
            C0AX.A01(objA01);
        }
        list = (List) objA01;
        if (list != null) {
            C32826Fct c32826Fct = (C32826Fct) C273418w.A0D(searchPersistentStoreSync2.A05);
            C29007Dkx.A00(searchPersistentStoreSync2, list, c29007Dkx, 2);
            Ff5 ff5 = (Ff5) C273418w.A0D(c32826Fct.A02);
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            for (C123255rC c123255rC : list) {
                User user = c123255rC.A02;
                C186438pz c186438pz = c123255rC.A00;
                long jA09 = AbstractC93754aD.A09(AbstractC22357AkI.A0i(user));
                Name name = user.A0a;
                String str = name.firstName;
                String str2 = str;
                if (str == null) {
                    str2 = "";
                }
                String str3 = name.lastName;
                String str4 = str3;
                if (str3 == null) {
                    str4 = "";
                }
                String str5 = name.displayName;
                String str6 = str5;
                if (str5 == null) {
                    str6 = "";
                }
                String str7 = c186438pz.A01;
                String str8 = str7;
                if (str7 == null) {
                    str8 = "";
                }
                String str9 = user.A1S;
                if (str9 == null) {
                    str9 = "";
                }
                String str10 = c186438pz.A00;
                if (str10 == null) {
                    str10 = "";
                }
                String strA06 = user.A06();
                if (strA06 == null) {
                    strA06 = "";
                }
                ECH.A0R(ff5.A04);
                String str11 = C18N.A1X(C1CO.A05(ff5.A01), 72343054744757714L) ? user.A1Z : null;
                C31778EtD c31778EtD = c123255rC.A01;
                arrayListA1R.add(new C31756Es3(str2, str4, str6, str8, str9, str10, strA06, "", str11, c31778EtD.A01, jA09, 0L, c31778EtD.A02, user.A0B(), user.A08(), user.A09(), user.A2G));
            }
            C32671FVa c32671FVa = c32826Fct.A0C;
            Object objA00 = DBUtil__DBUtil_androidKt.A00(c32671FVa.A01, c29007Dkx, new C36154HGs(arrayListA1R, c32671FVa, 2));
            if (objA00 != c0ay) {
                objA00 = C0Es.A00;
            }
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            C273418w.A0C(A00(searchPersistentStoreSync2).A01).markerAnnotate(628368671, "fail_reason", "contacts_failed");
        }
        C34437GRw c34437GRwA0022 = A00(searchPersistentStoreSync2);
        int iA052 = AbstractC22359AkK.A05(list);
        C273418w.A0C(c34437GRwA0022.A01).markerPoint(628368671, "sync_contacts_end");
        C273418w.A0C(c34437GRwA0022.A01).markerAnnotate(628368671, "contacts_result_count", iA052);
        C34437GRw.A01(c34437GRwA0022);
        return Boolean.valueOf(list != null);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(SearchPersistentStoreSync searchPersistentStoreSync, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        List<C123125qv> list;
        ArrayList arrayListA1S;
        SearchPersistentStoreSync searchPersistentStoreSync2 = searchPersistentStoreSync;
        if (C29007Dkx.A03(43, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(searchPersistentStoreSync2, interfaceC09350Kg, 43);
            }
        }
        Object objA01 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C34437GRw c34437GRwA00 = A00(searchPersistentStoreSync2);
            C273418w.A0C(c34437GRwA00.A01).markerPoint(628368671, "sync_threads_start");
            C34437GRw.A01(c34437GRwA00);
            ThreadsMailboxFetcher threadsMailboxFetcher = (ThreadsMailboxFetcher) C273418w.A0D(searchPersistentStoreSync2.A07);
            c29007Dkx.A01 = searchPersistentStoreSync2;
            c29007Dkx.A00 = 1;
            objA01 = threadsMailboxFetcher.A01(c29007Dkx);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                list = (List) c29007Dkx.A02;
                searchPersistentStoreSync2 = (SearchPersistentStoreSync) c29007Dkx.A01;
                C0AX.A01(objA01);
                C34437GRw c34437GRwA002 = A00(searchPersistentStoreSync2);
                int iA05 = AbstractC22359AkK.A05(list);
                C273418w.A0C(c34437GRwA002.A01).markerPoint(628368671, "sync_threads_end");
                C273418w.A0C(c34437GRwA002.A01).markerAnnotate(628368671, "threads_result_count", iA05);
                C34437GRw.A01(c34437GRwA002);
                return Boolean.valueOf(list != null);
            }
            searchPersistentStoreSync2 = (SearchPersistentStoreSync) c29007Dkx.A01;
            C0AX.A01(objA01);
        }
        list = (List) objA01;
        if (list != null) {
            C32826Fct c32826Fct = (C32826Fct) C273418w.A0D(searchPersistentStoreSync2.A05);
            C29007Dkx.A00(searchPersistentStoreSync2, list, c29007Dkx, 2);
            C273418w.A0G(c32826Fct.A0B);
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(list);
            for (C123125qv c123125qv : list) {
                long j = c123125qv.A00;
                Long l = c123125qv.A04;
                C31777EtC c31777EtC = c123125qv.A03;
                int i3 = c31777EtC.A02;
                ThreadSummary threadSummary = c123125qv.A02;
                String str = threadSummary.A1s;
                if (str == null) {
                    str = "";
                }
                C23951BSo c23951BSo = c123125qv.A01;
                String str2 = c23951BSo.A01;
                String str3 = c23951BSo.A03;
                String str4 = c23951BSo.A00;
                ImmutableList immutableList = threadSummary.A1A;
                if (immutableList != null) {
                    arrayListA1S = AnonymousClass177.A1S(immutableList);
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        C18N.A1L(it.next(), arrayListA1S);
                    }
                } else {
                    arrayListA1S = null;
                }
                arrayListA1S2.add(new C31754Es1(l, str, str2, str3, str4, arrayListA1S, i3, j, c31777EtC.A03));
            }
            FY1 fy1 = c32826Fct.A0E;
            Object objA00 = DBUtil__DBUtil_androidKt.A00(fy1.A01, c29007Dkx, new C36154HGs(arrayListA1S2, fy1, 6));
            if (objA00 != c0ay) {
                objA00 = C0Es.A00;
            }
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            C273418w.A0C(A00(searchPersistentStoreSync2).A01).markerAnnotate(628368671, "fail_reason", "threads_failed");
        }
        C34437GRw c34437GRwA0022 = A00(searchPersistentStoreSync2);
        int iA052 = AbstractC22359AkK.A05(list);
        C273418w.A0C(c34437GRwA0022.A01).markerPoint(628368671, "sync_threads_end");
        C273418w.A0C(c34437GRwA0022.A01).markerAnnotate(628368671, "threads_result_count", iA052);
        C34437GRw.A01(c34437GRwA0022);
        return Boolean.valueOf(list != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x008f, code lost:
    
        if (r0 == r4) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C50307OLc c50307OLc;
        SearchPersistentStoreSync searchPersistentStoreSync;
        boolean zA1U;
        if (C50307OLc.A00(1, interfaceC09350Kg)) {
            c50307OLc = (C50307OLc) interfaceC09350Kg;
            int i = c50307OLc.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c50307OLc.A00 = i - Integer.MIN_VALUE;
            } else {
                c50307OLc = new C50307OLc(this, interfaceC09350Kg, 1);
            }
        }
        Object objA03 = c50307OLc.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c50307OLc.A00;
        boolean z2 = true;
        if (i2 == 0) {
            C0AX.A01(objA03);
            if (!((GL1) C273418w.A0D(this.A02)).A02() || z) {
                c50307OLc.A01 = this;
                c50307OLc.A00 = 1;
                objA03 = A03(this, c50307OLc);
                if (objA03 != c0ay) {
                    searchPersistentStoreSync = this;
                }
                return c0ay;
            }
            return Boolean.valueOf(z2);
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            zA1U = c50307OLc.A04;
            searchPersistentStoreSync = (SearchPersistentStoreSync) c50307OLc.A01;
            C0AX.A01(objA03);
            boolean zA1U2 = AnonymousClass001.A1U(objA03);
            if (zA1U && zA1U2) {
                GL1 gl1 = (GL1) C273418w.A0D(searchPersistentStoreSync.A02);
                long jA00 = C273418w.A00(gl1.A01);
                C28051Cd c28051Cd = C1DM.A4V;
                C48c c48cA0A = C273418w.A0A(gl1.A02);
                c48cA0A.CkB(c28051Cd, jA00);
                c48cA0A.commit();
                GL1.A00(gl1);
            } else {
                z2 = false;
            }
            return Boolean.valueOf(z2);
        }
        searchPersistentStoreSync = (SearchPersistentStoreSync) c50307OLc.A01;
        C0AX.A01(objA03);
        zA1U = AnonymousClass001.A1U(objA03);
        c50307OLc.A01 = searchPersistentStoreSync;
        c50307OLc.A04 = zA1U;
        c50307OLc.A00 = 2;
        objA03 = A04(searchPersistentStoreSync, c50307OLc);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0096, code lost:
    
        if (r0 == r3) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C50307OLc c50307OLc;
        SearchPersistentStoreSync searchPersistentStoreSync;
        boolean zA1U;
        if (C50307OLc.A00(2, interfaceC09350Kg)) {
            c50307OLc = (C50307OLc) interfaceC09350Kg;
            int i = c50307OLc.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c50307OLc.A00 = i - Integer.MIN_VALUE;
            } else {
                c50307OLc = new C50307OLc(this, interfaceC09350Kg, 2);
            }
        }
        Object objA02 = c50307OLc.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c50307OLc.A00;
        boolean z2 = true;
        if (i2 == 0) {
            C0AX.A01(objA02);
            if (!((GL1) C273418w.A0D(this.A02)).A03() || z) {
                c50307OLc.A01 = this;
                c50307OLc.A00 = 1;
                objA02 = A02(this, c50307OLc);
                if (objA02 != c0ay) {
                    searchPersistentStoreSync = this;
                }
                return c0ay;
            }
            return Boolean.valueOf(z2);
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            zA1U = c50307OLc.A04;
            searchPersistentStoreSync = (SearchPersistentStoreSync) c50307OLc.A01;
            C0AX.A01(objA02);
            boolean zA1U2 = AnonymousClass001.A1U(objA02);
            if (zA1U && zA1U2) {
                GL1 gl1 = (GL1) C273418w.A0D(searchPersistentStoreSync.A02);
                C33904Fxt c33904Fxt = (C33904Fxt) C273418w.A0D(gl1.A04);
                long jA00 = C273418w.A00(gl1.A01);
                C28051Cd c28051Cd = C1DM.A4U;
                C48c c48cA0A = C273418w.A0A(c33904Fxt.A00);
                c48cA0A.CkB(c28051Cd, jA00);
                c48cA0A.commit();
                GL1.A00(gl1);
            } else {
                z2 = false;
            }
            return Boolean.valueOf(z2);
        }
        searchPersistentStoreSync = (SearchPersistentStoreSync) c50307OLc.A01;
        C0AX.A01(objA02);
        zA1U = AnonymousClass001.A1U(objA02);
        c50307OLc.A01 = searchPersistentStoreSync;
        c50307OLc.A04 = zA1U;
        c50307OLc.A00 = 2;
        objA02 = A01(searchPersistentStoreSync, c50307OLc);
    }

    public final void A07(Function0 function0) {
        if (((GL1) C273418w.A0D(this.A02)).A02() && ((GL1) C273418w.A0D(this.A02)).A03()) {
            function0.invoke();
            return;
        }
        Integer num = this.A08;
        Integer num2 = C0RG.A00;
        if (num != num2) {
            C34437GRw.A03(A00(this), "foreground");
            this.A08 = num2;
            AbstractC42681u7.A02(null, null, new C22471AmB(function0, (InterfaceC09350Kg) null, this, 11), AbstractC43061un.A02(AbstractC43031uk.A02(num2)), 3);
        }
    }
}
