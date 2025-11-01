package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes9.dex */
public final class N0D {
    public double A00 = 0.0d;
    public double A01 = 0.0d;
    public final MediaResource A02;
    public final /* synthetic */ C49334NmJ A03;

    public N0D(C49334NmJ c49334NmJ, MediaResource mediaResource) {
        this.A03 = c49334NmJ;
        this.A02 = mediaResource;
    }

    public void A00(double d) {
        double d2 = this.A00 + d;
        this.A00 = d2;
        if (d2 - this.A01 >= 0.05d) {
            C49Y c49y = (C49Y) this.A03.A04.get();
            AbstractC44813L6s.A0r(this.A02, c49y, AbstractC93724aA.A00(137), this.A00);
            this.A01 = this.A00;
        }
    }
}
