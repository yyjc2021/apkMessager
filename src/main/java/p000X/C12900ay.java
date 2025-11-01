package p000X;

import android.os.Looper;
import android.os.Message;

/* renamed from: X.0ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12900ay implements InterfaceC12890ax {
    public InterfaceC12890ax[] A00;

    @Override // p000X.InterfaceC12890ax
    public void AUh(Message message) {
        for (InterfaceC12890ax interfaceC12890ax : this.A00) {
            interfaceC12890ax.AUh(message);
        }
    }

    @Override // p000X.InterfaceC12890ax
    public void AUk() {
        for (InterfaceC12890ax interfaceC12890ax : this.A00) {
            interfaceC12890ax.AUk();
        }
    }

    @Override // p000X.InterfaceC12890ax
    public void DC2(Message message) {
        for (InterfaceC12890ax interfaceC12890ax : this.A00) {
            interfaceC12890ax.DC2(message);
        }
    }

    @Override // p000X.InterfaceC12890ax
    public void DCH(Looper looper, String str) {
        for (InterfaceC12890ax interfaceC12890ax : this.A00) {
            interfaceC12890ax.DCH(looper, str);
        }
    }

    @Override // p000X.InterfaceC12890ax
    public void DCS() {
        for (InterfaceC12890ax interfaceC12890ax : this.A00) {
            interfaceC12890ax.DCS();
        }
    }
}
