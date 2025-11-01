package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rtc.plugins.calllifecycle.afterhours.AfterHoursCallLifecycle;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9tV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C207749tV {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ AfterHoursCallLifecycle A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    @NeverInline
    public C207749tV(ThreadKey threadKey, AfterHoursCallLifecycle afterHoursCallLifecycle, String str, String str2) {
        this.A01 = afterHoursCallLifecycle;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = threadKey;
    }
}
