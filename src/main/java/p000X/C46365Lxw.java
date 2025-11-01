package p000X;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.p2p.service.model.cards.DeletePaymentCardParams;
import com.facebook.payments.p2p.service.model.cards.FetchPaymentCardsResult;
import com.facebook.payments.p2p.service.model.cards.SetPrimaryCardParams;
import com.facebook.payments.p2p.service.model.eligibility.FetchP2PSendEligibilityParams;
import com.facebook.payments.p2p.service.model.eligibility.FetchP2PSendEligibilityResult;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestParams;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsParams;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsResult;
import com.facebook.payments.p2p.service.model.transactions.FetchMoreTransactionsParams;
import com.facebook.payments.p2p.service.model.transactions.FetchMoreTransactionsResult;
import com.facebook.payments.p2p.service.model.transactions.FetchPaymentTransactionParams;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListParams;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListResult;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionPaymentCardParams;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lxw */
/* loaded from: classes9.dex */
public final class C46365Lxw extends AbstractC71343Pu {
    public final N1Z A00;
    public final C35291fi A01;
    public final C47317Mg5 A02;
    public final C47318Mg6 A03;
    public final NMf A04;
    public final C47319Mg7 A05;
    public final InterfaceC12750aj A06;

    public C46365Lxw() {
        super.A00 = "PaymentDbServiceHandler";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C44818L6z c44818L6z = new C44818L6z(this, 28);
        C35291fi c35291fiA0C = AbstractC44814L6t.A0C();
        N1Z n1zA0c = AbstractC44814L6t.A0c();
        C47317Mg5 c47317Mg5 = (C47317Mg5) AbstractC272018e.A05(132196);
        NMf nMf = (NMf) AbstractC272018e.A05(132174);
        C47318Mg6 c47318Mg6 = (C47318Mg6) AbstractC272018e.A05(132195);
        C47319Mg7 c47319Mg7 = (C47319Mg7) AbstractC272018e.A05(132194);
        this.A06 = c44818L6z;
        this.A01 = c35291fiA0C;
        this.A00 = n1zA0c;
        this.A02 = c47317Mg5;
        this.A04 = nMf;
        this.A05 = c47319Mg7;
        this.A03 = c47318Mg6;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A07(C4G0 c4g0, C1NL c1nl) {
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        DeletePaymentCardParams deletePaymentCardParams = (DeletePaymentCardParams) c1nl.A00.getParcelable("deletePaymentCardParams");
        FbUserSession fbUserSession = c1nl.A01;
        String str = deletePaymentCardParams.A00;
        N28 n28 = (N28) C1C7.A04(fbUserSession, 132176);
        C02M.A05("deletePaymentCardId", 1696531542);
        try {
            SQLiteDatabase sQLiteDatabase = n28.A01.get();
            AbstractC058503g.A01(sQLiteDatabase, -1269385370);
            try {
                String strA01 = n28.A02.A01();
                if (strA01 != null && strA01.equals(str)) {
                    n28.A01();
                }
                ImmutableList immutableList = LZU.A02;
                sQLiteDatabase.delete("payment_card_ids", AbstractC10760Rg.A0Z("credential_id", " = ? "), new String[]{str});
                sQLiteDatabase.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabase, 1521740910);
                C02M.A00(-948121520);
                C48350Mzn c48350Mzn = (C48350Mzn) C1C7.A04(fbUserSession, 132180);
                synchronized (c48350Mzn) {
                    Optional optional = c48350Mzn.A01;
                    if (optional != null && optional.isPresent() && str == ((PaymentCard) c48350Mzn.A01.get()).A07) {
                        c48350Mzn.A01 = Absent.INSTANCE;
                    }
                    if (c48350Mzn.A00.isPresent()) {
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        C4GG it = ((ImmutableList) c48350Mzn.A00.get()).iterator();
                        while (it.hasNext()) {
                            PaymentCard paymentCard = (PaymentCard) it.next();
                            if (paymentCard.A07 != str) {
                                builderA0x.add((Object) paymentCard);
                            }
                        }
                        c48350Mzn.A00 = Optional.m407of(builderA0x.build());
                    }
                }
                return operationResultBQf;
            } catch (Throwable th) {
                AbstractC058503g.A03(sQLiteDatabase, 751065055);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-121271889);
            throw th2;
        }
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A09(C4G0 c4g0, C1NL c1nl) {
        C153077Dy c153077Dy;
        String str;
        FbUserSession fbUserSession = c1nl.A01;
        FetchMoreTransactionsParams fetchMoreTransactionsParams = (FetchMoreTransactionsParams) c1nl.A00.getParcelable("fetchMoreTransactionsParams");
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        FetchMoreTransactionsResult fetchMoreTransactionsResult = (FetchMoreTransactionsResult) operationResultBQf.A09();
        N0x n0x = (N0x) C1C7.A04(fbUserSession, 132166);
        C02M.A05("insertMoreTransactions", -197518941);
        try {
            MJ0 mj0 = fetchMoreTransactionsParams.A01;
            CallerContext callerContext = AA6.A03;
            int iOrdinal = mj0.ordinal();
            if (iOrdinal == 0) {
                ImmutableList immutableList = LZe.A03;
                c153077Dy = AbstractC33639Fsy.A06;
                str = "recent_all_transactions";
            } else if (iOrdinal == 1) {
                ImmutableList immutableList2 = LZf.A03;
                c153077Dy = AbstractC33639Fsy.A07;
                str = "recent_incoming_transactions";
            } else {
                if (iOrdinal != 2) {
                    throw AnonymousClass001.A0P("Unknown transaction query type encountered");
                }
                ImmutableList immutableList3 = C45204LZg.A03;
                c153077Dy = AbstractC33639Fsy.A08;
                str = "recent_outgoing_transactions";
            }
            C4GG it = fetchMoreTransactionsResult.A00.iterator();
            while (it.hasNext()) {
                PaymentTransaction paymentTransaction = (PaymentTransaction) it.next();
                N0x.A00(n0x, paymentTransaction, str);
                n0x.A01(paymentTransaction);
            }
            n0x.A02.A04(c153077Dy, fetchMoreTransactionsResult.A01 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
            C02M.A00(-138066861);
            return operationResultBQf;
        } catch (Throwable th) {
            C02M.A00(-1818369265);
            throw th;
        }
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0A(C4G0 c4g0, C1NL c1nl) throws SQLException {
        TriState triStateFromDbValue;
        C41J c41j = (C41J) C1C7.A04(c1nl.A01, 100648);
        C153077Dy c153077Dy = AbstractC33639Fsy.A05;
        String strA01 = c41j.A01(c153077Dy);
        if (strA01 == null) {
            triStateFromDbValue = TriState.UNSET;
        } else {
            try {
                triStateFromDbValue = TriState.fromDbValue(Integer.parseInt(strA01));
            } catch (NumberFormatException unused) {
                triStateFromDbValue = TriState.UNSET;
            }
        }
        if (triStateFromDbValue == TriState.UNSET) {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            c41j.A04(c153077Dy, Integer.toString(TriState.valueOf(((TreeJNI) operationResultBQf.A09()).getBooleanValue(1464876847)).getDbValue()));
            return operationResultBQf;
        }
        Object obj = HTY.A01;
        C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("PeerToPeerPaymentAccount", C64Z.class, 852676480);
        c64z.A0A("account_enabled", triStateFromDbValue.asBoolean());
        return OperationResult.A05(c64z.getResult(C58462jc.class, 852676480));
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0B(C4G0 c4g0, C1NL c1nl) {
        Optional optional;
        C48001Mrs c48001Mrs;
        Optional optional2;
        C48002Mrt c48002Mrt;
        FbUserSession fbUserSession = c1nl.A01;
        if (C18P.A1Y(this.A06)) {
            C48350Mzn c48350Mzn = (C48350Mzn) C1C7.A04(fbUserSession, 132180);
            synchronized (c48350Mzn) {
                optional = c48350Mzn.A01;
            }
            if (optional == null || !optional.isPresent()) {
                c48001Mrs = ((MYZ) C1C7.A04(fbUserSession, 132178)).A01() == null ? C48001Mrs.A03 : C48001Mrs.A02;
            } else {
                PaymentCard paymentCard = (PaymentCard) optional.get();
                Preconditions.checkNotNull(paymentCard);
                Integer num = C0RG.A00;
                c48001Mrs = new C48001Mrs();
                c48001Mrs.A00 = paymentCard;
                c48001Mrs.A01 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            Integer num2 = c48001Mrs.A01;
            Integer num3 = C0RG.A0C;
            if (num2 != num3) {
                PaymentCard paymentCard2 = c48001Mrs.A00;
                C48350Mzn c48350Mzn2 = (C48350Mzn) C1C7.A04(fbUserSession, 132180);
                synchronized (c48350Mzn2) {
                    optional2 = c48350Mzn2.A00;
                }
                ImmutableList immutableListA00 = ((MYZ) C1C7.A04(fbUserSession, 132178)).A00();
                if (!optional2.isPresent() || ((AbstractCollection) optional2.get()).size() != immutableListA00.size()) {
                    c48002Mrt = C48002Mrt.A02;
                } else if (((AbstractCollection) optional2.get()).isEmpty()) {
                    c48002Mrt = C48002Mrt.A03;
                } else {
                    ImmutableList immutableList = (ImmutableList) optional2.get();
                    C48002Mrt c48002Mrt2 = C48002Mrt.A02;
                    Preconditions.checkNotNull(immutableList);
                    Preconditions.checkArgument(!immutableList.isEmpty());
                    Integer num4 = C0RG.A00;
                    c48002Mrt = new C48002Mrt();
                    c48002Mrt.A00 = immutableList;
                    c48002Mrt.A01 = num4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                if (c48002Mrt.A01 != num3) {
                    ImmutableList immutableList2 = c48002Mrt.A00;
                    N1Z n1z = this.A00;
                    Intent intentA03 = AbstractC76803hP.A03();
                    intentA03.setAction("com.facebook.messaging.payment.ACTION_PAYMENT_CARD_CACHE_UPDATED");
                    C1BN.A0B();
                    n1z.A00.Cur(intentA03);
                    FetchPaymentCardsResult fetchPaymentCardsResult = new FetchPaymentCardsResult();
                    fetchPaymentCardsResult.A00 = paymentCard2;
                    fetchPaymentCardsResult.A01 = ImmutableList.copyOf((Collection) immutableList2);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return OperationResult.A05(fetchPaymentCardsResult);
                }
            }
        }
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        FetchPaymentCardsResult fetchPaymentCardsResult2 = (FetchPaymentCardsResult) operationResultBQf.A09();
        PaymentCard paymentCard3 = fetchPaymentCardsResult2.A00;
        if (paymentCard3 != null) {
            NMf.A01(fbUserSession, paymentCard3);
        } else {
            NMf.A00(fbUserSession);
        }
        NMf.A02(fbUserSession, fetchPaymentCardsResult2.A01);
        N1Z n1z2 = this.A00;
        Intent intentA032 = AbstractC76803hP.A03();
        intentA032.setAction("com.facebook.messaging.payment.ACTION_PAYMENT_CARD_CACHE_UPDATED");
        C1BN.A0B();
        n1z2.A00.Cur(intentA032);
        return operationResultBQf;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0E(C4G0 c4g0, C1NL c1nl) {
        C153077Dy c153077Dy;
        String str;
        FbUserSession fbUserSession = c1nl.A01;
        FetchTransactionListParams fetchTransactionListParams = (FetchTransactionListParams) c1nl.A00.getParcelable("fetchTransactionListParams");
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        FetchTransactionListResult fetchTransactionListResult = (FetchTransactionListResult) operationResultBQf.A09();
        N0x n0x = (N0x) C1C7.A04(fbUserSession, 132166);
        C02M.A05("insertTransactionList", 1430682433);
        try {
            MJ0 mj0 = fetchTransactionListParams.A01;
            CallerContext callerContext = AA6.A03;
            int iOrdinal = mj0.ordinal();
            if (iOrdinal == 0) {
                ImmutableList immutableList = LZe.A03;
                c153077Dy = AbstractC33639Fsy.A06;
                str = "recent_all_transactions";
            } else if (iOrdinal == 1) {
                ImmutableList immutableList2 = LZf.A03;
                c153077Dy = AbstractC33639Fsy.A07;
                str = "recent_incoming_transactions";
            } else {
                if (iOrdinal != 2) {
                    throw AnonymousClass001.A0P("Unknown transaction query type encountered");
                }
                ImmutableList immutableList3 = C45204LZg.A03;
                c153077Dy = AbstractC33639Fsy.A08;
                str = "recent_outgoing_transactions";
            }
            SQLiteDatabase sQLiteDatabase = n0x.A03.get();
            AbstractC058503g.A01(sQLiteDatabase, -59325468);
            try {
                sQLiteDatabase.delete(str, null, null);
                C4GG it = fetchTransactionListResult.A00.iterator();
                while (it.hasNext()) {
                    PaymentTransaction paymentTransaction = (PaymentTransaction) it.next();
                    N0x.A00(n0x, paymentTransaction, str);
                    n0x.A01(paymentTransaction);
                }
                n0x.A02.A04(c153077Dy, fetchTransactionListResult.A01 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                sQLiteDatabase.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabase, 225839576);
                C02M.A00(1414300612);
                return operationResultBQf;
            } catch (Throwable th) {
                AbstractC058503g.A03(sQLiteDatabase, 1332523791);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(1204394788);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x005d  */
    @Override // p000X.AbstractC71343Pu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0F(C4G0 c4g0, C1NL c1nl) throws NumberFormatException {
        int i;
        int i2;
        Optional present;
        Optional optionalA00;
        long j = Long.parseLong(((FetchTransactionPaymentCardParams) c1nl.A00.getParcelable("fetchTransactionPaymentCardParams")).A00);
        FbUserSession fbUserSession = c1nl.A01;
        if (C18P.A1Y(this.A06)) {
            String strA00 = ((C46933MWx) C1C7.A04(fbUserSession, 132179)).A00(j);
            if (strA00 != null) {
                C48350Mzn c48350Mzn = (C48350Mzn) C1C7.A04(fbUserSession, 132180);
                optionalA00 = c48350Mzn.A00(strA00);
                if (!optionalA00.isPresent()) {
                    C4GG it = c48350Mzn.A02.iterator();
                    while (it.hasNext()) {
                        PaymentCard paymentCard = (PaymentCard) it.next();
                        if (paymentCard.A07 == strA00) {
                            optionalA00 = new Present(paymentCard);
                            break;
                        }
                    }
                    optionalA00 = Absent.INSTANCE;
                }
                if (optionalA00.isPresent()) {
                    return OperationResult.A05(optionalA00.get());
                }
            } else {
                optionalA00 = Absent.INSTANCE;
                if (optionalA00.isPresent()) {
                }
            }
        }
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        PaymentCard paymentCard2 = (PaymentCard) operationResultBQf.A0A();
        if (paymentCard2 != null) {
            MSi mSi = (MSi) C1C7.A04(fbUserSession, 132190);
            String str = paymentCard2.A07;
            C02M.A05("setPaymentCardIdForTransaction", 1059720005);
            try {
                if (mSi.A02.A00(j) != null) {
                    i2 = 673589567;
                } else {
                    SQLiteDatabase sQLiteDatabase = mSi.A01.get();
                    AbstractC058503g.A01(sQLiteDatabase, 547483418);
                    try {
                        try {
                            ContentValues contentValues = new ContentValues();
                            ImmutableList immutableList = LZY.A03;
                            AbstractC93744aC.A15(contentValues, "transaction_id", j);
                            contentValues.put("credential_id", str);
                            AbstractC44812L6r.A1E(contentValues, sQLiteDatabase, "transaction_payment_card_id", 2093216243);
                            AbstractC058503g.A00(-406787502);
                            sQLiteDatabase.setTransactionSuccessful();
                            i = 663134;
                        } catch (SQLException e) {
                            mSi.A00.DBS("DbInsertTransactionPaymentCardIdHandler", "A SQLException occurred when trying to insert into the database", e);
                            i = 1060100737;
                        }
                        AbstractC058503g.A03(sQLiteDatabase, i);
                        i2 = 807542929;
                    } finally {
                    }
                }
                C02M.A00(i2);
                C48350Mzn c48350Mzn2 = (C48350Mzn) C1C7.A04(fbUserSession, 132180);
                synchronized (c48350Mzn2) {
                    String str2 = paymentCard2.A07;
                    C4GG it2 = c48350Mzn2.A02.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            present = Absent.INSTANCE;
                            break;
                        }
                        PaymentCard paymentCard3 = (PaymentCard) it2.next();
                        if (paymentCard3.A07 == str2) {
                            present = new Present(paymentCard3);
                            break;
                        }
                    }
                    if (!present.isPresent()) {
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        builderA0x.addAll(c48350Mzn2.A02);
                        c48350Mzn2.A02 = ECF.A14(builderA0x, paymentCard2);
                    }
                }
            } catch (Throwable th) {
                C02M.A00(-582555422);
                throw th;
            }
        }
        return operationResultBQf;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0K(C4G0 c4g0, C1NL c1nl) {
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        SetPrimaryCardParams setPrimaryCardParams = (SetPrimaryCardParams) c1nl.A00.getParcelable("setPrimaryCardParams");
        FbUserSession fbUserSession = c1nl.A01;
        String str = setPrimaryCardParams.A00;
        ((N28) C1C7.A04(fbUserSession, 132176)).A02(str);
        C48350Mzn c48350Mzn = (C48350Mzn) C1C7.A04(fbUserSession, 132180);
        Optional optionalA00 = c48350Mzn.A00(str);
        if (optionalA00.isPresent()) {
            Object obj = optionalA00.get();
            synchronized (c48350Mzn) {
                c48350Mzn.A01 = Optional.m407of(obj);
            }
        }
        return operationResultBQf;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0M(C4G0 c4g0, C1NL c1nl) {
        TreeBuilderJNI treeBuilderJNI;
        FbUserSession fbUserSession = c1nl.A01;
        if (C18P.A1Y(this.A06)) {
            C45918LmQ c45918LmQA00 = ((MYI) C1C7.A04(fbUserSession, 132169)).A00(Long.parseLong(((FetchPaymentRequestParams) c1nl.A00.getParcelable("FetchPaymentRequestParams")).A00));
            if (c45918LmQA00 != null) {
                Object obj = HTY.A01;
                return OperationResult.A05(c45918LmQA00.isValidGraphServicesJNIModel() ? c45918LmQA00.reinterpret(C45918LmQ.class, -928754971) : ((c45918LmQA00 instanceof Tree) && c45918LmQA00.isValidGraphServicesJNIModel() && (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("PeerToPeerPaymentRequest", C64Z.class, -928754971, c45918LmQA00)) != null) ? treeBuilderJNI.getResult(C45918LmQ.class, -928754971) : null);
            }
        }
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        ((N2R) C1C7.A04(fbUserSession, 132171)).A01((InterfaceC50614ObU) operationResultBQf.A09());
        return operationResultBQf;
    }

    @Override // p000X.AbstractC71343Pu
    public OperationResult A0N(C4G0 c4g0, C1NL c1nl) {
        int i;
        Cursor cursorQuery;
        int i2;
        int i3;
        Bundle bundle = c1nl.A00;
        FbUserSession fbUserSession = c1nl.A01;
        FetchPaymentRequestsParams fetchPaymentRequestsParams = (FetchPaymentRequestsParams) bundle.getParcelable("FetchPaymentRequestsParams");
        if (C18P.A1Y(this.A06) && fetchPaymentRequestsParams.A00 == MFS.INCOMING) {
            MYI myi = (MYI) C1C7.A04(fbUserSession, 132169);
            C02M.A05("getIncomingPaymentRequests", -908535602);
            try {
                C02M.A05("getIncomingRequestIds", -2131322705);
                try {
                    ImmutableList immutableListBuild = null;
                    if (myi.A02.A05(AbstractC33639Fsy.A01)) {
                        cursorQuery = myi.A03.get().query("incoming_request_ids", null, null, null, null, null, null);
                        try {
                            try {
                                ImmutableList.Builder builder = ImmutableList.builder();
                                while (cursorQuery.moveToNext()) {
                                    builder.add((Object) Long.valueOf(cursorQuery.getLong(0)));
                                }
                                immutableListBuild = builder.build();
                                cursorQuery.close();
                                i2 = -1602521806;
                            } catch (Exception e) {
                                myi.A01.DBS("DbFetchPaymentRequestHandler", "Reading the request from the database threw an exception.", e);
                                cursorQuery.close();
                                i2 = 1511458709;
                            }
                        } finally {
                        }
                    } else {
                        i2 = 1993363544;
                    }
                    C02M.A00(i2);
                    if (immutableListBuild == null) {
                        C02M.A00(1347465315);
                    } else {
                        AA6 aa6 = myi.A05;
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        builderA0x.add((Object) myi.A09);
                        C4GG it = immutableListBuild.iterator();
                        while (it.hasNext()) {
                            long jLongValue = ((Long) it.next()).longValue();
                            C02M.A05("getRequesterIdForRequest", -495859944);
                            try {
                                SQLiteDatabase sQLiteDatabase = myi.A03.get();
                                ImmutableList immutableList = LZa.A0F;
                                cursorQuery = sQLiteDatabase.query("requests", null, AbstractC10760Rg.A0Y(TraceFieldType.RequestID, jLongValue, InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR), null, null, null, null);
                                String string = null;
                                try {
                                    try {
                                        if (cursorQuery.getCount() > 1) {
                                            AbstractC44812L6r.A1H(cursorQuery, myi.A01, "Requests table should only have one row for a given request ID, but it has ", "DbFetchPaymentRequestsHandler");
                                            cursorQuery.close();
                                            i3 = 758930879;
                                        } else if (cursorQuery.getCount() == 0) {
                                            cursorQuery.close();
                                            i3 = -513498975;
                                        } else {
                                            cursorQuery.moveToFirst();
                                            string = cursorQuery.getString(cursorQuery.getColumnIndex("requester_id"));
                                            cursorQuery.close();
                                            i3 = -1564881548;
                                        }
                                    } catch (Exception e2) {
                                        myi.A01.DBS("DbFetchPaymentRequestHandler", "Reading the request from the database threw an exception.", e2);
                                        cursorQuery.close();
                                        i3 = 313973861;
                                    }
                                    C02M.A00(i3);
                                    if (string != null) {
                                        builderA0x.add((Object) string);
                                    }
                                } finally {
                                }
                            } catch (Throwable th) {
                                th = th;
                                i = 1746765213;
                                C02M.A00(i);
                                throw th;
                            }
                        }
                        aa6.A02(builderA0x.build());
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        C4GG it2 = immutableListBuild.iterator();
                        while (it2.hasNext()) {
                            C45918LmQ c45918LmQA00 = myi.A00(((Long) it2.next()).longValue());
                            if (c45918LmQA00 != null) {
                                builderA0x2.add((Object) c45918LmQA00);
                            }
                        }
                        ImmutableList immutableListA00 = myi.A08.A00(builderA0x2.build());
                        C02M.A00(-1321524741);
                        if (immutableListA00 != null) {
                            ArrayList arrayListA0v = AnonymousClass001.A0v(immutableListA00);
                            FetchPaymentRequestsResult fetchPaymentRequestsResult = new FetchPaymentRequestsResult();
                            fetchPaymentRequestsResult.A00 = arrayListA0v;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return OperationResult.A05(fetchPaymentRequestsResult);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = -1565363691;
                    C02M.A00(i);
                    throw th;
                }
            } catch (Throwable th3) {
                C02M.A00(1921125202);
                throw th3;
            }
        }
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        if (fetchPaymentRequestsParams.A00 == MFS.INCOMING) {
            ((N2R) C1C7.A04(fbUserSession, 132171)).A02(ImmutableList.copyOf((Collection) ((FetchPaymentRequestsResult) operationResultBQf.A09()).A00));
        }
        return operationResultBQf;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003a  */
    @Override // p000X.AbstractC71343Pu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0O(C4G0 c4g0, C1NL c1nl) throws NumberFormatException {
        EnumC56819SXd enumC56819SXd;
        FbUserSession fbUserSession = c1nl.A01;
        if (C18P.A1Y(this.A06)) {
            FetchPaymentTransactionParams fetchPaymentTransactionParams = (FetchPaymentTransactionParams) c1nl.A00.getParcelable("fetchPaymentTransactionParams");
            PaymentTransaction paymentTransactionA00 = ((MYD) C1C7.A04(fbUserSession, 132168)).A00(Long.parseLong(fetchPaymentTransactionParams.A01));
            if (paymentTransactionA00 != null) {
                enumC56819SXd = paymentTransactionA00.A07;
                if (fetchPaymentTransactionParams.A00 == EnumC28211Dd.A05 || enumC56819SXd.isTerminalStatus) {
                    return OperationResult.A05(paymentTransactionA00);
                }
            } else {
                enumC56819SXd = null;
            }
        }
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        PaymentTransaction paymentTransaction = (PaymentTransaction) operationResultBQf.A09();
        if (enumC56819SXd != null && enumC56819SXd != paymentTransaction.A07) {
            C35291fi c35291fi = this.A01;
            if (LNX.A00 == null) {
                synchronized (LNX.class) {
                    if (LNX.A00 == null) {
                        LNX.A00 = new LNX(c35291fi);
                    }
                }
            }
            LNX lnx = LNX.A00;
            C45075LNs c45075LNsA05 = C45075LNs.A05("p2p_inconsistent_status", "p2p_settings");
            c45075LNsA05.A0E("transaction_id", paymentTransaction.A0B);
            c45075LNsA05.A0E("local_status_on_client", enumC56819SXd.toString());
            c45075LNsA05.A0E("status_from_server", paymentTransaction.A07.toString());
            lnx.A03(c45075LNsA05);
        }
        ((N0x) C1C7.A04(fbUserSession, 132166)).A01(paymentTransaction);
        return operationResultBQf;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00f5 A[Catch: SQLException -> 0x0108, all -> 0x011f, TryCatch #0 {SQLException -> 0x0108, blocks: (B:77:0x00d0, B:79:0x00f5, B:80:0x0101), top: B:96:0x00d0, outer: #4 }] */
    @Override // p000X.AbstractC71343Pu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0P(C4G0 c4g0, C1NL c1nl) throws Throwable {
        String str;
        int i;
        SQLiteDatabase sQLiteDatabase;
        int i2;
        ContentValues contentValues;
        TriState triStateValueOf;
        int i3;
        MR8 mr8 = (MR8) C1C7.A04(c1nl.A01, 132191);
        FetchP2PSendEligibilityParams fetchP2PSendEligibilityParams = (FetchP2PSendEligibilityParams) c1nl.A00.getParcelable("P2PSendEligibilityParams");
        if (fetchP2PSendEligibilityParams.A00 != EnumC28211Dd.A04) {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            FetchP2PSendEligibilityResult fetchP2PSendEligibilityResult = (FetchP2PSendEligibilityResult) operationResultBQf.A09();
            str = fetchP2PSendEligibilityParams.A01;
            boolean z = fetchP2PSendEligibilityResult.mCanSend;
            C02M.A05("setRecipientEligibility", -847173827);
            sQLiteDatabase = mr8.A01.get();
            AbstractC058503g.A01(sQLiteDatabase, -1989316836);
            contentValues = new ContentValues();
            ImmutableList immutableList = LZX.A03;
            contentValues.put("recipient_id", str);
            contentValues.put("is_eligible", String.valueOf(z));
            if (sQLiteDatabase.update("recipient_eligibility", contentValues, AbstractC10760Rg.A0Z("recipient_id", " = ? "), new String[]{str}) == 0) {
            }
            sQLiteDatabase.setTransactionSuccessful();
            i2 = -634273758;
            AbstractC058503g.A03(sQLiteDatabase, i2);
            C02M.A00(1190955780);
            return operationResultBQf;
        }
        String str2 = fetchP2PSendEligibilityParams.A01;
        C02M.A05("getRecipientEligibility", -32155067);
        try {
            SQLiteDatabase sQLiteDatabase2 = mr8.A01.get();
            C275219w c275219w = LZX.A00;
            Cursor cursorQuery = sQLiteDatabase2.query("recipient_eligibility", new String[]{"is_eligible"}, AbstractC10760Rg.A0k("recipient_id", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str2), null, null, null, null);
            try {
                if (cursorQuery.getCount() > 1) {
                    AbstractC44812L6r.A1H(cursorQuery, mr8.A00, "RecipientEligibilityTable table should only have one row for a given recipient IDbut it has ", "DbRecipientEligibilityHandler");
                    triStateValueOf = TriState.UNSET;
                    cursorQuery.close();
                    i3 = 148338064;
                } else if (cursorQuery.getCount() == 0) {
                    triStateValueOf = TriState.UNSET;
                    cursorQuery.close();
                    i3 = -1208080363;
                } else {
                    cursorQuery.moveToFirst();
                    triStateValueOf = TriState.valueOf(Boolean.valueOf(c275219w.A01(cursorQuery)).booleanValue());
                    cursorQuery.close();
                    i3 = 2091481970;
                }
                C02M.A00(i3);
                if (triStateValueOf.isSet()) {
                    boolean zAsBoolean = triStateValueOf.asBoolean();
                    FetchP2PSendEligibilityResult fetchP2PSendEligibilityResult2 = new FetchP2PSendEligibilityResult();
                    fetchP2PSendEligibilityResult2.mCanSend = zAsBoolean;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return OperationResult.A05(fetchP2PSendEligibilityResult2);
                }
                OperationResult operationResultBQf2 = c4g0.BQf(c1nl);
                FetchP2PSendEligibilityResult fetchP2PSendEligibilityResult3 = (FetchP2PSendEligibilityResult) operationResultBQf2.A09();
                str = fetchP2PSendEligibilityParams.A01;
                boolean z2 = fetchP2PSendEligibilityResult3.mCanSend;
                C02M.A05("setRecipientEligibility", -847173827);
                try {
                    sQLiteDatabase = mr8.A01.get();
                    AbstractC058503g.A01(sQLiteDatabase, -1989316836);
                    try {
                        try {
                            contentValues = new ContentValues();
                            ImmutableList immutableList2 = LZX.A03;
                            contentValues.put("recipient_id", str);
                            contentValues.put("is_eligible", String.valueOf(z2));
                            if (sQLiteDatabase.update("recipient_eligibility", contentValues, AbstractC10760Rg.A0Z("recipient_id", " = ? "), new String[]{str}) == 0) {
                                AbstractC44812L6r.A1E(contentValues, sQLiteDatabase, "recipient_eligibility", 1762768505);
                                AbstractC058503g.A00(-1740788497);
                            }
                            sQLiteDatabase.setTransactionSuccessful();
                            i2 = -634273758;
                        } catch (Throwable th) {
                            AbstractC058503g.A03(sQLiteDatabase, 462902365);
                            throw th;
                        }
                    } catch (SQLException e) {
                        mr8.A00.DBS("DbRecipientEligibilityHandler", "A SQLException occurred when trying to insert into the database", e);
                        i2 = 1511484813;
                    }
                    AbstractC058503g.A03(sQLiteDatabase, i2);
                    C02M.A00(1190955780);
                    return operationResultBQf2;
                } catch (Throwable th2) {
                    th = th2;
                    i = 1219000255;
                }
            } catch (Throwable th3) {
                cursorQuery.close();
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            i = -601518655;
        }
        C02M.A00(i);
        throw th;
    }
}
