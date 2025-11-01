package com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC29061Hl;
import p000X.AbstractC462821t;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C07290Ad;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C186448q1;
import p000X.C1DM;
import p000X.C22406Al6;
import p000X.C22451Alr;
import p000X.C22A;
import p000X.C22B;
import p000X.C22C;
import p000X.C22I;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C462721s;
import p000X.C48c;
import p000X.C56257Rz9;
import p000X.C5L3;
import p000X.C93844aN;
import p000X.CP8;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes4.dex */
public final class EbIrbBackupProgressApi {
    public C0WC A00;
    public C0WF A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final FbUserSession A06;

    public EbIrbBackupProgressApi(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66213);
        this.A02 = C273518x.A00(67219);
        this.A05 = C273318u.A00(67220);
        this.A04 = C273518x.A00(65663);
        C0VW c0vw = new C0VW(new C5L3(0, 0, Integer.MAX_VALUE, false));
        this.A00 = c0vw;
        this.A01 = new C07290Ad(null, c0vw);
    }

    @NeverInline
    public static final int A00(EbIrbBackupProgressApi ebIrbBackupProgressApi) {
        return ((FbSharedPreferences) ebIrbBackupProgressApi.A04.A00.get()).Atr(AbstractC462821t.A01((C462721s) ebIrbBackupProgressApi.A05.A00.get(), C1DM.A62), -1);
    }

    public final int A01() {
        C0WC c0wc = this.A00;
        if (((C5L3) c0wc.getValue()).A02 < ((C5L3) c0wc.getValue()).A01) {
            C5L3 c5l3 = (C5L3) this.A01.getValue();
            c0wc.D60(new C5L3(c5l3.A00, c5l3.A01, ((C5L3) c0wc.getValue()).A01, c5l3.A03));
            A05(((C5L3) c0wc.getValue()).A02);
        }
        return Math.min((int) (((((C5L3) c0wc.getValue()).A02 - ((C5L3) c0wc.getValue()).A01) / ((C5L3) c0wc.getValue()).A02) * 100.0d), 100);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(InterfaceC09350Kg interfaceC09350Kg) {
        C186448q1 c186448q1;
        EbIrbBackupProgressApi ebIrbBackupProgressApi;
        if (C186448q1.A00(5, interfaceC09350Kg)) {
            c186448q1 = (C186448q1) interfaceC09350Kg;
            int i = c186448q1.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186448q1.A00 = i - Integer.MIN_VALUE;
            } else {
                c186448q1 = new C186448q1(this, interfaceC09350Kg, 5);
            }
        }
        Object objA01 = c186448q1.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c186448q1.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C22B c22b = ((C22A) this.A03.A00.get()).A00;
            C22I c22i = new C22I();
            C22C c22c = c22b.A04;
            C22406Al6 c22406Al6 = new C22406Al6(c22i, 0);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c22c.mMailboxApiHandleMetaProvider.ARm(2);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            mailboxFutureImpl.D4A(c22406Al6);
            if (!interfaceExecutorC879147rARm.CtE(new C56257Rz9(c22c, mailboxFutureImpl, 6))) {
                mailboxFutureImpl.A08();
            }
            c186448q1.A01 = this;
            c186448q1.A00 = 1;
            objA01 = CompletableFutureExtensionsKt.A01(c22i, c186448q1);
            if (objA01 == c0ay) {
                return c0ay;
            }
            ebIrbBackupProgressApi = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            ebIrbBackupProgressApi = (EbIrbBackupProgressApi) c186448q1.A01;
            C0AX.A01(objA01);
        }
        CP8 cp8 = (CP8) objA01;
        if (cp8 instanceof C93844aN) {
            int iIntValue = ((Number) ((C93844aN) cp8).A00).intValue();
            C0WC c0wc = ebIrbBackupProgressApi.A00;
            C5L3 c5l3 = (C5L3) c0wc.getValue();
            c0wc.D60(new C5L3(c5l3.A00, c5l3.A01, c5l3.A02, iIntValue > 0));
            C5L3 c5l32 = (C5L3) c0wc.getValue();
            c0wc.D60(new C5L3(iIntValue, c5l32.A01, c5l32.A02, c5l32.A03));
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        EbIrbBackupProgressApi ebIrbBackupProgressApi;
        if (C22451Alr.A01(34, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(this, interfaceC09350Kg, 34);
            }
        }
        Object objA01 = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C22I c22iA06 = ((C22A) C273418w.A0D(this.A03)).A06();
            c22451Alr.A01 = this;
            c22451Alr.A00 = 1;
            objA01 = CompletableFutureExtensionsKt.A01(c22iA06, c22451Alr);
            if (objA01 == c0ay) {
                return c0ay;
            }
            ebIrbBackupProgressApi = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            ebIrbBackupProgressApi = (EbIrbBackupProgressApi) c22451Alr.A01;
            C0AX.A01(objA01);
        }
        CP8 cp8 = (CP8) objA01;
        if (cp8 instanceof C93844aN) {
            int iA01 = AnonymousClass001.A01(((C93844aN) cp8).A00);
            C0WC c0wc = ebIrbBackupProgressApi.A00;
            C5L3 c5l3 = (C5L3) c0wc.getValue();
            c0wc.D60(new C5L3(c5l3.A00, iA01, c5l3.A02, c5l3.A03));
        }
        return C0Es.A00;
    }

    public final void A04() {
        int iA00 = A00(this);
        C0WC c0wc = this.A00;
        C5L3 c5l3 = (C5L3) c0wc.getValue();
        c0wc.D60(new C5L3(c5l3.A00, c5l3.A01, iA00, c5l3.A03));
    }

    @NeverInline
    public final void A05(int i) {
        C48c c48cA0A = C273418w.A0A(this.A04);
        c48cA0A.Ck8(AbstractC93754aD.A0a(this.A05, C1DM.A62), i);
        c48cA0A.commitImmediately();
    }
}
