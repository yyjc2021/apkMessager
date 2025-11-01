package p000X;

import com.google.repack.protobuf.CodedOutputStream;
import com.google.repack.protobuf.MessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Om7 */
/* loaded from: classes10.dex */
public abstract class AbstractC51181Om7 extends AbstractC51180Om6 {
    public static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    public static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    public static final int UNINITIALIZED_HASH_CODE = 0;
    public static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    public static Map defaultInstanceMap = AbstractC50863Ofy.A15();
    public int memoizedSerializedSize = -1;
    public C51199OmU unknownFields = C51199OmU.A05;

    public static AbstractC51181Om7 A02(AbstractC51189OmH instance, C51185OmD input, AbstractC51181Om7 extensionRegistry) throws Throwable {
        Pd4 e;
        AbstractC51181Om7 abstractC51181Om7 = (AbstractC51181Om7) extensionRegistry.dynamicMethod(PdU.NEW_MUTABLE_INSTANCE, null, null);
        try {
            InterfaceC55989Rtq interfaceC55989RtqA00 = C51182Om8.A02.A00(abstractC51181Om7.getClass());
            C51187OmF c51187OmF = instance.A01;
            if (c51187OmF == null) {
                c51187OmF = new C51187OmF(instance);
            }
            interfaceC55989RtqA00.Bk4(c51187OmF, input, abstractC51181Om7);
            interfaceC55989RtqA00.Bi4(abstractC51181Om7);
            return abstractC51181Om7;
        } catch (Pd4 e2) {
            e = e2;
            if (e.wasThrownFromInputStream) {
                Pd4 pd4 = new Pd4(e.getMessage(), e);
                pd4.unfinishedMessage = null;
                e = pd4;
            }
            e.unfinishedMessage = abstractC51181Om7;
            throw e;
        } catch (C55184Rc4 e3) {
            Pd4 pd42 = new Pd4(e3.getMessage());
            pd42.unfinishedMessage = null;
            pd42.unfinishedMessage = abstractC51181Om7;
            throw pd42;
        } catch (IOException e4) {
            if (e4.getCause() instanceof Pd4) {
                throw e4.getCause();
            }
            e = new Pd4(e4.getMessage(), e4);
            e.unfinishedMessage = null;
            e.unfinishedMessage = abstractC51181Om7;
            throw e;
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof Pd4) {
                throw e5.getCause();
            }
            throw e5;
        }
    }

    public static AbstractC51181Om7 A03(AbstractC51181Om7 defaultInstance, InputStream input) throws Throwable {
        PTQ ptq = new PTQ();
        ptq.A01 = Integer.MAX_VALUE;
        Charset charset = AbstractC53355QDl.A04;
        ptq.A05 = input;
        ptq.A06 = new byte[4096];
        ptq.A00 = 0;
        ptq.A03 = 0;
        ptq.A04 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC51181Om7 abstractC51181Om7A02 = A02(ptq, C51185OmD.A00(), defaultInstance);
        A07(abstractC51181Om7A02);
        return abstractC51181Om7A02;
    }

    public static AbstractC51181Om7 A04(AbstractC51181Om7 defaultInstance, ByteBuffer data) throws Throwable {
        AbstractC51189OmH abstractC51189OmHA06;
        C51185OmD c51185OmDA00 = C51185OmD.A02;
        if (c51185OmDA00 == null) {
            c51185OmDA00 = C51185OmD.A00();
        }
        if (data.hasArray()) {
            abstractC51189OmHA06 = AbstractC51189OmH.A06(data.array(), data.arrayOffset() + data.position(), data.remaining());
        } else if (data.isDirect() && C51188OmG.A05) {
            abstractC51189OmHA06 = new PTP(data);
        } else {
            int iRemaining = data.remaining();
            byte[] bArr = new byte[iRemaining];
            data.duplicate().get(bArr);
            abstractC51189OmHA06 = AbstractC51189OmH.A06(bArr, 0, iRemaining);
        }
        AbstractC51181Om7 abstractC51181Om7A02 = A02(abstractC51189OmHA06, c51185OmDA00, defaultInstance);
        A07(abstractC51181Om7A02);
        A07(abstractC51181Om7A02);
        return abstractC51181Om7A02;
    }

    public static C51267Ooz A05(MessageLite defaultInstance, String info, Object[] objects) {
        return AbstractC51180Om6.A01(defaultInstance, info, objects);
    }

    public static Object A06(Object method, Method object, Object... params) throws Throwable {
        try {
            return object.invoke(method, params);
        } catch (IllegalAccessException e) {
            throw C18N.A0r("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if ((cause instanceof RuntimeException) || (cause instanceof Error)) {
                throw cause;
            }
            throw C18N.A0r("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static void A07(AbstractC51181Om7 message) throws Pd4 {
        if (message.isInitialized()) {
            return;
        }
        Pd4 pd4A01 = Pd4.A01(new C55184Rc4().getMessage());
        pd4A01.unfinishedMessage = message;
        throw pd4A01;
    }

    public static void A08(AbstractC51181Om7 clazz, Class defaultInstance) {
        clazz.memoizedSerializedSize &= Integer.MAX_VALUE;
        defaultInstanceMap.put(defaultInstance, clazz);
    }

    public final AbstractC51198OmT A0A() {
        return (AbstractC51198OmT) dynamicMethod(PdU.NEW_BUILDER, null, null);
    }

    public void A0B() {
        C51182Om8.A02.A00(getClass()).Bi4(this);
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public boolean A0C() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public abstract Object dynamicMethod(PdU method, Object arg0, Object arg1);

    public boolean equals(Object other) {
        Class<?> cls;
        if (this == other) {
            return true;
        }
        if (other == null || (cls = getClass()) != other.getClass()) {
            return false;
        }
        return C51182Om8.A02.A00(cls).AS4(this, other);
    }

    @Override // com.google.repack.protobuf.MessageLite
    public int getSerializedSize() {
        return A09(null);
    }

    public int hashCode() {
        if (A0C()) {
            return AbstractC50864Ofz.A0l(this).BS4(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iBS4 = C51182Om8.A02.A00(getClass()).BS4(this);
        this.memoizedHashCode = iBS4;
        return iBS4;
    }

    @Override // p000X.InterfaceC55762Ro6
    public final boolean isInitialized() {
        byte bByteValue = ((Number) dynamicMethod(PdU.GET_MEMOIZED_IS_INITIALIZED, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zBYN = AbstractC50864Ofz.A0l(this).BYN(this);
        dynamicMethod(PdU.SET_MEMOIZED_IS_INITIALIZED, zBYN ? this : null, null);
        return zBYN;
    }

    @Override // com.google.repack.protobuf.MessageLite
    public /* bridge */ /* synthetic */ AbstractC51238Oo2 newBuilderForType() {
        return (AbstractC51238Oo2) dynamicMethod(PdU.NEW_BUILDER, null, null);
    }

    public String toString() {
        String string = super.toString();
        char[] cArr = AbstractC53828Qgr.A00;
        StringBuilder sbA0q = AbstractC50866Og1.A0q(string);
        AbstractC53828Qgr.A00(this, sbA0q, 0);
        return sbA0q.toString();
    }

    @Override // com.google.repack.protobuf.MessageLite
    public void writeTo(CodedOutputStream output) {
        InterfaceC55989Rtq interfaceC55989RtqA00 = C51182Om8.A02.A00(getClass());
        C51205Omf c51205Omf = output.A00;
        if (c51205Omf == null) {
            c51205Omf = new C51205Omf(output);
        }
        interfaceC55989RtqA00.DMd(c51205Omf, this);
    }
}
