package p000X;

import androidx.lifecycle.Observer;
import java.io.PrintWriter;

/* renamed from: X.0YR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0YR implements Observer {
    public boolean A00 = false;
    public final C0YN A01;
    public final C0YU A02;

    @Override // androidx.lifecycle.Observer
    public void onChanged(Object obj) {
        this.A00 = true;
        this.A01.CCT();
    }

    public String toString() {
        return this.A01.toString();
    }

    public C0YR(C0YN c0yn, C0YU c0yu) {
        this.A02 = c0yu;
        this.A01 = c0yn;
    }

    public void A00(PrintWriter printWriter, String str) {
        printWriter.print(str);
        printWriter.print("mDeliveredData=");
        printWriter.println(this.A00);
    }
}
