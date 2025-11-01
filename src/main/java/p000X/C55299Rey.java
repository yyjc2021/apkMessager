package p000X;

import java.io.BufferedReader;
import java.io.FileReader;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Rey, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55299Rey extends C0RQ implements Function0 {
    public static final C55299Rey A00 = new C55299Rey();

    public C55299Rey() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new BufferedReader(new FileReader("/proc/self/cmdline"), 128);
    }
}
