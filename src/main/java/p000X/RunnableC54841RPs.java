package p000X;

import androidx.media.AudioAttributesCompat;

/* renamed from: X.RPs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54841RPs implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineController$18$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ QE8 A01;

    public RunnableC54841RPs(QE8 qe8, int i) {
        this.A01 = qe8;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C125345vD c125345vD;
        C53937QjI c53937QjI = this.A01.A00;
        int i = this.A00;
        if (i == 0) {
            C125335vC c125335vC = c53937QjI.A00;
            if (c125335vC != null) {
                c53937QjI.A0H.A00(c125335vC);
                c53937QjI.A00 = null;
                return;
            }
            return;
        }
        if (i != 3) {
            if (i == 1) {
                c125345vD = new C125345vD(2);
            } else if (i != 2) {
                return;
            } else {
                c125345vD = new C125345vD(3);
            }
            AudioAttributesCompat audioAttributesCompat = c53937QjI.A0B;
            if (audioAttributesCompat == null) {
                throw AnonymousClass001.A0R("Illegal null AudioAttributes");
            }
            c125345vD.A03 = audioAttributesCompat;
            c125345vD.A01(c53937QjI.A0F);
            C125335vC c125335vCA00 = c125345vD.A00();
            c53937QjI.A00 = c125335vCA00;
            c53937QjI.A0H.A01(c125335vCA00);
        }
    }
}
