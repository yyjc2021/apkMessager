package p000X;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.content.p011fb.UriChecker;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.p123io.FileWriteMode;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HGL implements Callable {

    /* renamed from: $t */
    public final int f2064$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public HGL(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2064$t = i;
        this.A00 = obj4;
        this.A02 = obj2;
        this.A01 = obj;
        this.A03 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:571:0x04e7 A[Catch: Exception -> 0x0567, Exception -> 0x069b, TryCatch #3 {Exception -> 0x0567, blocks: (B:493:0x0286, B:495:0x0294, B:496:0x02a3, B:497:0x02af, B:499:0x02b8, B:501:0x0312, B:503:0x0328, B:504:0x0330, B:506:0x0336, B:507:0x033c, B:508:0x034a, B:510:0x0350, B:511:0x0358, B:512:0x035e, B:523:0x0378, B:518:0x0367, B:520:0x036d, B:596:0x0550, B:597:0x0554, B:598:0x055a, B:594:0x0546, B:595:0x054b, B:524:0x0384, B:526:0x03e0, B:528:0x03f3, B:529:0x03fb, B:531:0x0401, B:532:0x0407, B:534:0x040d, B:536:0x0416, B:560:0x04bd, B:537:0x0422, B:539:0x0428, B:541:0x0431, B:542:0x043d, B:544:0x0447, B:545:0x0450, B:547:0x0456, B:549:0x045f, B:551:0x0465, B:553:0x0475, B:555:0x0485, B:556:0x0489, B:558:0x048f, B:561:0x04c2, B:563:0x04cf, B:562:0x04c9, B:566:0x04d3, B:568:0x04d9, B:570:0x04e2, B:589:0x052a, B:593:0x0539, B:571:0x04e7, B:573:0x04ed, B:575:0x04f6, B:576:0x04fb, B:578:0x0505, B:580:0x050b, B:583:0x0515, B:585:0x051b, B:587:0x0524, B:592:0x0533), top: B:781:0x0286, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:576:0x04fb A[Catch: Exception -> 0x0567, Exception -> 0x069b, TryCatch #3 {Exception -> 0x0567, blocks: (B:493:0x0286, B:495:0x0294, B:496:0x02a3, B:497:0x02af, B:499:0x02b8, B:501:0x0312, B:503:0x0328, B:504:0x0330, B:506:0x0336, B:507:0x033c, B:508:0x034a, B:510:0x0350, B:511:0x0358, B:512:0x035e, B:523:0x0378, B:518:0x0367, B:520:0x036d, B:596:0x0550, B:597:0x0554, B:598:0x055a, B:594:0x0546, B:595:0x054b, B:524:0x0384, B:526:0x03e0, B:528:0x03f3, B:529:0x03fb, B:531:0x0401, B:532:0x0407, B:534:0x040d, B:536:0x0416, B:560:0x04bd, B:537:0x0422, B:539:0x0428, B:541:0x0431, B:542:0x043d, B:544:0x0447, B:545:0x0450, B:547:0x0456, B:549:0x045f, B:551:0x0465, B:553:0x0475, B:555:0x0485, B:556:0x0489, B:558:0x048f, B:561:0x04c2, B:563:0x04cf, B:562:0x04c9, B:566:0x04d3, B:568:0x04d9, B:570:0x04e2, B:589:0x052a, B:593:0x0539, B:571:0x04e7, B:573:0x04ed, B:575:0x04f6, B:576:0x04fb, B:578:0x0505, B:580:0x050b, B:583:0x0515, B:585:0x051b, B:587:0x0524, B:592:0x0533), top: B:781:0x0286, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x0856 A[Catch: Exception -> 0x0940, TryCatch #20 {Exception -> 0x0940, blocks: (B:656:0x06d2, B:714:0x0851, B:716:0x0856, B:717:0x0859, B:720:0x0864, B:737:0x08c5, B:765:0x093f, B:764:0x093c, B:695:0x07c4, B:699:0x07ce, B:701:0x07d6, B:733:0x08bb, B:734:0x08c1, B:724:0x088b, B:704:0x07f3, B:707:0x0809, B:709:0x081e, B:711:0x0822, B:713:0x0830, B:729:0x089b, B:730:0x089f, B:731:0x08a4, B:732:0x08b0, B:712:0x082d, B:727:0x0896), top: B:812:0x06d2, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:796:0x07c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:859:0x08b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:865:0x0864 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:867:0x06c8 A[SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        String strA0B;
        String strA00;
        InputStream fileInputStream;
        boolean z;
        MediaResource mediaResourceA0p;
        C33928FyH c33928FyH;
        HashSet hashSetA0y;
        int i;
        int size;
        EWW eww;
        int i2;
        ImmutableList immutableListM410of;
        int i3;
        ImmutableList immutableList;
        int size2;
        ImmutableList.Builder builder;
        String strA002;
        HT4 ht4A0y;
        C34181GBe c34181GBeA00;
        Throwable thA0L;
        HSB hsb;
        ImmutableList immutableListA0c;
        FVX fvx;
        String strA0t;
        C31661EqO c31661EqO;
        switch (this.f2064$t) {
            case 0:
                return C1O9.A02((FbUserSession) this.A02).A05(new C99824lL((C84803wu) this.A03), C1081055s.A01);
            case 1:
                try {
                    ((ListenableFuture) this.A00).get();
                    ((ListenableFuture) this.A02).get();
                    C34677GdV c34677GdV = (C34677GdV) this.A03;
                    c34677GdV.A08.clear();
                    c34677GdV.A09.clear();
                    c34677GdV.A06.clear();
                    c34677GdV.A07.clear();
                    ((HPA) this.A01).CYS(null);
                    return null;
                } catch (Exception unused) {
                    ((HPA) this.A01).C4O(ECF.A1I("Failed to update blacklist"));
                    return null;
                }
            case 2:
                try {
                    ((ListenableFuture) this.A00).get();
                    ((ListenableFuture) this.A02).get();
                    C34677GdV c34677GdV2 = (C34677GdV) this.A03;
                    Set set = c34677GdV2.A08;
                    int size3 = set.size();
                    Set set2 = c34677GdV2.A09;
                    int size4 = size3 - set2.size();
                    set.clear();
                    set2.clear();
                    c34677GdV2.A06.clear();
                    c34677GdV2.A07.clear();
                    ((HPA) this.A01).CYS(Integer.valueOf(size4));
                    return null;
                } catch (Exception unused2) {
                    ((HPA) this.A01).C4O(ECF.A1I("Failed to update whitelist"));
                    return null;
                }
            case 3:
                C32786Fbm c32786Fbm = (C32786Fbm) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                EnumC32503FMv enumC32503FMv = (EnumC32503FMv) this.A02;
                AbstractCollection abstractCollection = (AbstractCollection) this.A01;
                int size5 = abstractCollection.size();
                String str = enumC32503FMv.loggingName;
                Exception exc = null;
                Exception exc2 = null;
                Exception e = null;
                C24750yX.A0G(str, 1);
                int i4 = -1;
                int i5 = -1;
                int i6 = -1;
                int i7 = -1;
                int i8 = -1;
                int size6 = -1;
                int size7 = -1;
                int i9 = -1;
                int size8 = -1;
                int size9 = -1;
                try {
                    hashSetA0y = C18N.A0y(abstractCollection);
                    int size10 = hashSetA0y.size();
                    C473726k c473726k = (C473726k) C273418w.A0D(c32786Fbm.A05);
                    ImmutableList immutableList2 = C26W.A03;
                    C473126d c473126dA00 = ((C472926b) c473726k.A00.get()).A00("search cache fbids");
                    c473126dA00.A05 = immutableList2;
                    C475327e c475327e = (C475327e) C273418w.A0D(((C27b) C1C7.A04(fbUserSession, 98342)).A00);
                    ImmutableList immutableListA01 = ((C477628h) C273418w.A0D(c475327e.A00)).A01(c473126dA00.A05);
                    C24750yX.A0C(immutableListA01);
                    C475527g c475527g = (C475527g) C273418w.A0D(c475327e.A03);
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    C478128n c478128n = (C478128n) c475527g.A05.get();
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c478128n, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new EDN(46, immutableListA01, c478128n, mailboxFutureImplA04), false);
                    try {
                        C32267F8s c32267F8s = (C32267F8s) ((MailboxNullable) mailboxFutureImplA04.get()).value;
                        if (c32267F8s != null) {
                            for (int i10 = 0; i10 < C18N.A04(c32267F8s); i10++) {
                                builderA0x.add((Object) AbstractC22356AkH.A0s(c32267F8s.mResultSet, i10, 0));
                            }
                        }
                        ImmutableList immutableListA012 = C1C4.A01(builderA0x);
                        HG5 hg5 = new HG5();
                        hg5.A01 = immutableListA012;
                        hg5.A00 = -1;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        i = 0;
                        int i11 = 0;
                        while (hg5.hasNext()) {
                            try {
                                hashSetA0y.remove(hg5.next());
                                i11++;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    C0GM.A00(hg5, th);
                                    throw th2;
                                }
                            }
                        }
                        size = hashSetA0y.size();
                        i4 = i11;
                        i5 = size10 - size;
                        C273418w.A0G(c32786Fbm.A04);
                        EnumC28011By enumC28011By = EnumC28011By.A0M;
                        C101154nt c101154nt = new C101154nt();
                        AbstractC93744aC.A1C(c101154nt, "folder", enumC28011By.dbName);
                        c101154nt.A03(new EYO("thread_key", AbstractC10760Rg.A0Z("GROUP", "%")));
                        SQLiteDatabase sQLiteDatabaseA06 = AbstractC93764aE.A06(fbUserSession);
                        Cursor cursorA05 = sQLiteDatabaseA06.isOpen() ? ((C7E4) C1C7.A04(fbUserSession, 115501)).A05(sQLiteDatabaseA06, c101154nt.A01(), null, EWW.A02, c101154nt.A02()) : null;
                        Preconditions.checkNotNull(cursorA05);
                        eww = new EWW(cursorA05);
                        eww.A01 = fbUserSession;
                        eww.A00 = eww.A02.getColumnIndexOrThrow("thread_key");
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        i2 = 0;
                    } catch (InterruptedException | ExecutionException e2) {
                        throw new RuntimeException("Error during orca contact ids load: ", e2);
                    }
                } catch (Exception e3) {
                    e = e3;
                }
                while (true) {
                    try {
                        if (eww.hasNext()) {
                            Object next = eww.next();
                            if (next == null) {
                                throw AnonymousClass001.A0P("Somehow `next()` returned null after calling `hasNext()`");
                            }
                            hashSetA0y.remove(C18O.A0g((ThreadKey) next));
                            i2++;
                        } else {
                            eww.close();
                            int size11 = hashSetA0y.size();
                            i6 = i2;
                            i7 = size - size11;
                            long millis = TimeUnit.DAYS.toMillis(14L);
                            GT2 gt2 = (GT2) C273418w.A0D(c32786Fbm.A02);
                            C18O.A12(gt2.A00);
                            GT2.A06(gt2, millis);
                            C101154nt c101154ntA01 = GT2.A01(gt2, millis);
                            EWT ewt = new EWT(gt2.A01.get().query(true, "search_items", AbstractC33635Fsu.A00, c101154ntA01.A01(), c101154ntA01.A02(), null, null, null, null));
                            while (ewt.hasNext()) {
                                try {
                                    C07260Aa.A00(hashSetA0y).remove(ewt.next());
                                    i++;
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        C0GM.A00(ewt, th3);
                                        throw th4;
                                    }
                                }
                            }
                            ewt.close();
                            i8 = i;
                            size6 = size11 - hashSetA0y.size();
                            ImmutableList immutableListA0d = C18N.A0d(hashSetA0y);
                            size7 = immutableListA0d.size();
                            if (size7 != 0) {
                                try {
                                    FXv fXv = (FXv) C273418w.A0D(c32786Fbm.A03);
                                    if (immutableListA0d.isEmpty()) {
                                        ImmutableList immutableListA0c2 = C18N.A0c();
                                        fvx = new FVX();
                                        fvx.A00 = 0;
                                        fvx.A01 = immutableListA0c2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } else {
                                        immutableListA0d.size();
                                        if (enumC32503FMv == EnumC32503FMv.A09) {
                                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                            size2 = 0;
                                            graphQlQueryParamSetA0U.A07("ids", immutableListA0d);
                                            String string = Integer.toString(((C56662gH) C273418w.A0D(fXv.A01)).A01());
                                            C24750yX.A0C(string);
                                            graphQlQueryParamSetA0U.A05("profile_pic_small_size", ECG.A0n(string));
                                            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(EkL.class, null, "MessagingSearchCacheThreadsQuery", null, "fbandroid", null, -2092064769, 0, 806399589L, 806399589L, false, true));
                                            C273418w.A0G(fXv.A02);
                                            EkL ekL = (EkL) ECG.A0u(AbstractC93744aC.A0T(fbUserSession, c84793wtA0F));
                                            if (ekL != null) {
                                                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ekL, C31300EkK.class, 1754948465, 1361958765);
                                                size2 = immutableListA0x.size();
                                                if (!immutableListA0x.isEmpty()) {
                                                    builder = ImmutableList.builder();
                                                    C4GG c4ggA0e = C18N.A0e(immutableListA0x);
                                                    while (c4ggA0e.hasNext()) {
                                                        try {
                                                            c31661EqO = (C31661EqO) AbstractC165607oQ.A0H((C31300EkK) c4ggA0e.next(), C31661EqO.class, 1326730245, -706963598);
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                        }
                                                        try {
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            if (c31661EqO != null) {
                                                                C31305EkQ c31305EkQA0w = c31661EqO.A0w();
                                                                if (c31305EkQA0w == null || (strA0t = c31305EkQA0w.A0t(1930607596)) == null) {
                                                                    strA0t = "null_thread_key";
                                                                }
                                                            } else {
                                                                strA0t = "null_model";
                                                            }
                                                            C18960nH.A0M("SearchCacheItemParser", "Unable to parse group SearchCacheItem with ID: %s", e, strA0t);
                                                        }
                                                        if (!GR3.A03(c31661EqO)) {
                                                            throw AnonymousClass001.A0L("Unknown group SearchCacheItem model");
                                                            break;
                                                        } else {
                                                            builder.add((Object) GR3.A00(c31661EqO));
                                                        }
                                                    }
                                                    immutableListA0c = builder.build();
                                                    C24750yX.A0C(immutableListA0c);
                                                    immutableListA0c.size();
                                                    fvx = new FVX();
                                                    fvx.A00 = size2;
                                                    fvx.A01 = immutableListA0c;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                }
                                                immutableListA0c = ImmutableList.m410of();
                                                C24750yX.A0C(immutableListA0c);
                                                immutableListA0c.size();
                                                fvx = new FVX();
                                                fvx.A00 = size2;
                                                fvx.A01 = immutableListA0c;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            }
                                            immutableListA0c = C18N.A0c();
                                            fvx = new FVX();
                                            fvx.A00 = size2;
                                            fvx.A01 = immutableListA0c;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        } else {
                                            GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                                            size2 = 0;
                                            graphQlQueryParamSetA0U2.A07("ids", immutableListA0d);
                                            String string2 = Integer.toString(((C56662gH) C273418w.A0D(fXv.A01)).A01());
                                            C24750yX.A0C(string2);
                                            graphQlQueryParamSetA0U2.A05("profile_pic_small_size", ECG.A0n(string2));
                                            C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U2, new C84783ws(C31299EkJ.class, null, "MessagingSearchCacheQuery", null, "fbandroid", null, -1755174062, 0, 2696083106L, 2696083106L, false, true));
                                            C273418w.A0G(fXv.A02);
                                            C31299EkJ c31299EkJ = (C31299EkJ) ECG.A0u(AbstractC93744aC.A0T(fbUserSession, c84793wtA0F2));
                                            if (c31299EkJ != null) {
                                                ImmutableList immutableListA0p = AbstractC22353AkE.A0p(c31299EkJ, C31678Eqf.class, -224787375);
                                                size2 = immutableListA0p.size();
                                                if (!immutableListA0p.isEmpty()) {
                                                    builder = ImmutableList.builder();
                                                    C4GG c4ggA0e2 = C18N.A0e(immutableListA0p);
                                                    while (c4ggA0e2.hasNext()) {
                                                        C31678Eqf c31678Eqf = (C31678Eqf) c4ggA0e2.next();
                                                        try {
                                                            C31314EkZ c31314EkZA0z = c31678Eqf.A0z();
                                                            if (c31314EkZA0z == null || c31314EkZA0z.A0t(-147132913) == null) {
                                                                C31308EkT c31308EkTA0x = c31678Eqf.A0x();
                                                                if (c31308EkTA0x != null && c31308EkTA0x.A0t(-147132913) != null) {
                                                                    c34181GBeA00 = GR3.A01(c31678Eqf.A0x(), EnumC32503FMv.A0C);
                                                                } else if (!GR3.A03(c31678Eqf.A0w())) {
                                                                    C31310EkV c31310EkVA0y = c31678Eqf.A0y();
                                                                    if (c31310EkVA0y != null && c31310EkVA0y.A0t(-803548981) != null) {
                                                                        C31310EkV c31310EkVA0y2 = c31678Eqf.A0y();
                                                                        if (c31310EkVA0y2 != null) {
                                                                            C31309EkU c31309EkU = (C31309EkU) c31310EkVA0y2.A0L(1167822946, C31309EkU.class, -642209935);
                                                                            String uri = (c31309EkU == null || (hsb = (HSB) AbstractC165607oQ.A0H(c31309EkU, C31682Eqj.class, -1117149013, 1076393585)) == null) ? null : hsb.getUri();
                                                                            String strA0t2 = c31310EkVA0y2.A0t(-803548981);
                                                                            if (strA0t2 != null) {
                                                                                Integer num = C0RG.A01;
                                                                                boolean booleanValue = c31310EkVA0y2.getBooleanValue(1565553213);
                                                                                C24750yX.A0G(num, 0);
                                                                                c34181GBeA00 = AbstractC34256GFa.A01(strA0t2, c31310EkVA0y2.A0t(883692091), uri, Fn0.A00(C0RG.A0C, Fn0.A00(num, 0L, booleanValue), c31310EkVA0y2.getBooleanValue(297677996)));
                                                                            }
                                                                        }
                                                                        thA0L = AnonymousClass001.A0P("pageId must be non-null after checking isSearchCachePage ");
                                                                        throw thA0L;
                                                                    }
                                                                    thA0L = AnonymousClass001.A0L("Unknown SearchCacheItem model");
                                                                    throw thA0L;
                                                                    break;
                                                                } else {
                                                                    c34181GBeA00 = GR3.A00(c31678Eqf.A0w());
                                                                }
                                                            } else {
                                                                c34181GBeA00 = GR3.A02(c31678Eqf.A0z(), EnumC32503FMv.A0C);
                                                            }
                                                            builder.add((Object) c34181GBeA00);
                                                        } catch (Exception e6) {
                                                            if (c31678Eqf == null) {
                                                                strA002 = "null_model";
                                                                C18960nH.A0K("SearchCacheItemParser", "Unable to parse SearchCacheItem with ID: %s", e6, strA002);
                                                            } else {
                                                                C31314EkZ c31314EkZA0z2 = c31678Eqf.A0z();
                                                                if (c31314EkZA0z2 != null) {
                                                                    int i12 = -147132913;
                                                                    if (c31314EkZA0z2.A0t(-147132913) != null) {
                                                                        ht4A0y = c31678Eqf.A0z();
                                                                    } else {
                                                                        C31308EkT c31308EkTA0x2 = c31678Eqf.A0x();
                                                                        if (c31308EkTA0x2 != null) {
                                                                            i12 = -147132913;
                                                                            if (c31308EkTA0x2.A0t(-147132913) != null) {
                                                                                ht4A0y = c31678Eqf.A0x();
                                                                            } else if (GR3.A03(c31678Eqf.A0w())) {
                                                                                C31661EqO c31661EqOA0w = c31678Eqf.A0w();
                                                                                if (c31661EqOA0w != null && (ht4A0y = c31661EqOA0w.A0w()) != null) {
                                                                                    i12 = 1930607596;
                                                                                    strA002 = ht4A0y.A0t(i12);
                                                                                    if (strA002 == null) {
                                                                                    }
                                                                                    C18960nH.A0K("SearchCacheItemParser", "Unable to parse SearchCacheItem with ID: %s", e6, strA002);
                                                                                }
                                                                                strA002 = "null_model";
                                                                                C18960nH.A0K("SearchCacheItemParser", "Unable to parse SearchCacheItem with ID: %s", e6, strA002);
                                                                            } else {
                                                                                C31310EkV c31310EkVA0y3 = c31678Eqf.A0y();
                                                                                if (c31310EkVA0y3 != null) {
                                                                                    i12 = -803548981;
                                                                                    if (c31310EkVA0y3.A0t(-803548981) != null) {
                                                                                        ht4A0y = c31678Eqf.A0y();
                                                                                    }
                                                                                }
                                                                                strA002 = AbstractC165597oP.A00(229);
                                                                                C18960nH.A0K("SearchCacheItemParser", "Unable to parse SearchCacheItem with ID: %s", e6, strA002);
                                                                            }
                                                                        }
                                                                    }
                                                                    if (ht4A0y != null) {
                                                                        strA002 = ht4A0y.A0t(i12);
                                                                        if (strA002 == null) {
                                                                        }
                                                                        C18960nH.A0K("SearchCacheItemParser", "Unable to parse SearchCacheItem with ID: %s", e6, strA002);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    immutableListA0c = builder.build();
                                                    C24750yX.A0C(immutableListA0c);
                                                    immutableListA0c.size();
                                                    fvx = new FVX();
                                                    fvx.A00 = size2;
                                                    fvx.A01 = immutableListA0c;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                }
                                                immutableListA0c = ImmutableList.m410of();
                                                C24750yX.A0C(immutableListA0c);
                                                immutableListA0c.size();
                                                fvx = new FVX();
                                                fvx.A00 = size2;
                                                fvx.A01 = immutableListA0c;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            }
                                            immutableListA0c = C18N.A0c();
                                            fvx = new FVX();
                                            fvx.A00 = size2;
                                            fvx.A01 = immutableListA0c;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        }
                                    }
                                    immutableListM410of = fvx.A01;
                                    int i13 = fvx.A00;
                                    size8 = immutableListM410of.size();
                                    i9 = i13;
                                } catch (Exception e7) {
                                    C18960nH.A0K("SearchCacheUpdater", "[%s] Exception getting results from GraphQL", e7, enumC32503FMv);
                                    exc2 = e7;
                                    immutableListM410of = ImmutableList.m410of();
                                }
                                try {
                                    GT2 gt22 = (GT2) C273418w.A0D(c32786Fbm.A02);
                                    C18O.A12(gt22.A00);
                                    if (!immutableListM410of.isEmpty()) {
                                        SQLiteDatabase sQLiteDatabase = gt22.A01.get();
                                        try {
                                            try {
                                                AbstractC058503g.A01(sQLiteDatabase, 197583343);
                                                C4GG it = immutableListM410of.iterator();
                                                while (it.hasNext()) {
                                                    C34181GBe c34181GBe = (C34181GBe) it.next();
                                                    ContentValues contentValuesA00 = GT2.A00(gt22, c34181GBe);
                                                    String str2 = c34181GBe.A0D;
                                                    EnumC32503FMv enumC32503FMv2 = c34181GBe.A07;
                                                    AbstractC058503g.A00(-1117577775);
                                                    sQLiteDatabase.insertWithOnConflict("search_items", null, contentValuesA00, 5);
                                                    AbstractC058503g.A00(-984551821);
                                                    if (enumC32503FMv2 == EnumC32503FMv.A09 && (immutableList = c34181GBe.A09) != null) {
                                                        C4GG it2 = immutableList.iterator();
                                                        while (it2.hasNext()) {
                                                            C34181GBe c34181GBe2 = (C34181GBe) it2.next();
                                                            ContentValues contentValuesA002 = GT2.A00(gt22, c34181GBe2);
                                                            String str3 = c34181GBe2.A0D;
                                                            AbstractC058503g.A00(172172387);
                                                            long jInsertWithOnConflict = sQLiteDatabase.insertWithOnConflict("search_items", null, contentValuesA002, 4);
                                                            AbstractC058503g.A00(917630324);
                                                            if (jInsertWithOnConflict == -1) {
                                                                contentValuesA002.remove("fbid");
                                                                contentValuesA002.remove("item_type");
                                                                ECI.A1B(contentValuesA002, sQLiteDatabase, new C38171l0("fbid", str3), "search_items");
                                                            }
                                                            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                                                            contentValuesA0A.put("group_fbid", str2);
                                                            contentValuesA0A.put("participant_fbid", str3);
                                                            AbstractC058503g.A00(1288221842);
                                                            sQLiteDatabase.insertWithOnConflict("group_participants", null, contentValuesA0A, 4);
                                                            AbstractC058503g.A00(900159906);
                                                            GT2.A05(sQLiteDatabase, fbUserSession, gt22, c34181GBe2);
                                                        }
                                                    }
                                                    GT2.A05(sQLiteDatabase, fbUserSession, gt22, c34181GBe);
                                                }
                                                sQLiteDatabase.setTransactionSuccessful();
                                                i3 = 2077911052;
                                            } catch (Exception e8) {
                                                C18960nH.A0J("SearchCacheDb#storeSearchCacheItems", "Exception storing items", e8);
                                                i3 = -1185099815;
                                            }
                                            AbstractC058503g.A03(sQLiteDatabase, i3);
                                        } catch (Throwable th5) {
                                            AbstractC058503g.A03(sQLiteDatabase, -1508683809);
                                            throw th5;
                                        }
                                    }
                                } catch (Exception e9) {
                                    C18960nH.A0K("SearchCacheUpdater", "[%s] Exception inserting items into the db", e9, enumC32503FMv);
                                    exc = e9;
                                }
                                size9 = size7 > immutableListM410of.size() ? ImmutableList.copyOf((Collection) AbstractC1072852c.A00(new EEX(immutableListM410of, 19), immutableListA0d)).size() : 0;
                            }
                        }
                    } catch (Throwable th6) {
                        try {
                            throw th6;
                        } catch (Throwable th7) {
                            C0GM.A00(eww, th6);
                            throw th7;
                        }
                    }
                    e = e3;
                }
                return new GBb(exc, exc2, e, str, i4, i8, i6, size9, size5, size7, i5, size6, i7, size8, i9);
            case 4:
                return ((InterfaceC36393HQs) this.A01).D02((G65) this.A03, this.A02);
            case 5:
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                List list = (List) this.A01;
                int size12 = list.size();
                Iterator it3 = list.iterator();
                int i14 = 0;
                while (it3.hasNext()) {
                    MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it3);
                    try {
                        C32994Fgt c32994Fgt = (C32994Fgt) this.A03;
                        FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                        Uri uri2 = mediaResourceA0q.A0G;
                        ParcelFileDescriptor parcelFileDescriptor = null;
                        try {
                            if (AnonymousClass001.A1Q(uri2, "android.resource") && (strA0B = mediaResourceA0q.A0y) != null) {
                                strA00 = ((GCP) C273418w.A0D(c32994Fgt.A05)).A00(strA0B);
                                C273418w.A0G(c32994Fgt.A07);
                                if (C48657NEw.A02.contains(strA0B)) {
                                    fileInputStream = null;
                                    z = true;
                                    if (strA00 != null) {
                                    }
                                    throw AnonymousClass002.A05(uri2, "Unable to find extension for ", AnonymousClass001.A0k());
                                }
                                fileInputStream = ((ContentResolver) C273418w.A0D(c32994Fgt.A03)).openInputStream(uri2);
                                z = false;
                                if (strA00 != null) {
                                }
                                throw AnonymousClass002.A05(uri2, "Unable to find extension for ", AnonymousClass001.A0k());
                            }
                            if (C0CP.A02(uri2)) {
                                strA0B = ((ContentResolver) C273418w.A0D(c32994Fgt.A03)).getType(uri2);
                                Preconditions.checkState(AnonymousClass001.A1S(strA0B), "Unable to get mime type for %s", uri2);
                                GCP gcp = (GCP) C273418w.A0D(c32994Fgt.A05);
                                C24750yX.A0F(strA0B);
                                strA00 = gcp.A00(strA0B);
                                C273418w.A0G(c32994Fgt.A07);
                                ImmutableSet immutableSet = C48657NEw.A02;
                                C24750yX.A0G(strA0B, 0);
                                if (C48657NEw.A02.contains(strA0B)) {
                                    fileInputStream = null;
                                    z = true;
                                } else {
                                    fileInputStream = ((ContentResolver) C273418w.A0D(c32994Fgt.A03)).openInputStream(uri2);
                                    z = false;
                                }
                            } else {
                                if (!C0CP.A03(uri2)) {
                                    throw AnonymousClass001.A0L("Uri must be a content, resource, or file uri");
                                }
                                strA0B = mediaResourceA0q.A0y;
                                strA00 = (strA0B == null && (strA0B = ((C5VN) C273418w.A0D(c32994Fgt.A06)).A0B(uri2)) == null) ? null : ((GCP) C273418w.A0D(c32994Fgt.A05)).A00(strA0B);
                                UriChecker uriChecker = (UriChecker) C273418w.A0D(c32994Fgt.A08);
                                if (!C0CP.A03(uri2)) {
                                    throw AnonymousClass002.A05(uri2, "Not a file uri: ", AnonymousClass001.A0k());
                                }
                                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = uriChecker.A00.openFileDescriptor(uri2, "r");
                                if (AbstractC12610aP.A03(parcelFileDescriptorOpenFileDescriptor)) {
                                    C2R7 c2r7A0H = ECF.A0H("security_error");
                                    c2r7A0H.A0E(TraceFieldType.Uri, uri2.toString());
                                    try {
                                        c2r7A0H.A0E(AbstractC36434HSp.A00(40), AnonymousClass001.A0G(uri2.getPath()).getCanonicalPath());
                                    } catch (IOException unused3) {
                                    }
                                    C35291fi c35291fi = uriChecker.A01;
                                    if (C30490EPv.A00 == null) {
                                        synchronized (C30490EPv.class) {
                                            try {
                                                if (C30490EPv.A00 == null) {
                                                    C30490EPv.A00 = new C30490EPv(c35291fi);
                                                }
                                            } catch (Throwable th8) {
                                                throw th8;
                                            }
                                        }
                                    }
                                    C30490EPv.A00.A02(c2r7A0H);
                                    try {
                                        parcelFileDescriptorOpenFileDescriptor.close();
                                    } catch (IOException unused4) {
                                    }
                                    FQE fqe = new FQE(AnonymousClass001.A0Z(uri2, "Uri not valid: ", AnonymousClass001.A0k()));
                                    fqe.uri = uri2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    throw fqe;
                                }
                                if (strA0B != null) {
                                    try {
                                        C273418w.A0G(c32994Fgt.A07);
                                        if (C48657NEw.A02.contains(strA0B)) {
                                            fileInputStream = null;
                                            parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                                            z = true;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                                    }
                                }
                                fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                                parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                                z = false;
                            }
                            if (strA00 != null) {
                                try {
                                    if (strA00.length() != 0) {
                                        if (strA0B != null) {
                                            String strA0N = AbstractC10760Rg.A0N(strA00, '.');
                                            if (z) {
                                                MSQ msqA00 = ((C48657NEw) C273418w.A0D(c32994Fgt.A07)).A00(uri2, fbUserSession2, C0RG.A00, "orca_share_media", strA0N, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH, 85);
                                                int iIntValue = msqA00.A02.intValue();
                                                if (iIntValue != 0) {
                                                    if (iIntValue != 1) {
                                                        throw AnonymousClass001.A0P("Unknown resize state returned from PhotoResizeHelper.resizePhoto()");
                                                    }
                                                    Throwables.propagate(msqA00.A01);
                                                    throw C0RU.createAndThrow();
                                                }
                                                C5VS c5vsA01 = C5VS.A01(mediaResourceA0q);
                                                Uri uriFromFile = Uri.fromFile(msqA00.A00);
                                                C24750yX.A0C(uriFromFile);
                                                c5vsA01.A0G = uriFromFile;
                                                mediaResourceA0p = AbstractC93734aB.A0p(c5vsA01);
                                                if (fileInputStream != null) {
                                                }
                                                if (parcelFileDescriptor != null) {
                                                    parcelFileDescriptor.close();
                                                }
                                                arrayListA0t.add(mediaResourceA0p);
                                                i14++;
                                                c33928FyH = (C33928FyH) this.A02;
                                                if (c33928FyH == null) {
                                                    InterfaceC36404HRe interfaceC36404HRe = c33928FyH.A00.A00.A00.A00.A00.A09;
                                                    G6B g6bB0n = interfaceC36404HRe.B0n();
                                                    FVf fVf = new FVf();
                                                    fVf.A00 = i14;
                                                    fVf.A01 = size12;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    g6bB0n.A0E = fVf;
                                                    InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
                                                }
                                            } else {
                                                File fileA00 = ((C48313Mz7) c32994Fgt.A01.get()).A00(uri2, C0RG.A00, "orca_share_media", strA0B, strA0N);
                                                if (fileA00 != null) {
                                                    RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
                                                    if (fileInputStream == null) {
                                                        throw AnonymousClass001.A0O();
                                                    }
                                                    FileOutputStream fileOutputStream = new FileOutputStream(fileA00, regularImmutableSet.contains(FileWriteMode.A01));
                                                    try {
                                                        AbstractC112445Ot.A00(fileInputStream, fileOutputStream);
                                                        fileOutputStream.close();
                                                        Uri uriFromFile2 = Uri.fromFile(fileA00);
                                                        C5VS c5vsA012 = C5VS.A01(mediaResourceA0q);
                                                        C24750yX.A0F(uriFromFile2);
                                                        c5vsA012.A03(uriFromFile2);
                                                        c5vsA012.A0r = uriFromFile2.getLastPathSegment();
                                                        c5vsA012.A07 = fileA00.length();
                                                        mediaResourceA0p = AbstractC93734aB.A0p(c5vsA012);
                                                    } catch (Throwable th10) {
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th10;
                                                        } catch (Throwable th11) {
                                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th10, th11);
                                                            throw th10;
                                                        }
                                                    }
                                                }
                                            }
                                            fileInputStream.close();
                                            if (parcelFileDescriptor != null) {
                                            }
                                            arrayListA0t.add(mediaResourceA0p);
                                            i14++;
                                            c33928FyH = (C33928FyH) this.A02;
                                            if (c33928FyH == null) {
                                            }
                                        }
                                        throw new IOException(AbstractC44809L6o.A00(229));
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                }
                            }
                            throw AnonymousClass002.A05(uri2, "Unable to find extension for ", AnonymousClass001.A0k());
                            if (parcelFileDescriptor == null) {
                                throw th;
                            }
                            parcelFileDescriptor.close();
                            throw th;
                        } catch (Throwable th13) {
                            throw th13;
                        }
                    } catch (Exception e10) {
                        Throwables.propagate(e10);
                        throw C0RU.createAndThrow();
                    }
                }
                return arrayListA0t;
            default:
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Object obj = this.A01;
                if (obj != null) {
                    arrayListA0t2.add(obj);
                }
                List list2 = (List) this.A03;
                int size13 = list2.size() - 1;
                for (int i15 = 0; i15 < size13; i15++) {
                    arrayListA0t2.add(ECF.A1D((Future) list2.get(i15)));
                }
                G1B g1b = (G1B) this.A00;
                g1b.A01 = arrayListA0t2;
                g1b.A00 = (C2CD) ((Future) this.A02).get();
                return g1b;
        }
    }
}
