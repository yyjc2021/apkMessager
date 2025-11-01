package p000X;

import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.Oic, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51018Oic implements InterfaceC55562RkV {
    public static final C51018Oic A02 = new C51018Oic(Collections.emptyMap());
    public int A00;
    public final Map A01;

    public C51018Oic(Map map) {
        this.A01 = Collections.unmodifiableMap(map);
    }

    public static boolean A00(Map map, Map map2) {
        if (map.size() == map2.size()) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (!Arrays.equals((byte[]) entryA13.getValue(), (byte[]) map2.get(entryA13.getKey()))) {
                }
            }
            return true;
        }
        return false;
    }

    public C51018Oic A01(C53857QhR c53857QhR) {
        Map map = this.A01;
        HashMap mapA12 = AbstractC50863Ofy.A12(map);
        List listA1G = AbstractC50864Ofz.A1G(c53857QhR.A00);
        for (int i = 0; i < listA1G.size(); i++) {
            mapA12.remove(listA1G.get(i));
        }
        HashMap mapA122 = AbstractC50863Ofy.A12(c53857QhR.A01);
        Iterator itA10 = AnonymousClass001.A10(mapA122);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Object value = entryA13.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entryA13.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        Iterator itA12 = AnonymousClass001.A12(Collections.unmodifiableMap(mapA122));
        while (itA12.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA12);
            Object key = entryA132.getKey();
            Object value2 = entryA132.getValue();
            if (value2 instanceof Long) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                byteBufferAllocate.putLong(AnonymousClass001.A07(value2));
                value2 = byteBufferAllocate.array();
            } else if (value2 instanceof String) {
                value2 = ((String) value2).getBytes(Charsets.UTF_8);
            } else if (!(value2 instanceof byte[])) {
                throw AbstractC50863Ofy.A0f();
            }
            mapA12.put(key, value2);
        }
        return A00(map, mapA12) ? this : new C51018Oic(mapA12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return A00(this.A01, ((C51018Oic) obj).A01);
    }

    public int hashCode() {
        int i = this.A00;
        if (i != 0) {
            return i;
        }
        Iterator it = this.A01.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            iHashCode += Arrays.hashCode((byte[]) entryA13.getValue()) ^ AnonymousClass001.A0j(entryA13).hashCode();
        }
        this.A00 = iHashCode;
        return iHashCode;
    }

    public C51018Oic() {
        this(Collections.emptyMap());
    }
}
