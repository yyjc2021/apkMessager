package p000X;

import com.facebook.rsys.logringbuffer.gen.LogRingBufferProxy;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.3kd */
/* loaded from: classes3.dex */
public final class C78413kd extends LogRingBufferProxy {
    public static final C78433kf A04 = new C78433kf();
    public final ConcurrentHashMap A01 = new ConcurrentHashMap();
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();
    public final SimpleDateFormat A02 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
    public volatile int A03 = 2097152;

    private final C78443kg A00(String str) {
        Object key;
        ConcurrentHashMap concurrentHashMap = this.A00;
        if (concurrentHashMap.size() >= 3) {
            Set setEntrySet = concurrentHashMap.entrySet();
            C24750yX.A0C(setEntrySet);
            Iterator it = setEntrySet.iterator();
            Object next = null;
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Object value = ((Map.Entry) next).getValue();
                    C24750yX.A0C(value);
                    long jA07 = AnonymousClass001.A07(value);
                    do {
                        Object next2 = it.next();
                        Object value2 = ((Map.Entry) next2).getValue();
                        C24750yX.A0C(value2);
                        long jA072 = AnonymousClass001.A07(value2);
                        if (jA07 > jA072) {
                            next = next2;
                            jA07 = jA072;
                        }
                    } while (it.hasNext());
                }
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null && (key = entry.getKey()) != null) {
                concurrentHashMap.remove(key);
                this.A01.remove(key);
            }
        }
        C78443kg c78443kg = new C78443kg(this.A03);
        this.A01.put(str, c78443kg);
        concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis()));
        return c78443kg;
    }

    private final C78443kg A01(String str) {
        if (str.equals("__PENDING__")) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.A01;
        if (!concurrentHashMap.containsKey("__PENDING__")) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap2 = this.A00;
        concurrentHashMap2.remove("__PENDING__");
        C78443kg c78443kg = (C78443kg) concurrentHashMap.remove("__PENDING__");
        if (c78443kg == null) {
            return null;
        }
        concurrentHashMap.put(str, c78443kg);
        concurrentHashMap2.put(str, Long.valueOf(System.currentTimeMillis()));
        return c78443kg;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:? A[PHI: r8
      PHI (r8v2 X.3kg) = (r8v1 X.3kg), (r8v4 X.3kg) binds: [B:27:0x0010, B:29:0x001e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // com.facebook.rsys.logringbuffer.gen.LogRingBufferProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] flush(String str) {
        AtomicReference atomicReference;
        C4QJ c4qj;
        byte[] bArr;
        if (str != null) {
            ConcurrentHashMap concurrentHashMap = this.A00;
            concurrentHashMap.remove(str);
            ConcurrentHashMap concurrentHashMap2 = this.A01;
            C78443kg c78443kg = (C78443kg) concurrentHashMap2.remove(str);
            if (c78443kg == null) {
                A01(str);
                concurrentHashMap.remove(str);
                c78443kg = (C78443kg) concurrentHashMap2.remove(str);
                if (c78443kg != null) {
                    do {
                        atomicReference = c78443kg.A01;
                        c4qj = (C4QJ) atomicReference.get();
                        int i = c4qj.A01;
                        if (i != 0) {
                            bArr = new byte[i];
                            int i2 = c4qj.A00;
                            int i3 = c4qj.A02;
                            if (i2 < i3) {
                                System.arraycopy(c78443kg.A02, i2, bArr, 0, i);
                            } else {
                                int i4 = c78443kg.A00 - i2;
                                byte[] bArr2 = c78443kg.A02;
                                System.arraycopy(bArr2, i2, bArr, 0, i4);
                                System.arraycopy(bArr2, 0, bArr, i4, i3);
                            }
                        }
                    } while (!C1GT.A00(atomicReference, c4qj, new C4QJ(0, 0, 0)));
                    return bArr;
                }
            }
        }
        return null;
    }

    @Override // com.facebook.rsys.logringbuffer.gen.LogRingBufferProxy
    public void log(int i, String str, String str2) {
        List<C78443kg> listA07;
        AtomicReference atomicReference;
        C4QJ c4qj;
        int i2;
        C4QJ c4qj2;
        int i3;
        C24750yX.A0G(str, 1);
        if (this.A03 > 0) {
            String str3 = this.A02.format(new Date());
            String str4 = i != 0 ? i != 1 ? i != 2 ? "" : "E" : "W" : "I";
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append(' ');
            sb.append(str4);
            sb.append(' ');
            sb.append(str);
            sb.append('\n');
            String string = sb.toString();
            Charset charset = StandardCharsets.UTF_8;
            C24750yX.A0D(charset);
            byte[] bytes = string.getBytes(charset);
            C24750yX.A0C(bytes);
            try {
                if (str2 != null) {
                    Object objA01 = this.A01.get(str2);
                    if (objA01 == null && (objA01 = A01(str2)) == null) {
                        objA01 = A00(str2);
                    }
                    listA07 = C24750yX.A07(objA01);
                } else {
                    ConcurrentHashMap concurrentHashMap = this.A01;
                    if (concurrentHashMap.isEmpty()) {
                        A00("__PENDING__");
                    }
                    Collection collectionValues = concurrentHashMap.values();
                    C24750yX.A0C(collectionValues);
                    listA07 = AbstractC12100Xa.A0m(collectionValues);
                }
            } catch (NoSuchElementException unused) {
                listA07 = C17700kr.A00;
            }
            for (C78443kg c78443kg : listA07) {
                int length = bytes.length;
                int i4 = c78443kg.A00;
                if (length > i4) {
                    System.arraycopy(bytes, length - i4, c78443kg.A02, 0, i4);
                    c78443kg.A01.set(new C4QJ(0, 0, i4));
                } else {
                    do {
                        atomicReference = c78443kg.A01;
                        c4qj = (C4QJ) atomicReference.get();
                        int i5 = c4qj.A02;
                        int i6 = c4qj.A01;
                        int i7 = i4 - i6;
                        if (length <= i7) {
                            int i8 = length + i5;
                            if (i8 <= i4) {
                                System.arraycopy(bytes, 0, c78443kg.A02, i5, length);
                                i3 = i8 % i4;
                            } else {
                                int i9 = i4 - i5;
                                byte[] bArr = c78443kg.A02;
                                System.arraycopy(bytes, 0, bArr, i5, i9);
                                i3 = length - i9;
                                System.arraycopy(bytes, i9, bArr, 0, i3);
                            }
                            c4qj2 = new C4QJ(i3, c4qj.A00, i6 + length);
                        } else {
                            int i10 = (c4qj.A00 + (length - i7)) % i4;
                            int i11 = length + i5;
                            if (i11 <= i4) {
                                System.arraycopy(bytes, 0, c78443kg.A02, i5, length);
                                i2 = i11 % i4;
                            } else {
                                int i12 = i4 - i5;
                                byte[] bArr2 = c78443kg.A02;
                                System.arraycopy(bytes, 0, bArr2, i5, i12);
                                i2 = length - i12;
                                System.arraycopy(bytes, i12, bArr2, 0, i2);
                            }
                            c4qj2 = new C4QJ(i2, i10, i4);
                        }
                    } while (!C1GT.A00(atomicReference, c4qj, c4qj2));
                }
            }
        }
    }
}
