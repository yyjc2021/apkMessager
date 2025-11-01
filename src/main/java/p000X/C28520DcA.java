package p000X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.DcA */
/* loaded from: classes6.dex */
public final class C28520DcA implements C4LW {

    /* renamed from: $t */
    public final int f1386$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C28520DcA(int i, Object obj, Object obj2, Object obj3) {
        this.f1386$t = i;
        this.A01 = obj3;
        this.A00 = obj;
        this.A02 = obj2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        Function0 function0;
        switch (this.f1386$t) {
            case 0:
                C24750yX.A0G(th, 0);
                Object obj = !(th instanceof CancellationException) ? this.A01 : this.A00;
                function0 = (Function0) obj;
                function0.invoke();
                break;
            case 1:
                C24750yX.A0G(th, 0);
                th.printStackTrace();
                break;
            case 2:
                C24750yX.A0G(th, 0);
                C18960nH.A0Q("CommunityHighlightsContentQueryUtil", th, "CommunityHighlightsContentQuery graphql failed");
                function0 = (Function0) obj;
                function0.invoke();
                break;
            case 3:
                AbstractC22352AkD.A1R(this.A00);
                C26189CXi c26189CXi = (C26189CXi) this.A02;
                AbstractC22358AkJ.A12(c26189CXi.A00, c26189CXi.A0B, 2132023306);
                break;
            case 4:
                C24750yX.A0G(th, 0);
                function0 = (Function0) this.A01;
                if (function0 == null) {
                }
                function0.invoke();
                break;
            case 5:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("HighlightsTabComposerMessageSender", "Send message failure", th);
                InterfaceC30145EAf interfaceC30145EAf = ((DWs) this.A02).A0B;
                if (interfaceC30145EAf != null) {
                    interfaceC30145EAf.CFJ();
                    break;
                }
                break;
            case 6:
                C24750yX.A0G(th, 0);
                C120065lK.A02(AbstractC22358AkJ.A0i(((D9D) this.A02).A04), (MemoryViewModel) this.A01, null, 22L, false);
                C18960nH.A0J("MemoryViewerListenerImpl", CLJ.A07.message, th);
                break;
            case 7:
                C18960nH.A0E("FontSelectionComponentRepository", "Failed to load fonts for stories creation");
                C22380Akg.A09(this.A00, this.A02, AbstractC93754aD.A10(), 15);
                break;
            case 9:
                C24750yX.A0G(th, 0);
                ((AbstractC62992t9) this.A01).setException(th);
                break;
            case 10:
                D9E d9e = (D9E) this.A02;
                AbstractC22357AkI.A0G(d9e.A07).A00(d9e.A02, EnumC25923CJv.A02);
                break;
            case 12:
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                C51S c51s = (C51S) C273418w.A0D(((C27770D3f) this.A02).A05);
                UserKey userKey = ((User) this.A01).A0n;
                C24750yX.A0C(userKey);
                abstractC62992t9.set(C51S.A00(c51s, userKey));
                break;
            case 13:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("MarketplaceChatConsumerDisclosureDataFetcher", "Marketplace chat consumer disclosure data fetched failed", th);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:453:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C1CI c1ci;
        Runnable runnableC28701DfO;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht42;
        AbstractC62992t9 abstractC62992t9;
        Object objA00;
        HT4 ht4A0J2;
        Function0 function0;
        Function1 function1;
        String str;
        HT4 ht4A0J3;
        Integer num;
        Integer num2;
        HT4 ht4A0N;
        String strA0l;
        String strA0m;
        HT4 ht43;
        HT4 ht4A0J4;
        ThreadKey threadKey;
        Function1 function12;
        HT4 ht44;
        HT4 ht4A0F;
        HT4 ht4A0J5;
        String strA0t;
        String strA0t2;
        HT4 ht45;
        TreeJNI treeJNIA0L;
        switch (this.f1386$t) {
            case 0:
                C53928Qj7 c53928Qj7 = (C53928Qj7) obj;
                if (c53928Qj7 != null) {
                    Function1 function13 = (Function1) this.A02;
                    str = c53928Qj7.A05;
                    function1 = function13;
                    function1.invoke(str);
                    return;
                }
                function0 = (Function0) this.A01;
                function0.invoke();
                return;
            case 1:
                c1ci = (C1CI) this.A00;
                runnableC28701DfO = new RunnableC28701DfO((View) this.A01, (C24479BgS) this.A02);
                c1ci.A06(runnableC28701DfO);
                return;
            case 2:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                Function1 function14 = (Function1) this.A01;
                CTF ctf = (CTF) this.A02;
                D05 d05 = (D05) C273418w.A0D(ctf.A01);
                C24750yX.A0G(ctf.A00, 0);
                List listA0x = (abstractC1519679d == null || (ht43 = (HT4) abstractC1519679d.A03) == null || (ht4A0J4 = C18N.A0J(ht43, C23505BAw.class, -2066070598, 968009888)) == null) ? C17700kr.A00 : AbstractC165607oQ.A0x(ht4A0J4, C23504BAv.class, 1760946960, -450359766);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = listA0x.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                    C24750yX.A0F(ht4A0V);
                    HT4 ht4A0J6 = C18N.A0J(ht4A0V, C23503BAu.class, 3446944, 874690610);
                    if (ht4A0J6 != null && (ht4A0J3 = C18N.A0J(ht4A0V, C23497BAo.class, -599821866, 1286776138)) != null) {
                        int intValue = ht4A0J3.getIntValue(113114);
                        int intValue2 = ht4A0J3.getIntValue(-1354837162);
                        String strA0q = AbstractC22361AkM.A0q(ht4A0J6, C23502BAt.class, 954925063, -397966612);
                        ImmutableList immutableListA0c = ht4A0J6.A0c(-738997328, C23501BAs.class, -888069814);
                        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                        Iterator<E> it2 = immutableListA0c.iterator();
                        while (it2.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                            C23508BAz c23508BAz = (C23508BAz) AbstractC165607oQ.A0H(ht4A0V2, C23508BAz.class, 175093831, 28834457);
                            ImmutableList immutableListA0c2 = ht4A0V2.A0c(1048094064, C23500BAr.class, -2008317260);
                            ArrayList arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0c2);
                            Iterator<E> it3 = immutableListA0c2.iterator();
                            while (it3.hasNext()) {
                                arrayListA0y2.add(AbstractC165607oQ.A0H(AbstractC93734aB.A0V(it3), C23508BAz.class, 175093831, 28834457));
                            }
                            List listA00 = D05.A00(d05, c23508BAz, arrayListA0y2);
                            if (listA00 != null) {
                                arrayListA0y.add(listA00);
                            }
                        }
                        ArrayList arrayListA1T = AnonymousClass177.A1T(arrayListA0y);
                        CM7 cm7 = (CM7) ht4A0J3.A0h(CM7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3530753);
                        int iOrdinal = cm7 == null ? -1 : cm7.ordinal();
                        if (iOrdinal == 3) {
                            num = C0RG.A00;
                        } else if (iOrdinal == 2) {
                            num = C0RG.A01;
                        } else if (iOrdinal != 1) {
                            C18960nH.A0N("CommunityHighlightsContentQueryToGalleryParser", "parseGalleryItemSizeFromItemLayout got invalid size %s", cm7);
                            num = C0RG.A00;
                        } else {
                            num = C0RG.A0C;
                        }
                        int size = arrayListA1T.size();
                        if (size > 1) {
                            num2 = num == C0RG.A0C ? C0RG.A0N : C0RG.A01;
                            ht4A0N = AbstractC22360AkL.A0N(ht4A0J6, C23499BAq.class, -1422944994, 1550314696);
                            if (ht4A0N != null) {
                                strA0l = ht4A0N.A0l();
                                strA0m = ht4A0N.A0m();
                                HT4 ht46 = (HT4) ht4A0N.A0P(C23498BAp.class, 137104576);
                                String strA0n = ht46 != null ? ht46.A0n() : null;
                                arrayListA0t.add(new BRP(num2, num, C0RG.A00, ht4A0J6.hasFieldValue(1932333101) ? AbstractC22360AkL.A0n(ht4A0J6.getTimeValue(1932333101)) : null, strA0l, strA0m, strA0n, strA0q, ht4A0J6.A0o(), ht4A0J6.A0m(), arrayListA1T, intValue, intValue2));
                            } else {
                                strA0l = null;
                                strA0m = null;
                            }
                            arrayListA0t.add(new BRP(num2, num, C0RG.A00, ht4A0J6.hasFieldValue(1932333101) ? AbstractC22360AkL.A0n(ht4A0J6.getTimeValue(1932333101)) : null, strA0l, strA0m, strA0n, strA0q, ht4A0J6.A0o(), ht4A0J6.A0m(), arrayListA1T, intValue, intValue2));
                        } else if (size == 1) {
                            ht4A0N = AbstractC22360AkL.A0N(ht4A0J6, C23499BAq.class, -1422944994, 1550314696);
                            if (ht4A0N != null) {
                            }
                            arrayListA0t.add(new BRP(num2, num, C0RG.A00, ht4A0J6.hasFieldValue(1932333101) ? AbstractC22360AkL.A0n(ht4A0J6.getTimeValue(1932333101)) : null, strA0l, strA0m, strA0n, strA0q, ht4A0J6.A0o(), ht4A0J6.A0m(), arrayListA1T, intValue, intValue2));
                        } else if (strA0q != null && AbstractC22353AkE.A1Z(strA0q)) {
                            num2 = C0RG.A0C;
                            ht4A0N = AbstractC22360AkL.A0N(ht4A0J6, C23499BAq.class, -1422944994, 1550314696);
                            if (ht4A0N != null) {
                            }
                            arrayListA0t.add(new BRP(num2, num, C0RG.A00, ht4A0J6.hasFieldValue(1932333101) ? AbstractC22360AkL.A0n(ht4A0J6.getTimeValue(1932333101)) : null, strA0l, strA0m, strA0n, strA0q, ht4A0J6.A0o(), ht4A0J6.A0m(), arrayListA1T, intValue, intValue2));
                        }
                    }
                }
                BQ7 bq7A00 = AbstractC26316CbP.A00(arrayListA0t);
                BR0 br0 = new BR0();
                br0.A00 = bq7A00;
                br0.A01 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                str = br0;
                function1 = function14;
                function1.invoke(str);
                return;
            case 3:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht44 = (HT4) abstractC1519679d2.A03) == null || (ht4A0F = AbstractC165607oQ.A0F(ht44, BBE.class, -1415784627)) == null || (ht4A0J5 = C18N.A0J(ht4A0F, BBD.class, -331141303, -1658522927)) == 0 || (strA0t = ht4A0J5.A0t(-1679569615)) == null || AbstractC18130li.A0Q(strA0t) || (strA0t2 = ht4A0J5.A0t(278118624)) == null || AbstractC18130li.A0Q(strA0t2)) {
                    AbstractC22352AkD.A1R(this.A00);
                    C26189CXi c26189CXi = (C26189CXi) this.A02;
                    AbstractC22358AkJ.A12(c26189CXi.A00, c26189CXi.A0B, 2132023306);
                    return;
                } else {
                    function12 = (Function1) this.A01;
                    threadKey = ht4A0J5;
                    function12.invoke(threadKey);
                    return;
                }
            case 4:
                ThreadKey threadKey2 = (ThreadKey) obj;
                if (threadKey2 != null) {
                    C27859DAp c27859DAp = (C27859DAp) this.A02;
                    Function1 function15 = (Function1) this.A00;
                    c27859DAp.A0F = threadKey2;
                    function12 = function15;
                    threadKey = threadKey2;
                    function12.invoke(threadKey);
                    return;
                }
                function0 = (Function0) this.A01;
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            case 5:
                C64802wd c64802wd = (C64802wd) obj;
                DWs dWs = (DWs) this.A02;
                DWs.A03(dWs);
                if (c64802wd != null) {
                    DWs.A02((FbUserSession) this.A00, dWs, c64802wd.A00, (InterfaceC164647mX) this.A01);
                    return;
                }
                return;
            case 6:
                D9D.A01((FbUserSession) this.A00, (MemoryViewModel) this.A01, (D9D) this.A02, AbstractC22356AkH.A0V(obj));
                return;
            case 7:
                List listA0x2 = AbstractC22355AkG.A0x(obj);
                List list = (List) this.A01;
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA0x2);
                int i = 0;
                for (Object obj2 : listA0x2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    AbstractC22356AkH.A1V(list.get(i), obj2, arrayListA1R);
                    i = i2;
                }
                JTQ jtq = (JTQ) this.A02;
                jtq.A00 = arrayListA1R;
                C22380Akg.A09(this.A00, jtq, AbstractC93754aD.A10(), 16);
                return;
            case 8:
                List list2 = (List) obj;
                if (list2 != null) {
                    int size2 = list2.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        List list3 = (List) list2.get(i3);
                        if (list3 != null) {
                            C18N.A1N(((C28565Dct) AbstractC22352AkD.A0o(this.A00, i3)).A03.A0n.f3830id, (Map) this.A01, list3.size());
                        }
                    }
                    B62 b62 = (B62) this.A02;
                    c1ci = b62.A01;
                    if (c1ci == null) {
                        C24750yX.A0O("threadUtil");
                        throw C0RU.createAndThrow();
                    }
                    runnableC28701DfO = new RunnableC28815DhE(b62, (List) this.A00, (Map) this.A01);
                    c1ci.A06(runnableC28701DfO);
                    return;
                }
                return;
            case 9:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                String strA0t3 = null;
                if (abstractC1519679d3 != null && (ht42 = (HT4) abstractC1519679d3.A03) != null) {
                    HT4 ht4A0J7 = C18N.A0J(ht42, BC5.class, -576311147, -1728237189);
                    B83 b83 = (ht4A0J7 == null || (ht4A0J2 = C18N.A0J(ht4A0J7, BC4.class, 110327241, 30739015)) == null) ? null : (B83) AbstractC165607oQ.A0H(ht4A0J2, B83.class, -706587201, 314570322);
                    TreeJNI treeJNIA0L2 = ht42.A0L(-576311147, BC5.class, -1728237189);
                    if (treeJNIA0L2 != null && AbstractC22353AkE.A1X(treeJNIA0L2) && b83 != null) {
                        CompositeThreadThemeInfo compositeThreadThemeInfoA00 = AbstractC34239GEh.A00(b83);
                        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05((Context) this.A00, 66203);
                        abstractC62992t9 = (AbstractC62992t9) this.A01;
                        objA00 = C113965Wh.A00(migColorScheme, compositeThreadThemeInfoA00);
                        abstractC62992t9.set(objA00);
                        return;
                    }
                }
                AbstractC62992t9 abstractC62992t92 = (AbstractC62992t9) this.A01;
                if (abstractC1519679d3 != null && (ht4 = (HT4) abstractC1519679d3.A03) != null && (ht4A0J = C18N.A0J(ht4, BC5.class, -576311147, -1728237189)) != null) {
                    strA0t3 = ht4A0J.A0t(-1938755376);
                }
                abstractC62992t92.setException(C18O.A0W("Failed to create custom theme from file handle: ", strA0t3));
                return;
            case 10:
                if (AnonymousClass001.A1U(obj)) {
                    D9E d9e = (D9E) this.A02;
                    MutableLiveData mutableLiveData = d9e.A04;
                    List list4 = (List) mutableLiveData.getValue();
                    if (list4 == null) {
                        list4 = C17700kr.A00;
                    }
                    d9e.A0F.addAll(list4);
                    C27606CyT c27606CyTA00 = D9E.A00(d9e);
                    FbUserSession fbUserSession = d9e.A06;
                    int size3 = list4.size();
                    Iterator it4 = list4.iterator();
                    long j = 0;
                    while (it4.hasNext()) {
                        j += ((MediaItem) it4.next()).A05;
                    }
                    C24750yX.A0G(fbUserSession, 0);
                    int i4 = c27606CyTA00.A00 + size3;
                    c27606CyTA00.A00 = i4;
                    c27606CyTA00.A02 += j;
                    Long l = c27606CyTA00.A04;
                    if (l != null) {
                        AbstractC93744aC.A0O(c27606CyTA00.A05).flowAnnotate(l.longValue(), "NUM_ATTACHMENTS_DELETED", i4);
                    }
                    long j2 = c27606CyTA00.A02;
                    Long l2 = c27606CyTA00.A04;
                    if (l2 != null) {
                        AbstractC93744aC.A0O(c27606CyTA00.A05).flowAnnotate(l2.longValue(), "DISK_SPACE_FREED_BYTES", j2);
                    }
                    AbstractC22357AkI.A0G(d9e.A07).A00(d9e.A02, list4.size() < AbstractC22359AkK.A05((List) d9e.A03.getValue()) ? EnumC25923CJv.A05 : EnumC25923CJv.A04);
                    AbstractC22357AkI.A0G(d9e.A07).A00(mutableLiveData, AnonymousClass001.A0t());
                    d9e.A04((Function0) this.A00);
                    function0 = (Function0) this.A01;
                    if (function0 == null) {
                    }
                    function0.invoke();
                    return;
                }
                return;
            case 11:
                long jA0G = AbstractC12100Xa.A0G(AbstractC22355AkG.A0y(obj).values());
                C7D c7d = (C7D) this.A02;
                long jA06 = ((C119605kR) C273418w.A0D(c7d.A00)).A00.A06();
                ((AbstractC26205CYm) c7d).A00 = ((jA06 >= 1000000000 ? (long) (Math.pow(2.0d, Math.ceil(Math.log(jA06 / 1.0E9d) / AbstractC23480vA.A00)) * 1.0E9d) : 1000000000L) - ((C119605kR) C273418w.A0D(c7d.A00)).A01()) - jA0G;
                function0 = (Function0) this.A01;
                function0.invoke();
                return;
            case 12:
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                if (obj != null) {
                    abstractC62992t9.set(obj);
                    return;
                }
                C51S c51s = (C51S) C273418w.A0D(((C27770D3f) this.A02).A05);
                UserKey userKey = ((User) this.A01).A0n;
                C24750yX.A0C(userKey);
                objA00 = C51S.A00(c51s, userKey);
                abstractC62992t9.set(objA00);
                return;
            default:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d4, 0);
                HT4 ht47 = (HT4) abstractC1519679d4.A03;
                if (ht47 != null && (ht45 = (HT4) ht47.A0V(BNA.class, -1057398206)) != null && (treeJNIA0L = ht45.A0L(-1034417714, BN9.class, -1953631063)) != null) {
                    CUM cum = (CUM) this.A02;
                    Function0 function02 = (Function0) this.A01;
                    if (!treeJNIA0L.getBooleanValue(1223073049)) {
                        CRi cRi = (CRi) C273418w.A0D(cum.A02);
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                        FbUserSession fbUserSession2 = cRi.A00;
                        GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(anonymousClass067, ((FbUserSessionImpl) fbUserSession2).A02, "user_id"), graphQlQueryParamSetA0U, "input");
                        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BN8.class, "MarketplaceConsumerDisclosureSetDidSeeDisclosureMutation", null, "input", "fbandroid", 544421084, 128, 1317363514L, 1317363514L, false, true));
                        C1OB c1obA02 = C1O9.A02(fbUserSession2);
                        AbstractC93734aB.A1N(c99824lLA02, 768532487015031L);
                        c1obA02.A04(c99824lLA02);
                        function02.invoke();
                    }
                }
                ((CUM) this.A02).A03.set(true);
                return;
        }
    }
}
