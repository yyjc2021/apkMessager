package p000X;

import android.net.Uri;
import java.io.File;

/* renamed from: X.Jcq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41141Jcq {
    public static final C53733QZw A00(File file) {
        C24750yX.A0G(file, 0);
        try {
            return new C54555RAq(AbstractC53315QBw.A00, false).AT2(Uri.fromFile(file));
        } catch (Exception unused) {
            return null;
        }
    }

    public static final C03R A01(C53733QZw c53733QZw) {
        Integer numValueOf;
        int i;
        if (c53733QZw.A04 % 180 == 90) {
            numValueOf = Integer.valueOf(c53733QZw.A03);
            i = c53733QZw.A05;
        } else {
            numValueOf = Integer.valueOf(c53733QZw.A05);
            i = c53733QZw.A03;
        }
        return C18O.A0y(numValueOf, i);
    }
}
