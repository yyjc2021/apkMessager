package com.facebook.messaging.nativepagereply.plugins.faq.mesettings;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C23A;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.InterfaceC36308HNj;

/* loaded from: classes7.dex */
public final class BusinessInboxFAQSetting {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public InterfaceC36308HNj A05;

    public static final boolean A00(BusinessInboxFAQSetting businessInboxFAQSetting, String str) {
        if (str == null) {
            return false;
        }
        C28051Cd c28051CdA00 = C23A.A00((String) C273418w.A0D(businessInboxFAQSetting.A04), str);
        C24750yX.A0C(c28051CdA00);
        C273418w.A0G(businessInboxFAQSetting.A02);
        C24750yX.A0G(businessInboxFAQSetting.A01, 0);
        if (C18P.A1O()) {
            return C18N.A1V(C1DO.A07, C1CO.A08(), 36318711606425668L) && !C273418w.A0B(businessInboxFAQSetting.A03).Ac7(c28051CdA00, false);
        }
        return false;
    }
}
