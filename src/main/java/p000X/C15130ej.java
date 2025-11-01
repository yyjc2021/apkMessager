package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0ej */
/* loaded from: classes.dex */
public final class C15130ej extends AbstractC15090ef {
    public final C0SJ A02 = new C0SJ(0);
    public final C0SJ A01 = new C0SJ(0);
    public final C0SJ A00 = new C0SJ(0);

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C14650dx c14650dx = (C14650dx) abstractC14600ds;
        C0SJ c0sj = this.A02;
        int size = c0sj.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (c14650dx.A0G((Class) c0sj.A04(i2))) {
                i++;
            }
        }
        dataOutput.writeInt(i);
        for (int i3 = 0; i3 < size; i3++) {
            Class cls = (Class) c0sj.A04(i3);
            if (c14650dx.A0G(cls)) {
                AbstractC15090ef abstractC15090ef = (AbstractC15090ef) c0sj.A06(i3);
                AnonymousClass066.A00(abstractC15090ef);
                dataOutput.writeLong(abstractC15090ef.A00());
                abstractC15090ef.A01(c14650dx.A0B(cls), dataOutput);
            }
        }
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) throws IOException {
        C14650dx c14650dx = (C14650dx) abstractC14600ds;
        C0SJ c0sj = c14650dx.mMetricsMap;
        int size = c0sj.size();
        for (int i = 0; i < size; i++) {
            c14650dx.A0F((Class) c0sj.A04(i), false);
        }
        int i2 = dataInput.readInt();
        for (int i3 = 0; i3 < i2; i3++) {
            long j = dataInput.readLong();
            C0SJ c0sj2 = this.A01;
            Long lValueOf = Long.valueOf(j);
            AbstractC15090ef abstractC15090ef = (AbstractC15090ef) c0sj2.get(lValueOf);
            Class cls = (Class) this.A00.get(lValueOf);
            if (abstractC15090ef == null || cls == null || !abstractC15090ef.A03(c14650dx.A0B(cls), dataInput)) {
                return false;
            }
            c14650dx.A0F(cls, true);
        }
        return true;
    }

    public void A04(AbstractC15090ef abstractC15090ef, Class cls) {
        C0SJ c0sj = this.A00;
        long jA00 = abstractC15090ef.A00();
        Long lValueOf = Long.valueOf(jA00);
        Class cls2 = (Class) c0sj.get(lValueOf);
        if (cls2 == null || cls2 == cls) {
            this.A02.put(cls, abstractC15090ef);
            this.A01.put(lValueOf, abstractC15090ef);
            c0sj.put(lValueOf, cls);
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Serializers ");
        sbA0k.append(cls2.getCanonicalName());
        sbA0k.append(" and ");
        sbA0k.append(cls.getCanonicalName());
        sbA0k.append(" have a conflicting tag: `");
        sbA0k.append(jA00);
        throw AnonymousClass001.A0T(AnonymousClass001.A0e("`.", sbA0k));
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return -3137023965338009377L;
    }
}
