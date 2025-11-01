package com.facebook.location.platform.api;

import android.os.Parcelable;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass001;
import p000X.LB8;

/* loaded from: classes10.dex */
public class Coordinate extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(Coordinate.class);

    @SafeParcelable.Field(5)
    public final float confidence;

    @SafeParcelable.Field(1)
    public final long timeStamp;

    @SafeParcelable.Field(2)
    public final long utcTimeStamp;

    /* renamed from: x */
    @SafeParcelable.Field(3)
    public final double f3528x;

    /* renamed from: y */
    @SafeParcelable.Field(4)
    public final double f3529y;

    public Coordinate(double d, double d2) {
        this(-1L, d, d2);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Coordinate{timeStamp=");
        sbA0k.append(this.timeStamp);
        sbA0k.append(", utcTimeStamp=");
        sbA0k.append(this.utcTimeStamp);
        sbA0k.append(", x=");
        sbA0k.append(this.f3528x);
        sbA0k.append(", y=");
        sbA0k.append(this.f3529y);
        sbA0k.append(AbstractC44809L6o.A00(77));
        sbA0k.append(this.confidence);
        return AnonymousClass001.A0f(sbA0k);
    }

    public Coordinate(long j, double d, double d2) {
        this(j, -1L, d, d2, 1.0f);
    }

    public Coordinate(long j, long j2, double d, double d2, float f) {
        this.timeStamp = j;
        this.utcTimeStamp = j2;
        this.f3528x = d;
        this.f3529y = d2;
        this.confidence = f;
    }

    public Coordinate() {
        this.timeStamp = 0L;
        this.utcTimeStamp = 0L;
        this.f3528x = 0.0d;
        this.f3529y = 0.0d;
        this.confidence = 0.0f;
    }
}
