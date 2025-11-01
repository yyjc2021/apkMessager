package p000X;

import com.facebook.cameracore.audiograph.AudioPipelineImpl;
import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ox6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51654Ox6 extends AbstractC52362Pm0 {
    public final ByteBuffer A00;
    public final /* synthetic */ AudioPipelineImpl A01;

    public C51654Ox6(AudioPipelineImpl audioPipelineImpl, int i) {
        this.A01 = audioPipelineImpl;
        AnonymousClass066.A04(C18O.A1T(i));
        super.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = ByteBuffer.allocateDirect(i);
    }
}
