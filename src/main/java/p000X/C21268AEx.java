package p000X;

import com.facebook.msys.mca.MailboxCallback;
import java.lang.ref.WeakReference;

/* renamed from: X.AEx */
/* loaded from: classes5.dex */
public final class C21268AEx implements MailboxCallback {
    public InterfaceC164647mX A00;
    public WeakReference A01;

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C173958Ag c173958Ag;
        if (!C18O.A1Y(obj, true) || (c173958Ag = (C173958Ag) this.A01.get()) == null) {
            return;
        }
        InterfaceC164647mX interfaceC164647mX = this.A00;
        C61Y c61y = c173958Ag.A01;
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        String str = abstractC187088rA.A08;
        c61y.A00(new C6CW(C0RG.A00, str, abstractC187088rA.A0A, false));
        c173958Ag.A00.DHY(str);
    }
}
