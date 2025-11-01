package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* renamed from: X.EEp */
/* loaded from: classes7.dex */
public final class C30242EEp implements InterfaceC36393HQs {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C31768EsK A0I;
    public C32944Ffe A0J;
    public HNS A0K;
    public C2B8 A0L;
    public C30239EEm A0M;
    public C33902Fxr A0N;
    public C34222GDf A0O;
    public Long A0P;
    public String A0Q;
    public Map A0R;
    public Future A0S;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EMV A00(C30242EEp c30242EEp, C34222GDf c34222GDf, String str, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i;
        if (c34222GDf == null || (i = c34222GDf.A01) <= 0) {
            return ECI.A0U();
        }
        C273418w c273418wA01 = C273318u.A01(c30242EEp.A00, 98624);
        C0M4 c0m4 = c30242EEp.A05;
        C32961Fg5 c32961Fg5 = (C32961Fg5) c0m4.get();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SuggestedSectionDataSource:");
        G4C g4cA00 = c32961Fg5.A00(c34222GDf, AnonymousClass001.A0b(c34222GDf.A02, sbA0k));
        if (g4cA00 != null) {
            ImmutableList immutableList = g4cA00.A01;
            if (immutableList.isEmpty()) {
                boolean z2 = c34222GDf.A05;
                int i2 = i;
                if (z2) {
                    i2 = i + c34222GDf.A00;
                }
                if (str != null) {
                    ImmutableList immutableListA02 = c30242EEp.A02(i2);
                    C35405GrV c35405GrV = (C35405GrV) C273418w.A0D(c273418wA01);
                    C24750yX.A0G(c35405GrV, 1);
                    ImmutableList immutableListA022 = (immutableListA02 == null || immutableListA02.isEmpty()) ? ImmutableList.m410of() : EEX.A00(immutableListA02, new C22481AmL(str, c35405GrV, 30), 17);
                    C24750yX.A0F(immutableListA022);
                    if (immutableListA022 == null) {
                        immutableListA022 = c30242EEp.A02(i2);
                    }
                    C31768EsK c31768EsK = c30242EEp.A0I;
                    if (c31768EsK != null) {
                        c31768EsK.A00 = immutableListA022.size();
                        if (!immutableListA022.isEmpty()) {
                            ((C30246EEu) immutableListA022.get(0)).A01 = c31768EsK;
                        }
                        ECF.A0d(c30242EEp.A04).A01(c31768EsK, "search ended");
                    }
                    int size = immutableListA022.size();
                    if (i2 > size) {
                        i2 = size;
                    }
                    ImmutableList immutableListSubList = immutableListA022.subList(0, i2);
                    C24750yX.A0C(immutableListSubList);
                    g4cA00 = new G4C(EL0.A0l, immutableListSubList, Integer.valueOf(i), null, z2);
                    ((C32961Fg5) c0m4.get()).A01(c34222GDf, g4cA00, "SuggestedSectionDataSource");
                }
            } else {
                if (z) {
                    C35405GrV c35405GrV2 = (C35405GrV) C273418w.A0D(c273418wA01);
                    C24750yX.A0G(c35405GrV2, 1);
                    ImmutableList immutableListM410of = immutableList.isEmpty() ? ImmutableList.m410of() : EEX.A00(immutableList, new C22481AmL(str, c35405GrV2, 30), 17);
                    C24750yX.A0F(immutableListM410of);
                    g4cA00 = new G4C(EL0.A0l, immutableListM410of, g4cA00.A02, null, g4cA00.A04);
                    ((C32961Fg5) c0m4.get()).A01(c34222GDf, g4cA00, "SuggestedSectionDataSource");
                }
                if (c34222GDf.A06) {
                    g4cA00 = ((C32915Fei) C273418w.A0D(c30242EEp.A0F)).A00(c30242EEp.A01, g4cA00);
                }
            }
        }
        EMV emv = EMV.A03;
        return new EMV(ImmutableList.m411of((Object) g4cA00), C0RG.A0j, g4cA00.A01.size());
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final FXy A01(C30242EEp c30242EEp, int i) {
        ImmutableList immutableListCopyOf;
        String strA02;
        FUQ fuq;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (!((C34421dv) C273418w.A0D(c30242EEp.A0G)).A01()) {
            C273418w.A0G(c30242EEp.A0B);
            FbUserSession fbUserSession = c30242EEp.A01;
            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36318028706624814L)) {
                G0B g0b = (G0B) C273418w.A0D(c30242EEp.A0C);
                Integer num = C0RG.A01;
                SettableFuture settableFutureA0f = C18N.A0f();
                MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A04(fbUserSession, 99763);
                g0b.A00.get();
                Integer numValueOf = Integer.valueOf(1 - num.intValue() != 0 ? 3 : 0);
                PrivacyContext privacyContextA00 = ((C48272Au) g0b.A01.get()).A00(Long.toString(802523197203077L));
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C30265EFs(10, mailboxFutureImplA04, numValueOf, mailboxFeature, privacyContextA00), false);
                EDK.A03(mailboxFutureImplA04, g0b, settableFutureA0f, 12);
                try {
                    fuq = (FUQ) settableFutureA0f.get();
                    if (fuq == null) {
                        ImmutableList immutableListM410of = ImmutableList.m410of();
                        fuq = new FUQ();
                        fuq.A01 = null;
                        fuq.A00 = immutableListM410of;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                } catch (InterruptedException | ExecutionException unused) {
                    ImmutableList immutableListM410of2 = ImmutableList.m410of();
                    fuq = new FUQ();
                    fuq.A01 = null;
                    fuq.A00 = immutableListM410of2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                fuq.A00.size();
                ImmutableList immutableList = fuq.A00;
                C24750yX.A0B(immutableList);
                immutableListCopyOf = c30242EEp.A03(immutableList, i);
                strA02 = fuq.A01;
            } else {
                C61652qu c61652quA00 = ((C36621i4) C273418w.A0D(c30242EEp.A0D)).A00(EnumC36231hP.A09);
                strA02 = c61652quA00.A01;
                ImmutableCollection immutableCollection = (ImmutableCollection) c61652quA00.A00;
                if (immutableCollection.isEmpty()) {
                    immutableListCopyOf = C18N.A0c();
                } else {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG c4ggA0e = C18N.A0e(immutableCollection);
                    while (c4ggA0e.hasNext()) {
                        C4LD c4ld = (C4LD) c4ggA0e.next();
                        String str = c4ld.A04;
                        builder.add((Object) str);
                        mapA0w.put(str, Float.valueOf(c4ld.A00));
                    }
                    immutableListCopyOf = c30242EEp.A03(C1C4.A01(builder), i);
                }
            }
            if (immutableListCopyOf.isEmpty()) {
                C472926b c472926b = (C472926b) C273418w.A0D(c30242EEp.A0A);
                FbUserSession fbUserSession2 = c30242EEp.A01;
                ImmutableList immutableList2 = C26W.A03;
                EnumC473326g enumC473326g = EnumC473326g.A04;
                C473126d c473126dA00 = c472926b.A00("search null state contact search suggestion");
                c473126dA00.A05 = immutableList2;
                c473126dA00.A01 = EnumC473326g.A03;
                c473126dA00.A0I = true;
                c473126dA00.A00 = i;
                c473126dA00.A01 = enumC473326g;
                c473126dA00.A0A = !((GJT) C273418w.A0D(c30242EEp.A09)).A01(fbUserSession2);
                immutableListCopyOf = ImmutableList.copyOf(((C473726k) C273418w.A0D(c30242EEp.A0H)).A02(fbUserSession2, c473126dA00));
                C24750yX.A0C(immutableListCopyOf);
                strA02 = ((C36621i4) C273418w.A0D(c30242EEp.A0D)).A02(EnumC36231hP.A08);
            }
        }
        FXy fXy = new FXy();
        fXy.A00 = immutableListCopyOf;
        fXy.A01 = strA02;
        fXy.A02 = mapA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fXy;
    }

