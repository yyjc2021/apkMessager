package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.orca.R;
import java.lang.ref.WeakReference;

/* renamed from: X.Nfi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49052Nfi implements OTB {
    public static WeakReference A01;
    public Context A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.lang.String] */
    @Override // p000X.OTB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String Cu7() throws Resources.NotFoundException {
        ?? A0V;
        int length;
        String str;
        WeakReference weakReference = A01;
        if (weakReference != null) {
            String strA0s = AbstractC44810L6p.A0s(weakReference);
            str = strA0s;
            if (strA0s == null) {
                A01 = null;
                A0V = AbstractC44813L6s.A0V(this.A00.getResources(), R.raw.iabjs_cumulative_layout_shift_logger);
                try {
                    A0V = AbstractC44811L6q.A0f(A0V);
                    length = A0V.length();
                    str = A0V;
                    if (length < 2048) {
                        A01 = AbstractC93734aB.A1C(A0V);
                        str = A0V;
                    }
                } finally {
                }
            }
        } else {
            A0V = AbstractC44813L6s.A0V(this.A00.getResources(), R.raw.iabjs_cumulative_layout_shift_logger);
            A0V = AbstractC44811L6q.A0f(A0V);
            length = A0V.length();
            str = A0V;
            if (length < 2048) {
            }
        }
        return str;
    }
}
