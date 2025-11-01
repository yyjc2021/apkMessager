package p000X;

import android.net.Uri;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxHealthReport;
import com.facebook.msys.mca.MailboxObservableImpl;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.DTl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28291DTl implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f1354$t;
    public final Object A00;
    public final String A01;

    public C28291DTl(String str, Object obj, int i) {
        this.f1354$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.CQm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.CRt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.CRs, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.CQl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [X.CQj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [X.CRv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [X.CRu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [X.CSz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.CVa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.facebook.msys.mca.MailboxObservableImpl] */
    @Override // p000X.InterfaceC90064Id
    public void CQS(Map map) {
        C26067CQk c26067CQk;
        MailboxObservableImpl mailboxObservableImpl;
        int i;
        C1070751e c1070751e;
        CUu cUu;
        switch (this.f1354$t) {
            case 0:
                C06D.A02(map);
                L7B l7b = C99364kY.A00;
                MailboxFeature.getNonNullNotificationValue(l7b, map, this.A01, 44);
                Object objA0n = AbstractC22356AkH.A0n(l7b, map, 43);
                MailboxObservableImpl mailboxObservableImpl2 = (MailboxObservableImpl) ((C28289DTj) this.A00).A01;
                C26067CQk c26067CQk2 = new C26067CQk();
                c26067CQk2.A00 = objA0n;
                mailboxObservableImpl = mailboxObservableImpl2;
                c26067CQk = c26067CQk2;
                break;
            case 1:
                C06D.A02(map);
                L7B l7b2 = C99364kY.A00;
                MailboxFeature.getNonNullNotificationValue(l7b2, map, this.A01, 50);
                Object objA0n2 = AbstractC22356AkH.A0n(l7b2, map, 49);
                MailboxFutureImpl mailboxFutureImpl = ((DT7) this.A00).A01;
                ?? c26069CQm = new C26069CQm();
                c26069CQm.A00 = objA0n2;
                mailboxObservableImpl = mailboxFutureImpl;
                c26067CQk = c26069CQm;
                break;
            case 2:
                C06D.A02(map);
                L7B l7b3 = C99364kY.A00;
                boolean zA1U = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b3, map, this.A01, 14));
                Object objA0n3 = AbstractC22356AkH.A0n(l7b3, map, 15);
                MailboxObservableImpl mailboxObservableImpl3 = (MailboxObservableImpl) ((DT4) this.A00).A01;
                ?? c26100CRt = new C26100CRt();
                c26100CRt.A01 = zA1U;
                c26100CRt.A00 = objA0n3;
                mailboxObservableImpl = mailboxObservableImpl3;
                c26067CQk = c26100CRt;
                break;
            case 3:
                C06D.A02(map);
                L7B l7b4 = C99364kY.A00;
                boolean zA1U2 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b4, map, this.A01, 11));
                Object objA0n4 = AbstractC22356AkH.A0n(l7b4, map, 12);
                MailboxObservableImpl mailboxObservableImpl4 = (MailboxObservableImpl) ((GxA) this.A00).A01;
                ?? c26099CRs = new C26099CRs();
                c26099CRs.A01 = zA1U2;
                c26099CRs.A00 = objA0n4;
                mailboxObservableImpl = mailboxObservableImpl4;
                c26067CQk = c26099CRs;
                break;
            case 4:
                C06D.A02(map);
                L7B l7b5 = C99364kY.A00;
                MailboxFeature.getNonNullNotificationValue(l7b5, map, this.A01, 47);
                Object objA0n5 = AbstractC22356AkH.A0n(l7b5, map, 46);
                MailboxObservableImpl mailboxObservableImpl5 = (MailboxObservableImpl) ((DTO) this.A00).A01;
                ?? c26068CQl = new C26068CQl();
                c26068CQl.A00 = objA0n5;
                mailboxObservableImpl = mailboxObservableImpl5;
                c26067CQk = c26068CQl;
                break;
            case 5:
                C06D.A02(map);
                L7B l7b6 = C99364kY.A00;
                MailboxFeature.getNonNullNotificationValue(l7b6, map, this.A01, 38);
                Object objA0n6 = AbstractC22356AkH.A0n(l7b6, map, 37);
                MailboxObservableImpl mailboxObservableImpl6 = (MailboxObservableImpl) ((DTN) this.A00).A01;
                ?? c26066CQj = new C26066CQj();
                c26066CQj.A00 = objA0n6;
                mailboxObservableImpl = mailboxObservableImpl6;
                c26067CQk = c26066CQj;
                break;
            case 6:
                C06D.A02(map);
                L7B l7b7 = C99364kY.A00;
                boolean zA1U3 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b7, map, this.A01, 32));
                Object objA0n7 = AbstractC22356AkH.A0n(l7b7, map, 31);
                MailboxObservableImpl mailboxObservableImpl7 = (MailboxObservableImpl) ((C22570Anp) this.A00).A01;
                ?? c26102CRv = new C26102CRv();
                c26102CRv.A01 = zA1U3;
                c26102CRv.A00 = objA0n7;
                mailboxObservableImpl = mailboxObservableImpl7;
                c26067CQk = c26102CRv;
                break;
            case 7:
                C06D.A02(map);
                L7B l7b8 = C99364kY.A00;
                boolean zA1U4 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b8, map, this.A01, 28));
                Object objA0n8 = AbstractC22356AkH.A0n(l7b8, map, 29);
                MailboxObservableImpl mailboxObservableImpl8 = (MailboxObservableImpl) ((C22570Anp) this.A00).A02;
                ?? c26101CRu = new C26101CRu();
                c26101CRu.A01 = zA1U4;
                c26101CRu.A00 = objA0n8;
                mailboxObservableImpl = mailboxObservableImpl8;
                c26067CQk = c26101CRu;
                break;
            case 8:
                Gx0 gx0 = (Gx0) this.A00;
                i = gx0.A00;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                L7B l7b9 = C877146l.A00;
                String str = this.A01;
                boolean zA1U5 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b9, map, str, 70));
                Number number = (Number) MailboxFeature.getNonNullNotificationValue(l7b9, map, str, 63);
                Number number2 = (Number) MailboxFeature.getNonNullNotificationValue(l7b9, map, str, 62);
                Number number3 = (Number) MailboxFeature.getNonNullNotificationValue(l7b9, map, str, 48);
                Number number4 = (Number) MailboxFeature.getNonNullNotificationValue(l7b9, map, str, 47);
                C1070751e c1070751e2 = gx0.A01;
                CUu cUu2 = new CUu();
                cUu2.A04 = zA1U5;
                cUu2.A03 = number;
                cUu2.A02 = number2;
                cUu2.A01 = number3;
                cUu2.A00 = number4;
                cUu = cUu2;
                c1070751e = c1070751e2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1070751e.setResult(cUu);
                AbstractC1070851f.A04(i);
                return;
            case 9:
                C06D.A02(map);
                L7B l7b10 = C5LI.A00;
                boolean zA1U6 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b10, map, this.A01, 15));
                String str2 = (String) AbstractC22356AkH.A0n(l7b10, map, 17);
                MailboxFutureImpl mailboxFutureImpl2 = ((DT6) this.A00).A00;
                ?? c26128CSz = new C26128CSz();
                c26128CSz.A01 = zA1U6;
                c26128CSz.A00 = str2;
                mailboxObservableImpl = mailboxFutureImpl2;
                c26067CQk = c26128CSz;
                break;
            default:
                C35652Gxb c35652Gxb = (C35652Gxb) this.A00;
                i = c35652Gxb.A00;
                AbstractC1070851f.A05(i);
                C06D.A02(map);
                L7B l7b11 = C37781kC.A00;
                String str3 = this.A01;
                Number number5 = (Number) MailboxFeature.getNonNullNotificationValue(l7b11, map, str3, 44);
                boolean zA1U7 = AnonymousClass001.A1U(MailboxFeature.getNonNullNotificationValue(l7b11, map, str3, 45));
                Number number6 = (Number) AbstractC22356AkH.A0n(l7b11, map, 40);
                byte[] bArr = (byte[]) AbstractC22356AkH.A0n(l7b11, map, 36);
                Uri uri = (Uri) AbstractC22356AkH.A0n(l7b11, map, 42);
                String str4 = (String) AbstractC22356AkH.A0n(l7b11, map, 41);
                MailboxHealthReport mailboxHealthReport = (MailboxHealthReport) AbstractC22356AkH.A0n(l7b11, map, 43);
                ?? r6 = (MailboxObservableImpl) c35652Gxb.A04;
                ?? c26163CVa = new C26163CVa();
                c26163CVa.A03 = number5;
                c26163CVa.A05 = zA1U7;
                c26163CVa.A02 = number6;
                c26163CVa.A06 = bArr;
                c26163CVa.A00 = uri;
                c26163CVa.A04 = str4;
                c26163CVa.A01 = mailboxHealthReport;
                cUu = c26163CVa;
                c1070751e = r6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1070751e.setResult(cUu);
                AbstractC1070851f.A04(i);
                return;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mailboxObservableImpl.setResult(c26067CQk);
    }
}
