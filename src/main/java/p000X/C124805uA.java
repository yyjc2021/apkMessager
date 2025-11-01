package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.5uA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124805uA implements InterfaceC162767jK {
    public C124855uF A00;
    public C124855uF A01;
    public C124855uF A02;
    public C124855uF A03;

    @Override // p000X.InterfaceC162767jK
    public ImmutableMap ACb() {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        C124855uF c124855uF = this.A01;
        if (c124855uF != null) {
            builder.put("impressionCount", String.valueOf(c124855uF.A00));
            builder.put("impressionLimit", String.valueOf(c124855uF.A01));
        }
        C124855uF c124855uF2 = this.A02;
        if (c124855uF2 != null) {
            builder.put("primaryActionCount", String.valueOf(c124855uF2.A00));
            builder.put("primaryActionLimit", String.valueOf(c124855uF2.A01));
        }
        C124855uF c124855uF3 = this.A03;
        if (c124855uF3 != null) {
            builder.put("secondaryActionCount", String.valueOf(c124855uF3.A00));
            builder.put("secondaryActionLimit", String.valueOf(c124855uF3.A01));
        }
        C124855uF c124855uF4 = this.A00;
        if (c124855uF4 != null) {
            builder.put("dismissActionCount", String.valueOf(c124855uF4.A00));
            builder.put("dismissActionLimit", String.valueOf(c124855uF4.A01));
        }
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }
}
