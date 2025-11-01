package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.9x1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209219x1 {
    public float A00;
    public float A01;
    public long A02;
    public long A03;
    public C10130Oj A04;
    public Integer A05;
    public final float A06;
    public final float A07;
    public final long A08;
    public final C10130Oj A09;
    public final C273418w A0A;
    public final C273418w A0B = C273518x.A00(49167);
    public final EffectItem A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final String A0G;

    public C209219x1(EffectItem effectItem, Integer num, Integer num2, String str) {
        C10130Oj c10130OjA01;
        this.A0C = effectItem;
        this.A0D = num;
        this.A0G = str;
        this.A0E = num2;
        C273418w c273418wA0P = AbstractC165607oQ.A0P();
        this.A0A = c273418wA0P;
        this.A08 = C273418w.A01(c273418wA0P);
        this.A02 = -1L;
        this.A03 = -1L;
        float fA01 = ((C99234kL) C273418w.A0D(this.A0B)).A01();
        this.A00 = fA01;
        this.A06 = fA01;
        try {
            c10130OjA01 = AbstractC10120Oi.A01(AbstractC10120Oi.A02("/proc/self/stat"));
        } catch (IllegalArgumentException e) {
            C18960nH.A0I("EffectMetricCollector", "Error retrieving cpu usage data from stat fields", e);
            c10130OjA01 = null;
        }
        this.A09 = c10130OjA01;
        float intExtra = C99234kL.A00((C99234kL) C273418w.A0D(this.A0B)) == null ? -1.0f : r2.getIntExtra(AbstractC36434HSp.A00(26), -1);
        this.A01 = intExtra;
        this.A07 = intExtra;
        this.A0F = ((C99234kL) C273418w.A0D(this.A0B)).A02();
    }

    public final void A00() {
        C10130Oj c10130OjA01;
        this.A02 = C273418w.A01(this.A0A);
        C0M4 c0m4 = this.A0B.A00;
        this.A00 = ((C99234kL) c0m4.get()).A01();
        try {
            c10130OjA01 = AbstractC10120Oi.A01(AbstractC10120Oi.A02("/proc/self/stat"));
        } catch (IllegalArgumentException e) {
            C18960nH.A0I("EffectMetricCollector", "Error retrieving cpu usage data from stat fields", e);
            c10130OjA01 = null;
        }
        this.A04 = c10130OjA01;
        this.A01 = C99234kL.A00((C99234kL) c0m4.get()) == null ? -1.0f : r2.getIntExtra(AbstractC36434HSp.A00(26), -1);
        this.A05 = ((C99234kL) c0m4.get()).A02();
    }
}
