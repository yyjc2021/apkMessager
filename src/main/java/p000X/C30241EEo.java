package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.enums.EnumEntries;

/* renamed from: X.EEo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30241EEo implements InterfaceC36393HQs {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C31768EsK A05;
    public C32944Ffe A06;
    public H7M A07;
    public C2B8 A08;
    public C30239EEm A09;
    public C32961Fg5 A0A;
    public C33901Fxq A0B;
    public C34222GDf A0C;
    public Long A0D;

    /* JADX WARN: Removed duplicated region for block: B:60:0x0197 A[PHI: r8
      0x0197: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:11:0x0021, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EMV A00(G65 g65, C30241EEo c30241EEo, C34222GDf c34222GDf, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str;
        int iA00;
        G4C g4c;
        if (c34222GDf != null) {
            int i = c34222GDf.A00;
            boolean zA1P = AnonymousClass001.A1P(c34222GDf.A06 ? 1 : 0, 1);
            boolean zA1P2 = AnonymousClass001.A1P(c34222GDf.A05 ? 1 : 0, 1);
            if (i > 0) {
                if (g65 == null || (str = g65.A04) == null) {
                    str = "";
                    iA00 = g65 == null ? c30241EEo.A08.A00() : g65.A00;
                }
                Long l = c30241EEo.A0D;
                if (l != null && c30241EEo.A08 != null) {
                    c30241EEo.A05 = C31768EsK.A00(ClientDataSourceIdentifier.A0X, String.valueOf(l), str, AbstractC34258GFc.A00(iA00));
                    ECF.A0d(c30241EEo.A02).A01(c30241EEo.A05, "search started");
                }
                if (z || (g4c = c30241EEo.A0A.A00(c34222GDf, "RecentSearchesSectionDataSource")) == null) {
                    C30376EKi c30376EKi = (C30376EKi) c30241EEo.A03.get();
                    C18O.A12(c30376EKi.A00);
                    String[] strArr = AbstractC33635Fsu.A03;
                    String strValueOf = String.valueOf(i);
                    SQLiteDatabase sQLiteDatabase = c30376EKi.A04.get();
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(AbstractC33641Ft2.A0P);
                    Cursor cursorQuery = sQLiteDatabase.query("recent_search_items", strArr, null, null, null, null, AnonymousClass001.A0e(" desc", sbA0k), strValueOf);
                    try {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        while (cursorQuery.moveToNext()) {
                            builder.add((Object) C30376EKi.A00(cursorQuery));
                        }
                        ImmutableList immutableListBuild = builder.build();
                        cursorQuery.close();
                        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListBuild);
                        Iterator<E> it = immutableListBuild.iterator();
                        while (it.hasNext()) {
                            C30246EEu c30246EEuApply = c30241EEo.A07.apply((C34181GBe) it.next());
                            if (c30246EEuApply != null) {
                                arrayListA0y.add(c30246EEuApply);
                            }
                        }
                        g4c = new G4C(EL0.A0j, C18N.A0d(AbstractC12100Xa.A0m(arrayListA0y)), null, null, zA1P2);
                        c30241EEo.A0A.A01(c34222GDf, g4c, "RecentSearchesSectionDataSource");
                    } catch (Throwable th) {
                        if (cursorQuery == null) {
                            throw th;
                        }
                        try {
                            cursorQuery.close();
                            throw th;
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            throw th;
                        }
                    }
                }
                ImmutableList immutableList = g4c.A01;
                if (!immutableList.isEmpty() && c30241EEo.A05 != null) {
                    ((C30246EEu) C18N.A0p(immutableList)).A01 = c30241EEo.A05;
                }
                C31768EsK c31768EsK = c30241EEo.A05;
                if (c31768EsK != null) {
                    c31768EsK.A00 = immutableList.size();
                    ECF.A0d(c30241EEo.A02).A01(c30241EEo.A05, "search ended");
                }
                C35403GrT c35403GrT = (C35403GrT) C273318u.A05(c30241EEo.A00, 98622);
                G4C g4c2 = g4c;
                if (C18N.A1X(C1CO.A08(), 36319338671717592L)) {
                    C35404GrU c35404GrU = (C35404GrU) C273318u.A05(c30241EEo.A00, 98623);
                    EL0 el0 = g4c.A00;
                    C24750yX.A0G(c35404GrU, 1);
                    ImmutableList immutableListM410of = immutableList.isEmpty() ? ImmutableList.m410of() : EEX.A00(immutableList, new C190528y9(c35404GrU, 39), 17);
                    C24750yX.A0F(immutableListM410of);
                    g4c2 = new G4C(el0, immutableListM410of, null, g4c.A03, g4c.A04);
                }
                G4C g4c3 = new G4C(g4c.A00, AbstractC33283Fmx.A00(c35403GrT, g4c2.A01), null, g4c.A03, g4c.A04);
                if (zA1P) {
                    g4c3 = ((C32915Fei) c30241EEo.A04.get()).A00(c30241EEo.A01, g4c3);
                }
                C32944Ffe c32944Ffe = c30241EEo.A06;
                C273418w.A0G(c32944Ffe.A04);
                if (c32944Ffe.A01 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                if (C18N.A1X(C1CO.A08(), 36317045160095741L)) {
                    EL0 el02 = g4c3.A00;
                    ImmutableList immutableListA00 = EEX.A00(g4c3.A01, new C22370AkW(c32944Ffe, 2), 4);
                    C24750yX.A0C(immutableListA00);
                    g4c3 = new G4C(el02, immutableListA00, g4c3.A02, g4c3.A03, g4c3.A04);
                }
                EMV emv = EMV.A03;
                return new EMV(ImmutableList.m411of((Object) g4c3), C0RG.A0j, g4c3.A01.size());
            }
        }
        return ECI.A0U();
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A09.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A09.A01(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        C34222GDf c34222GDf = (C34222GDf) obj;
        if (c34222GDf != null) {
            FN5 fn5 = c34222GDf.A02;
            EnumEntries enumEntries = FN5.A01;
            if (AbstractC30235EEh.A01(fn5)) {
                this.A0C = c34222GDf;
                return A00(g65, this, c34222GDf, false);
            }
        }
        return EMV.A04;
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "RecentSearchesSectionDataSource";
    }
}
