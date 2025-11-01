package p000X;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5cX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115795cX extends C0RQ implements Function0 {
    public static final C115795cX A00 = new C115795cX();

    public C115795cX() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}
