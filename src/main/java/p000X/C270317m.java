package p000X;

import java.io.File;
import java.lang.reflect.Field;
import java.util.Comparator;

/* renamed from: X.17m */
/* loaded from: classes.dex */
public final class C270317m implements Comparator {

    /* renamed from: $t */
    public final int f52$t;

    public C270317m(int i) {
        this.f52$t = i;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        int i;
        int i2;
        switch (this.f52$t) {
            case 0:
                i = ((C0Qf) obj).A02;
                i2 = ((C0Qf) obj2).A02;
                break;
            case 1:
                return (int) (((File) obj2).lastModified() - ((File) obj).lastModified());
            case 2:
                return ((Field) obj).getName().compareTo(((Field) obj2).getName());
            case 3:
                i = ((AnonymousClass057) obj).A01;
                i2 = ((AnonymousClass057) obj2).A01;
                break;
            default:
                return 0;
        }
        return i - i2;
    }
}
