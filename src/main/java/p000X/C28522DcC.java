package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.util.launchtimeline.LaunchTimelineHelper$ProfileParam;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.DcC */
/* loaded from: classes6.dex */
public final class C28522DcC implements C4LW {

    /* renamed from: $t */
    public final int f1387$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C28522DcC(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f1387$t = i;
        this.A01 = obj3;
        this.A03 = obj;
        this.A00 = j;
        this.A02 = obj2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) throws NumberFormatException {
        String str;
        switch (this.f1387$t) {
            case 0:
                C24750yX.A0G(th, 0);
                str = "GraphqlCustomizeThreadThemeFetcher";
                C18960nH.A0H(str, "Failed to validate fetched theme", th);
                ((AbstractC62992t9) this.A01).setException(th);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C18960nH.A0J("GraphqlCustomizeThreadThemeFetcher", "Failed to fetch thread themes", th);
                ((AbstractC62992t9) this.A01).setException(th);
                break;
            case 2:
                C24750yX.A0G(th, 0);
                str = "MsysCustomizeThreadThemeFetcher";
                C18960nH.A0H(str, "Failed to validate fetched theme", th);
                ((AbstractC62992t9) this.A01).setException(th);
                break;
            default:
                C34410GQa c34410GQa = (C34410GQa) this.A01;
                ((G9P) c34410GQa.A06.get()).A00(ECE.A00(112), AnonymousClass001.A0Z(th, "openFbProfileInAppBasedOnRam failed: ", AnonymousClass001.A0k()));
                C34410GQa.A02((FbUserSession) this.A03, (LaunchTimelineHelper$ProfileParam) this.A02, c34410GQa, this.A00);
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        Object next;
        AbstractC62992t9 abstractC62992t9;
        BTS bts;
        BOH boh;
        BC9 bc9A0w;
        HT4 ht4A0G;
        HT4 ht4A0N;
        B83 b83;
        Object objA00;
        BOH boh2;
        BC9 bc9A0w2;
        HT4 ht4A0G2;
        HT4 ht4A0N2;
        HT4 ht4A0K;
        Object next2;
        switch (this.f1387$t) {
            case 0:
                List listA0x = AbstractC22355AkG.A0x(obj);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C066307b c066307bA1J = AbstractC16250gj.A1J(listA0x);
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) this.A02;
                DZY dzy = (DZY) this.A03;
                Iterator it = c066307bA1J.iterator();
                while (it.hasNext()) {
                    int iA03 = AbstractC22352AkD.A03(it);
                    if (AbstractC22359AkK.A1Y(listA0x.get(iA03)) && (boh = (BOH) abstractC1519679d.A03) != null && (bc9A0w = boh.A0w()) != null && (ht4A0G = AbstractC165607oQ.A0G(AbstractC22354AkF.A0q(bc9A0w, BC8.class, -1594968133), iA03)) != null && (ht4A0N = AbstractC22353AkE.A0N(ht4A0G, BC7.class, -1511334365)) != null && (b83 = (B83) AbstractC165607oQ.A0H(ht4A0N, B83.class, -706587201, 314570322)) != null) {
                        CompositeThreadThemeInfo compositeThreadThemeInfoA00 = AbstractC34239GEh.A00(b83);
                        ThreadThemeInfo threadThemeInfo = compositeThreadThemeInfoA00.A00;
                        if (threadThemeInfo != null) {
                            C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
                            ThreadThemeInfo threadThemeInfoA00 = compositeThreadThemeInfoA00.A00();
                            C24750yX.A0C(threadThemeInfoA00);
                            c33291beA0Z.A01 = threadThemeInfoA00;
                            c33291beA0Z.A00 = threadThemeInfo;
                            objA00 = dzy.A04.CsK(c33291beA0Z.A00());
                        } else {
                            objA00 = compositeThreadThemeInfoA00.A00();
                        }
                        builderA0x.add(objA00);
                    }
                }
                ImmutableList immutableListBuild = builderA0x.build();
                C24750yX.A0F(immutableListBuild);
                long j = this.A00;
                Iterator<E> it2 = immutableListBuild.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((ThreadThemeInfo) next).A0S == j) {
                        }
                    } else {
                        next = null;
                    }
                }
                ThreadThemeInfo threadThemeInfo2 = (ThreadThemeInfo) next;
                if (threadThemeInfo2 == null) {
                    C56772gW c56772gW = new C56772gW();
                    c56772gW.A0S = -1L;
                    threadThemeInfo2 = new ThreadThemeInfo(c56772gW);
                }
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                bts = new BTS(threadThemeInfo2, immutableListBuild);
                break;
            case 1:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (boh2 = (BOH) abstractC1519679d2.A03) == null || (bc9A0w2 = boh2.A0w()) == null) {
                    C18960nH.A0G("GraphqlCustomizeThreadThemeFetcher", "Failed to fetch thread themes. Result is null");
                    ((AbstractC62992t9) this.A01).setException(AnonymousClass001.A0P("Failed to fetch thread themes. Result is null"));
                    return;
                }
                ArrayList arrayListA0y = AbstractC22356AkH.A0y(bc9A0w2.A0b(-1594968133, BC8.class));
                BC9 bc9A0w3 = boh2.A0w();
                if (bc9A0w3 != null) {
                    int iA01 = AbstractC22354AkF.A01(bc9A0w3);
                    if (Integer.valueOf(iA01) != null) {
                        C066307b c066307bA09 = AbstractC066207a.A09(0, iA01);
                        DZY dzy2 = (DZY) this.A03;
                        Iterator it3 = c066307bA09.iterator();
                        while (it3.hasNext()) {
                            int iA032 = AbstractC22352AkD.A03(it3);
                            SettableFuture settableFutureA0f = C18N.A0f();
                            String strA0v = null;
                            BC9 bc9A0w4 = boh2.A0w();
                            if (bc9A0w4 != null && (ht4A0G2 = AbstractC165607oQ.A0G(AbstractC22354AkF.A0q(bc9A0w4, BC8.class, -1594968133), iA032)) != null && (ht4A0N2 = AbstractC22353AkE.A0N(ht4A0G2, BC7.class, -1511334365)) != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0N2, B83.class, -706587201, 314570322)) != null) {
                                strA0v = ht4A0K.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(250), 549259248);
                            }
                            settableFutureA0f.set(Boolean.valueOf(!C24750yX.areEqual(strA0v, "AI_GENERATED_THEME") ? true : dzy2.A05));
                            arrayListA0y.add(settableFutureA0f);
                        }
                        C273418w.A0J(dzy2.A03, new C28522DcC(0, this.A00, dzy2, abstractC1519679d2, this.A01), C1E6.A01(arrayListA0y));
                        return;
                    }
                }
                throw AnonymousClass001.A0O();
            case 2:
                List listA0x2 = AbstractC22355AkG.A0x(obj);
                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                C066307b c066307bA1J2 = AbstractC16250gj.A1J(listA0x2);
                C32279F9e c32279F9e = (C32279F9e) this.A02;
                C150636zf c150636zf = (C150636zf) this.A03;
                Iterator it4 = c066307bA1J2.iterator();
                while (it4.hasNext()) {
                    int iA033 = AbstractC22352AkD.A03(it4);
                    if (AbstractC22359AkK.A1Y(listA0x2.get(iA033))) {
                        builderA0x2.add((Object) AbstractC114135Xg.A01((C0C9) C273418w.A0D(c150636zf.A01), c32279F9e, iA033));
                    }
                }
                ImmutableList immutableListBuild2 = builderA0x2.build();
                C24750yX.A0F(immutableListBuild2);
                long j2 = this.A00;
                Iterator<E> it5 = immutableListBuild2.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        next2 = it5.next();
                        if (((ThreadThemeInfo) next2).A0S == j2) {
                        }
                    } else {
                        next2 = null;
                    }
                }
                ThreadThemeInfo threadThemeInfo3 = (ThreadThemeInfo) next2;
                if (threadThemeInfo3 == null) {
                    C56772gW c56772gW2 = new C56772gW();
                    c56772gW2.A0S = -1L;
                    threadThemeInfo3 = new ThreadThemeInfo(c56772gW2);
                }
                MigColorScheme migColorScheme = (MigColorScheme) AbstractC93744aC.A0f(((CRP) C273418w.A0D(c150636zf.A03)).A00, 66203);
                ArrayList<ThreadThemeInfo> arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it6 = immutableListBuild2.iterator();
                while (it6.hasNext()) {
                    Object next3 = it6.next();
                    if (!((ThreadThemeInfo) next3).A0n) {
                        arrayListA0t.add(next3);
                    }
                }
                LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0t));
                for (ThreadThemeInfo threadThemeInfo4 : arrayListA0t) {
                    Long lValueOf = Long.valueOf(threadThemeInfo4.A0S);
                    C33291be c33291beA0Z2 = AbstractC22352AkD.A0Z();
                    c33291beA0Z2.A01 = threadThemeInfo4;
                    c33291beA0Z2.A00 = threadThemeInfo4;
                    linkedHashMapA0s.put(lValueOf, c33291beA0Z2);
                }
                ArrayList<ThreadThemeInfo> arrayListA0t2 = AnonymousClass001.A0t();
                Iterator<E> it7 = immutableListBuild2.iterator();
                while (it7.hasNext()) {
                    Object next4 = it7.next();
                    ThreadThemeInfo threadThemeInfo5 = (ThreadThemeInfo) next4;
                    if (threadThemeInfo5.A0n || C24750yX.areEqual(threadThemeInfo5.BLV(), "MSGR_CUSTOM_THEME")) {
                        if (linkedHashMapA0s.containsKey(Long.valueOf(threadThemeInfo5.A0S))) {
                            arrayListA0t2.add(next4);
                        }
                    }
                }
                for (ThreadThemeInfo threadThemeInfo6 : arrayListA0t2) {
                    C33291be c33291be = (C33291be) linkedHashMapA0s.get(Long.valueOf(threadThemeInfo6.A0S));
                    if (c33291be != null) {
                        String strAZN = threadThemeInfo6.AZN();
                        if (C24750yX.areEqual(strAZN, EnumC84453wE.A03.text)) {
                            c33291be.A01 = threadThemeInfo6;
                        } else if (C24750yX.areEqual(strAZN, EnumC84453wE.A02.text)) {
                            c33291be.A00 = threadThemeInfo6;
                        }
                    }
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA0s);
                while (itA10.hasNext()) {
                    builder.add(migColorScheme.CsK(((C33291be) C18P.A0g(itA10)).A00()));
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                bts = new BTS(threadThemeInfo3, immutableListA01);
                break;
            default:
                Boolean bool = (Boolean) obj;
                C34410GQa c34410GQa = (C34410GQa) this.A01;
                ((G9P) c34410GQa.A06.get()).A00(ECE.A00(112), AnonymousClass001.A0Z(bool, "openFbProfileInAppBasedOnRam result: ", AnonymousClass001.A0k()));
                if (bool.booleanValue()) {
                    return;
                }
                C34410GQa.A02((FbUserSession) this.A03, (LaunchTimelineHelper$ProfileParam) this.A02, c34410GQa, this.A00);
                return;
        }
        abstractC62992t9.set(bts);
    }
}
