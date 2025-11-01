package p000X;

import com.facebook.cameracore.audiograph.AudioPipelineImpl;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Ox5 extends AbstractC52362Pm0 {
    public final byte[] A00;
    public final /* synthetic */ AudioPipelineImpl A01;

    public Ox5(AudioPipelineImpl audioPipelineImpl, int i) {
        this.A01 = audioPipelineImpl;
        AnonymousClass066.A04(C18O.A1T(i));
        super.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = new byte[i];
    }
}
