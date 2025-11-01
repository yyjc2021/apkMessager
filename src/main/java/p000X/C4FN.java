package p000X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.4FN, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4FN implements C4LQ {
    public static final Set A02 = new HashSet(Arrays.asList("encoded_size", "encoded_width", "encoded_height", "uri_source", "image_format", "bitmap_config", "is_rounded", "non_fatal_decode_error", "smart_original_url", "smart_fetch_strategy", "image_color_space", "smart_variation", "smart_query", "smart_aiq"));
    public C4LF A00;
    public final Map A01 = new HashMap();

    @Override // p000X.InterfaceC875545r
    public Object AnW(Object obj, String str) {
        Object obj2 = this.A01.get(str);
        return obj2 == null ? obj : obj2;
    }

    @Override // p000X.InterfaceC875545r
    public Object AnX() {
        return AnW(null, "cached_value_found");
    }

    @Override // p000X.InterfaceC875545r
    public Map Anh() {
        return this.A01;
    }

    @Override // p000X.C4LQ
    public C4LF AsR() {
        C4LF c4lf = this.A00;
        if (c4lf != null) {
            return c4lf;
        }
        C5M3 c5m3 = new C5M3(B8L(), this.A01, getWidth(), getHeight(), getSizeInBytes());
        this.A00 = c5m3;
        return c5m3;
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public InterfaceC75343ct B8L() {
        return C54572by.A03;
    }

    @Override // p000X.C4LQ
    public boolean BbS() {
        return false;
    }

    @Override // p000X.InterfaceC875545r
    public void Ck4(String str, Object obj) {
        if (A02.contains(str)) {
            this.A01.put(str, obj);
        }
    }

    @Override // p000X.InterfaceC875545r
    public void Ck5(Map map) {
        if (map != null) {
            for (Object obj : A02) {
                Object obj2 = map.get(obj);
                if (obj2 != null) {
                    this.A01.put(obj, obj2);
                }
            }
        }
    }
}
