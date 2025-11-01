package p000X;

import com.facebook.p116ui.browser.clickidconfig.ClickIDHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.4xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C105674xp {
    public static final long A04 = TimeUnit.MILLISECONDS.convert(1, TimeUnit.HOURS);
    public final C105664xo A00;
    public final AtomicInteger A01;
    public final AtomicReference A02;
    public final /* synthetic */ ClickIDHelper A03;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C105674xp(ClickIDHelper clickIDHelper) {
        this();
        this.A03 = clickIDHelper;
    }

    public C105674xp() {
        this.A00 = new C105664xo(A04);
        this.A02 = new AtomicReference();
        this.A01 = new AtomicInteger(0);
    }
}
