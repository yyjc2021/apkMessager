package p000X;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08000Df implements Iterator, C0SI {
    public int A00 = -2;
    public Object A01;
    public final /* synthetic */ C07980Dd A02;

    public C08000Df(C07980Dd c07980Dd) {
        this.A02 = c07980Dd;
    }

    private final void A00() {
        Object objInvoke;
        int i = this.A00;
        C07980Dd c07980Dd = this.A02;
        if (i == -2) {
            objInvoke = c07980Dd.A00.invoke();
        } else {
            Function1 function1 = c07980Dd.A01;
            Object obj = this.A01;
            if (obj == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            objInvoke = function1.invoke(obj);
        }
        this.A01 = objInvoke;
        this.A00 = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.A00 < 0) {
            A00();
        }
        return this.A00 == 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.A00 < 0) {
            A00();
        }
        if (this.A00 == 0) {
            throw AnonymousClass001.A14();
        }
        Object obj = this.A01;
        if (obj == null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            throw C0RU.createAndThrow();
        }
        this.A00 = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
