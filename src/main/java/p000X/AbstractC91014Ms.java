package p000X;

import java.io.File;
import java.io.FileFilter;
import java.util.Comparator;

/* renamed from: X.4Ms */
/* loaded from: classes3.dex */
public abstract class AbstractC91014Ms extends AbstractC91004Mr {
    public FileFilter A00;
    public Comparator A01;
    public final boolean A02;

    public AbstractC91014Ms(File file, boolean z) {
        super(file);
        this.A02 = z;
        this.A01 = z ? C40J.A04 : C40J.A05;
    }
}
