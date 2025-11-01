package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.google.firebase.encoders.proto.Protobuf;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Trg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59524Trg implements InterfaceC60135U9z {
    public static final C58543TMy A05;
    public static final C58543TMy A06;
    public static final InterfaceC60205UDk A07;
    public static final Charset A08 = Charset.forName("UTF-8");
    public InterfaceC60205UDk A00;
    public C59527Trj A01;
    public OutputStream A02;
    public Map A03;
    public Map A04;

    static {
        TWH twhA03 = TWH.A03("key");
        EnumC56728STl enumC56728STl = EnumC56728STl.DEFAULT;
        A05 = C59535Trr.A00(twhA03, enumC56728STl, 1);
        A06 = C59535Trr.A00(TWH.A03("value"), enumC56728STl, 2);
        A07 = new InterfaceC60205UDk() { // from class: X.Tnr
            @Override // p000X.InterfaceC60119U8w
            public final void AQp(Object obj, Object obj2) {
                Map.Entry entry = (Map.Entry) obj;
                InterfaceC60135U9z interfaceC60135U9z = (InterfaceC60135U9z) obj2;
                interfaceC60135U9z.A5B(C59524Trg.A05, entry.getKey());
                interfaceC60135U9z.A5B(C59524Trg.A06, entry.getValue());
            }
        };
    }

    public static int A00(C58543TMy c58543TMy) {
        Protobuf protobuf = (Protobuf) C58543TMy.A01(c58543TMy, Protobuf.class);
        if (protobuf != null) {
            return ((C59535Trr) protobuf).A00;
        }
        throw new C59884TzG("Field has no @Protobuf config");
    }

    private void A01(int i) throws IOException {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.A02;
            if (j == 0) {
                outputStream.write(i & StringTreeSet.OFFSET_BASE_ENCODING);
                return;
            } else {
                outputStream.write((i & StringTreeSet.OFFSET_BASE_ENCODING) | 128);
                i >>>= 7;
            }
        }
    }

    private void A02(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.A02;
            int i = ((int) j) & StringTreeSet.OFFSET_BASE_ENCODING;
            if (j2 == 0) {
                outputStream.write(i);
                return;
            } else {
                outputStream.write(i | 128);
                j >>>= 7;
            }
        }
    }

    private void A03(C58543TMy c58543TMy, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        Protobuf protobuf = (Protobuf) C58543TMy.A01(c58543TMy, Protobuf.class);
        if (protobuf == null) {
            throw new C59884TzG("Field has no @Protobuf config");
        }
        int iOrdinal = protobuf.intEncoding().ordinal();
        if (iOrdinal == 0) {
            A01(((C59535Trr) protobuf).A00 << 3);
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    A01((((C59535Trr) protobuf).A00 << 3) | 1);
                    OutputStream outputStream = this.A02;
                    ByteBuffer byteBufferA0l = AbstractC56224RyX.A0l(8);
                    byteBufferA0l.putLong(j);
                    AbstractC56224RyX.A1G(outputStream, byteBufferA0l);
                    return;
                }
                return;
            }
            A01(((C59535Trr) protobuf).A00 << 3);
            j = (j >> 63) ^ (j << 1);
        }
        A02(j);
    }

    private void A04(C58543TMy c58543TMy, InterfaceC60205UDk interfaceC60205UDk, Object obj, boolean z) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        STZ stz = new STZ();
        try {
            OutputStream outputStream = this.A02;
            this.A02 = stz;
            try {
                interfaceC60205UDk.AQp(obj, this);
                this.A02 = outputStream;
                long j = stz.A00;
                stz.close();
                if (z && j == 0) {
                    return;
                }
                A01((A00(c58543TMy) << 3) | 2);
                A02(j);
                interfaceC60205UDk.AQp(obj, this);
            } catch (Throwable th) {
                this.A02 = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                stz.close();
                throw th2;
            } catch (Throwable th3) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                throw th2;
            }
        }
    }

    public static void A05(C58543TMy c58543TMy, C59524Trg c59524Trg, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        Protobuf protobuf = (Protobuf) C58543TMy.A01(c58543TMy, Protobuf.class);
        if (protobuf == null) {
            throw new C59884TzG("Field has no @Protobuf config");
        }
        int iOrdinal = protobuf.intEncoding().ordinal();
        if (iOrdinal == 0) {
            c59524Trg.A01(((C59535Trr) protobuf).A00 << 3);
            c59524Trg.A01(i);
            return;
        }
        if (iOrdinal == 1) {
            c59524Trg.A01(((C59535Trr) protobuf).A00 << 3);
            c59524Trg.A01((i << 1) ^ (i >> 31));
        } else if (iOrdinal == 2) {
            c59524Trg.A01((((C59535Trr) protobuf).A00 << 3) | 5);
            OutputStream outputStream = c59524Trg.A02;
            ByteBuffer byteBufferA0l = AbstractC56224RyX.A0l(4);
            byteBufferA0l.putInt(i);
            AbstractC56224RyX.A1G(outputStream, byteBufferA0l);
        }
    }

    public void A06(C58543TMy c58543TMy, Object obj, boolean z) {
        int iOrdinal;
        byte[] bytes;
        OutputStream outputStream;
        ByteBuffer byteBufferA0l;
        if (obj != null) {
            if (!(obj instanceof CharSequence)) {
                if (obj instanceof Collection) {
                    Iterator it = ((Collection) obj).iterator();
                    while (it.hasNext()) {
                        A06(c58543TMy, it.next(), false);
                    }
                    return;
                }
                if (obj instanceof Map) {
                    Iterator itA12 = AnonymousClass001.A12((Map) obj);
                    while (itA12.hasNext()) {
                        A04(c58543TMy, A07, itA12.next(), false);
                    }
                    return;
                }
                if (obj instanceof Double) {
                    double dA01 = AbstractC50863Ofy.A01(obj);
                    if (z && dA01 == 0.0d) {
                        return;
                    }
                    A01((A00(c58543TMy) << 3) | 1);
                    outputStream = this.A02;
                    byteBufferA0l = AbstractC56224RyX.A0l(8);
                    byteBufferA0l.putDouble(dA01);
                } else if (obj instanceof Float) {
                    float fA00 = C18N.A00(obj);
                    if (z && fA00 == 0.0f) {
                        return;
                    }
                    A01((A00(c58543TMy) << 3) | 5);
                    outputStream = this.A02;
                    byteBufferA0l = AbstractC56224RyX.A0l(4);
                    byteBufferA0l.putFloat(fA00);
                } else {
                    if (obj instanceof Number) {
                        A03(c58543TMy, AnonymousClass001.A07(obj), z);
                        return;
                    }
                    if (obj instanceof Boolean) {
                        A05(c58543TMy, this, AnonymousClass001.A1U(obj) ? 1 : 0, z);
                        return;
                    }
                    if (!(obj instanceof byte[])) {
                        Map map = this.A03;
                        Class<?> cls = obj.getClass();
                        InterfaceC60205UDk interfaceC60205UDk = (InterfaceC60205UDk) map.get(cls);
                        if (interfaceC60205UDk == null) {
                            InterfaceC60119U8w interfaceC60119U8w = (InterfaceC60119U8w) this.A04.get(cls);
                            if (interfaceC60119U8w != null) {
                                C59527Trj c59527Trj = this.A01;
                                c59527Trj.A02 = false;
                                c59527Trj.A00 = c58543TMy;
                                c59527Trj.A03 = z;
                                interfaceC60119U8w.AQp(obj, c59527Trj);
                                return;
                            }
                            if (obj instanceof U78) {
                                iOrdinal = ((SYX) ((U78) obj)).number_;
                            } else if (obj instanceof Enum) {
                                iOrdinal = ((Enum) obj).ordinal();
                            } else {
                                interfaceC60205UDk = this.A00;
                            }
                            A05(c58543TMy, this, iOrdinal, true);
                            return;
                        }
                        A04(c58543TMy, interfaceC60205UDk, obj, z);
                        return;
                    }
                    bytes = (byte[]) obj;
                    if (z && bytes.length == 0) {
                        return;
                    } else {
                        A01((A00(c58543TMy) << 3) | 2);
                    }
                }
                AbstractC56224RyX.A1G(outputStream, byteBufferA0l);
                return;
            }
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            A01((A00(c58543TMy) << 3) | 2);
            bytes = charSequence.toString().getBytes(A08);
            A01(bytes.length);
            this.A02.write(bytes);
        }
    }

    @Override // p000X.InterfaceC60135U9z
    public /* bridge */ /* synthetic */ void A5A(C58543TMy c58543TMy, long j) throws IOException {
        A03(c58543TMy, j, true);
    }

    @Override // p000X.InterfaceC60135U9z
    public void A5B(C58543TMy c58543TMy, Object obj) {
        A06(c58543TMy, obj, true);
    }
}
