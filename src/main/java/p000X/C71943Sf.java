package p000X;

import com.facebook.msys.mca.MailboxCallback;
import java.util.List;

/* renamed from: X.3Sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71943Sf implements MailboxCallback {
    public C2X3 A00;
    public List A01;

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        this.A00.A00(AnonymousClass001.A1U(obj) ? C0RG.A00 : C0RG.A01);
    }
}
