package p000X;

import java.io.File;
import java.util.ArrayDeque;
import redex.C$StoreFenceHelper;

/* renamed from: X.16P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C16P extends AbstractC18420mD {
    public final ArrayDeque A00;
    public final /* synthetic */ C16N A01;

    public C16P(C16N c16n) {
        Object c16r;
        this.A01 = c16n;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.A00 = arrayDeque;
        final File file = c16n.A01;
        if (file.isDirectory()) {
            int iIntValue = this.A01.A02.intValue();
            if (iIntValue == 0) {
                c16r = new C16R(file, this);
            } else {
                if (iIntValue != 1) {
                    throw new C0zg();
                }
                c16r = new C16W(file, this);
            }
        } else {
            if (!file.isFile()) {
                super.A00 = 2;
                return;
            }
            c16r = new AbstractC266616b(file, this) { // from class: X.16T
                public boolean A00;
                public final /* synthetic */ C16P A01;

                {
                    this.A01 = this;
                    super.A00 = file;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }

                @Override // p000X.AbstractC266616b
                public File A00() {
                    if (this.A00) {
                        return null;
                    }
                    this.A00 = true;
                    return super.A00;
                }
            };
        }
        arrayDeque.push(c16r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        r5.A01 = r3;
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r5.A00 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        return;
     */
    @Override // p000X.AbstractC18420mD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        C16Y c16r;
        while (true) {
            ArrayDeque arrayDeque = this.A00;
            AbstractC266616b abstractC266616b = (AbstractC266616b) arrayDeque.peek();
            if (abstractC266616b != null) {
                File fileA00 = abstractC266616b.A00();
                if (fileA00 != null) {
                    if (!fileA00.equals(abstractC266616b.A00) && fileA00.isDirectory()) {
                        int size = arrayDeque.size();
                        C16N c16n = this.A01;
                        if (size >= c16n.A00) {
                            break;
                        }
                        int iIntValue = c16n.A02.intValue();
                        if (iIntValue == 0) {
                            c16r = new C16R(fileA00, this);
                        } else {
                            if (iIntValue != 1) {
                                throw new C0zg();
                            }
                            c16r = new C16W(fileA00, this);
                        }
                        arrayDeque.push(c16r);
                    } else {
                        break;
                    }
                } else {
                    arrayDeque.pop();
                }
            } else {
                int i = 2;
                break;
            }
        }
    }
}
