package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public final class AXF extends C0L1 implements Function2 {

    /* renamed from: $t */
    public final int f841$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public AXF(Object obj, int i) {
        String str;
        int i2;
        int i3;
        String str2;
        this.f841$t = i;
        if (i != 0) {
            str = "startVideoEncoding(JJ)V";
            i2 = 0;
            i3 = 2;
            str2 = "startVideoEncoding";
        } else {
            str = "startAudioEncoding(JJ)V";
            i2 = 0;
            i3 = 2;
            str2 = "startAudioEncoding";
        }
        super(i3, obj, C21274AFd.class, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean z;
        int i = this.f841$t;
        long jA07 = AnonymousClass001.A07(obj);
        long jA072 = AnonymousClass001.A07(obj2);
        C21274AFd c21274AFd = (C21274AFd) this.receiver;
        InterfaceC22248AiS interfaceC22248AiS = c21274AFd.A01;
        if (i != 0) {
            C21274AFd.A00(interfaceC22248AiS, c21274AFd, jA07, jA072);
            z = true;
            c21274AFd.A06.element = true;
            C200739fk c200739fk = c21274AFd.A02.A03;
            if (c200739fk != null) {
                long jA0B = AbstractC165647oU.A0B(c21274AFd.A08);
                if (!c21274AFd.A04.element) {
                    long j = (jA07 - jA0B) / 1000000;
                    c200739fk.A00 = j;
                    c200739fk.A0B.A8h("synchronizer_audio_catchup_amount_ms", String.valueOf(j));
                }
                InterfaceC22229Ai7 interfaceC22229Ai7 = c200739fk.A0B;
                interfaceC22229Ai7.Bgh("recording_enable_encoding_video");
                interfaceC22229Ai7.A8h("first_encoded_video_norm_ts_us", String.valueOf(AbstractC93734aB.A07(jA07)));
                interfaceC22229Ai7.A8h("first_encoded_video_raw_ts_us", String.valueOf(c200739fk.A03));
                interfaceC22229Ai7.A8h("first_encoded_video_on_data_flowing_lag_ms", String.valueOf(c200739fk.A04));
            }
        } else {
            C21274AFd.A00(interfaceC22248AiS, c21274AFd, jA07, jA072);
            z = true;
            c21274AFd.A04.element = true;
            C200739fk c200739fk2 = c21274AFd.A02.A03;
            if (c200739fk2 != null) {
                long jA0B2 = AbstractC165647oU.A0B(c21274AFd.A09);
                if (!c21274AFd.A06.element) {
                    long j2 = (jA07 - jA0B2) / 1000000;
                    c200739fk2.A08 = j2;
                    c200739fk2.A0B.A8h("synchronizer_video_catchup_amount_ms", String.valueOf(j2));
                }
                c200739fk2.A0B.Bgh("recording_enable_encoding_audio");
            }
        }
        if (c21274AFd.A03.compareAndSet(false, z)) {
            C03G c03g = c21274AFd.A07;
            C21275AFe c21275AFe = c21274AFd.A02;
            C8EC c8ec = c21275AFe.A04;
            if (c8ec != null) {
                c8ec.A03();
            }
            c21275AFe.A01.Bgh("recording_enable_encoding");
            C8E6 c8e6 = c21275AFe.A02;
            if (c8e6 != null) {
                Number number = (Number) c03g.element;
                C8E4 c8e4 = c8e6.A00;
                InterfaceC22228Ai6 interfaceC22228Ai6 = c8e4.A0C;
                if (interfaceC22228Ai6 != null) {
                    long jNow = interfaceC22228Ai6.now();
                    if (number != null) {
                        jNow -= (System.nanoTime() - number.longValue()) / 1000000;
                    }
                    c8e4.A07.post(new AU4(interfaceC22228Ai6, c8e4, jNow));
                }
            }
        }
        return C0Es.A00;
    }
}
