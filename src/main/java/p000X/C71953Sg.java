package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.3Sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71953Sg implements MailboxCallback {

    /* renamed from: $t */
    public final int f316$t;

    public C71953Sg(int i) {
        this.f316$t = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f316$t == 0 || AnonymousClass001.A1U(obj)) {
            return;
        }
        C18960nH.A0E("PageNotificationsGlobalMuteManagerImpl", "Failed to UpdateGlobalMuteCallUntil");
    }
}
