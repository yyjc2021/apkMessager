package p000X;

import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

/* renamed from: X.47C */
/* loaded from: classes3.dex */
public abstract class C47C extends C4GG {
    public Integer A00 = C0RG.A01;
    public Object A01;

    public abstract Object A01();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Integer num = this.A00;
        Integer num2 = C0RG.A0N;
        if (num == num2) {
            Preconditions.checkState(false);
            throw C0RU.createAndThrow();
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 2) {
                this.A00 = num2;
                this.A01 = A01();
                if (this.A00 != C0RG.A0C) {
                    this.A00 = C0RG.A00;
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.A00 = C0RG.A01;
        Object obj = this.A01;
        this.A01 = null;
        return obj;
    }
}
