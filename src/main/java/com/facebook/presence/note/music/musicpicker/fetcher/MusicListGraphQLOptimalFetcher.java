package com.facebook.presence.note.music.musicpicker.fetcher;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC44809L6o;
import p000X.AbstractC56223RyW;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass177;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1OB;
import p000X.C23650BGl;
import p000X.C23651BGm;
import p000X.C23652BGn;
import p000X.C23653BGo;
import p000X.C23654BGp;
import p000X.C23655BGq;
import p000X.C23656BGr;
import p000X.C23657BGs;
import p000X.C23658BGt;
import p000X.C24750yX;
import p000X.C27185CqG;
import p000X.C273418w;
import p000X.C27455CvO;
import p000X.C28997Dkn;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.EnumC94414bQ;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MusicListGraphQLOptimalFetcher {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C27455CvO A03;
    public String A04;
    public List A05;
    public boolean A06;
    public String A07;

    /* JADX WARN: Removed duplicated region for block: B:162:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        C28997Dkn c28997Dkn;
        long jA0B;
        MusicListGraphQLOptimalFetcher musicListGraphQLOptimalFetcher;
        HT4 ht4A0J;
        ImmutableList immutableListA0x;
        C27185CqG c27185CqG;
        short s;
        String strA0t;
        HT4 ht4;
        String strA0k;
        HT4 ht4A0J2;
        String strA0k2;
        HT4 ht4A0J3;
        String strA0n;
        HT4 ht4A0J4;
        String strA0o;
        String str4;
        String str5 = str3;
        if (C28997Dkn.A00(8, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i2 = c28997Dkn.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 8);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i3 = c28997Dkn.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            C27455CvO c27455CvO = this.A03;
            C273418w.A0C(c27455CvO.A00).markerStart(5512646);
            C273418w.A0C(c27455CvO.A00).markerPoint(5512646, "music_list_optimal_fetch_start");
            C27185CqG c27185CqG2 = (C27185CqG) C273418w.A0D(this.A02);
            FbUserSession fbUserSession = this.A00;
            C273418w.A0C(c27185CqG2.A01).markerStart(913384463);
            Integer num = (str3 == null || str5.length() == 0) ? C0RG.A00 : C0RG.A01;
            C27185CqG c27185CqG3 = (C27185CqG) C273418w.A0D(this.A02);
            C24750yX.A0G(str, 1);
            QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c27185CqG3.A01);
            String strA00 = AbstractC44809L6o.A00(46);
            quickPerformanceLoggerA0C.markerAnnotate(913384463, strA00, str);
            C273418w.A0C(((C27185CqG) C273418w.A0D(this.A02)).A01).markerAnnotate(913384463, "context", num.intValue() != 0 ? 2 : 1);
            QuickPerformanceLogger quickPerformanceLoggerA0C2 = C273418w.A0C(((C27185CqG) C273418w.A0D(this.A02)).A01);
            String strA002 = C18M.A00(525);
            quickPerformanceLoggerA0C2.markerAnnotate(913384463, strA002, i);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            this.A04 = str;
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, z ? this.A07 : null, "end_cursor");
            C06T.A00(c06tA0Q, AbstractC22352AkD.A0k(i), strA002);
            C24750yX.A0G(str2, 0);
            C06T.A00(c06tA0Q, str2, "product");
            C06T.A00(c06tA0Q, str5, "search_text");
            if (str2.equals("MSGR_NOTES")) {
                AbstractC165617oR.A19(this.A01, fbUserSession, 0);
                jA0B = C18N.A0B(C1CO.A03(), 72622051531424698L);
            } else {
                jA0B = 86400;
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "params");
            graphQlQueryParamSetA0U.A06(strA00, str);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23658BGt.class, null, "FetchMessengerMusicPickerOptimalQuery", null, "fbandroid", null, 2117221609, 0, 1328516585L, 1328516585L, false, true));
            c84793wtA0F.A0B(jA0B);
            c84793wtA0F.A0C(jA0B);
            C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
            C273418w.A0C(((C27185CqG) C273418w.A0D(this.A02)).A01).markerPoint(913384463, "local_fetch_issued");
            C273418w.A0C(((C27185CqG) C273418w.A0D(this.A02)).A01).markerPoint(913384463, "server_request_issued");
            SettableFuture settableFutureA06 = c1obA0M.A06(c84793wtA0F);
            c28997Dkn.A01 = this;
            c28997Dkn.A02 = str5;
            c28997Dkn.A00 = 1;
            objA00 = C5L7.A00(settableFutureA06, c28997Dkn);
            if (objA00 == c0ay) {
                return c0ay;
            }
            musicListGraphQLOptimalFetcher = this;
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            str5 = (String) c28997Dkn.A02;
            musicListGraphQLOptimalFetcher = (MusicListGraphQLOptimalFetcher) c28997Dkn.A01;
            C0AX.A01(objA00);
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA00;
        HT4 ht42 = (HT4) abstractC1519679d.A03;
        if (ht42 != null) {
            ht4A0J = C18N.A0J(ht42, C23657BGs.class, -612075453, -1054519812);
            immutableListA0x = ht4A0J != null ? AbstractC165607oQ.A0x(ht4A0J, C23656BGr.class, 109620734, -1558299761) : null;
            if (immutableListA0x != null) {
                musicListGraphQLOptimalFetcher.A03.A00();
                C273418w.A0C(((C27185CqG) C273418w.A0D(musicListGraphQLOptimalFetcher.A02)).A01).markerEnd(913384463, (short) 3);
                str4 = "SongList from GraphQL is null";
            } else {
                List listA0m = AbstractC12100Xa.A0m(AbstractC165607oQ.A0x(ht4A0J, C23656BGr.class, 109620734, -1558299761));
                HT4 ht43 = (HT4) ht4A0J.A0S(C23650BGl.class, -1122849560);
                musicListGraphQLOptimalFetcher.A07 = ht43 != null ? ht43.A0t(-77796550) : null;
                TreeJNI treeJNIA0S = ht4A0J.A0S(C23650BGl.class, -1122849560);
                musicListGraphQLOptimalFetcher.A06 = treeJNIA0S != null ? AbstractC22353AkE.A1Y(treeJNIA0S) : false;
                C27455CvO c27455CvO2 = musicListGraphQLOptimalFetcher.A03;
                C273418w.A0C(c27455CvO2.A00).markerPoint(5512646, "music_list_optimal_fetch_succeed");
                C273418w.A0C(c27455CvO2.A00).markerEnd(5512646, (short) 2);
                C273418w.A0C(((C27185CqG) C273418w.A0D(musicListGraphQLOptimalFetcher.A02)).A01).markerAnnotate(913384463, C18M.A00(564), listA0m.size());
                C27185CqG c27185CqG4 = (C27185CqG) C273418w.A0D(musicListGraphQLOptimalFetcher.A02);
                String strValueOf = String.valueOf(musicListGraphQLOptimalFetcher.A07);
                C24750yX.A0G(strValueOf, 1);
                C273418w.A0C(c27185CqG4.A01).markerAnnotate(913384463, "end_cursor", strValueOf);
                C273418w.A0C(((C27185CqG) C273418w.A0D(musicListGraphQLOptimalFetcher.A02)).A01).markerAnnotate(913384463, AbstractC56223RyW.A00(157), musicListGraphQLOptimalFetcher.A06);
                EnumC94414bQ enumC94414bQ = abstractC1519679d.A01;
                if (enumC94414bQ == EnumC94414bQ.A06 || enumC94414bQ == EnumC94414bQ.A07) {
                    c27185CqG = (C27185CqG) C273418w.A0D(musicListGraphQLOptimalFetcher.A02);
                    C273418w.A0C(c27185CqG.A01).markerPoint(913384463, "server_query_finished");
                    s = 27;
                } else {
                    c27185CqG = (C27185CqG) C273418w.A0D(musicListGraphQLOptimalFetcher.A02);
                    C273418w.A0C(c27185CqG.A01).markerPoint(913384463, "local_data_fetched");
                    s = 26;
                }
                c27185CqG.A00 = s;
                if (!listA0m.isEmpty()) {
                    boolean z2 = !(str5 == null || str5.length() == 0);
                    List list = musicListGraphQLOptimalFetcher.A05;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C18N.A1R(arrayListA1R, ((MusicData) it.next()).A01);
                    }
                    Set setA0x = AbstractC12100Xa.A0x(arrayListA1R);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj : listA0m) {
                        if (!AbstractC12100Xa.A15(setA0x, AbstractC22358AkJ.A0t(((HT4) obj).A0t(1025801609)))) {
                            arrayListA0t.add(obj);
                        }
                    }
                    Iterator it2 = arrayListA0t.iterator();
                    while (it2.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                        String str6 = musicListGraphQLOptimalFetcher.A04;
                        if (str6 != null && (strA0t = ht4A0V.A0t(1025801609)) != null && (ht4 = (HT4) ht4A0V.A0Q(C23655BGq.class, -602182990)) != null && (strA0k = ht4.A0k()) != null && (ht4A0J2 = C18N.A0J(ht4A0V, C23654BGp.class, -2060497896, 1043730340)) != null && (strA0k2 = ht4A0J2.A0k()) != null && (ht4A0J3 = C18N.A0J(ht4A0V, C23651BGm.class, -58807444, 1892959584)) != null && (strA0n = ht4A0J3.A0n()) != null && (ht4A0J4 = C18N.A0J(ht4A0V, C23653BGo.class, -1559577924, 225167976)) != null && (strA0o = ht4A0J4.A0o()) != null) {
                            ImmutableList immutableListA0Y = ht4A0V.A0Y(357304895);
                            C24750yX.A0C(immutableListA0Y);
                            Number number = (Number) AbstractC12100Xa.A0a(immutableListA0Y, 0);
                            Long lA0b = number != null ? C18O.A0b(number) : null;
                            ImmutableList immutableListA0Y2 = ht4A0V.A0Y(357304895);
                            C24750yX.A0C(immutableListA0Y2);
                            Number number2 = (Number) AbstractC12100Xa.A0a(immutableListA0Y2, 1);
                            Long lA0b2 = number2 != null ? C18O.A0b(number2) : null;
                            ImmutableList immutableListA0Y3 = ht4A0V.A0Y(357304895);
                            C24750yX.A0C(immutableListA0Y3);
                            Number number3 = (Number) AbstractC12100Xa.A0a(immutableListA0Y3, 2);
                            musicListGraphQLOptimalFetcher.A05.add(new MusicData(lA0b, lA0b2, number3 != null ? C18O.A0b(number3) : null, strA0k, strA0k2, strA0n, AbstractC22361AkM.A0r(ht4A0V, C23652BGn.class, -386955096, -666916519), strA0o, str6, ht4A0V.A0t(574178990), ht4A0V.A0t(-1463088713), Long.parseLong(strA0t), ht4A0V.getIntValue(-478065615), ht4A0V.getBooleanValue(1630845353), ht4A0V.getBooleanValue(1988432185), z2));
                        }
                    }
                    return AbstractC12100Xa.A0m(musicListGraphQLOptimalFetcher.A05);
                }
                c27455CvO2.A00();
                str4 = "SongList from GraphQL is empty";
            }
            C18960nH.A0E("MusicListGraphQLOptimalFetcher", str4);
            return C17700kr.A00;
        }
        ht4A0J = null;
        if (immutableListA0x != null) {
        }
        C18960nH.A0E("MusicListGraphQLOptimalFetcher", str4);
        return C17700kr.A00;
    }

    public final void A01() {
        this.A07 = null;
        this.A06 = false;
        this.A04 = null;
        this.A05 = AnonymousClass001.A0t();
        C273418w.A0C(((C27185CqG) C273418w.A0D(this.A02)).A01).markerEnd(913384463, (short) 4);
    }
}
