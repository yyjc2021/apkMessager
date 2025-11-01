package p000X;

import java.util.ListIterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.08C */
/* loaded from: classes.dex */
public final class C08C extends C0RQ implements Function1 {
    public final /* synthetic */ C08B this$0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object objPrevious;
        C24750yX.A0G(obj, 0);
        C08B c08b = this.this$0;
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
        C0RY c0ry = (C0RY) objPrevious;
        if (c08b.A00 != null) {
            C08B.A00(c08b);
        }
        c08b.A00 = c0ry;
        if (c0ry != null) {
            c0ry.A01();
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08C(C08B c08b) {
        super(1);
        this.this$0 = c08b;
    }
}
