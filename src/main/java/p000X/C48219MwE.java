package p000X;

import android.content.Intent;
import redex.C$StoreFenceHelper;

/* renamed from: X.MwE, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48219MwE {
    /* JADX WARN: Multi-variable type inference failed */
    public final OY1 A00(Intent intent) {
        C49115Ngm c49115Ngm;
        C24750yX.A0G(intent, 0);
        if (intent.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_FROM_E2EE_THREAD", false) || intent.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_LOG_OPEN_SWB_EVENTS_AS_E2EE", false)) {
            NOT notA00 = NOT.A00();
            C49115Ngm c49115Ngm2 = new C49115Ngm();
            c49115Ngm2.A00 = notA00;
            c49115Ngm = c49115Ngm2;
        } else {
            NOT notA002 = NOT.A00();
            C49116Ngn c49116Ngn = new C49116Ngn();
            c49116Ngn.A00 = notA002;
            c49115Ngm = c49116Ngn;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49115Ngm;
    }
}
