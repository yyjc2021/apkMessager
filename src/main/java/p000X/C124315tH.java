package p000X;

import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.unseencount.SecurityAlertsUnseenCountProvider;

/* renamed from: X.5tH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124315tH implements InterfaceC30077E7o {
    public final /* synthetic */ SecurityAlertsUnseenCountProvider A00;

    public C124315tH(SecurityAlertsUnseenCountProvider securityAlertsUnseenCountProvider) {
        this.A00 = securityAlertsUnseenCountProvider;
    }

    @Override // p000X.InterfaceC30077E7o
    public void D2i(boolean z) {
        int iA00;
        SecurityAlertsUnseenCountProvider securityAlertsUnseenCountProvider = this.A00;
        boolean z2 = securityAlertsUnseenCountProvider.A01 != z;
        securityAlertsUnseenCountProvider.A01 = z;
        if (!z2 || securityAlertsUnseenCountProvider.A00 == (iA00 = SecurityAlertsUnseenCountProvider.A00(securityAlertsUnseenCountProvider))) {
            return;
        }
        securityAlertsUnseenCountProvider.A00 = iA00;
        securityAlertsUnseenCountProvider.A08.CcA();
    }
}
