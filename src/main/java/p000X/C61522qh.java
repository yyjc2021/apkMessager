package p000X;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.base.Optional;

/* renamed from: X.2qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61522qh {
    public long A00 = 0;
    public final C60292oP A01;

    public C61522qh(Optional optional) {
        this.A01 = optional.isPresent() ? (C60292oP) optional.get() : null;
    }

    @JsonProperty("count")
    public long getCount() {
        return this.A00;
    }
}
