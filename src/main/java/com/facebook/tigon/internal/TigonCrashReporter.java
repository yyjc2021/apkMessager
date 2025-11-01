package com.facebook.tigon.internal;

import com.facebook.tigon.TigonErrorReporter;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0NH;
import p000X.C24750yX;
import p000X.C272118f;

/* loaded from: classes2.dex */
public final class TigonCrashReporter {
    public final TigonErrorReporter _errorReporter = new TigonErrorReporter((C0NH) C272118f.A01(65727)) { // from class: X.2kq
        public final C0NH A00;

        public C58862kq(C0NH c0nh) {
            C24750yX.A0G(c0nh, 1);
            this.A00 = c0nh;
        }

        @Override // com.facebook.tigon.TigonErrorReporter
        public void softReport(String str, Throwable th) {
            C24750yX.A0I(str, th);
            this.A00.DBL(str, th);
        }

        @Override // com.facebook.tigon.TigonErrorReporter
        public void softReport(String str, String str2, Throwable th) {
            C24750yX.A0G(str, 0);
            C24750yX.A0H(str2, 1, th);
            this.A00.DBK(str, str2, th, 1);
        }
    };

    public final void crashReport(String str, Throwable th) {
        C24750yX.A0I(str, th);
        this._errorReporter.softReport(AbstractC10760Rg.A0Z("Tigon: ", AnonymousClass001.A0X(th)), str, th);
    }
}
