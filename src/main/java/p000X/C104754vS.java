package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.endtoend.EndToEnd;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Semaphore;
import redex.C$StoreFenceHelper;

/* renamed from: X.4vS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C104754vS extends AbstractC22714AqG {
    public NGU A00;
    public InterfaceC162697jC A01;
    public long A02;
    public boolean A03;
    public final Context A04;
    public final C104494uz A05;
    public final C104524v2 A06;
    public final C104694vM A07;
    public final C104554v5 A08;

    public C104754vS(Context context, C104494uz c104494uz, C104524v2 c104524v2, C104554v5 c104554v5, C104694vM c104694vM, C104634vF c104634vF) {
        super(c104634vF);
        this.A05 = c104494uz;
        this.A06 = c104524v2;
        this.A08 = c104554v5;
        this.A07 = c104694vM;
        this.A04 = context;
        super.A00.A03 = new E8W() { // from class: X.4vT
            @Override // p000X.E8W
            public final NGU AbS() {
                C104754vS c104754vS = this.A00;
                if (c104754vS.A08()) {
                    return c104754vS.A00;
                }
                return null;
            }
        };
    }

    public final void A06(Context context, C194959Hk c194959Hk, InterfaceC162697jC interfaceC162697jC, boolean z) {
        C157947at c157947at;
        int iA00;
        String str;
        C24750yX.A0G(context, 0);
        C104494uz c104494uz = this.A05;
        ((MobileConfigUnsafeContext) C104494uz.A00()).Ac4(36314262024036571L);
        this.A01 = interfaceC162697jC;
        this.A03 = z;
        String str2 = c194959Hk.A02;
        if (str2 != null) {
            this.A06.A01 = str2;
        }
        synchronized (C157947at.A01) {
            c157947at = C157947at.A02;
            if (c157947at == null) {
                c157947at = new C157947at();
                C157947at.A02 = c157947at;
            }
        }
        C24750yX.A0G(c157947at, 0);
        C104634vF c104634vF = super.A00;
        c104634vF.A01 = c157947at;
        boolean zA02 = c104494uz.A02();
        String str3 = c194959Hk.A01;
        this.A02 = System.currentTimeMillis();
        C104524v2 c104524v2 = this.A06;
        Boolean boolValueOf = Boolean.valueOf(z);
        C24750yX.A0G(str3, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        AbstractC93744aC.A1P(MJX.A0F.value, zA02, linkedHashMapA10);
        try {
            iA00 = AbstractC93744aC.A00(c104524v2.A02);
        } catch (Throwable unused) {
            iA00 = 8;
        }
        AbstractC93754aD.A1F(MJX.A0E, linkedHashMapA10, iA00);
        if (boolValueOf != null) {
            AbstractC93734aB.A1S(boolValueOf, MJX.A0H.value, linkedHashMapA10);
        }
        C152987Dj c152987DjA0D = c104524v2.A0D(null, null);
        C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, C18M.A00(1109));
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v2));
            C104524v2.A06(TIA.A00(str3), c152987DjA0D, c62112rgA0A, c104524v2, linkedHashMapA10);
        }
        if (A08()) {
            if (!C24750yX.areEqual(c104634vF.A00, c194959Hk)) {
                c104634vF.A04 = null;
                C194959Hk c194959Hk2 = c104634vF.A00;
                if (c194959Hk2 != null && c194959Hk2.A00) {
                    this.A01 = null;
                    this.A07.A00 = null;
                }
                c104634vF.A00 = c194959Hk;
            }
            A07(MI9.A0P, str3);
            return;
        }
        c104634vF.A00 = c194959Hk;
        C104744vR c104744vR = c104634vF.A02;
        if (c104744vR == null) {
            C24750yX.A0O("purchasesUpdatedListener");
            throw C0RU.createAndThrow();
        }
        Handler handler = C104554v5.A00;
        C24750yX.A0G(handler, 4);
        NGU ngu = new NGU();
        ngu.A04 = c104744vR;
        ngu.A02 = c104524v2;
        ngu.A00 = handler;
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        ngu.A05 = concurrentLinkedQueue;
        C48937Ndh c48937Ndh = new C48937Ndh();
        c48937Ndh.A00 = c104744vR;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MOE moe = new MOE();
        moe.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            str = (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused2) {
            str = "7.0.0";
        }
        C48736NPk c48736NPk = new C48736NPk();
        c48736NPk.A0J = 0;
        c48736NPk.A02 = AnonymousClass001.A09();
        c48736NPk.A00 = 0;
        c48736NPk.A05 = str;
        c48736NPk.A01 = context.getApplicationContext();
        C51916PMx c51916PMxA00 = PN8.A00();
        c51916PMxA00.A0A(str);
        c48736NPk.A01.getPackageName();
        c51916PMxA00.A08();
        Context context2 = c48736NPk.A01;
        PN8 pn8 = (PN8) c51916PMxA00.A04();
        C57246SjY c57246SjY = new C57246SjY();
        try {
            C59369Tn5.A01(context2);
            c57246SjY.A00 = C59369Tn5.A00().A02(C59368Tn4.A01).BKx(new TGQ("proto"), new RDM(), "PLAY_BILLING_LIBRARY");
        } catch (Throwable unused3) {
            c57246SjY.A01 = true;
        }
        C48939Ndj c48939Ndj = new C48939Ndj();
        c48939Ndj.A00 = c57246SjY;
        c48939Ndj.A01 = pn8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c48736NPk.A04 = c48939Ndj;
        Context context3 = c48736NPk.A01;
        MUj mUj = new MUj();
        mUj.A00 = context3;
        mUj.A01 = c48937Ndh;
        mUj.A02 = c48939Ndj;
        mUj.A03 = new LHI(mUj, true);
        mUj.A04 = new LHI(mUj, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c48736NPk.A0L = mUj;
        c48736NPk.A03 = moe;
        c48736NPk.A01.getPackageName();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ngu.A01 = c48736NPk;
        OGM ogm = new OGM();
        ogm.A00 = c48736NPk;
        ogm.A02 = ngu;
        ogm.A04 = concurrentLinkedQueue;
        ogm.A01 = c104524v2;
        ogm.A05 = new Semaphore(1);
        ogm.A03 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ngu.A03 = ogm;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = ngu;
        if (EndToEnd.isRunningEndToEndTest()) {
            c104634vF.A06 = true;
            interfaceC162697jC.CU3(MI9.A0P);
            return;
        }
        if (this.A00 == null) {
            AbstractC26547CfV.A00(c104524v2, C0RG.A03, C18O.A0x("InAppPurchaseInitController", "billingClientInternal is null before startConnection"));
        }
        NGU ngu2 = this.A00;
        if (ngu2 != null) {
            ngu2.A01(new C49715Nuz(this, interfaceC162697jC, str3, z), str3, z);
        }
    }

    public final void A07(MI9 mi9, String str) {
        C152987Dj c152987DjA0D;
        LinkedHashMap linkedHashMapA10;
        int iA00;
        InterfaceC12540aG interfaceC12540aG;
        int i;
        int iA002;
        C24750yX.A0G(mi9, 1);
        boolean z = mi9.isError;
        C104524v2 c104524v2 = this.A06;
        if (z) {
            int iOrdinal = mi9.ordinal();
            String str2 = mi9.resultMessage;
            long j = this.A02;
            Boolean boolValueOf = Boolean.valueOf(this.A03);
            C24750yX.A0G(str2, 2);
            c152987DjA0D = c104524v2.A0D(null, Long.valueOf(j));
            linkedHashMapA10 = C18N.A10();
            try {
                iA002 = AbstractC93744aC.A00(c104524v2.A02);
            } catch (Throwable unused) {
                iA002 = 8;
            }
            AbstractC93754aD.A1F(MJX.A0E, linkedHashMapA10, iA002);
            if (boolValueOf != null) {
                AbstractC93734aB.A1S(boolValueOf, MJX.A0H.value, linkedHashMapA10);
            }
            AbstractC93754aD.A1F(MJX.A06, linkedHashMapA10, iOrdinal);
            linkedHashMapA10.put(MJX.A07.value, str2);
            interfaceC12540aG = c104524v2.A03;
            i = 1108;
        } else {
            long j2 = this.A02;
            Boolean boolValueOf2 = Boolean.valueOf(this.A03);
            c152987DjA0D = c104524v2.A0D(null, Long.valueOf(j2));
            linkedHashMapA10 = C18N.A10();
            try {
                iA00 = AbstractC93744aC.A00(c104524v2.A02);
            } catch (Throwable unused2) {
                iA00 = 8;
            }
            AbstractC93754aD.A1F(MJX.A0E, linkedHashMapA10, iA00);
            if (boolValueOf2 != null) {
                AbstractC93734aB.A1S(boolValueOf2, MJX.A0H.value, linkedHashMapA10);
            }
            interfaceC12540aG = c104524v2.A03;
            i = 1110;
        }
        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, C18M.A00(i));
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v2));
            C104524v2.A06(TIA.A00(str), c152987DjA0D, c62112rgA0A, c104524v2, linkedHashMapA10);
        }
        InterfaceC162697jC interfaceC162697jC = this.A01;
        if (interfaceC162697jC != null) {
            interfaceC162697jC.CU3(mi9);
        }
    }

    public final boolean A08() {
        C194959Hk c194959Hk;
        NGU ngu = this.A00;
        return (ngu != null && ngu.A01.A08() && (((c194959Hk = super.A00.A00) != null && c194959Hk.A03) || C18N.A1X(C104494uz.A00(), 36314262020563132L))) || super.A00.A06;
    }
}
