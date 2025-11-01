package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.0Br */
/* loaded from: classes.dex */
public final class C07640Br implements C0LT {
    public final C0RY A00;
    public final /* synthetic */ C08B A01;

    public C07640Br(C0RY c0ry, C08B c08b) {
        this.A01 = c08b;
        this.A00 = c0ry;
    }

    @Override // p000X.C0LT
    public void cancel() {
        C08B c08b = this.A01;
        C06E c06e = c08b.A05;
        C0RY c0ry = this.A00;
        c06e.remove(c0ry);
        if (C24750yX.areEqual(c08b.A00, c0ry)) {
            c0ry.A00();
            c08b.A00 = null;
        }
        c0ry.A02.remove(this);
        Function0 function0 = c0ry.A00;
        if (function0 != null) {
            function0.invoke();
        }
        c0ry.A00 = null;
    }
}
