package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.musicpicker.models.MusicLyricsLineModel;
import com.facebook.musicpicker.models.MusicLyricsLineWordOffsetsModel;
import com.facebook.stash.core.FileStash;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Future;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Qm2 {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public Object A05;
    public Set A06;
    public ConcurrentMap A07;
    public FileStash A08;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean] */
    public static final C52534Pp1 A00(FbUserSession fbUserSession, C31438Emd c31438Emd, String str) {
        HT4 ht4;
        String strA0k;
        ImmutableList immutableListA01;
        int type;
        ?? A0Q = C24750yX.A0Q(0, fbUserSession, str);
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList.m410of();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ImmutableList immutableListA0c = c31438Emd.A0c(102977279, C31437Emc.class, 611880969);
        C24750yX.A0C(immutableListA0c);
        int size = immutableListA0c.size();
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (i < size) {
            HT4 ht42 = (HT4) immutableListA0c.get(i);
            if (ht42 != null && (ht4 = (HT4) ht42.A0L(3321844, C31435Ema.class, -1243584096)) != null && (strA0k = ht4.A0k()) != null) {
                int iCodePointCount = strA0k.codePointCount(0, strA0k.length());
                ImmutableList.Builder builder2 = ImmutableList.builder();
                ImmutableList immutableListA0c2 = ht42.A0c(108130827, C31436Emb.class, -1491939243);
                C24750yX.A0C(immutableListA0c2);
                C4GG c4ggA0e = C18N.A0e(immutableListA0c2);
                while (c4ggA0e.hasNext()) {
                    TreeJNI treeJNI = (TreeJNI) C18N.A0o(c4ggA0e);
                    int intValue = treeJNI.getIntValue(-1532887371);
                    int intValue2 = treeJNI.getIntValue(1942471790);
                    if (intValue2 > iCodePointCount || intValue2 < 0) {
                        i2++;
                        immutableListA01 = builder2.build();
                        break;
                    }
                    int intValue3 = treeJNI.getIntValue(752192821);
                    int intValue4 = treeJNI.getIntValue(-1010839954);
                    C52641Pqn c52641Pqn = new C52641Pqn();
                    c52641Pqn.A03 = intValue;
                    c52641Pqn.A00 = intValue2;
                    c52641Pqn.A02 = 0;
                    c52641Pqn.A04 = intValue3;
                    c52641Pqn.A01 = intValue4;
                    arrayListA0t.add(c52641Pqn);
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                int iCodePointCount2 = strA0k.codePointCount(0, strA0k.length()) - (A0Q == true ? 1 : 0);
                int i3 = 0;
                boolean z2 = false;
                int i4 = 0;
                while (i3 < arrayListA0t.size()) {
                    C52641Pqn c52641Pqn2 = (C52641Pqn) AbstractC50863Ofy.A0n(arrayListA0t, i3);
                    if (!z2 && i3 > 0) {
                        C52641Pqn c52641Pqn3 = (C52641Pqn) AbstractC50863Ofy.A0n(arrayListA0t, i3 - 1);
                        int i5 = c52641Pqn3.A00;
                        for (int i6 = c52641Pqn3.A03; i6 < i5; i6++) {
                            if (strA0k.codePointAt(i6) == 34) {
                                i4++;
                            }
                        }
                    }
                    boolean zA1O = AnonymousClass001.A1O(i4 & 1);
                    int i7 = c52641Pqn2.A03;
                    int i8 = c52641Pqn2.A00;
                    while (true) {
                        if (i7 < i8) {
                            int iCodePointAt = strA0k.codePointAt(i7);
                            if (!Character.isWhitespace(iCodePointAt) && (type = Character.getType(iCodePointAt)) != 21 && type != 29 && (!zA1O || iCodePointAt != 34)) {
                                break;
                            }
                            i7++;
                        } else {
                            int i9 = i3 + 1;
                            if (i9 < arrayListA0t.size()) {
                                C52641Pqn c52641Pqn4 = (C52641Pqn) AbstractC50863Ofy.A0n(arrayListA0t, i9);
                                c52641Pqn4.A03 = c52641Pqn2.A03;
                                c52641Pqn4.A04 = c52641Pqn2.A04;
                                i3++;
                                z2 = true;
                            }
                        }
                    }
                    for (int i10 = i3 + 1; i10 < arrayListA0t.size(); i10++) {
                        C52641Pqn c52641Pqn5 = (C52641Pqn) AbstractC50863Ofy.A0n(arrayListA0t, i10);
                        int i11 = c52641Pqn5.A03;
                        if (Character.isWhitespace(strA0k.codePointAt(i11))) {
                            break;
                        }
                        int i12 = 0;
                        while (i11 < c52641Pqn5.A00) {
                            int iCodePointAt2 = strA0k.codePointAt(i11);
                            if (Character.isLetterOrDigit(iCodePointAt2)) {
                                break;
                            }
                            if (!Character.isWhitespace(iCodePointAt2)) {
                                int type2 = Character.getType(iCodePointAt2);
                                if (type2 == 21 || type2 == 29 || (zA1O && iCodePointAt2 == 34)) {
                                    break;
                                }
                                i12++;
                            }
                            i11++;
                        }
                        if (i12 <= 0) {
                            break;
                        }
                        c52641Pqn2.A00 = i11;
                        if (i11 == c52641Pqn5.A00) {
                            c52641Pqn2.A01 = c52641Pqn5.A01;
                        }
                        i3++;
                    }
                    arrayListA0t2.add(c52641Pqn2);
                    i3++;
                    z2 = false;
                }
                int size2 = arrayListA0t2.size();
                C52641Pqn c52641Pqn6 = null;
                int i13 = 0;
                while (i13 < size2) {
                    C52641Pqn c52641Pqn7 = (C52641Pqn) AbstractC50863Ofy.A0n(arrayListA0t2, i13);
                    if (c52641Pqn6 != null) {
                        c52641Pqn7.A03 = c52641Pqn6.A00 + c52641Pqn6.A02;
                    }
                    if (c52641Pqn7.A00 - c52641Pqn7.A03 > A0Q) {
                        int i14 = c52641Pqn7.A00 - (A0Q == true ? 1 : 0);
                        while (i14 > 0 && Character.isWhitespace(strA0k.codePointAt(i14))) {
                            i14--;
                        }
                        c52641Pqn7.A00 = i14 + 1;
                    }
                    int i15 = c52641Pqn7.A00;
                    if (i13 != arrayListA0t2.size() - (A0Q == true ? 1 : 0)) {
                        while (i15 < iCodePointCount2 && Character.isWhitespace(strA0k.codePointAt(i15))) {
                            i15++;
                        }
                        c52641Pqn7.A02 = i15 - c52641Pqn7.A00;
                    }
                    i13++;
                    c52641Pqn6 = c52641Pqn7;
                }
                ImmutableList.Builder builder3 = ImmutableList.builder();
                Iterator itA0z = C18N.A0z(arrayListA0t2);
                while (itA0z.hasNext()) {
                    C52641Pqn c52641Pqn8 = (C52641Pqn) C18N.A0o(itA0z);
                    int i16 = c52641Pqn8.A03;
                    int i17 = c52641Pqn8.A00;
                    int i18 = c52641Pqn8.A02;
                    int i19 = c52641Pqn8.A04;
                    int i20 = c52641Pqn8.A01;
                    MusicLyricsLineWordOffsetsModel musicLyricsLineWordOffsetsModel = new MusicLyricsLineWordOffsetsModel();
                    musicLyricsLineWordOffsetsModel.A00 = i17;
                    musicLyricsLineWordOffsetsModel.A01 = i20;
                    musicLyricsLineWordOffsetsModel.A02 = i18;
                    musicLyricsLineWordOffsetsModel.A03 = i16;
                    musicLyricsLineWordOffsetsModel.A04 = i19;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder3.add((Object) musicLyricsLineWordOffsetsModel);
                }
                immutableListA01 = C1C4.A01(builder3);
                arrayListA0t.clear();
                int intValue5 = ht42.getIntValue(506856690);
                if (intValue5 == 0) {
                    immutableListA0c.get(i);
                    intValue5 = i == size + (-1) ? Integer.MAX_VALUE : ((TreeJNI) immutableListA0c.get(i + 1)).getIntValue(-673702133);
                }
                int intValue6 = ht42.getIntValue(-673702133);
                C2N6.A07(immutableListA01, "wordOffsets");
                builder.add((Object) new MusicLyricsLineModel(immutableListA01, strA0k, intValue5, intValue6));
            }
            i++;
        }
        boolean booleanValue = c31438Emd.getBooleanValue(1993102781);
        if (i2 > 0) {
            C18960nH.A0P("processLyricsData", "Error: found %d bad words index data, defaulting to line-by-line lyrics", AnonymousClass001.A1Z(i2));
        } else {
            z = booleanValue;
        }
        ImmutableList immutableListBuild = builder.build();
        NFB nfb = (NFB) C272118f.A01(131793);
        C24750yX.A0F(immutableListBuild);
        C24750yX.A0G(immutableListBuild, A0Q == true ? 1 : 0);
        C273418w.A07(nfb.A01).A00();
        String str2 = null;
        if (!immutableListBuild.isEmpty()) {
            C1BN.A09();
            FileStash fileStashA00 = NFB.A00(nfb);
            String strA0k2 = AbstractC10760Rg.A0k("lyrics_", str, ".json");
            try {
                OutputStream outputStreamWrite = fileStashA00.write(strA0k2);
                try {
                    ((C37991kY) C273418w.A0D(nfb.A02)).A09().A0B(outputStreamWrite).A0X(immutableListBuild);
                    if (outputStreamWrite != null) {
                        outputStreamWrite.close();
                    }
                    synchronized (nfb) {
                        OL5 ol5 = nfb.A04;
                        C24750yX.A0G(strA0k2, 0);
                        ol5.put(strA0k2, immutableListBuild);
                        ol5.get(strA0k2);
                    }
                    str2 = strA0k2;
                } finally {
                }
            } catch (IOException e) {
                C18960nH.A0M("saveLyricsToFile", "Exception writing lyrics data to file: %s", e, fileStashA00.getFilePath(strA0k2).getPath());
                fileStashA00.remove(strA0k2);
            }
        }
        C52534Pp1 c52534Pp1 = new C52534Pp1();
        c52534Pp1.A01 = str;
        c52534Pp1.A00 = str2;
        c52534Pp1.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52534Pp1;
    }

    public static final FileStash A01(FbUserSession fbUserSession, Qm2 qm2) {
        FileStash fileStashA09 = qm2.A08;
        if (fileStashA09 == null) {
            fileStashA09 = ((C50722Lj) C273418w.A0D(qm2.A03)).A09(fbUserSession, 98646636);
            qm2.A08 = fileStashA09;
        }
        if (fileStashA09 != null) {
            return fileStashA09;
        }
        throw AnonymousClass001.A0O();
    }

    public static final C2AH A02(FbUserSession fbUserSession, Qm2 qm2, String str, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        return C2AA.A02(new C54617RDz(new C22373AkZ(str, 22), 1), A04(fbUserSession, str, z), C273418w.A0E(qm2.A01));
    }

    public static final SettableFuture A03(FbUserSession fbUserSession, String str) {
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C24750yX.A0C(c1obA02);
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A06("id", str);
        C84783ws c84783ws = new C84783ws(C31440Emf.class, null, "FBMusicPickerLyricsQuery", null, "fbandroid", null, -1931245626, 0, 1386469506L, 1386469506L, false, true);
        c84783ws.A00 = graphQlQueryParamSet;
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        C24750yX.A0F(c84793wtA00);
        c84793wtA00.A0C(1800L);
        c84793wtA00.A0B(1800L);
        AbstractC93734aB.A1N(c84793wtA00, 748823912317405L);
        return c1obA02.A06(c84793wtA00);
    }

    public static final SettableFuture A04(FbUserSession fbUserSession, String str, boolean z) {
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C24750yX.A0C(c1obA02);
        C64352vo c64352vo = new C64352vo(87);
        c64352vo.A08("id", str);
        c64352vo.A06("should_include_beats", Boolean.valueOf(z));
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        c84793wtA00.A0C(1800L);
        c84793wtA00.A0B(1800L);
        AbstractC93734aB.A1N(c84793wtA00, 748823912317405L);
        return c1obA02.A06(c84793wtA00);
    }

    public final ListenableFuture A05(FbUserSession fbUserSession, InterfaceC55799Rpt interfaceC55799Rpt, String str, String str2) {
        C54056QnG c54056QnGA00;
        C24750yX.A0I(fbUserSession, str);
        try {
            C53604QRe c53604QRe = new C53604QRe();
            c53604QRe.A02(str2, null);
            c54056QnGA00 = c53604QRe.A00();
        } catch (IllegalArgumentException unused) {
            c54056QnGA00 = null;
        }
        if (c54056QnGA00 == null) {
            throw C18O.A0X("music url ", str2, " cannot be parsed");
        }
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) C273418w.A0D(this.A01)).submit(new RVJ(fbUserSession, interfaceC55799Rpt, this, str, str2));
        this.A07.put(str, listenableFutureSubmit);
        C24750yX.A0F(listenableFutureSubmit);
        return listenableFutureSubmit;
    }

    public final void A06(FbUserSession fbUserSession, HQJ hqj, TLS tls, String str) {
        C24750yX.A0G(tls, 2);
        SettableFuture settableFutureA03 = A03(fbUserSession, str);
        C273418w.A0J(this.A01, new H8V(hqj, tls, this, fbUserSession, str, 4), settableFutureA03);
    }

    public final boolean A07(String str) {
        List listUnmodifiableList;
        List listUnmodifiableList2;
        Object next;
        C24750yX.A0G(str, 0);
        Future future = (Future) this.A07.get(str);
        if (future != null && future.cancel(false)) {
            return true;
        }
        C53703QYe c53703QYe = ((RK7) C273418w.A0D(this.A02)).A0G;
        synchronized (c53703QYe) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = c53703QYe.A01.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(((C55473RiT) it.next()).A02);
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayListA0t);
        }
        C24750yX.A0C(listUnmodifiableList);
        C53703QYe c53703QYe2 = ((RK7) C273418w.A0D(this.A02)).A0G;
        synchronized (c53703QYe2) {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            arrayListA0t2.addAll(c53703QYe2.A03);
            Iterator it2 = c53703QYe2.A02.iterator();
            while (it2.hasNext()) {
                arrayListA0t2.add(((C55473RiT) it2.next()).A02);
            }
            listUnmodifiableList2 = Collections.unmodifiableList(arrayListA0t2);
        }
        C24750yX.A0C(listUnmodifiableList2);
        Iterator it3 = AbstractC12100Xa.A0e(listUnmodifiableList2, listUnmodifiableList).iterator();
        do {
            next = null;
            if (!it3.hasNext()) {
                break;
            }
            next = it3.next();
        } while (!C24750yX.areEqual(Object.class.cast(((RK6) next).A01.A01.get(Object.class)), str));
        RK6 rk6 = (RK6) next;
        if (rk6 != null) {
            rk6.A02.A04();
            if (rk6.A02.A07()) {
                return true;
            }
        }
        return false;
    }
}
