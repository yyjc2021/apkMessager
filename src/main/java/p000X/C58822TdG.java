package p000X;

import com.facebook.messaging.messageexpiration.appjob.MessageExpirationHandler;

/* renamed from: X.TdG */
/* loaded from: classes11.dex */
public final class C58822TdG implements C48Y {

    /* renamed from: $t */
    public final int f3357$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C58822TdG(int i, Object obj, Object obj2, Object obj3) {
        this.f3357$t = i;
        this.A01 = obj;
        this.A02 = obj3;
        this.A00 = obj2;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        Integer num;
        switch (this.f3357$t) {
            case 0:
                SkV skV = (SkV) obj;
                C18960nH.A0E("EncryptedBackupsVestaStorageManager", AbstractC10760Rg.A1D("verify result: ", skV != null ? AbstractC165627oS.A1V(skV.A03 ? 1 : 0) : false));
                if (skV == null) {
                    ((THN) this.A01).A04("MISSING_RESULT");
                } else {
                    EnumC56750SUk enumC56750SUk = skV.A00;
                    EnumC56750SUk enumC56750SUk2 = EnumC56750SUk.A0G;
                    THN thn = (THN) this.A01;
                    if (enumC56750SUk == enumC56750SUk2) {
                        thn.A02.markerEnd(thn.A00, thn.A01, (short) 2);
                    } else {
                        thn.A03(enumC56750SUk);
                    }
                }
                C22I c22i = (C22I) this.A02;
                Object obj2 = skV;
                if (skV == null) {
                    obj2 = this.A00;
                }
                c22i.A05(obj2);
                break;
            case 1:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                MessageExpirationHandler messageExpirationHandler = (MessageExpirationHandler) this.A02;
                TVh tVh = (TVh) AbstractC29061Hl.A05(messageExpirationHandler.A00.A00.A00, anonymousClass473, 131124);
                TVh.A06(tVh, TVh.A01(tVh), C1DM.A74, ((C22K) this.A01).A05());
                C24750yX.A0G(anonymousClass473, 0);
                C22K c22k = (C22K) C1C7.A03(messageExpirationHandler.A00.A00.A00, anonymousClass473, 131126);
                Integer numA04 = c22k.A04();
                long jA00 = ((C22L) C273418w.A0D(messageExpirationHandler.A02)).A00();
                if (numA04 != C0RG.A0C) {
                    if (numA04 == C0RG.A0N) {
                        C273418w.A0G(messageExpirationHandler.A02);
                        C1BN.A0A();
                        if (C18N.A1X(C1CO.A08(), 2342163670737699488L)) {
                            num = C0RG.A08;
                        }
                    } else if (numA04 == C0RG.A0Y) {
                        C273418w.A0G(messageExpirationHandler.A02);
                        C1BN.A0A();
                        if (C18N.A1X(C1CO.A08(), 2342163670737699488L)) {
                            num = C0RG.A06;
                        }
                    }
                    C24750yX.A0G(num, 1);
                    C22K.A00(c22k).A04(C0RG.A0Y, num);
                    if (((C22L) C273418w.A0D(c22k.A02)).A03(true)) {
                        C22K.A00(c22k).A07("TRIGGER_MEDIA_EXPIRATION_START_INVOKED");
                        ((C99364kY) C273418w.A0D(c22k.A01)).A01().addResultCallback(new C59118TiV(11, jA00, num, c22k));
                        break;
                    }
                } else {
                    c22k.A03(C0RG.A08);
                    break;
                }
                break;
            default:
                C11260To c11260To = C11260To.A00;
                if (!C24750yX.areEqual(obj, c11260To) || !C24750yX.areEqual(this.A01, c11260To)) {
                    ((C22I) this.A00).A05(new C0UP(null));
                    C22K.A00((C22K) this.A02).A06("DISABLE_MESSAGE_EXPIRATION_FAIL");
                    break;
                } else {
                    ((C22I) this.A00).A05(c11260To);
                    C22K c22k2 = (C22K) this.A02;
                    C22K.A00(c22k2).A07("DISABLE_ALL_AUTOMATIC_EXPIRATION_SUCCESSFUL");
                    C22K.A00(c22k2).A03();
                    break;
                }
                break;
        }
    }
}