    private final ImmutableList A02(int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ImmutableList immutableListM410of;
        Future future = this.A0S;
        if (future != null) {
            future.cancel(false);
        }
        String str = null;
        this.A0S = null;
        C41321rL c41321rLA0R = ECH.A0R(this.A0E);
        FbUserSession fbUserSession = this.A01;
        if (C18N.A1X(C41321rL.A01(c41321rLA0R), 36319871247990497L)) {
            Future futureSubmit = ((ExecutorService) this.A02.get()).submit(new CallableC55027RXp(i, 1, this));
            try {
                try {
                    FXy fXy = (FXy) futureSubmit.get(2L, TimeUnit.SECONDS);
                    immutableListM410of = fXy.A00;
                    str = fXy.A01;
                    this.A0R = fXy.A02;
                } catch (Exception e) {
                    C5TV c5tv = (C5TV) AbstractC29061Hl.A04(this.A00, fbUserSession, 49281);
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) this.A08.get()).ACl("use_legacy_results_on_msys_timeout", 817890933);
                    interfaceC09250JqACl.CxF(e);
                    Long l = c5tv.A0G.A02;
                    if (l != null) {
                        interfaceC09250JqACl.A8b("search_session_id", l.longValue());
                    }
                    interfaceC09250JqACl.report();
                    immutableListM410of = ImmutableList.m410of();
                }
                if (immutableListM410of == null || immutableListM410of.isEmpty()) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    ImmutableList immutableListA07 = ((GT2) this.A06.get()).A07(fbUserSession, new SingletonImmutableSet(EnumC32503FMv.A06), "", i);
                    C24750yX.A0C(immutableListA07);
                    Iterator<E> it = immutableListA07.iterator();
                    while (it.hasNext()) {
                        C34181GBe c34181GBe = (C34181GBe) it.next();
                        GRd gRd = (GRd) this.A03.get();
                        C24750yX.A0F(c34181GBe);
                        User userA04 = gRd.A04(c34181GBe);
                        Name name = userA04.A0a;
                        if (name.firstName != null || name.lastName != null) {
                            builder.add((Object) userA04);
                        }
                    }
                    immutableListM410of = builder.build();
                }
            } finally {
                futureSubmit.cancel(false);
            }
        } else {
            FXy fXyA01 = A01(this, i);
            immutableListM410of = fXyA01.A00;
            str = fXyA01.A01;
            this.A0R = fXyA01.A02;
        }
        ImmutableList.Builder builder2 = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableListM410of);
        while (c4ggA0e.hasNext()) {
            User userA0Z = C18N.A0Z(c4ggA0e);
            if (!userA0Z.A1s) {
                builder2.add((Object) userA0Z);
            }
        }
        ImmutableList immutableListA00 = EEX.A00(C1C4.A01(builder2), C36243HKt.A00, 23);
        ImmutableList immutableListM410of2 = AbstractC165607oQ.A1a(immutableListA00) ? ImmutableList.m410of() : EEX.A00(immutableListA00, C36240HKq.A00, 17);
        C24750yX.A0F(immutableListM410of2);
        this.A0Q = str;
        C2B8 c2b8 = this.A0L;
        if (c2b8 == C2B8.A0S || c2b8 == C2B8.A0W) {
            AbstractC165617oR.A19(this.A0E, fbUserSession, 0);
            if (!C18N.A1X(C1CO.A03(), 72343389751748510L)) {
                this.A0S = ((ExecutorService) this.A02.get()).submit(new EDO(immutableListM410of2, this, 10));
            }
        }
        ImmutableList.Builder builder3 = ImmutableList.builder();
        Iterator<E> it2 = immutableListM410of2.iterator();
        while (it2.hasNext()) {
            User userA0Z2 = C18N.A0Z(it2);
            C51b c51b = C51b.A07;
            ClientDataSourceIdentifier clientDataSourceIdentifier = "MSYSContact".equals(userA0Z2.A1F) ? ClientDataSourceIdentifier.A0j : ClientDataSourceIdentifier.A0n;
            ImmutableList immutableListM410of3 = ImmutableList.m410of();
            String str2 = this.A0Q;
            Number numberA0m = C18N.A0m(userA0Z2.A17, this.A0R);
            builder3.add((Object) C30246EEu.A03(new RankingLoggingItem(immutableListM410of3, str2, numberA0m != null ? numberA0m.floatValue() : 0.0f), clientDataSourceIdentifier, c51b, userA0Z2));
        }
        ImmutableList immutableListBuild = builder3.build();
        C273418w.A0G(this.A0E);
        C24750yX.A0F(immutableListBuild);
        return immutableListBuild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ImmutableList A03(ImmutableList immutableList, int i) {
        if (immutableList.isEmpty()) {
            return C18N.A0c();
        }
        C473126d c473126dA00 = ((C472926b) C273418w.A0D(this.A0A)).A00("Universal Search Null State SuggestedSectionDataSource contact search suggestion from mnet");
        c473126dA00.A06 = UserKey.A03(immutableList);
        c473126dA00.A00 = i;
        c473126dA00.A0A = true;
        c473126dA00.A05 = C26W.A03;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(((C473726k) C273418w.A0D(this.A0H)).A02(this.A01, c473126dA00));
        C24750yX.A0C(immutableListCopyOf);
        if (immutableList.size() == immutableListCopyOf.size()) {
            int size = immutableList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (C24750yX.areEqual(immutableList.get(i2), ((User) immutableListCopyOf.get(i2)).A17)) {
                }
            }
            return immutableListCopyOf;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            Object next = c4ggA0e.next();
            C4GG c4ggA0e2 = C18N.A0e(immutableListCopyOf);
            while (true) {
                if (c4ggA0e2.hasNext()) {
                    User userA0Z = C18N.A0Z(c4ggA0e2);
                    if (C24750yX.areEqual(next, userA0Z.A17)) {
                        builder.add((Object) userA0Z);
                        break;
                    }
                }
            }
        }
        return C1C4.A01(builder);
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A0M.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A0M.A01(hnx);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0055 A[PHI: r4
      0x0055: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:44:0x0026, B:42:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC36393HQs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        String str;
        int iA00;
        C34222GDf c34222GDf = (C34222GDf) obj;
        if (c34222GDf != null) {
            FN5 fn5 = c34222GDf.A02;
            EnumEntries enumEntries = FN5.A01;
            if (AbstractC30235EEh.A01(fn5) || fn5 == FN5.A0S) {
                this.A0O = c34222GDf;
                if (c34222GDf.A01 <= 0) {
                    return ECI.A0U();
                }
                if (g65 == null || (str = g65.A04) == null) {
                    str = "";
                    iA00 = g65 == null ? this.A0L.A00() : g65.A00;
                }
                Long l = this.A0P;
                if (l != null) {
                    this.A0I = C31768EsK.A00(ClientDataSourceIdentifier.A0c, ECG.A12(l), str, AbstractC34258GFc.A00(iA00));
                    ECF.A0d(this.A04).A01(this.A0I, "search started");
                }
                return A00(this, c34222GDf, null, false);
            }
        }
        return EMV.A04;
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "SuggestedSectionDataSource";
    }
}
