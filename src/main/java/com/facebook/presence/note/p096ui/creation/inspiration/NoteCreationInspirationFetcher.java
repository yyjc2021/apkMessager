package com.facebook.presence.note.p096ui.creation.inspiration;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AbstractC18180ln;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BM0;
import p000X.BM1;
import p000X.BM2;
import p000X.BM3;
import p000X.BM4;
import p000X.BW7;
import p000X.BW8;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C23787BLs;
import p000X.C23788BLt;
import p000X.C23789BLu;
import p000X.C23790BLv;
import p000X.C23791BLw;
import p000X.C23792BLx;
import p000X.C23793BLy;
import p000X.C23794BLz;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28996Dkm;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.CMA;
import p000X.EnumC56807SWp;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class NoteCreationInspirationFetcher {
    public FbUserSession A00;
    public C273418w A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:214:0x027c  */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v9, types: [X.BW8, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C28996Dkm c28996Dkm;
        int i;
        NoteCreationInspirationFetcher noteCreationInspirationFetcher;
        ?? A0y;
        HT4 ht4A0J;
        HT4 ht4A0O;
        String strA0t;
        BW7 bw7;
        String strA0t2;
        HT4 ht4A0J2;
        String strA0t3;
        HT4 ht4A0J3;
        String strA0k;
        HT4 ht4A0J4;
        String strA0k2;
        HT4 ht4A0J5;
        String strA0n;
        HT4 ht4A0N;
        String strA0o;
        String strA0l;
        Long lA0g;
        if (C28996Dkm.A00(2, interfaceC09350Kg)) {
            c28996Dkm = (C28996Dkm) interfaceC09350Kg;
            int i2 = c28996Dkm.A01;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c28996Dkm.A01 = i2 - Integer.MIN_VALUE;
            } else {
                c28996Dkm = new C28996Dkm(this, interfaceC09350Kg, 2);
            }
        }
        Object objA00 = c28996Dkm.A03;
        C0AY c0ay = C0AY.A02;
        int i3 = c28996Dkm.A01;
        if (i3 == 0) {
            C0AX.A01(objA00);
            C273418w.A0G(this.A01);
            FbUserSession fbUserSession = this.A00;
            i = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72340576554784287L) ? 10 : 7;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A05("max_items", AbstractC22352AkD.A0k(10));
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BM4.class, null, "MessengerNotesInspirationQuery", null, "fbandroid", null, 1399276405, 0, 4248536484L, 4248536484L, false, true));
            c84793wtA0F.A0B(300L);
            c84793wtA0F.A0C(300L);
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
            c28996Dkm.A02 = this;
            c28996Dkm.A00 = i;
            c28996Dkm.A01 = 1;
            objA00 = C5L7.A00(settableFutureA0T, c28996Dkm);
            if (objA00 == c0ay) {
                return c0ay;
            }
            noteCreationInspirationFetcher = this;
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            i = c28996Dkm.A00;
            noteCreationInspirationFetcher = (NoteCreationInspirationFetcher) c28996Dkm.A02;
            C0AX.A01(objA00);
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA00;
        C24750yX.A0F(abstractC1519679d);
        HT4 ht4 = (HT4) abstractC1519679d.A03;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, BM3.class, 267887657, -467095871)) == null) {
            A0y = C17700kr.A00;
        } else {
            ImmutableList immutableListA0c = ht4A0J.A0c(-351357661, BM2.class, -1577884824);
            A0y = AbstractC22356AkH.A0y(immutableListA0c);
            Iterator it = immutableListA0c.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                CMA cma = (CMA) ht4A0V.A0h(CMA.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1911562095);
                if (cma != null) {
                    int iOrdinal = cma.ordinal();
                    if (iOrdinal == 2) {
                        HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0V, BM1.class, -1427421344, -792757913, 820442814);
                        if (ht4A0O2 != null && (strA0t2 = ht4A0O2.A0t(-1927465350)) != null && (ht4A0J2 = C18N.A0J(ht4A0O2, BM0.class, 768356679, -1990729651)) != null && (strA0t3 = ht4A0J2.A0t(-2028672891)) != null && (ht4A0J3 = C18N.A0J(ht4A0J2, C23791BLw.class, -1466137445, -393335379)) != null && (strA0k = ht4A0J3.A0k()) != null && (ht4A0J4 = C18N.A0J(ht4A0J2, C23790BLv.class, 1926373109, 1315104456)) != null && (strA0k2 = ht4A0J4.A0k()) != null && (ht4A0J5 = C18N.A0J(ht4A0J2, C23788BLt.class, -58807444, -1474639588)) != null && (strA0n = ht4A0J5.A0n()) != null && (ht4A0N = AbstractC22360AkL.A0N(ht4A0J2, C23793BLy.class, -1559577924, -221729022)) != null && (strA0o = ht4A0N.A0o()) != null) {
                            TreeJNI treeJNIA0L = ht4A0J2.A0L(-1087772684, C23792BLx.class, -1506843341);
                            boolean booleanValue = treeJNIA0L != null ? treeJNIA0L.getBooleanValue(-733902135) : false;
                            long intValue = ht4A0J2.getIntValue(55068821);
                            ImmutableList immutableListA0c2 = ht4A0J2.A0c(3552281, C23794BLz.class, -1521549421);
                            ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c2);
                            Iterator it2 = immutableListA0c2.iterator();
                            while (it2.hasNext()) {
                                HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                                if (ht4A0V2.A0g(EnumC56807SWp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) == EnumC56807SWp.HIGHLIGHT_TIME_IN_MS && (strA0l = ht4A0V2.A0l()) != null && (lA0g = AbstractC18180ln.A0g(strA0l)) != null && intValue - lA0g.longValue() >= LocationComponentOptions.STALE_STATE_DELAY_MS) {
                                    arrayListA0y.add(lA0g);
                                }
                            }
                            MusicData musicData = new MusicData((Long) AbstractC12100Xa.A0a(arrayListA0y, 0), (Long) AbstractC12100Xa.A0a(arrayListA0y, 1), (Long) AbstractC12100Xa.A0a(arrayListA0y, 2), strA0k, strA0k2, strA0n, AbstractC22361AkM.A0r(ht4A0J2, C23789BLu.class, -386955096, 1095711991), strA0o, "", ht4A0J2.A0t(574178990), null, Long.parseLong(strA0t3), intValue, ht4A0J2.getBooleanValue(1630845353), booleanValue, false);
                            ?? bw8 = new BW8();
                            bw8.A00 = musicData;
                            bw8.A02 = strA0t2;
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("MUSIC");
                            sbA0k.append('-');
                            sbA0k.append(musicData.A01);
                            bw8.A01 = sbA0k.toString();
                            bw7 = bw8;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            A0y.add(bw7);
                        }
                    } else if (iOrdinal == 1) {
                        C273418w.A0G(noteCreationInspirationFetcher.A01);
                        if (C18N.A1X(C1CO.A05(noteCreationInspirationFetcher.A00), 72340576554784287L) && (ht4A0O = AbstractC22353AkE.A0O(ht4A0V, C23787BLs.class, -753398847, -118735416, -2145613186)) != null && (strA0t = ht4A0O.A0t(-968547798)) != null) {
                            BW7 bw72 = new BW7();
                            bw72.A00 = strA0t;
                            bw72.A01 = AbstractC10760Rg.A0b("EMOJI", strA0t, '-');
                            bw7 = bw72;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            A0y.add(bw7);
                        }
                    }
                }
            }
        }
        return AbstractC12100Xa.A0p(A0y, i);
    }
}
