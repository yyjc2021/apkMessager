package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.userstateupdate.UserStateUpdateImplementation;

/* loaded from: classes5.dex */
public final class ASN implements Runnable {
    public static final String __redex_internal_original_name = "UserStateUpdateImplementation$handleUserStateUpdate$4";
    public final /* synthetic */ UserStateUpdateImplementation A00;
    public final /* synthetic */ C8MC A01;

    public ASN(UserStateUpdateImplementation userStateUpdateImplementation, C8MC c8mc) {
        this.A00 = userStateUpdateImplementation;
        this.A01 = c8mc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA00;
        C8KB c8kb;
        UserStateUpdateImplementation userStateUpdateImplementation = this.A00;
        String str = this.A01.A03.A03;
        C24750yX.A0C(str);
        C8MC c8mcA0p = AbstractC165637oT.A0p(userStateUpdateImplementation.A07, str);
        if (c8mcA0p == null || (strA00 = C8MF.A00(c8mcA0p)) == null || strA00.length() == 0 || (c8kb = ((AbstractC199529br) userStateUpdateImplementation).A00) == null) {
            return;
        }
        C8KB.A02(c8kb, C9Z8.A17, AbstractC165627oS.A14(userStateUpdateImplementation.A01, C8MF.A00(c8mcA0p), 2132032462), str);
    }
}
