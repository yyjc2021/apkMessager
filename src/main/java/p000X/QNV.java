package p000X;

import com.facebook.cameracore.mediapipeline.services.messagechannel.implementation.ServiceMessageDataSourceHybrid;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class QNV {
    public ServiceMessageDataSourceHybrid A00;
    public C199739cJ A01;
    public C199589bz A02;

    public void A00(C199739cJ c199739cJ) {
        this.A01 = c199739cJ;
        ServiceMessageDataSourceHybrid serviceMessageDataSourceHybrid = this.A00;
        if (serviceMessageDataSourceHybrid != null) {
            int i = c199739cJ.A00;
            ByteBuffer byteBuffer = c199739cJ.A01;
            serviceMessageDataSourceHybrid.setConfiguration(i, byteBuffer, byteBuffer.position());
        }
    }
}
