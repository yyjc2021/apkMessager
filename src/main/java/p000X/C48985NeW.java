package p000X;

import android.content.Context;
import com.facebook.flexiblesampling.SamplingPolicyConfig;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.TimeUnit;

/* renamed from: X.NeW, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48985NeW implements InterfaceC164767mj {
    public static final long A0B = TimeUnit.SECONDS.toMillis(60);
    public Context A00;
    public InterfaceC88444Ad A01;
    public C4GN A02;
    public C40F A03;
    public C94964cV A04;
    public InterfaceC89934Hl A05;
    public C4JX A06;
    public SamplingPolicyConfig A07;
    public ByteArrayOutputStream A08;
    public boolean A09;
    public LIA A0A;

    private LIA A00() {
        LIA lia = this.A0A;
        if (lia != null) {
            return lia;
        }
        LIA lia2 = new LIA(this.A02.AJW(AbstractC93724aA.A00(586), 10).getLooper(), this);
        this.A0A = lia2;
        return lia2;
    }

    @Override // p000X.InterfaceC164767mj
    public void Blh() {
        if (this.A08 == null) {
            throw AnonymousClass001.A0P(AbstractC93724aA.A00(391));
        }
        LIA liaA00 = A00();
        ByteArrayOutputStream byteArrayOutputStream = this.A08;
        liaA00.removeMessages(1, byteArrayOutputStream);
        C18N.A1C(liaA00, byteArrayOutputStream, 1);
    }

    @Override // p000X.InterfaceC164767mj
    public void Blm() {
        if (this.A08 == null) {
            throw AnonymousClass001.A0P(AbstractC93724aA.A00(391));
        }
        if (this.A09) {
            return;
        }
        this.A09 = true;
        LIA liaA00 = A00();
        ByteArrayOutputStream byteArrayOutputStream = this.A08;
        liaA00.sendMessageDelayed(liaA00.obtainMessage(1, byteArrayOutputStream), A0B);
    }

    @Override // p000X.InterfaceC164767mj
    public void Bln(C1UH c1uh) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164767mj
    public void Blo(C1UH[] c1uhArr, int i, int i2) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164767mj
    public void Bmo(String str) {
        if (this.A08 != null) {
            LIA liaA00 = A00();
            ByteArrayOutputStream byteArrayOutputStream = this.A08;
            liaA00.removeMessages(1, byteArrayOutputStream);
            C18N.A1C(liaA00, byteArrayOutputStream, 1);
        }
    }

    @Override // p000X.InterfaceC164767mj
    public /* bridge */ /* synthetic */ void D0W(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) obj;
        if (this.A08 != byteArrayOutputStream) {
            this.A08 = byteArrayOutputStream;
            this.A09 = false;
        }
    }

    @Override // p000X.InterfaceC164767mj
    public void DFy() {
        if (this.A08 != null) {
            LIA liaA00 = A00();
            ByteArrayOutputStream byteArrayOutputStream = this.A08;
            liaA00.removeMessages(1, byteArrayOutputStream);
            C18N.A1C(liaA00, byteArrayOutputStream, 1);
        }
    }
}
