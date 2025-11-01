package p000X;

import java.time.Clock;
import java.time.Instant;
import kotlinx.datetime.Instant$Companion;

/* renamed from: X.7Vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156507Vk {
    public static C5HX A00() {
        Instant$Companion instant$Companion = C5HX.Companion;
        Instant instant = Clock.systemUTC().instant();
        C24750yX.A0C(instant);
        return new C5HX(instant);
    }
}
