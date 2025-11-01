package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8Up, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177388Up extends C99J implements InterfaceC22329Ajq {
    public final InterfaceC182638if A00;
    public final EnumC28011By A01;
    public final ThreadKey A02;
    public final C53062Yh A03;
    public final InterfaceC78183kB A04;
    public final boolean A05;

    public C177388Up(InterfaceC182638if interfaceC182638if, EnumC28011By enumC28011By, ThreadKey threadKey, C53062Yh c53062Yh, InterfaceC78183kB interfaceC78183kB, boolean z) {
        this.A00 = interfaceC182638if;
        this.A02 = threadKey;
        this.A03 = c53062Yh;
        this.A04 = interfaceC78183kB;
        this.A01 = enumC28011By;
        this.A05 = z;
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A0N;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC22329Ajq, 0), C177388Up.class)) {
            return false;
        }
        C177388Up c177388Up = (C177388Up) interfaceC22329Ajq;
        return C24750yX.areEqual(this.A02, c177388Up.A02) && this.A01 == c177388Up.A01 && C24750yX.areEqual(this.A03, c177388Up.A03) && C24750yX.areEqual(this.A04, c177388Up.A04) && C24750yX.areEqual(this.A00, c177388Up.A00) && this.A05 == c177388Up.A05;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A0N == interfaceC22329Ajq.BBO();
    }

    public String toString() {
        return "RowSocialContextItem";
    }
}
