package p000X;

import java.io.File;
import java.util.Iterator;

/* renamed from: X.16N */
/* loaded from: classes.dex */
public final class C16N implements C0MR {
    public int A00;
    public File A01;
    public Integer A02;

    @Override // p000X.C0MR
    public Iterator iterator() {
        return new C16P(this);
    }
}
