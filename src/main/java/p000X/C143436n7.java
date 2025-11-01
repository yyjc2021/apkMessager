package p000X;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickersParams;
import com.facebook.stickers.service.models.FetchStickersResult;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.6n7 */
/* loaded from: classes4.dex */
public final class C143436n7 {
    public InterfaceC76673fl A00;
    public final C142846m9 A03;
    public final C125385vH A06;
    public final C5RA A01 = (C5RA) C272118f.A01(65736);
    public final C119005iz A04 = (C119005iz) C272118f.A01(49527);
    public final C143446n8 A02 = (C143446n8) C272118f.A01(66709);
    public final C139276fd A05 = (C139276fd) AbstractC272018e.A09(null, 69266);

    public C143436n7(C45U c45u) {
        this.A00 = c45u.BBz();
        Context context = (Context) AbstractC272018e.A09(null, 66026);
        this.A06 = (C125385vH) C28231Dh.A01(context, 69183);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A03 = (C142846m9) C1C7.A03(null, C1BN.A06(interfaceC90234Iy), 66705);
    }

    public static FetchStickersResult A00(FbUserSession fbUserSession, C143436n7 c143436n7, FetchStickersParams fetchStickersParams) {
        List listEmptyList;
        String path;
        String path2;
        String path3;
        ImmutableList immutableList = fetchStickersParams.A01;
        if (immutableList.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            listEmptyList = ((FetchStickersResult) c143436n7.A01.A00(c143436n7.A04, null, fetchStickersParams)).A00;
            C142846m9 c142846m9 = c143436n7.A03;
            Iterator<E> it = c142846m9.A0B(immutableList).iterator();
            while (it.hasNext()) {
                Sticker sticker = (Sticker) it.next();
                C139276fd c139276fd = c143436n7.A05;
                if (c139276fd.A09(sticker) != null && (path3 = c139276fd.A09(sticker).getPath()) != null) {
                    C0PT.A02(AnonymousClass001.A0G(path3));
                }
                if (c139276fd.A03(sticker) != null && (path2 = c139276fd.A03(sticker).getPath()) != null) {
                    C0PT.A02(AnonymousClass001.A0G(path2));
                }
                if (c139276fd.A07(sticker) != null && (path = c139276fd.A07(sticker).getPath()) != null) {
                    C0PT.A02(AnonymousClass001.A0G(path));
                }
            }
            InterfaceC76673fl interfaceC76673fl = c143436n7.A00;
            SQLiteDatabase sQLiteDatabase = ((AbstractC90724Lf) C1C7.A03(interfaceC76673fl, fbUserSession, 66704)).get();
            AbstractC058503g.A01(sQLiteDatabase, 46050498);
            try {
                SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(c142846m9);
                AbstractC058503g.A01(sQLiteDatabaseA0E, -1579201186);
                try {
                    AbstractC93754aD.A16(sQLiteDatabaseA0E, new C6GI("id", immutableList), "stickers");
                    C142846m9.A03(c142846m9, immutableList);
                    sQLiteDatabaseA0E.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabaseA0E, 229721136);
                    c142846m9.A0I(listEmptyList);
                    sQLiteDatabase.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabase, 949465224);
                    ((C139266fc) C1C7.A03(interfaceC76673fl, fbUserSession, 66663)).A0B(listEmptyList);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    A02(listEmptyList, mapA0w);
                    c143436n7.A01(fbUserSession, mapA0w);
                } catch (Throwable th) {
                    AbstractC058503g.A03(sQLiteDatabaseA0E, 437141234);
                    throw th;
                }
            } catch (Throwable th2) {
                AbstractC058503g.A03(sQLiteDatabase, -1188387490);
                throw th2;
            }
        }
        return new FetchStickersResult(listEmptyList);
    }

    private void A01(FbUserSession fbUserSession, Map map) {
        ImmutableList immutableListA06;
        C139266fc c139266fc = (C139266fc) C1C7.A03(this.A00, fbUserSession, 66663);
        synchronized (c139266fc) {
            immutableListA06 = c139266fc.A06(false, false);
        }
        if (immutableListA06 == null) {
            try {
                immutableListA06 = this.A03.A08();
            } catch (IOException unused) {
            }
            if (immutableListA06 == null) {
                return;
            }
        }
        ArrayList arrayList = new ArrayList(immutableListA06);
        boolean z = false;
        for (int i = 0; i < arrayList.size(); i++) {
            Sticker sticker = (Sticker) arrayList.get(i);
            Object obj = map.get(sticker.A0D);
            if (obj != null && !obj.equals(sticker)) {
                arrayList.set(i, obj);
                z = true;
            }
        }
        if (z) {
            this.A03.A0J(arrayList);
            c139266fc.A0D(arrayList);
        }
    }

    public static void A02(Collection collection, Map map) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Sticker sticker = (Sticker) it.next();
            map.put(sticker.A0D, sticker);
        }
    }

    private boolean A03(Sticker sticker) {
        if (sticker == null || !sticker.A0C.A00()) {
            return true;
        }
        C139276fd c139276fd = this.A05;
        return c139276fd.A0B(sticker.A01) || c139276fd.A0B(sticker.A08) || c139276fd.A0B(sticker.A06) || this.A06.A01(sticker);
    }

    public FetchStickersResult A04(FbUserSession fbUserSession, FetchStickersParams fetchStickersParams) {
        FetchStickersResult fetchStickersResultA00;
        int i;
        boolean z;
        C02M.A05("StickersHandler.handleFetchStickers", 1295478438);
        try {
            AbstractC143466nA abstractC143466nA = AbstractC143466nA.$redex_init_class;
            int iIntValue = fetchStickersParams.A02.intValue();
            if (iIntValue == 0) {
                fetchStickersResultA00 = A00(fbUserSession, this, fetchStickersParams);
                i = 209403045;
            } else {
                if (iIntValue != 1) {
                    throw AnonymousClass001.A0L("Cannot fetch stickers without operation type specified");
                }
                ImmutableList immutableList = fetchStickersParams.A01;
                LinkedHashMap linkedHashMap = new LinkedHashMap(AnonymousClass272.A00(immutableList.size()));
                InterfaceC76673fl interfaceC76673fl = this.A00;
                C139266fc c139266fc = (C139266fc) C1C7.A03(interfaceC76673fl, fbUserSession, 66663);
                ImmutableList immutableListA05 = c139266fc.A05(immutableList);
                A02(immutableListA05, linkedHashMap);
                HashSet hashSet = new HashSet(immutableList);
                Iterator<E> it = immutableListA05.iterator();
                while (it.hasNext()) {
                    hashSet.remove(((Sticker) it.next()).A0D);
                }
                Integer num = C0RG.A01;
                FetchStickersParams fetchStickersParams2 = new FetchStickersParams(num, hashSet);
                Iterator<E> it2 = immutableListA05.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    if (A03((Sticker) it2.next())) {
                        z = true;
                        break;
                    }
                }
                ImmutableList immutableList2 = fetchStickersParams2.A01;
                if (!immutableList2.isEmpty() || z) {
                    C142846m9 c142846m9 = this.A03;
                    A02(c142846m9.A0B(immutableList2), linkedHashMap);
                    Collection<Sticker> collectionValues = linkedHashMap.values();
                    ImmutableList.Builder builder = ImmutableList.builder();
                    if (collectionValues != null) {
                        for (Sticker sticker : collectionValues) {
                            if (!sticker.A0C.A00()) {
                                builder.add((Object) sticker);
                            }
                        }
                    }
                    ImmutableList immutableListBuild = builder.build();
                    C24750yX.A0C(immutableListBuild);
                    HashSet hashSet2 = new HashSet();
                    Iterator<E> it3 = immutableListBuild.iterator();
                    while (it3.hasNext()) {
                        hashSet2.add(((Sticker) it3.next()).A0F);
                    }
                    HashMap map = new HashMap();
                    Iterator it4 = hashSet2.iterator();
                    while (it4.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it4);
                        StickerPack stickerPackA03 = ((C139266fc) C1C7.A03(interfaceC76673fl, fbUserSession, 66663)).A03(strA0h);
                        if (stickerPackA03 != null) {
                            map.put(strA0h, stickerPackA03);
                        } else {
                            try {
                                StickerPack stickerPackA06 = c142846m9.A06(strA0h);
                                if (stickerPackA06 != null) {
                                    map.put(strA0h, stickerPackA06);
                                }
                            } catch (IOException unused) {
                            }
                        }
                    }
                    HashSet hashSet3 = new HashSet();
                    Iterator<E> it5 = immutableListBuild.iterator();
                    while (it5.hasNext()) {
                        Sticker sticker2 = (Sticker) it5.next();
                        StickerPack stickerPack = (StickerPack) map.get(sticker2.A0F);
                        if (stickerPack != null) {
                            StickerCapabilities stickerCapabilities = stickerPack.A06;
                            C24750yX.A0G(stickerCapabilities, 0);
                            TriState triState = stickerCapabilities.A00;
                            TriState triState2 = stickerCapabilities.A01;
                            TriState triState3 = stickerCapabilities.A02;
                            TriState triState4 = stickerCapabilities.A06;
                            TriState triState5 = stickerCapabilities.A05;
                            StickerCapabilities stickerCapabilitiesA01 = AbstractC1718680i.A01(triState, triState2, triState3, stickerCapabilities.A03, stickerCapabilities.A04, triState5, triState4);
                            C143476nB c143476nB = new C143476nB();
                            c143476nB.A02(sticker2);
                            c143476nB.A03(stickerCapabilitiesA01);
                            hashSet3.add(c143476nB.A00());
                        }
                    }
                    A02(hashSet3, linkedHashMap);
                    if (!hashSet3.isEmpty()) {
                        c142846m9.A0I(hashSet3);
                    }
                    ArrayList arrayList = new ArrayList();
                    C4GG it6 = immutableList.iterator();
                    while (it6.hasNext()) {
                        Object next = it6.next();
                        if (A03((Sticker) linkedHashMap.get(next))) {
                            arrayList.add(next);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ImmutableList immutableList3 = ((FetchStickersResult) this.A01.A00(this.A04, null, new FetchStickersParams(num, arrayList))).A00;
                        A02(immutableList3, linkedHashMap);
                        c142846m9.A0I(immutableList3);
                    }
                    c139266fc.A0B(linkedHashMap.values());
                }
                A01(fbUserSession, linkedHashMap);
                ImmutableList.Builder builder2 = ImmutableList.builder();
                C4GG it7 = immutableList.iterator();
                while (it7.hasNext()) {
                    Object next2 = it7.next();
                    if (linkedHashMap.containsKey(next2)) {
                        builder2.add(linkedHashMap.get(next2));
                    }
                }
                fetchStickersResultA00 = new FetchStickersResult(builder2.build());
                i = -543236407;
            }
            C02M.A00(i);
            return fetchStickersResultA00;
        } catch (Throwable th) {
            C02M.A00(-1151145474);
            throw th;
        }
    }
}
