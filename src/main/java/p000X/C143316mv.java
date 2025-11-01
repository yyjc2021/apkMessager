package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickerPacksApiParams;
import com.facebook.stickers.service.models.FetchStickerPacksByIdParams;
import com.facebook.stickers.service.models.FetchStickerPacksParams;
import com.facebook.stickers.service.models.FetchStickerPacksResult;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.6mv */
/* loaded from: classes4.dex */
public final class C143316mv implements CallerContextable {
    public static final CallerContext A0G = CallerContext.A06(C143316mv.class);
    public static final String __redex_internal_original_name = "StickerPacksHandler";
    public InterfaceC76673fl A00;
    public final C5RA A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C142846m9 A05;
    public final C143346my A06;
    public final C143336mx A07;
    public final C143326mw A08;
    public final C143366n0 A09;
    public final C143386n2 A0A;
    public final C0M4 A0B;
    public final C143356mz A0C;
    public final C142406lO A0D;
    public final C119015j0 A0E;
    public final C142786m3 A0F;

    public C143316mv(C45U c45u) {
        AbstractC272018e.A0E(66026);
        this.A0B = new C271818c(65824);
        this.A04 = new C271918d((InterfaceC76673fl) null, 49545);
        this.A01 = (C5RA) C272118f.A01(65736);
        this.A08 = (C143326mw) C272118f.A01(49536);
        this.A07 = (C143336mx) C272118f.A01(49537);
        this.A0E = (C119015j0) C272118f.A01(49528);
        this.A0D = (C142406lO) C272118f.A01(49531);
        this.A06 = (C143346my) C272118f.A01(49538);
        this.A0C = (C143356mz) C272118f.A01(131275);
        this.A02 = new C271818c(131160);
        this.A09 = (C143366n0) C272118f.A01(49540);
        this.A0F = (C142786m3) C272118f.A01(49534);
        this.A03 = new C271918d((InterfaceC76673fl) null, 98345);
        this.A00 = c45u.BBz();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        AbstractC272018e.A09(null, 49541);
        this.A0A = new C143386n2(fbUserSessionA06);
        this.A05 = (C142846m9) C1C7.A03(null, fbUserSessionA06, 66705);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0162 A[Catch: all -> 0x0232, TryCatch #0 {all -> 0x0232, blocks: (B:116:0x000e, B:118:0x0014, B:120:0x0018, B:161:0x013c, B:163:0x0144, B:164:0x014c, B:168:0x015e, B:170:0x0162, B:171:0x016a, B:173:0x0170, B:175:0x0180, B:177:0x018c, B:179:0x01a1, B:181:0x01b3, B:182:0x01c1, B:184:0x01c7, B:185:0x01d3, B:187:0x01e3, B:189:0x01e9, B:191:0x01f3, B:193:0x01f9, B:194:0x0201, B:198:0x020e, B:199:0x0216, B:200:0x021d, B:122:0x0020, B:124:0x002e, B:125:0x0039, B:127:0x0040, B:129:0x0057, B:130:0x0064, B:132:0x006a, B:136:0x0079, B:138:0x008b, B:140:0x00b9, B:142:0x00c1, B:143:0x00c4, B:146:0x00d2, B:148:0x00d8, B:150:0x00e0, B:152:0x00e4, B:153:0x00ec, B:155:0x00f2, B:157:0x00fc, B:165:0x0151, B:167:0x015b, B:174:0x017c, B:158:0x0100, B:160:0x0117, B:144:0x00c9, B:145:0x00cd), top: B:207:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static OperationResult A00(FbUserSession fbUserSession, C143316mv c143316mv, FetchStickerPacksParams fetchStickerPacksParams) {
        boolean z;
        ImmutableList immutableListA0A;
        C142846m9 c142846m9;
        OperationResult operationResultA02;
        int i;
        boolean z2;
        EnumC142416lP enumC142416lP = fetchStickerPacksParams.A01;
        EnumC28211Dd enumC28211Dd = fetchStickerPacksParams.A00;
        C02M.A05("StickerPacksHandler handleAddStickerPack", 1404361964);
        try {
            EnumC28211Dd enumC28211Dd2 = EnumC28211Dd.A02;
            if (enumC28211Dd != enumC28211Dd2 && (enumC28211Dd == EnumC28211Dd.A03 || c143316mv.A05.A0K(enumC142416lP))) {
                c142846m9 = c143316mv.A05;
                if (c142846m9.A0K(enumC142416lP)) {
                    immutableListA0A = c142846m9.A0A(enumC142416lP);
                    if (enumC142416lP == EnumC142416lP.A03) {
                    }
                    operationResultA02 = OperationResult.A05(new FetchStickerPacksResult(immutableListA0A, null));
                    i = -1374358193;
                } else {
                    operationResultA02 = OperationResult.A05(FetchStickerPacksResult.A03);
                    i = -287144286;
                }
            } else if (((FbNetworkManager) c143316mv.A0B.get()).A0R()) {
                long j = 0;
                if (fetchStickerPacksParams.A06) {
                    if (((C41J) C1C7.A03(c143316mv.A00, fbUserSession, 69416)).A00(AbstractC48594NBk.A00(enumC142416lP), 0L) != 0) {
                        z = true;
                        C4GG it = c143316mv.A05.A0A(enumC142416lP).iterator();
                        j = 0;
                        while (it.hasNext()) {
                            long j2 = ((StickerPack) it.next()).A01;
                            if (j2 > j) {
                                j = j2;
                            }
                        }
                    } else {
                        z = false;
                    }
                    FetchStickerPacksApiParams fetchStickerPacksApiParams = new FetchStickerPacksApiParams();
                    fetchStickerPacksApiParams.A02 = fetchStickerPacksParams;
                    fetchStickerPacksApiParams.A00 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    fetchStickerPacksApiParams.A03 = null;
                    fetchStickerPacksApiParams.A01 = j;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C5RA c5ra = c143316mv.A01;
                    C119015j0 c119015j0 = c143316mv.A0E;
                    immutableListA0A = (ImmutableList) ((FetchStickerPacksResult) c5ra.A00(c119015j0, null, fetchStickerPacksApiParams)).A01.get();
                    C153087Dz c153087DzA00 = AbstractC48594NBk.A00(enumC142416lP);
                    C41J c41j = (C41J) C1C7.A03(c143316mv.A00, fbUserSession, 69416);
                    C0M4 c0m4 = c143316mv.A02;
                    c41j.A03(c153087DzA00, C18P.A0D(c0m4));
                    if (z) {
                        c142846m9 = c143316mv.A05;
                        if (c142846m9.A0K(enumC142416lP)) {
                            c142846m9.A0G(enumC142416lP, immutableListA0A);
                        } else {
                            c142846m9.A0H(enumC142416lP, immutableListA0A);
                        }
                        immutableListA0A = c142846m9.A0A(enumC142416lP);
                    } else {
                        c142846m9 = c143316mv.A05;
                        c142846m9.A0H(enumC142416lP, immutableListA0A);
                    }
                    Integer num = fetchStickerPacksParams.A02;
                    Integer num2 = C0RG.A0C;
                    if (num != num2) {
                        EnumC142416lP enumC142416lP2 = EnumC142416lP.A03;
                        if (!c142846m9.A0K(enumC142416lP2) || num == C0RG.A01) {
                            FetchStickerPacksParams fetchStickerPacksParams2 = new FetchStickerPacksParams(enumC28211Dd2, enumC142416lP2, num2, null);
                            FetchStickerPacksApiParams fetchStickerPacksApiParams2 = new FetchStickerPacksApiParams();
                            fetchStickerPacksApiParams2.A02 = fetchStickerPacksParams2;
                            fetchStickerPacksApiParams2.A00 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                            fetchStickerPacksApiParams2.A03 = null;
                            fetchStickerPacksApiParams2.A01 = 0L;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c142846m9.A0H(enumC142416lP2, (ImmutableList) ((FetchStickerPacksResult) c5ra.A00(c119015j0, null, fetchStickerPacksApiParams2)).A01.get());
                            ((C41J) C1C7.A03(c143316mv.A00, fbUserSession, 69416)).A03(AbstractC48594NBk.A00(enumC142416lP2), C18P.A0D(c0m4));
                        } else {
                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                            C4GG it2 = immutableListA0A.iterator();
                            while (it2.hasNext()) {
                                StickerPack stickerPack = (StickerPack) it2.next();
                                if (stickerPack.A0I) {
                                    builderA0x.add((Object) stickerPack);
                                }
                            }
                            ImmutableList immutableListBuild = builderA0x.build();
                            if (c142846m9.A0K(enumC142416lP2)) {
                                c142846m9.A0G(enumC142416lP2, immutableListBuild);
                            } else {
                                c142846m9.A0H(enumC142416lP2, immutableListBuild);
                            }
                        }
                    }
                    if (enumC142416lP == EnumC142416lP.A03) {
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        Iterator<E> it3 = immutableListA0A.iterator();
                        while (it3.hasNext()) {
                            hashSetA0x.add(((StickerPack) it3.next()).A0B);
                        }
                        C143356mz c143356mz = c143316mv.A0C;
                        if (!hashSetA0x.containsAll(c143356mz.A00())) {
                            OperationResult operationResultA00 = A00(fbUserSession, c143316mv, new FetchStickerPacksParams(EnumC28211Dd.A04, EnumC142416lP.A04, C0RG.A0C, fetchStickerPacksParams.A03));
                            if (operationResultA00.success) {
                                FetchStickerPacksResult fetchStickerPacksResult = (FetchStickerPacksResult) operationResultA00.A09();
                                HashMap mapA0w = AnonymousClass001.A0w();
                                Optional optional = fetchStickerPacksResult.A01;
                                if (optional.isPresent()) {
                                    Collection<StickerPack> collection = (Collection) optional.get();
                                    mapA0w = AnonymousClass001.A0w();
                                    for (StickerPack stickerPack2 : collection) {
                                        mapA0w.put(stickerPack2.A0B, stickerPack2);
                                    }
                                }
                                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                                builderA0x2.addAll(immutableListA0A);
                                C4GG it4 = c143356mz.A00().iterator();
                                loop2: while (true) {
                                    while (it4.hasNext()) {
                                        String strA0h = AnonymousClass001.A0h(it4);
                                        if (!hashSetA0x.contains(strA0h)) {
                                            if (mapA0w.containsKey(strA0h)) {
                                                builderA0x2.add(mapA0w.get(strA0h));
                                            } else {
                                                C18960nH.A02(C143316mv.class, "Couldn't add Meep sticker pack!");
                                            }
                                        }
                                        z2 = z2;
                                    }
                                }
                                if (z2) {
                                    immutableListA0A = builderA0x2.build();
                                    c142846m9.A0H(enumC142416lP, immutableListA0A);
                                }
                            } else {
                                C18960nH.A02(C143316mv.class, "Unable to include default packs in downloaded list!");
                            }
                        }
                    }
                    operationResultA02 = OperationResult.A05(new FetchStickerPacksResult(immutableListA0A, null));
                    i = -1374358193;
                }
            } else {
                operationResultA02 = OperationResult.A02(EnumC37701k2.CONNECTION_FAILURE);
                i = -189431751;
            }
            C02M.A00(i);
            return operationResultA02;
        } catch (Throwable th) {
            C02M.A00(492685356);
            throw th;
        }
    }

    public static FetchStickerPacksResult A01(C143316mv c143316mv, FetchStickerPacksByIdParams fetchStickerPacksByIdParams) {
        C02M.A05("StickerPacksHandler fetchStickerPacksByIdFromServer", -130149060);
        try {
            FetchStickerPacksResult fetchStickerPacksResult = (FetchStickerPacksResult) c143316mv.A01.A00(c143316mv.A0D, null, fetchStickerPacksByIdParams);
            C02M.A00(-1061284281);
            return fetchStickerPacksResult;
        } catch (Throwable th) {
            C02M.A00(-2083293381);
            throw th;
        }
    }

    public OperationResult A02(FbUserSession fbUserSession, C1NL c1nl) {
        ImmutableList immutableList = ((FetchStickerPacksByIdParams) c1nl.A00.getParcelable("fetchStickerPacksByIdParams")).A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableMap.Builder builderA0O = C18O.A0O();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C139266fc c139266fc = (C139266fc) C1C7.A03(this.A00, fbUserSession, 66663);
            TriState triStateA01 = c139266fc.A01(strA0h);
            C142846m9 c142846m9 = this.A05;
            C24750yX.A0G(strA0h, 0);
            EnumC142416lP enumC142416lP = EnumC142416lP.A03;
            TriState triState = c142846m9.A0K(enumC142416lP) ? C142846m9.A05(c142846m9, enumC142416lP, strA0h) ? TriState.YES : TriState.NO : TriState.UNSET;
            if (c139266fc.A0F(strA0h) && triStateA01.isSet()) {
                StickerPack stickerPackA03 = c139266fc.A03(strA0h);
                Preconditions.checkNotNull(stickerPackA03);
                builderA0x.add((Object) stickerPackA03);
                builderA0O.put(strA0h, triStateA01.asBoolean(false) ? FKn.A02 : FKn.A03);
            } else if (triState.isSet() && c142846m9.A0L(strA0h)) {
                C02M.A05("StickerPacksHandler fetchStickerPacksById fetch from db", 493282167);
                try {
                    StickerPack stickerPackA06 = c142846m9.A06(strA0h);
                    Preconditions.checkNotNull(stickerPackA06);
                    builderA0x.add((Object) stickerPackA06);
                    builderA0O.put(strA0h, triState.asBoolean(false) ? FKn.A02 : FKn.A03);
                    C02M.A00(-853480198);
                } catch (Throwable th) {
                    C02M.A00(224439082);
                    throw th;
                }
            } else {
                arrayListA0t.add(strA0h);
            }
        }
        if (arrayListA0t.size() > 0) {
            FetchStickerPacksResult fetchStickerPacksResultA01 = A01(this, new FetchStickerPacksByIdParams(arrayListA0t));
            builderA0x.addAll((Iterable) fetchStickerPacksResultA01.A01.get());
            builderA0O.putAll((Map) fetchStickerPacksResultA01.A00.get());
        }
        FetchStickerPacksResult fetchStickerPacksResult = FetchStickerPacksResult.A03;
        return OperationResult.A05(new FetchStickerPacksResult(builderA0x.build(), builderA0O.build()));
    }
}
