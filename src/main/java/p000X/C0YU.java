package p000X;

import android.content.Context;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: X.0YU, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0YU {
    public Context A00;
    public C0YP A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public abstract void A01();

    public abstract void A02();

    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(64);
        Class<?> cls = getClass();
        sbA0l.append(cls.getSimpleName());
        AnonymousClass001.A1C(cls, "{", sbA0l);
        sbA0l.append(" id=");
        sbA0l.append(0);
        return AnonymousClass001.A0e("}", sbA0l);
    }

    @Deprecated
    public void A03(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(0);
        printWriter.print(" mListener=");
        printWriter.println(this.A01);
        if (this.A05 || this.A03) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.A05);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.A03);
            printWriter.print(" mProcessingChange=");
            printWriter.println(false);
        }
        if (this.A02 || this.A04) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.A02);
            printWriter.print(" mReset=");
            printWriter.println(this.A04);
        }
    }

    public void A00() {
        A01();
    }
}
