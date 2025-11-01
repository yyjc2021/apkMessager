package p000X;

import com.facebook.messaging.analytics.search.universal.qpllatency.QPLSearchLatencyLoggingJni;
import com.facebook.messaging.analytics.search.universal.qplnullstatelatency.QPLSearchNullStateLatencyLoggingJni;
import kotlin.enums.EnumEntries;

/* renamed from: X.EEg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30234EEg implements HPP {
    public final /* synthetic */ C30229EEa A00;

    public C30234EEg(C30229EEa c30229EEa) {
        this.A00 = c30229EEa;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    @Override // p000X.HPP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CeD(C30230EEb c30230EEb) {
        EnumEntries enumEntries = FN5.A01;
        FN5 fn5A00 = AbstractC30235EEh.A00(c30230EEb.A1Y());
        if (fn5A00.isSerpTab) {
            C30229EEa c30229EEa = this.A00;
            C06A c06a = c30229EEa.A0v;
            if (!c06a.containsKey(fn5A00)) {
                c06a.put(fn5A00, c30230EEb);
                String str = c30229EEa.A0f;
                if (str == null || str.length() == 0) {
                    boolean z = c30229EEa.A0j ? false : true;
                    c30230EEb.A1b(z);
                }
            }
        } else if (fn5A00 == FN5.A0Q) {
            C30229EEa c30229EEa2 = this.A00;
            c30229EEa2.A0S = c30230EEb;
            c30230EEb.A0I = true;
            c30230EEb.A0K = c30229EEa2.A0j;
        } else if (fn5A00 == FN5.A0e) {
            this.A00.A0T = c30230EEb;
        }
        C30229EEa c30229EEa3 = this.A00;
        c30230EEb.A0A = new C33881FxW(c30229EEa3);
        C0M4 c0m4 = c30229EEa3.A0y.A00;
        C30236EEi c30236EEi = (C30236EEi) c0m4.get();
        if (c30229EEa3.A05 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c30230EEb.A0C = C30236EEi.A00(c30236EEi, fn5A00.loggingName).A01;
        C33329Fnj c33329Fnj = c30229EEa3.A0U;
        if (c33329Fnj == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c30230EEb.A0F = c33329Fnj;
        ((C30236EEi) c0m4.get()).A01(fn5A00.loggingName, true);
    }

    @Override // p000X.HPP
    public void CeF(C30230EEb c30230EEb) {
        QPLSearchNullStateLatencyLoggingJni qPLSearchNullStateLatencyLoggingJni;
        QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni;
        EnumEntries enumEntries = FN5.A01;
        FN5 fn5A00 = AbstractC30235EEh.A00(c30230EEb.A1Y());
        if (fn5A00.isSerpTab) {
            this.A00.A0v.remove(fn5A00);
        } else if (fn5A00 == FN5.A0e) {
            this.A00.A0T = null;
        } else if (fn5A00 == FN5.A0Q) {
            this.A00.A0S = null;
        }
        C30229EEa c30229EEa = this.A00;
        ((C30236EEi) C273418w.A0D(c30229EEa.A0y)).A01(fn5A00.loggingName, false);
        c30230EEb.A0C = null;
        C5TV c5tv = c30229EEa.A0A;
        if (c5tv != null && (qPLSearchLatencyLoggingJni = c5tv.A01) != null) {
            qPLSearchLatencyLoggingJni.endCurrentFlow("abandon");
        }
        C5TV c5tv2 = c30229EEa.A0A;
        if (c5tv2 == null || (qPLSearchNullStateLatencyLoggingJni = c5tv2.A02) == null) {
            return;
        }
        qPLSearchNullStateLatencyLoggingJni.endCurrentFlow("abandon");
    }
}
