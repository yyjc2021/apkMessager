package p000X;

import com.facebook.wearable.datax.Connection;
import java.nio.ByteBuffer;

/* renamed from: X.QMi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53521QMi {
    public final /* synthetic */ Connection A00;

    public C53521QMi(Connection connection) {
        this.A00 = connection;
    }

    public final ByteBuffer A00() {
        Connection connection = this.A00;
        Q92 q92 = Connection.Companion;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(connection.pollReceiveFragmentNative(connection.f3876native.A00(), null, 0));
        C24750yX.A0F(byteBufferAllocateDirect);
        C24750yX.A0G(byteBufferAllocateDirect, 0);
        if (byteBufferAllocateDirect.remaining() < connection.pollReceiveFragmentNative(connection.f3876native.A00(), null, 0)) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(byteBufferAllocateDirect.remaining(), connection.pollReceiveFragmentNative(connection.f3876native.A00(), null, 0), "Buffer remaining space is to small ", " < "));
        }
        AbstractC50864Ofz.A1U(byteBufferAllocateDirect, connection.pollReceiveFragmentNative(connection.f3876native.A00(), byteBufferAllocateDirect, byteBufferAllocateDirect.position()));
        byteBufferAllocateDirect.flip();
        return byteBufferAllocateDirect;
    }
}
