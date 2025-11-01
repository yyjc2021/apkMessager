package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.3Sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71963Sh implements MailboxCallback {
    public final /* synthetic */ GTG A00;
    public final /* synthetic */ String A01;

    public C71963Sh(GTG gtg, String str) {
        this.A00 = gtg;
        this.A01 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (!AnonymousClass001.A1U(obj)) {
            throw AbstractC10760Rg.A06(this.A01, "FacebookMessaging");
        }
    }
}
