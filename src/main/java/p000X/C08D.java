package p000X;

import java.util.ListIterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.08D */
/* loaded from: classes.dex */
public final class C08D extends C0RQ implements Function1 {
    public final /* synthetic */ C08B this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08D(C08B c08b) {
        super(1);
        this.this$0 = c08b;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x002b A[PHI: r1
      0x002b: PHI (r1v1 X.0RY) = (r1v0 X.0RY), (r1v5 X.0RY) binds: [B:21:0x000a, B:28:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object objPrevious;
        C0RH c0rh = (C0RH) obj;
        C24750yX.A0G(c0rh, 0);
        C08B c08b = this.this$0;
        C0RY c0ry = c08b.A00;
        if (c0ry == null) {
            C06E c06e = c08b.A05;
            ListIterator<E> listIterator = c06e.listIterator(c06e.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                if (((C0RY) objPrevious).A01) {
                    break;
                }
            }
            c0ry = (C0RY) objPrevious;
            if (c0ry != null) {
                c0ry.A03(c0rh);
            }
        }
        return C0Es.A00;
    }
}
