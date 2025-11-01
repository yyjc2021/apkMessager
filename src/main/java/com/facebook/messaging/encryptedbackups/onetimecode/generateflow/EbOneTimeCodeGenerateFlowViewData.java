package com.facebook.messaging.encryptedbackups.onetimecode.generateflow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AbstractC22361AkM;
import p000X.AbstractC62092re;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0K4;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22388Ako;
import p000X.C22451Alr;
import p000X.C22I;
import p000X.C23914BQr;
import p000X.C23J;
import p000X.C24750yX;
import p000X.C26215CYw;
import p000X.C273418w;
import p000X.C27481Cvq;
import p000X.C5LH;
import p000X.C5LI;
import p000X.C93844aN;
import p000X.CJU;
import p000X.CP8;
import p000X.D5I;
import p000X.D5M;
import p000X.DT6;
import p000X.EnumC118325hV;
import p000X.EnumC25999CMt;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbOneTimeCodeGenerateFlowViewData {
    public static final EnumC118325hV A0C = EnumC118325hV.A03;
    public static final Map A0D = AbstractC165637oT.A0z(CJU.A03, EnumC25999CMt.A0M, C18N.A17(CJU.A04, EnumC25999CMt.A0R), C18N.A17(CJU.A02, EnumC25999CMt.A0Y));
    public Context A00;
    public FbUserSession A01;
    public C23J A02;
    public C23J A03;
    public C27481Cvq A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C0K4 A0B;

    public static final UserFlowLogger A00(EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData) {
        return AbstractC93744aC.A0O(ebOneTimeCodeGenerateFlowViewData.A08);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData, CJU cju, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        if (C22451Alr.A01(40, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(ebOneTimeCodeGenerateFlowViewData, interfaceC09350Kg, 40);
            }
        }
        Object objA00 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C5LH c5lh = (C5LH) C273418w.A0D(ebOneTimeCodeGenerateFlowViewData.A09);
            EnumC118325hV enumC118325hV = EnumC118325hV.A03;
            String strA0s = AbstractC22361AkM.A0s(ebOneTimeCodeGenerateFlowViewData.A0A);
            boolean zA1W = C18O.A1W(cju, CJU.A04);
            C22I c22iA00 = C22I.A00();
            C5LI c5li = c5lh.A02;
            Integer numValueOf = Integer.valueOf(enumC118325hV.f384id);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c5li);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
            C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new DT6(mailboxFutureImplA04, c5li, numValueOf, strA0s, zA1W));
            C22388Ako.A04(mailboxFutureImplA04, c22iA00, 12);
            c22451AlrA00.A01 = cju;
            c22451AlrA00.A00 = 1;
            objA00 = CompletableFutureExtensionsKt.A00(c22iA00, c22451AlrA00);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            cju = (CJU) c22451AlrA00.A01;
            C0AX.A01(objA00);
        }
        CP8 cp8 = (CP8) objA00;
        if (!(cp8 instanceof C93844aN)) {
            return D5M.A00;
        }
        if (!((C26215CYw) ((C93844aN) cp8).A00).A01) {
            return D5I.A00;
        }
        C24750yX.A0G(cju, 1);
        C23914BQr c23914BQr = new C23914BQr();
        c23914BQr.A00 = cju;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23914BQr;
    }
}
