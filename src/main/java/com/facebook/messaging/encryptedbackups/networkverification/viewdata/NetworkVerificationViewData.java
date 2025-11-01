package com.facebook.messaging.encryptedbackups.networkverification.viewdata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18N;
import p000X.C18P;
import p000X.C22388Ako;
import p000X.C22A;
import p000X.C22B;
import p000X.C22I;
import p000X.C23J;
import p000X.C24750yX;
import p000X.C26064CQh;
import p000X.C26212CYt;
import p000X.C273418w;
import p000X.C29008Dky;
import p000X.C34418GQk;
import p000X.C93844aN;
import p000X.CBR;
import p000X.CLS;
import p000X.CP8;
import p000X.EnumC25915CJn;
import p000X.EnumC25951CKx;
import p000X.HNN;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import p000X.Ns8;

/* loaded from: classes6.dex */
public final class NetworkVerificationViewData {
    public Context A00;
    public FbUserSession A01;
    public C23J A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public HNN A08;
    public C34418GQk A09;
    public ImmutableList A0A;
    public Map A0B;
    public boolean A0C;

    /* JADX WARN: Removed duplicated region for block: B:46:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077 A[PHI: r0 r1
      0x0077: PHI (r0v2 com.facebook.messaging.encryptedbackups.networkverification.viewdata.NetworkVerificationViewData) = 
      (r0v0 com.facebook.messaging.encryptedbackups.networkverification.viewdata.NetworkVerificationViewData)
      (r0v1 com.facebook.messaging.encryptedbackups.networkverification.viewdata.NetworkVerificationViewData)
      (r0v5 com.facebook.messaging.encryptedbackups.networkverification.viewdata.NetworkVerificationViewData)
      (r0v5 com.facebook.messaging.encryptedbackups.networkverification.viewdata.NetworkVerificationViewData)
     binds: [B:58:0x00dc, B:54:0x00bb, B:45:0x003d, B:46:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r1v9 java.util.Iterator) = (r1v7 java.util.Iterator), (r1v8 java.util.Iterator), (r1v12 java.util.Iterator), (r1v12 java.util.Iterator) binds: [B:58:0x00dc, B:54:0x00bb, B:45:0x003d, B:46:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0103  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00bb -> B:47:0x0077). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00d8 -> B:44:0x003b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(NetworkVerificationViewData networkVerificationViewData, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        Iterator it;
        String strA0h;
        CP8 cp8;
        NetworkVerificationViewData networkVerificationViewData2 = networkVerificationViewData;
        if (C29008Dky.A02(9, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(networkVerificationViewData, interfaceC09350Kg, 9);
            }
        }
        Object objA00 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            AbstractC22357AkI.A0G(networkVerificationViewData.A04).A01(networkVerificationViewData.A02, EnumC25915CJn.A02);
            it = AbstractC12100Xa.A0m(networkVerificationViewData.A0B.keySet()).iterator();
            if (!it.hasNext()) {
            }
        } else {
            if (i2 == 1) {
                strA0h = (String) c29008Dky.A03;
                it = (Iterator) c29008Dky.A02;
                networkVerificationViewData2 = (NetworkVerificationViewData) c29008Dky.A01;
                C0AX.A01(objA00);
                cp8 = (CP8) objA00;
                if (!(cp8 instanceof C93844aN)) {
                }
                return c0ay;
            }
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            CP8 cp82 = (CP8) c29008Dky.A04;
            strA0h = (String) c29008Dky.A03;
            it = (Iterator) c29008Dky.A02;
            networkVerificationViewData2 = (NetworkVerificationViewData) c29008Dky.A01;
            C0AX.A01(objA00);
            if (objA00 instanceof C93844aN) {
                C26064CQh c26064CQh = (C26064CQh) C273418w.A0D(networkVerificationViewData2.A06);
                String str = ((C26212CYt) ((C93844aN) cp82).A00).A00;
                long j = Long.parseLong(strA0h);
                C24750yX.A0G(str, 0);
                C22I c22iA00 = C22I.A00();
                CBR cbr = c26064CQh.A00;
                Long lValueOf = Long.valueOf(j);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cbr, 2);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new Ns8(cbr, mailboxFutureImplA04, lValueOf, str, 4), false);
                C22388Ako.A04(mailboxFutureImplA04, c22iA00, 6);
            }
            if (!it.hasNext()) {
                strA0h = AnonymousClass001.A0h(it);
                C22A c22aA0M = AbstractC22358AkJ.A0M(networkVerificationViewData2.A03);
                C24750yX.A0G(strA0h, 1);
                C22I c22iA01 = C22B.A01(c22aA0M.A00, EnumC25951CKx.A04, CLS.A0H, c22aA0M.A02, strA0h, c22aA0M.A03.getAndIncrement());
                c29008Dky.A01 = networkVerificationViewData2;
                C29008Dky.A00(it, strA0h, null, c29008Dky, 1);
                objA00 = CompletableFutureExtensionsKt.A00(c22iA01, c29008Dky);
                if (objA00 != c0ay) {
                    cp8 = (CP8) objA00;
                    if (!(cp8 instanceof C93844aN)) {
                        C22I c22iA04 = C22A.A04(AbstractC22358AkJ.A0M(networkVerificationViewData2.A03), AbstractC22361AkM.A0s(networkVerificationViewData2.A07));
                        c29008Dky.A01 = networkVerificationViewData2;
                        C29008Dky.A00(it, strA0h, cp8, c29008Dky, 2);
                        Object objA002 = CompletableFutureExtensionsKt.A00(c22iA04, c29008Dky);
                        if (objA002 != c0ay) {
                            cp82 = cp8;
                            objA00 = objA002;
                            if (objA00 instanceof C93844aN) {
                            }
                            if (!it.hasNext()) {
                                AbstractC22357AkI.A0G(networkVerificationViewData2.A04).A01(networkVerificationViewData2.A02, EnumC25915CJn.A04);
                                return C0Es.A00;
                            }
                        }
                    } else if (!it.hasNext()) {
                    }
                }
                return c0ay;
            }
        }
    }
}
