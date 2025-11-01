package p000X;

import java.io.File;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1jY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37461jY extends C0RQ implements Function1 {
    public static final C37461jY A00 = new C37461jY();

    public C37461jY() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        File file = (File) obj;
        C24750yX.A0G(file, 0);
        return Boolean.valueOf(file.isFile());
    }
}
