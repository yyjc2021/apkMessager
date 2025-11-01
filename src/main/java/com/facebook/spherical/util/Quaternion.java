package com.facebook.spherical.util;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.AnonymousClass001;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes10.dex */
public final class Quaternion {

    /* renamed from: w */
    @JsonProperty("w")
    public float f3825w = 1.0f;

    /* renamed from: z */
    @JsonProperty("z")
    public float f3828z = 0.0f;

    /* renamed from: y */
    @JsonProperty("y")
    public float f3827y = 0.0f;

    /* renamed from: x */
    @JsonProperty("x")
    public float f3826x = 0.0f;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Quaternion{w=");
        sbA0k.append(this.f3825w);
        sbA0k.append(", x=");
        sbA0k.append(this.f3826x);
        sbA0k.append(", y=");
        sbA0k.append(this.f3827y);
        sbA0k.append(", z=");
        sbA0k.append(this.f3828z);
        return AnonymousClass001.A0f(sbA0k);
    }
}
