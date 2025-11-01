package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.google.android.gms.internal.mlkit_vision_common.zzah;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Tre, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59522Tre implements InterfaceC60135U9z {
    public static final C58543TMy A05;
    public static final C58543TMy A06;
    public static final InterfaceC60205UDk A07;
    public static final Charset A08 = Charset.forName("UTF-8");
    public C59525Trh A00;
    public InterfaceC60205UDk A01;
    public OutputStream A02;
    public Map A03;
    public Map A04;

    static {
        TWH twhA03 = TWH.A03("key");
        EnumC56721STe enumC56721STe = EnumC56721STe.DEFAULT;
        A05 = TWH.A04(enumC56721STe, twhA03);
        A06 = TWH.A06(enumC56721STe, "value");
        A07 = C59409Tnt.A00;
    }

    public static int A00(C58543TMy c58543TMy) {
        zzah zzahVar = (zzah) C58543TMy.A01(c58543TMy, zzah.class);
        if (zzahVar != null) {
            return ((C59380TnK) zzahVar).A00;
        }
        throw new C59884TzG("Field has no @Protobuf config");
    }

    private final void A01(int i) throws IOException {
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

    private final void A02(long j) throws IOException {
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

    private final void A03(C58543TMy c58543TMy, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        zzah zzahVar = (zzah) C58543TMy.A01(c58543TMy, zzah.class);
        if (zzahVar == null) {
            throw new C59884TzG("Field has no @Protobuf config");
        }
        int iOrdinal = zzahVar.zzb().ordinal();
        if (iOrdinal == 0) {
            A01(((C59380TnK) zzahVar).A00 << 3);
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    A01((((C59380TnK) zzahVar).A00 << 3) | 1);
                    OutputStream outputStream = this.A02;
                    ByteBuffer byteBufferA0l = AbstractC56224RyX.A0l(8);
                    byteBufferA0l.putLong(j);
                    AbstractC56224RyX.A1G(outputStream, byteBufferA0l);
                    return;
                }
                return;
            }
            A01(((C59380TnK) zzahVar).A00 << 3);
            j = (j >> 63) ^ (j + j);
        }
        A02(j);
    }

    private final void A04(C58543TMy c58543TMy, InterfaceC60205UDk interfaceC60205UDk, Object obj, boolean z) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        STX stx = new STX();
        try {
            OutputStream outputStream = this.A02;
            this.A02 = stx;
            try {
                interfaceC60205UDk.AQp(obj, this);
                this.A02 = outputStream;
                long j = stx.A00;
                stx.close();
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
                stx.close();
                throw th2;
            } finally {
            }
        }
    }

    public final void A05(C58543TMy c58543TMy, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        zzah zzahVar = (zzah) C58543TMy.A01(c58543TMy, zzah.class);
        if (zzahVar == null) {
            throw new C59884TzG("Field has no @Protobuf config");
        }
        int iOrdinal = zzahVar.zzb().ordinal();
        if (iOrdinal == 0) {
            A01(((C59380TnK) zzahVar).A00 << 3);
            A01(i);
            return;
        }
        if (iOrdinal == 1) {
            A01(((C59380TnK) zzahVar).A00 << 3);
            A01((i + i) ^ (i >> 31));
        } else if (iOrdinal == 2) {
            A01((((C59380TnK) zzahVar).A00 << 3) | 5);
            OutputStream outputStream = this.A02;
            ByteBuffer byteBufferA0l = AbstractC56224RyX.A0l(4);
            byteBufferA0l.putInt(i);
            AbstractC56224RyX.A1G(outputStream, byteBufferA0l);
        }
    }

    public final void A06(C58543TMy c58543TMy, Object obj, boolean z) {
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
                        A05(c58543TMy, AnonymousClass001.A1U(obj) ? 1 : 0, z);
                        return;
                    }
                    if (!(obj instanceof byte[])) {
                        Map map = this.A03;
                        Class<?> cls = obj.getClass();
                        InterfaceC60205UDk interfaceC60205UDk = (InterfaceC60205UDk) map.get(cls);
                        if (interfaceC60205UDk == null) {
                            InterfaceC60119U8w interfaceC60119U8w = (InterfaceC60119U8w) this.A04.get(cls);
                            if (interfaceC60119U8w != null) {
                                C59525Trh c59525Trh = this.A00;
                                c59525Trh.A02 = false;
                                c59525Trh.A01 = c58543TMy;
                                c59525Trh.A03 = z;
                                interfaceC60119U8w.AQp(obj, c59525Trh);
                                return;
                            }
                            if (obj instanceof U8s) {
                                iOrdinal = ((U8s) obj).DNR();
                            } else if (obj instanceof Enum) {
                                iOrdinal = ((Enum) obj).ordinal();
                            } else {
                                interfaceC60205UDk = this.A01;
                            }
                            A05(c58543TMy, iOrdinal, true);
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
    public final /* synthetic */ void A5A(C58543TMy c58543TMy, long j) throws IOException {
        A03(c58543TMy, j, true);
    }

    @Override // p000X.InterfaceC60135U9z
    public final void A5B(C58543TMy c58543TMy, Object obj) {
        A06(c58543TMy, obj, true);
    }
}
