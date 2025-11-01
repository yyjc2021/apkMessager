package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.8ZM */
/* loaded from: classes5.dex */
public final class C8ZM {
    public final C114085Wt A01 = (C114085Wt) C272118f.A01(49288);
    public final C273418w A00 = C273518x.A00(66287);

    public final boolean A00(Message message) {
        if (!((Boolean) C272118f.A01(65719)).booleanValue() || C114085Wt.A00(message.A1B) == null) {
            return false;
        }
        return ((InterfaceC77103i2) this.A00.A00.get()).BcV(message.A0F().A00);
    }

    public final boolean A01(C181488gO c181488gO) {
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        return ((Boolean) C272118f.A01(65719)).booleanValue() && C114085Wt.A00(message.A1B) != null;
    }
}
