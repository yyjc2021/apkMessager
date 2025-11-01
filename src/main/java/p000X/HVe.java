package p000X;

import android.bluetooth.BluetoothDevice;
import com.facebook.wearable.datax.LocalChannel;
import com.facebook.wearable.datax.TypedBuffer;
import com.meta.common.monad.railway.Result;
import com.meta.wearable.acdc.sdk.socket.bluetooth.BluetoothSocketWrapper;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.intf.common.IManagedBufferPool;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class HVe extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2132$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HVe(int i, Object obj, Object obj2) {
        super(1);
        this.f2132$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object bluetoothSocketWrapper;
        WarpLog.Companion companion;
        String strA0V;
        boolean z;
        switch (this.f2132$t) {
            case 0:
                C24750yX.A0G(obj, 0);
                C42896KPx c42896KPx = (C42896KPx) this.A01;
                bluetoothSocketWrapper = new BluetoothSocketWrapper(EnumC39827IvY.A06, (UUID) this.A00, new HVe(1, obj, c42896KPx), c42896KPx.A03);
                return AbstractC42006Jte.A02(bluetoothSocketWrapper);
            case 1:
                C24750yX.A0G(obj, 0);
                try {
                    return AbstractC42006Jte.A02(((BluetoothDevice) this.A00).createRfcommSocketToServiceRecord(UUID.fromString(C18M.A00(265))));
                } catch (IOException e) {
                    C39705ItX c39705ItX = C39705ItX.A00;
                    String str = ((C42896KPx) this.A01).A02;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("MEDIUM: [session=");
                    sbA0k.append(obj);
                    AbstractC42362K4q.A07(c39705ItX, "] Failed create RFComm socket", str, sbA0k, e);
                    return AbstractC42006Jte.A00(C0RG.A01, AbstractC18280lx.A0m(AbstractC10760Rg.A0k("\n                      Failed to create RFComm socket due to IOException: ", e.getMessage(), "\n                      ")), 1046);
                }
            case 2:
                C41798Jnl c41798Jnl = (C41798Jnl) this.A01;
                C41905JrR c41905JrR = c41798Jnl.A04;
                byte[] bArr = (byte[]) this.A00;
                c41905JrR.A03(bArr);
                c41798Jnl.A03.A03(bArr);
                bluetoothSocketWrapper = C0Es.A00;
                return AbstractC42006Jte.A02(bluetoothSocketWrapper);
            case 3:
                TypedBuffer typedBuffer = (TypedBuffer) obj;
                C24750yX.A0G(typedBuffer, 0);
                int i = typedBuffer.type;
                if (i == 0) {
                    ByteBuffer byteBuffer = typedBuffer.bytes;
                    if (byteBuffer != null) {
                        JUa jUa = (JUa) this.A01;
                        Integer num = jUa.A06;
                        if (num == null) {
                            companion = WarpLog.Companion;
                            strA0V = "Dropped message due to missing remoteNodeId";
                            companion.m481e("WARP.ACDCConnection", strA0V, new String[0]);
                        } else {
                            IManagedBufferPool iManagedBufferPool = jUa.A04;
                            IManagedBufferPool.IManagedBuffer iManagedBuffer = null;
                            if (iManagedBufferPool == null) {
                                C24750yX.A0O("incomingBufferPool");
                                throw C0RU.createAndThrow();
                            }
                            IManagedBufferPool.IManagedBuffer iManagedBufferPoll = iManagedBufferPool.poll(10L, TimeUnit.MILLISECONDS);
                            if (iManagedBufferPoll == null) {
                                WarpLog.Companion.m486w("WARP.ACDCConnection", "Dropping incoming packet due to buffer starvation.", (Throwable) null);
                            } else {
                                ByteBuffer buffer = iManagedBufferPoll.getBuffer();
                                buffer.put(byteBuffer);
                                buffer.flip();
                                iManagedBufferPoll.setLimit(buffer.limit());
                                iManagedBuffer = iManagedBufferPoll;
                            }
                            if (iManagedBuffer != null) {
                                jUa.A05.send(0, iManagedBuffer, typedBuffer.getSize(), num.intValue(), 0);
                            }
                        }
                    }
                    ((LocalChannel) this.A00).onError = new HV9(this.A01, 4);
                } else if (i != 52986) {
                    companion = WarpLog.Companion;
                    strA0V = AbstractC10760Rg.A0V("Unhandled message type: ", i);
                    companion.m481e("WARP.ACDCConnection", strA0V, new String[0]);
                    ((LocalChannel) this.A00).onError = new HV9(this.A01, 4);
                } else {
                    JUa jUa2 = (JUa) this.A01;
                    WarpLog.Companion companion2 = WarpLog.Companion;
                    companion2.m478d("WARP.ACDCConnection", "Received registration message");
                    if (typedBuffer.getSize() != 4) {
                        JUa.A00(jUa2, "Invalid Registraion Message");
                        String strA0V2 = AbstractC10760Rg.A0V("[Registration] Invalid registration response=", typedBuffer.getSize());
                        C08Q c08q = jUa2.A09;
                        if (c08q != null) {
                            c08q.invoke(strA0V2, null, AnonymousClass001.A0K(), "Invalid reg msg");
                        }
                    } else {
                        int iIntValue = new BigInteger(AbstractC36438HSt.A1b(typedBuffer)).intValue();
                        companion2.m478d("WARP.ACDCConnection", AbstractC10760Rg.A0V("Remote node id: ", iIntValue));
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        jUa2.A06 = numValueOf;
                        Function1 function1 = jUa2.A08;
                        if (function1 != null) {
                            function1.invoke(numValueOf);
                        }
                        JUa.A00(jUa2, AbstractC10760Rg.A0V("Link Ready ", iIntValue));
                    }
                    ((LocalChannel) this.A00).onError = new HV9(this.A01, 4);
                }
                return C0Es.A00;
            case 4:
                Transport transport = (Transport) this.A01;
                Transport.A05(transport, "ACDC registered");
                z = true;
                transport.A02 = true;
                ((InterfaceC09350Kg) this.A00).resumeWith(Boolean.valueOf(z));
                return C0Es.A00;
            case 5:
                EnumC39931IxE enumC39931IxE = (EnumC39931IxE) obj;
                z = false;
                C24750yX.A0G(enumC39931IxE, 0);
                Transport transport2 = (Transport) this.A01;
                Transport.A05(transport2, "ACDC registration error");
                Transport.A07(transport2, "Failed to register ACDC app", AbstractC10760Rg.A0Z("ACDCRegistrationError: ", enumC39931IxE.name()));
                ((InterfaceC09350Kg) this.A00).resumeWith(Boolean.valueOf(z));
                return C0Es.A00;
            case 6:
                Result resultA0q = AbstractC36437HSs.A0q(obj);
                Object obj2 = this.A01;
                Object obj3 = this.A00;
                resultA0q.A06(new HVe(4, obj3, obj2));
                resultA0q.A05(new HVe(5, obj3, obj2));
                return C0Es.A00;
            default:
                C24750yX.A0G(obj, 0);
                return new C36486HVd(22, obj, this.A00, this.A01);
        }
    }
}
