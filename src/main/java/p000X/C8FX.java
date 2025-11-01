package p000X;

import android.util.Pair;
import java.nio.ByteBuffer;

/* renamed from: X.8FX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8FX implements InterfaceC55692Rmt {
    public final InterfaceC21928Acm A00;
    public final C174768Du A01 = new C174768Du(new InterfaceC22090AfY() { // from class: X.8FY
        @Override // p000X.InterfaceC22090AfY
        public /* bridge */ /* synthetic */ QXQ AIt() {
            return new QXQ();
        }

        @Override // p000X.InterfaceC22090AfY
        public /* bridge */ /* synthetic */ void COv(Object obj) {
            QXQ qxq = (QXQ) obj;
            QXQ.A00(qxq);
            qxq.A0A = null;
            qxq.A0C = null;
        }
    });

    public C8FX(InterfaceC21928Acm interfaceC21928Acm) {
        this.A00 = interfaceC21928Acm;
    }

    @Override // p000X.InterfaceC55692Rmt
    public void CMA(C53726QZp c53726QZp) {
        C21139A9v c21139A9vA00;
        byte[] bArr = c53726QZp.A09;
        if (bArr != null) {
            int i = c53726QZp.A01;
            long j = c53726QZp.A03;
            int i2 = c53726QZp.A02;
            int i3 = c53726QZp.A00;
            c21139A9vA00 = this.A01.A00();
            try {
                QXQ qxq = (QXQ) c21139A9vA00.get();
                qxq.A0A = bArr;
                qxq.A03 = i;
                qxq.A07 = j;
                qxq.A09 = false;
                qxq.A04 = i2;
                qxq.A02 = i3;
                this.A00.CM9(c21139A9vA00);
                return;
            } finally {
            }
        }
        C53468QIs[] c53468QIsArr = c53726QZp.A0B;
        if (c53468QIsArr == null) {
            throw AnonymousClass001.A0L("Preview frame data must have either byte[] or planes");
        }
        int i4 = c53726QZp.A01;
        long j2 = c53726QZp.A03;
        boolean z = c53726QZp.A08;
        int i5 = c53726QZp.A02;
        int i6 = c53726QZp.A00;
        float[] fArr = c53726QZp.A0A;
        Pair pair = c53726QZp.A04;
        Long l = c53726QZp.A07;
        Float f = c53726QZp.A05;
        Long l2 = c53726QZp.A06;
        c21139A9vA00 = this.A01.A00();
        try {
            int length = c53468QIsArr.length;
            C207259sZ[] c207259sZArr = new C207259sZ[length];
            for (int i7 = 0; i7 < length; i7++) {
                C53468QIs c53468QIs = c53468QIsArr[i7];
                ByteBuffer byteBuffer = c53468QIs.A02;
                int i8 = c53468QIs.A00;
                int i9 = c53468QIs.A01;
                C207259sZ c207259sZ = new C207259sZ();
                c207259sZ.A02 = byteBuffer;
                c207259sZ.A00 = i8;
                c207259sZ.A01 = i9;
                c207259sZArr[i7] = c207259sZ;
            }
            QXQ qxq2 = (QXQ) c21139A9vA00.get();
            float fFloatValue = f == null ? 0.0f : f.floatValue();
            long jLongValue = l == null ? 0L : l.longValue();
            long jLongValue2 = l2 != null ? l2.longValue() : 0L;
            QXQ.A00(qxq2);
            qxq2.A0C = c207259sZArr;
            qxq2.A03 = i4;
            qxq2.A07 = j2;
            qxq2.A09 = z;
            qxq2.A04 = i5;
            qxq2.A02 = i6;
            qxq2.A0B = fArr;
            qxq2.A08 = pair;
            qxq2.A00 = fFloatValue;
            qxq2.A06 = jLongValue;
            qxq2.A05 = jLongValue2;
            this.A00.CM9(c21139A9vA00);
        } finally {
        }
    }
}
