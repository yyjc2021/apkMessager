package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class TZO implements U7O, InterfaceC60053U5n {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public long A08;
    public TS9 A09;
    public InterfaceC60084U7b A0A;
    public U64 A0B;
    public EnumC56738STv A0C;
    public Object A0D;
    public Object A0E;
    public List A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public int[] A0J;

    public final void A00(int i, int i2, int i3) {
        String str;
        int i4;
        this.A04 = i;
        boolean z = this.A0G;
        int i5 = i2;
        if (z) {
            i5 = i3;
        }
        this.A02 = i5;
        List list = this.A0F;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            TUX tux = (TUX) list.get(i6);
            int i7 = i6 * 2;
            int[] iArr = this.A0J;
            if (z) {
                InterfaceC60084U7b interfaceC60084U7b = this.A0A;
                if (interfaceC60084U7b == null) {
                    str = "null horizontalAlignment when isVertical == true";
                    throw AnonymousClass001.A0L(str);
                }
                iArr[i7] = interfaceC60084U7b.A87(this.A0C, tux.A01, i2);
                iArr[i7 + 1] = i;
                i4 = tux.A00;
                i += i4;
            } else {
                iArr[i7] = i;
                int i8 = i7 + 1;
                U64 u64 = this.A0B;
                if (u64 == null) {
                    str = "null verticalAlignment when isVertical == false";
                    throw AnonymousClass001.A0L(str);
                }
                iArr[i8] = AbstractC36435HSq.A0A(AbstractC36435HSq.A01(i3 - tux.A00), 1.0f + ((C58637TaA) u64).A00);
                i4 = tux.A01;
                i += i4;
            }
        }
    }

    public final void A01(AbstractC58758TcA abstractC58758TcA) {
        long jA01;
        int iA04;
        if (this.A02 == Integer.MIN_VALUE) {
            throw AnonymousClass001.A0L("position() should be called first");
        }
        int size = this.A0F.size();
        for (int i = 0; i < size; i++) {
            TUX tux = (TUX) this.A0F.get(i);
            long jB35 = B35(i);
            this.A09.A02.A04(this.A0E);
            if (this.A0I) {
                jB35 = this.A0G ? AbstractC56225RyY.A0Q((int) (jB35 >> 32), (this.A02 - ((int) (jB35 & KeyPairVersion.UINT32MAX))) - tux.A00) : (((this.A02 - r7) - tux.A01) << 32) | (KeyPairVersion.UINT32MAX & ((int) (jB35 & KeyPairVersion.UINT32MAX)));
            }
            long jA00 = C58542TMw.A00(jB35, this.A08);
            boolean z = this.A0G;
            Function1 function1 = T8W.A01;
            if (z) {
                jA01 = C58542TMw.A01(abstractC58758TcA, tux, jA00);
            } else {
                if (abstractC58758TcA.A05() != EnumC56738STv.A02 && (iA04 = abstractC58758TcA.A04()) != 0) {
                    jA00 = AbstractC56225RyY.A0Q((iA04 - tux.A01) - ((int) (jA00 >> 32)), (int) (jA00 & KeyPairVersion.UINT32MAX));
                }
                jA01 = C58542TMw.A01(abstractC58758TcA, tux, jA00);
            }
            tux.A0X(function1, 0.0f, jA01);
        }
    }

    @Override // p000X.U7O
    public long B35(int i) {
        if (i == 0 && this.A0F.size() == 0) {
            boolean z = this.A0G;
            int i2 = this.A04;
            if (!z) {
                return i2 << 32;
            }
            return (KeyPairVersion.UINT32MAX & i2) | (0 << 32);
        }
        return (KeyPairVersion.UINT32MAX & r2[r0 + 1]) | (this.A0J[i * 2] << 32);
    }
}
