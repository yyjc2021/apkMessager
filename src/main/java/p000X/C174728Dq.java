package p000X;

import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.8Dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174728Dq {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public boolean A04;
    public final InterfaceC22087AfU A0A;
    public volatile C208149uP A0B;
    public volatile float A0C;
    public final C174738Dr A05 = new C174738Dr();
    public volatile C174378Ce A0D = new C174378Ce(0, 0);
    public final Map A08 = Collections.synchronizedMap(new IdentityHashMap());
    public final AtomicReference A09 = new AtomicReference();
    public final C174748Ds A06 = new C174748Ds();
    public final C174768Du A07 = new C174768Du(new InterfaceC22090AfY() { // from class: X.8Dt
        @Override // p000X.InterfaceC22090AfY
        public /* bridge */ /* synthetic */ QXQ AIt() {
            QXQ qxq = new QXQ();
            qxq.A01 = -1;
            qxq.A0A = null;
            qxq.A0C = new C207259sZ[1];
            return qxq;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
        @Override // p000X.InterfaceC22090AfY
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ void COv(Object obj) {
            boolean z;
            C207259sZ[] c207259sZArr = ((QXQ) obj).A0C;
            if (c207259sZArr != null) {
                z = c207259sZArr.length == 1;
            }
            AnonymousClass066.A05(z);
            C174738Dr c174738Dr = this.A00.A05;
            ByteBuffer byteBuffer = c207259sZArr[0].A02;
            synchronized (c174738Dr) {
                if (byteBuffer != null) {
                    if (byteBuffer.capacity() == c174738Dr.A00) {
                        c174738Dr.A02.add(byteBuffer);
                    }
                }
            }
        }
    });

    public C174728Dq(InterfaceC22087AfU interfaceC22087AfU, int i) {
        this.A0A = interfaceC22087AfU;
        this.A02 = i;
    }

    public void A00() {
        C21139A9v c21139A9v = (C21139A9v) this.A09.getAndSet(null);
        if (c21139A9v != null) {
            c21139A9v.release();
        }
        this.A05.A00();
        if (this.A0B != null) {
            C208149uP c208149uP = this.A0B;
            QZg qZg = c208149uP.A02;
            if (qZg != null) {
                qZg.A01();
                c208149uP.A02 = null;
            }
            c208149uP.A03.A02();
            this.A0B = null;
        }
    }

    public void A01() {
        ByteBuffer byteBuffer;
        C174738Dr c174738Dr = this.A05;
        synchronized (c174738Dr) {
            List list = c174738Dr.A03;
            byteBuffer = list.isEmpty() ? null : (ByteBuffer) list.remove(0);
        }
        if (byteBuffer == null) {
            C21139A9v c21139A9v = (C21139A9v) this.A09.get();
            if (c21139A9v != null) {
                ArrayList arrayList = this.A06.A00;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((C8DH) arrayList.get(i)).ClF(c21139A9v);
                }
                return;
            }
            return;
        }
        AtomicReference atomicReference = this.A09;
        C21139A9v c21139A9v2 = (C21139A9v) atomicReference.getAndSet(null);
        if (c21139A9v2 != null) {
            c21139A9v2.release();
        }
        Number number = (Number) this.A08.get(byteBuffer);
        AnonymousClass066.A00(number);
        C21139A9v c21139A9vA00 = this.A07.A00();
        QXQ qxq = (QXQ) c21139A9vA00.get();
        int iCapacity = byteBuffer.capacity();
        int i2 = this.A00;
        int i3 = iCapacity / i2;
        int i4 = this.A02;
        long jLongValue = number.longValue();
        int i5 = this.A03;
        C207259sZ[] c207259sZArr = qxq.A0C;
        if (c207259sZArr == null) {
            throw AnonymousClass001.A0P("FrameData has been initialized with 0 planes");
        }
        if (0 >= c207259sZArr.length) {
            throw AnonymousClass001.A0L("planeIndex is greater then the number of planes available");
        }
        if (c207259sZArr[0] == null) {
            c207259sZArr[0] = new C207259sZ();
        }
        C207259sZ c207259sZ = c207259sZArr[0];
        c207259sZ.A02 = byteBuffer;
        c207259sZ.A00 = 0;
        c207259sZ.A01 = i3;
        qxq.A03 = i4;
        qxq.A07 = jLongValue;
        qxq.A09 = false;
        qxq.A04 = i5;
        qxq.A02 = i2;
        try {
            ArrayList arrayList2 = this.A06.A00;
            int size2 = arrayList2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                ((C8DH) arrayList2.get(i6)).ClF(c21139A9vA00);
            }
        } finally {
            atomicReference.set(c21139A9vA00);
        }
    }

    public void A02(int i, int i2) {
        int i3 = this.A01;
        if (i3 != 0 && !this.A04) {
            C174378Ce c174378CeAVc = this.A0A.AVc(i, i2, i3);
            i = c174378CeAVc.A01;
            i2 = c174378CeAVc.A00;
        }
        if (this.A03 == i && this.A00 == i2) {
            return;
        }
        this.A03 = i;
        this.A00 = i2;
        this.A0C = 1.0f / i;
        this.A0D = this.A0A.AVb(i, i2);
        C174738Dr c174738Dr = this.A05;
        int i4 = this.A0D.A01 * this.A0D.A00 * 4;
        synchronized (c174738Dr) {
            if (c174738Dr.A00 != i4) {
                c174738Dr.A00();
            }
            c174738Dr.A00 = i4;
        }
    }

    public void A03(InterfaceC22239AiJ interfaceC22239AiJ, List list) {
        ArrayList arrayList = this.A06.A00;
        arrayList.clear();
        arrayList.addAll(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C8DH) it.next()).CzN(interfaceC22239AiJ);
        }
    }

    public boolean A04(C8DF c8df, boolean z) {
        ByteBuffer byteBufferAllocateDirect;
        C208149uP c208149uP = this.A0B;
        if (c208149uP == null || (z && this.A09.get() != null)) {
            return false;
        }
        C21139A9v c21139A9v = (C21139A9v) this.A09.getAndSet(null);
        if (c21139A9v != null) {
            c21139A9v.release();
        }
        C174738Dr c174738Dr = this.A05;
        synchronized (c174738Dr) {
            List list = c174738Dr.A02;
            if (list.isEmpty() && c174738Dr.A01 < 3) {
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(c174738Dr.A00);
                byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
                c174738Dr.A01++;
                byteBufferAllocateDirect.rewind();
            } else if (list.isEmpty()) {
                List list2 = c174738Dr.A03;
                if (list2.isEmpty()) {
                    throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("Max buffers (", ") already out and in use", 3));
                }
                byteBufferAllocateDirect = (ByteBuffer) list2.remove(0);
            } else {
                byteBufferAllocateDirect = (ByteBuffer) list.remove(0);
            }
        }
        AnonymousClass001.A1B(byteBufferAllocateDirect, c8df.A00, this.A08);
        byteBufferAllocateDirect.rewind();
        int i = this.A0D.A01;
        int i2 = this.A0D.A00;
        float f = this.A0C;
        QZg qZg = c208149uP.A02;
        if (qZg != null && (c208149uP.A01 != i || c208149uP.A00 != i2)) {
            qZg.A01();
            c208149uP.A02 = null;
        }
        c208149uP.A01 = i;
        c208149uP.A00 = i2;
        boolean zA04 = c8df.A04();
        if (zA04 != c208149uP.A04) {
            c208149uP.A04 = zA04;
            c208149uP.A03.A02();
            c208149uP.A03 = c208149uP.A08.AIx(c208149uP.A06, c208149uP.A05, c208149uP.A04);
        }
        QZg qZg2 = c208149uP.A02;
        if (qZg2 == null) {
            qZg2 = new QZg(i, i2);
            c208149uP.A02 = qZg2;
        }
        GLES20.glBindFramebuffer(36160, qZg2.A00);
        QZg qZg3 = c208149uP.A02;
        GLES20.glViewport(0, 0, qZg3.A02, qZg3.A01);
        C51046Oj8 c51046Oj8A01 = c208149uP.A03.A01();
        c51046Oj8A01.A04("uSurfaceTransformMatrix", c8df.A04);
        c51046Oj8A01.A04("uSceneTransformMatrix", c8df.A03);
        c51046Oj8A01.A04("uVideoTransformMatrix", c8df.A05);
        c51046Oj8A01.A03("sTexture", c8df.A00());
        if (c208149uP.A09) {
            c51046Oj8A01.A02("uInverseSize", f);
        }
        c51046Oj8A01.A01(c208149uP.A07);
        GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, byteBufferAllocateDirect);
        GLES20.glBindFramebuffer(36160, 0);
        synchronized (c174738Dr) {
            if (byteBufferAllocateDirect.capacity() == c174738Dr.A00) {
                c174738Dr.A03.add(byteBufferAllocateDirect);
            }
        }
        return true;
    }
}
