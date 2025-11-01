package p000X;

/* loaded from: classes5.dex */
public final class AUD implements Runnable {
    public static final String __redex_internal_original_name = "RtcCircularEffectViewHolder$setData$1$1";
    public final /* synthetic */ double A00;
    public final /* synthetic */ EnumC39817IvO A01;
    public final /* synthetic */ C9AT A02;

    public AUD(EnumC39817IvO enumC39817IvO, C9AT c9at, double d) {
        this.A02 = c9at;
        this.A01 = enumC39817IvO;
        this.A00 = d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.A0A(this.A01, this.A00);
    }
}
