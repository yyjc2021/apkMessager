package p000X;

import com.facebook.systrace.Systrace;
import com.facebook.systrace.SystraceMessage;
import java.io.IOException;

/* renamed from: X.1qT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40841qT implements InterfaceC88734Bq {
    @Override // p000X.InterfaceC88734Bq
    public void ABH(String str, int i) {
        C24750yX.A0G(str, 0);
        Systrace.A03(1L, str, i);
    }

    @Override // p000X.InterfaceC88734Bq
    public void ABK(String str) {
        C24750yX.A0G(str, 0);
        C0CT.A01(1L, str, -1831313342);
    }

    @Override // p000X.InterfaceC88734Bq
    public C4Lt ABL(final String str) {
        return !Systrace.A0F(1L) ? AbstractC40851qU.A00 : new C4Lt(str) { // from class: X.3Vd
            public final AbstractC24680yQ A00;

            {
                this.A00 = SystraceMessage.A00(SystraceMessage.A00, str, 1L);
            }

            @Override // p000X.C4Lt
            public void A9T(Object obj, String str2) {
                C24750yX.A0G(obj, 1);
                this.A00.A01(obj, str2);
            }

            @Override // p000X.C4Lt
            public void A9U(String str2, int i) {
                this.A00.A02(str2, i);
            }

            @Override // p000X.C4Lt
            public void flush() {
                this.A00.A00();
            }
        };
    }

    @Override // p000X.InterfaceC88734Bq
    public void ARI(String str, int i) throws IOException {
        C24750yX.A0G(str, 0);
        Systrace.A05(1L, str, i);
    }

    @Override // p000X.InterfaceC88734Bq
    public void ART() {
        C0CT.A00(1L, 1800310200);
    }

    @Override // p000X.InterfaceC88734Bq
    public boolean Bc3() {
        return Systrace.A0F(1L);
    }
}
