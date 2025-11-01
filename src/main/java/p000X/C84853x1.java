package p000X;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.3x1 */
/* loaded from: classes3.dex */
public final class C84853x1 implements InterfaceC89814Gv {
    public ImmutableMap A00;

    private ImmutableMap A00() {
        ImmutableMap immutableMap = this.A00;
        if (immutableMap != null) {
            return immutableMap;
        }
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        builder.put("profile_image_small_size", Integer.valueOf((AbstractC84813wv.A00() * 40) / 160));
        builder.put("profile_image_big_size", Integer.valueOf((AbstractC84813wv.A00() * 94) / 160));
        builder.put("scale", AbstractC84813wv.A01());
        ImmutableMap immutableMapBuild = builder.build();
        this.A00 = immutableMapBuild;
        return immutableMapBuild;
    }

    @Override // p000X.InterfaceC89814Gv
    public ImmutableSet B4L() {
        return A00().keySet();
    }

    @Override // p000X.InterfaceC89814Gv
    public Object B4M(String str) {
        return A00().get(str);
    }
}
