package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.3cY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C75143cY extends C0RQ implements Function1 {
    public static final C75143cY A00 = new C75143cY();

    public C75143cY() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        StackTraceElement stackTraceElement = (StackTraceElement) obj;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(stackTraceElement.getClassName());
        sbA0k.append('.');
        sbA0k.append(stackTraceElement.getMethodName());
        sbA0k.append(':');
        sbA0k.append(stackTraceElement.getFileName());
        sbA0k.append(':');
        sbA0k.append(stackTraceElement.getLineNumber());
        return sbA0k.toString();
    }
}
