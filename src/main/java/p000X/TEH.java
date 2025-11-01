package p000X;

/* loaded from: classes11.dex */
public final class TEH {
    /* JADX WARN: Multi-variable type inference failed */
    public float A00(SQn sQn, InterfaceC60202UDh interfaceC60202UDh) {
        SQe sQe = (SQe) interfaceC60202UDh;
        SQg sQg = sQe.A05;
        float f = ((SQj) sQg).A00;
        SQg sQg2 = sQe.A06;
        float fMax = Math.max(f, ((SQj) sQg2).A00);
        float fMin = Math.min(((SQj) sQg).A01, ((SQj) sQg2).A01);
        TG2 tg2 = ((AbstractC56362S3g) interfaceC60202UDh).A09;
        if (((SQl) sQn).A02 > 0.0f && ((SQl) sQn).A03 < 0.0f) {
            return 0.0f;
        }
        if (tg2.A04 > 0.0f) {
            fMax = 0.0f;
        }
        if (tg2.A05 < 0.0f) {
            fMin = 0.0f;
        }
        return ((SQl) sQn).A03 >= 0.0f ? fMin : fMax;
    }
}
