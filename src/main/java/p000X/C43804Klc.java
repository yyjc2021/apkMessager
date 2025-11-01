package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Klc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43804Klc extends C0RQ implements Function1 {
    public static final C43804Klc A00 = new C43804Klc();

    public C43804Klc() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((TreeJNI) obj).getTypeName();
    }
}
