package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBirthdayBucketPreview;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageBucketKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageNoteBucketPreview;
import com.facebook.messaging.montage.model.MontageSelfPogIGCrossPostBucketPreview;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.MontageViewerContent;
import com.facebook.messaging.montage.model.cards.MontageAddYoursSticker;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.EGv */
/* loaded from: classes7.dex */
public final class C30291EGv {
    public String A00;
    public String A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C2Pl A06;
    public final C30292EGw A07;
    public final List A08;
    public final Set A09;
    public final Context A0A;
    public final Integer A0B;
    public final String A0C;

    /* JADX WARN: Removed duplicated region for block: B:93:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C30291EGv(Context context, FbUserSession fbUserSession, Integer num, String str, String str2, String str3, List list, List list2, List list3) throws NumberFormatException {
        List list4;
        C30294EGz c30294EGz;
        C24750yX.A0G(fbUserSession, 8);
        this.A0A = context;
        this.A01 = str;
        this.A00 = str2;
        this.A0B = num;
        this.A02 = fbUserSession;
        this.A0C = str3;
        this.A03 = AbstractC93734aB.A0W();
        this.A04 = C273318u.A01(context, 100264);
        this.A09 = AnonymousClass001.A0x();
        this.A08 = AnonymousClass001.A0t();
        this.A07 = new C30292EGw();
        this.A05 = C273318u.A01(context, 246);
        this.A06 = (C2Pl) C272118f.A01(98439);
        if (!((C0DB.A00(list) ^ C0DB.A00(list2)) ^ C0DB.A00(list3))) {
            throw AbstractC93744aC.A0V();
        }
        int i = 0;
        if (list3 != null) {
            int size = list3.size();
            while (i < size) {
                MontageViewerContent montageViewerContent = (MontageViewerContent) list3.get(i);
                MontageBucketPreview montageBucketPreview = montageViewerContent.A01;
                if (montageViewerContent.A00 != null) {
                    MontageBirthdayBucketPreview montageBirthdayBucketPreview = montageViewerContent.A00;
                    if (montageBirthdayBucketPreview == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    list4 = this.A08;
                    c30294EGz = new C30294EGz(montageBirthdayBucketPreview);
                } else {
                    if (montageViewerContent.A01 != null) {
                        MontageBucketPreview montageBucketPreview2 = montageViewerContent.A01;
                        if (montageBucketPreview2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (((int) montageBucketPreview2.A03.A00) != 0) {
                            list4 = this.A08;
                            C24750yX.A0F(montageBucketPreview);
                            MontageBucketKey montageBucketKey = montageBucketPreview.A03;
                            UserKey userKey = montageBucketPreview.A06;
                            c30294EGz = new C30294EGz(new MontageBucket(montageBucketKey, userKey, null, ((C30293EGx) C273418w.A0D(this.A04)).A02(this.A02, montageBucketPreview.A04, userKey, montageBucketKey.A00), -1, false), 1);
                        }
                    } else if (montageViewerContent.A02 != null) {
                        MontageNoteBucketPreview montageNoteBucketPreview = montageViewerContent.A02;
                        if (montageNoteBucketPreview == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        list4 = this.A08;
                        c30294EGz = new C30294EGz(montageNoteBucketPreview);
                    } else if (montageViewerContent.A03 == null) {
                        continue;
                    } else {
                        MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview = montageViewerContent.A03;
                        if (montageSelfPogIGCrossPostBucketPreview == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        list4 = this.A08;
                        c30294EGz = new C30294EGz(montageSelfPogIGCrossPostBucketPreview);
                    }
                    i++;
                }
                list4.add(c30294EGz);
                i++;
            }
        } else if (C0DB.A00(list)) {
            if (list == null) {
                C24750yX.A0F(list);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long j = Long.parseLong((String) it.next());
                this.A04.A00.get();
                UserKey userKeyA00 = C30293EGx.A00(this.A02, ThreadKey.A0E(j));
                List list5 = this.A08;
                MontageBucket montageBucket = new MontageBucket(new MontageBucketKey(j), userKeyA00, null, ((C30293EGx) this.A04.A00.get()).A02(this.A02, null, userKeyA00, j), -1, false);
                Integer num2 = this.A0B;
                list5.add(new C30294EGz(montageBucket, num2 != null ? num2.intValue() : 1));
            }
        } else if (list2 != null) {
            int size2 = list2.size();
            while (i < size2) {
                MontageBucketPreview montageBucketPreview3 = (MontageBucketPreview) list2.get(i);
                List list6 = this.A08;
                MontageBucketKey montageBucketKey2 = montageBucketPreview3.A03;
                UserKey userKey2 = montageBucketPreview3.A06;
                list6.add(new C30294EGz(new MontageBucket(montageBucketKey2, userKey2, null, ((C30293EGx) this.A04.A00.get()).A02(this.A02, montageBucketPreview3.A04, userKey2, montageBucketKey2.A00), -1, false), 1));
                i++;
            }
        }
        A08();
    }

    public static final C1CI A00(C30291EGv c30291EGv) {
        return C273418w.A07(c30291EGv.A03);
    }

    public static C30294EGz A01(C30291EGv c30291EGv, long j) {
        A00(c30291EGv).A01();
        return c30291EGv.A07(c30291EGv.A05(j));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0077 A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:36:0x000c, B:38:0x0014, B:40:0x001f, B:42:0x002b, B:44:0x0036, B:46:0x0040, B:47:0x0049, B:49:0x005f, B:51:0x006f, B:52:0x0072, B:54:0x0077, B:48:0x005a), top: B:61:0x000c, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(int i) {
        int i2;
        C02M.A05("MontageViewerDataManager.updateMontageBucket", -357823616);
        if (i >= 0) {
            try {
                List list = this.A08;
                if (i >= list.size()) {
                    C18960nH.A0E("MontageViewerDataManager", "Trying to update bucket out of bounds");
                    i2 = -973120258;
                } else if (((C30294EGz) list.get(i)).A00 == 2 || ((C30294EGz) list.get(i)).A00 == 9 || ((C30294EGz) list.get(i)).A00 == 7) {
                    i2 = 2063803115;
                } else {
                    MontageBucket montageBucket = ((C30294EGz) list.get(i)).A03;
                    if (montageBucket == null) {
                        C18960nH.A0E("MontageViewerDataManager", "Trying to update MontageViewerPageItem without montage");
                        i2 = -1987260985;
                    } else {
                        HTL htl = (HTL) this.A05.A00.get();
                        Context context = this.A0A;
                        FbUserSession fbUserSession = this.A02;
                        AbstractC272018e.A0F(htl);
                        try {
                            EH0 eh0 = new EH0(context, fbUserSession, montageBucket);
                            AbstractC272018e.A0D();
                            C30292EGw c30292EGw = this.A07;
                            c30292EGw.A00.put(Integer.valueOf(i), eh0);
                            i2 = -790953806;
                        } catch (Throwable th) {
                            AbstractC272018e.A0D();
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                C02M.A00(-711853153);
                throw th2;
            }
        }
        C02M.A00(i2);
    }

    public static final void A03(MontageBucket montageBucket, EnumC30319EIa enumC30319EIa, C30291EGv c30291EGv, String str, boolean z, boolean z2) {
        C02M.A05("MontageViewerDataManager.saveMontage", 776565392);
        try {
            C273418w.A07(c30291EGv.A03).A01();
            long j = montageBucket.A01.A00;
            int iA05 = c30291EGv.A05(j);
            c30291EGv.A08.set(iA05, new C30294EGz(montageBucket, 1));
            if (z) {
                c30291EGv.A02(iA05);
            }
            Iterator it = c30291EGv.A09.iterator();
            while (it.hasNext()) {
                ((HN7) it.next()).CFr(montageBucket, str, j);
            }
            c30291EGv.A09(montageBucket, enumC30319EIa, iA05, z2);
            C02M.A00(934869781);
        } catch (Throwable th) {
            C02M.A00(-1089438051);
            throw th;
        }
    }

    public final int A04() {
        C273418w.A07(this.A03).A01();
        return this.A08.size();
    }

    public final int A05(long j) {
        if (j <= 0) {
            return -1;
        }
        List list = this.A08;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            MontageBucket montageBucket = ((C30294EGz) list.get(i)).A03;
            if (montageBucket != null && j == montageBucket.A01.A00) {
                return i;
            }
        }
        return -1;
    }

    public final int A06(C30294EGz c30294EGz) {
        C02M.A05("MontageViewerDataManager.getIndexOfPage", -1377446482);
        try {
            List list = this.A08;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i) == c30294EGz) {
                    C02M.A00(-552453192);
                    return i;
                }
            }
            C02M.A00(95353259);
            return -1;
        } catch (Throwable th) {
            C02M.A00(-582796815);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C30294EGz A07(int i) {
        C30294EGz c30294EGz;
        C02M.A05("MontageViewerDataManager.getPageItem", 309517323);
        try {
            C273418w.A07(this.A03).A01();
            if (i >= 0) {
                List list = this.A08;
                c30294EGz = i < list.size() ? (C30294EGz) list.get(i) : null;
            }
            C02M.A00(1620819190);
            return c30294EGz;
        } catch (Throwable th) {
            C02M.A00(-1869448293);
            throw th;
        }
    }

    public final void A08() {
        int size = this.A08.size();
        for (int i = 0; i < size; i++) {
            A02(i);
        }
    }

    public final void A09(MontageBucket montageBucket, EnumC30319EIa enumC30319EIa, int i, boolean z) {
        MontageBucket montageBucket2;
        ImmutableList immutableList;
        if (enumC30319EIa != EnumC30319EIa.A05) {
            if ((enumC30319EIa != EnumC30319EIa.A03 || !montageBucket.A04()) && (enumC30319EIa != EnumC30319EIa.A04 || montageBucket.A03 == null || montageBucket.A00 != 0)) {
                int iOrdinal = enumC30319EIa.ordinal();
                MontageCard montageCardA02 = montageBucket.A02(iOrdinal != 2 ? iOrdinal != 3 ? montageBucket.A00 : montageBucket.A00 - 1 : montageBucket.A00 + 1);
                if (montageCardA02 != null) {
                    ((C191088z6) AbstractC29061Hl.A06(this.A02, 69454)).A00(montageCardA02, z);
                    return;
                }
                return;
            }
            int iOrdinal2 = enumC30319EIa.ordinal();
            int i2 = i + 1;
            if (iOrdinal2 != 2) {
                i2 = i - 1;
            }
            if (i2 >= 0) {
                List list = this.A08;
                if (i2 < list.size()) {
                    try {
                        if (((C30294EGz) list.get(i2)).A00 == 2 || (montageBucket2 = ((C30294EGz) list.get(i2)).A03) == null || (immutableList = montageBucket2.A03) == null || immutableList.isEmpty()) {
                            return;
                        }
                        int iA06 = iOrdinal2 != 2 ? ECF.A06(immutableList) : 0;
                        int iA00 = AbstractC139246fZ.A00(immutableList);
                        if (iA00 >= 0) {
                            iA06 = iA00;
                        }
                        MontageCard montageCardA022 = montageBucket2.A02(iA06);
                        if (montageCardA022 != null) {
                            ((C191088z6) AbstractC29061Hl.A06(this.A02, 69454)).A00(montageCardA022, z);
                        }
                    } catch (Exception e) {
                        C18960nH.A0H("MontageViewerDataManager", "mayBeWarmNextBucketVideoMessage exception", e);
                    }
                }
            }
        }
    }

    public final void A0A(MontageCard montageCard, long j, boolean z) {
        C30294EGz c30294EGzA07;
        MontageBucket montageBucket;
        ImmutableList immutableList;
        C24750yX.A0G(montageCard, 1);
        int iA05 = A05(j);
        C273418w.A07(this.A03).A01();
        if (A07(iA05) == null || (c30294EGzA07 = A07(iA05)) == null || (montageBucket = c30294EGzA07.A03) == null || (immutableList = montageBucket.A03) == null || immutableList.isEmpty()) {
            return;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            MontageCard montageCard2 = (MontageCard) c4ggA0e.next();
            if (montageCard2 == null || !Objects.equal(montageCard2.A0G, montageCard.A0G)) {
                builderA0x.add((Object) montageCard2);
            } else {
                builderA0x.add((Object) montageCard);
            }
        }
        this.A08.set(iA05, new C30294EGz(new MontageBucket(montageBucket.A01, montageBucket.A02, builderA0x.build(), montageBucket.A05, montageBucket.A00, montageBucket.A06), 1));
        if (z) {
            A0C(EnumC30319EIa.A03, C1C4.A01(builderA0x), j, true);
        }
        A02(iA05);
    }

    public final void A0B(C30294EGz c30294EGz, int i) {
        if (i <= A04()) {
            this.A08.add(i, c30294EGz);
        }
        if (this.A06.A02) {
            A08();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:256:0x011e, code lost:
    
        if (r13 == (-1)) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0120, code lost:
    
        r6 = p000X.ECF.A06(r7);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:234:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x018e A[Catch: all -> 0x021e, TryCatch #1 {all -> 0x021e, blocks: (B:184:0x0012, B:186:0x0024, B:187:0x003d, B:189:0x0048, B:191:0x004c, B:193:0x0051, B:194:0x0059, B:196:0x005f, B:198:0x006c, B:200:0x0070, B:203:0x0077, B:204:0x007b, B:206:0x0081, B:208:0x008b, B:210:0x008f, B:212:0x009b, B:213:0x009f, B:215:0x00a5, B:217:0x00ab, B:220:0x00b2, B:222:0x00bf, B:224:0x00c5, B:228:0x00ce, B:230:0x00d4, B:232:0x00df, B:235:0x00e9, B:237:0x00ed, B:243:0x00fb, B:298:0x018e, B:299:0x0191, B:301:0x019c, B:303:0x01a5, B:305:0x01a9, B:307:0x01af, B:322:0x0211, B:323:0x0215, B:311:0x01cf, B:308:0x01b1, B:310:0x01b6, B:313:0x01da, B:316:0x01e2, B:318:0x01ea, B:321:0x01f4, B:249:0x0107, B:250:0x0109, B:252:0x0110, B:255:0x011b, B:257:0x0120, B:258:0x0125, B:259:0x012b, B:261:0x012f, B:263:0x0133, B:265:0x0137, B:269:0x0140, B:270:0x0143, B:273:0x014a, B:279:0x0155, B:281:0x015c, B:283:0x0166, B:287:0x0172, B:293:0x0181, B:295:0x0186), top: B:336:0x0012, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x019c A[Catch: all -> 0x021e, TryCatch #1 {all -> 0x021e, blocks: (B:184:0x0012, B:186:0x0024, B:187:0x003d, B:189:0x0048, B:191:0x004c, B:193:0x0051, B:194:0x0059, B:196:0x005f, B:198:0x006c, B:200:0x0070, B:203:0x0077, B:204:0x007b, B:206:0x0081, B:208:0x008b, B:210:0x008f, B:212:0x009b, B:213:0x009f, B:215:0x00a5, B:217:0x00ab, B:220:0x00b2, B:222:0x00bf, B:224:0x00c5, B:228:0x00ce, B:230:0x00d4, B:232:0x00df, B:235:0x00e9, B:237:0x00ed, B:243:0x00fb, B:298:0x018e, B:299:0x0191, B:301:0x019c, B:303:0x01a5, B:305:0x01a9, B:307:0x01af, B:322:0x0211, B:323:0x0215, B:311:0x01cf, B:308:0x01b1, B:310:0x01b6, B:313:0x01da, B:316:0x01e2, B:318:0x01ea, B:321:0x01f4, B:249:0x0107, B:250:0x0109, B:252:0x0110, B:255:0x011b, B:257:0x0120, B:258:0x0125, B:259:0x012b, B:261:0x012f, B:263:0x0133, B:265:0x0137, B:269:0x0140, B:270:0x0143, B:273:0x014a, B:279:0x0155, B:281:0x015c, B:283:0x0166, B:287:0x0172, B:293:0x0181, B:295:0x0186), top: B:336:0x0012, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x01b6 A[Catch: all -> 0x021e, TryCatch #1 {all -> 0x021e, blocks: (B:184:0x0012, B:186:0x0024, B:187:0x003d, B:189:0x0048, B:191:0x004c, B:193:0x0051, B:194:0x0059, B:196:0x005f, B:198:0x006c, B:200:0x0070, B:203:0x0077, B:204:0x007b, B:206:0x0081, B:208:0x008b, B:210:0x008f, B:212:0x009b, B:213:0x009f, B:215:0x00a5, B:217:0x00ab, B:220:0x00b2, B:222:0x00bf, B:224:0x00c5, B:228:0x00ce, B:230:0x00d4, B:232:0x00df, B:235:0x00e9, B:237:0x00ed, B:243:0x00fb, B:298:0x018e, B:299:0x0191, B:301:0x019c, B:303:0x01a5, B:305:0x01a9, B:307:0x01af, B:322:0x0211, B:323:0x0215, B:311:0x01cf, B:308:0x01b1, B:310:0x01b6, B:313:0x01da, B:316:0x01e2, B:318:0x01ea, B:321:0x01f4, B:249:0x0107, B:250:0x0109, B:252:0x0110, B:255:0x011b, B:257:0x0120, B:258:0x0125, B:259:0x012b, B:261:0x012f, B:263:0x0133, B:265:0x0137, B:269:0x0140, B:270:0x0143, B:273:0x014a, B:279:0x0155, B:281:0x015c, B:283:0x0166, B:287:0x0172, B:293:0x0181, B:295:0x0186), top: B:336:0x0012, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x01f4 A[Catch: all -> 0x021e, TryCatch #1 {all -> 0x021e, blocks: (B:184:0x0012, B:186:0x0024, B:187:0x003d, B:189:0x0048, B:191:0x004c, B:193:0x0051, B:194:0x0059, B:196:0x005f, B:198:0x006c, B:200:0x0070, B:203:0x0077, B:204:0x007b, B:206:0x0081, B:208:0x008b, B:210:0x008f, B:212:0x009b, B:213:0x009f, B:215:0x00a5, B:217:0x00ab, B:220:0x00b2, B:222:0x00bf, B:224:0x00c5, B:228:0x00ce, B:230:0x00d4, B:232:0x00df, B:235:0x00e9, B:237:0x00ed, B:243:0x00fb, B:298:0x018e, B:299:0x0191, B:301:0x019c, B:303:0x01a5, B:305:0x01a9, B:307:0x01af, B:322:0x0211, B:323:0x0215, B:311:0x01cf, B:308:0x01b1, B:310:0x01b6, B:313:0x01da, B:316:0x01e2, B:318:0x01ea, B:321:0x01f4, B:249:0x0107, B:250:0x0109, B:252:0x0110, B:255:0x011b, B:257:0x0120, B:258:0x0125, B:259:0x012b, B:261:0x012f, B:263:0x0133, B:265:0x0137, B:269:0x0140, B:270:0x0143, B:273:0x014a, B:279:0x0155, B:281:0x015c, B:283:0x0166, B:287:0x0172, B:293:0x0181, B:295:0x0186), top: B:336:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A0C(EnumC30319EIa enumC30319EIa, ImmutableList immutableList, long j, boolean z) {
        int i;
        MontageBucket montageBucket;
        int iA00;
        UserKey userKey;
        UserKey userKeyA00;
        String str;
        String strA02;
        MontageUser montageUser;
        long j2;
        EJK ejk;
        C58462jc c58462jcA0K;
        C24750yX.A0G(immutableList, 1);
        C02M.A05("MontageViewerDataManager.maybeUpdateMontage", 2088752016);
        try {
            C273418w c273418w = this.A03;
            if (C273418w.A07(c273418w).A0A()) {
                C30294EGz c30294EGzA07 = A07(A05(j));
                if (c30294EGzA07 == null || (montageBucket = c30294EGzA07.A03) == null) {
                    i = -488979838;
                } else {
                    AbstractCollection abstractCollectionA0t = immutableList;
                    String str2 = this.A0C;
                    if (str2 != null) {
                        abstractCollectionA0t = AnonymousClass001.A0t();
                        Iterator<E> it = immutableList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            ImmutableList immutableListA03 = ((MontageCard) next).A03();
                            if (immutableListA03 != null && (!(immutableListA03 instanceof Collection) || !immutableListA03.isEmpty())) {
                                Iterator<E> it2 = immutableListA03.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    MontageAddYoursSticker montageAddYoursSticker = ((MontageFeedbackOverlay) it2.next()).A00;
                                    if (C24750yX.areEqual((montageAddYoursSticker == null || (ejk = montageAddYoursSticker.A00) == null || (c58462jcA0K = C18N.A0K(ejk, -979805852, -1956241102)) == null) ? null : c58462jcA0K.A0m(), str2)) {
                                        abstractCollectionA0t.add(next);
                                        break;
                                    }
                                }
                            }
                        }
                        if (abstractCollectionA0t.isEmpty()) {
                            abstractCollectionA0t = immutableList;
                        }
                    }
                    ImmutableList immutableListA02 = C1C4.A02(AbstractC93734aB.A0x(), abstractCollectionA0t);
                    int i2 = montageBucket.A00;
                    int iA06 = -1;
                    if (i2 == -1) {
                        String str3 = this.A01;
                        if (str3 == null && this.A00 == null) {
                            Integer num = this.A0B;
                            if (num == null || num.intValue() != 2) {
                                if (immutableListA02 == null) {
                                    C24750yX.A0F(immutableListA02);
                                }
                                iA00 = AbstractC139246fZ.A00(immutableListA02);
                                if (iA00 >= 0) {
                                }
                            } else {
                                iA06 = 0;
                            }
                            if (immutableListA02 == null) {
                                C24750yX.A0F(immutableListA02);
                            }
                            MontageCard montageCard = (MontageCard) AbstractC12100Xa.A0X(immutableListA02);
                            userKey = montageBucket.A02;
                            userKeyA00 = userKey;
                            if (userKey == null) {
                                C273418w.A0G(this.A04);
                                FbUserSession fbUserSession = this.A02;
                                if (montageCard == null || (montageUser = montageCard.A08) == null) {
                                    userKeyA00 = C30293EGx.A00(fbUserSession, ThreadKey.A0E(j));
                                } else {
                                    if (j != montageCard.A03) {
                                        throw C18N.A0k();
                                    }
                                    userKeyA00 = montageUser.A01;
                                }
                            }
                            str = montageBucket.A05;
                            strA02 = str;
                            if (str == null) {
                                strA02 = ((C30293EGx) C273418w.A0D(this.A04)).A02(this.A02, montageCard, userKeyA00, j);
                            }
                            if (userKeyA00 != userKey && C24750yX.areEqual(strA02, str) && iA06 == i2 && MontageCard.A00(immutableListA02, montageBucket.A03) && !montageBucket.A03()) {
                                i = 792945682;
                            } else {
                                A03(new MontageBucket(montageBucket.A01, userKeyA00, immutableListA02, strA02, iA06, false), enumC30319EIa, this, null, true, z);
                                i = 953966307;
                            }
                        } else {
                            String str4 = this.A00;
                            if (immutableListA02 == null || (str3 == null && str4 == null)) {
                                iA00 = -1;
                            } else {
                                int size = immutableListA02.size();
                                iA00 = 0;
                                while (iA00 < size) {
                                    MontageCard montageCard2 = (MontageCard) immutableListA02.get(iA00);
                                    boolean z2 = true;
                                    if (str3 != null) {
                                        boolean z3 = str3.equals(montageCard2.A0G);
                                        if (str4 == null || !str4.equals(montageCard2.A0K)) {
                                            z2 = false;
                                        }
                                        if (!z3 && !z2) {
                                            iA00++;
                                        } else if (iA00 != -1) {
                                            this.A01 = null;
                                            this.A00 = null;
                                        }
                                    }
                                }
                                iA00 = -1;
                            }
                        }
                    } else {
                        if (montageBucket.A02(i2) == null) {
                            throw AnonymousClass001.A0O();
                        }
                        MontageCard montageCardA02 = montageBucket.A02(i2);
                        if (immutableListA02 != null) {
                            if (montageCardA02 != null) {
                                iA00 = 0;
                                while (iA00 < immutableListA02.size()) {
                                    MontageCard montageCard3 = (MontageCard) immutableListA02.get(iA00);
                                    String str5 = montageCardA02.A0G;
                                    boolean z4 = true;
                                    if (str5 != null) {
                                        boolean z5 = str5.equals(montageCard3.A0G);
                                        String str6 = montageCardA02.A0K;
                                        if (str6 == null || !str6.equals(montageCard3.A0K)) {
                                            z4 = false;
                                        }
                                        if (z5 || z4) {
                                            j2 = iA00 == -1 ? montageCardA02.A05 : 0L;
                                        } else {
                                            iA00++;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (montageCardA02 != null) {
                            }
                        }
                        int size2 = immutableListA02.size();
                        iA00 = 0;
                        while (true) {
                            if (iA00 >= size2) {
                                break;
                            } else if (j2 > ECF.A0s(immutableListA02, iA00).A05) {
                                iA00++;
                            }
                        }
                    }
                    iA06 = iA00;
                    if (immutableListA02 == null) {
                    }
                    MontageCard montageCard4 = (MontageCard) AbstractC12100Xa.A0X(immutableListA02);
                    userKey = montageBucket.A02;
                    userKeyA00 = userKey;
                    if (userKey == null) {
                    }
                    str = montageBucket.A05;
                    strA02 = str;
                    if (str == null) {
                    }
                    if (userKeyA00 != userKey) {
                        A03(new MontageBucket(montageBucket.A01, userKeyA00, immutableListA02, strA02, iA06, false), enumC30319EIa, this, null, true, z);
                        i = 953966307;
                    }
                }
            } else {
                C273418w.A07(c273418w).A06(new EIQ(enumC30319EIa, this, immutableList, j, z));
                i = 1578404832;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(228902568);
            throw th;
        }
    }

    public final void A0D(List list) {
        if (C0DB.A00(list)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long jA07 = ECI.A07(it);
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A04);
                FbUserSession fbUserSession = this.A02;
                UserKey userKeyA00 = C30293EGx.A00(fbUserSession, ThreadKey.A0E(jA07));
                this.A08.add(new C30294EGz(new MontageBucket(new MontageBucketKey(jA07), userKeyA00, null, ((C30293EGx) c0m4A0I.get()).A02(fbUserSession, null, userKeyA00, jA07), -1, false), 1));
            }
        }
        A08();
    }
}
