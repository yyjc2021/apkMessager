package p000X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: X.0YQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0YQ extends MutableLiveData implements C0YP {
    public LifecycleOwner A00;
    public C0YR A01;
    public final C0YU A02;

    public void A00() {
        C0YU c0yu = this.A02;
        c0yu.A01();
        c0yu.A02 = true;
        C0YR c0yr = this.A01;
        if (c0yr != null) {
            removeObserver(c0yr);
        }
        C0YP c0yp = c0yu.A01;
        if (c0yp == null) {
            throw AnonymousClass001.A0P("No listener register");
        }
        if (c0yp != this) {
            throw AnonymousClass001.A0L("Attempting to unregister the wrong listener");
        }
        c0yu.A01 = null;
        c0yu.A04 = true;
        c0yu.A05 = false;
        c0yu.A02 = false;
        c0yu.A03 = false;
    }

    public void A01() {
        LifecycleOwner lifecycleOwner = this.A00;
        C0YR c0yr = this.A01;
        if (lifecycleOwner == null || c0yr == null) {
            return;
        }
        super.removeObserver(c0yr);
        observe(lifecycleOwner, c0yr);
    }

    public void A02(LifecycleOwner lifecycleOwner, C0YN c0yn) {
        C0YR c0yr = new C0YR(c0yn, this.A02);
        observe(lifecycleOwner, c0yr);
        Observer observer = this.A01;
        if (observer != null) {
            removeObserver(observer);
        }
        this.A00 = lifecycleOwner;
        this.A01 = c0yr;
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        C0YU c0yu = this.A02;
        c0yu.A05 = true;
        c0yu.A04 = false;
        c0yu.A02 = false;
        c0yu.A02();
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        this.A02.A05 = false;
    }

    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(64);
        AnonymousClass001.A1C(this, "LoaderInfo{", sbA0l);
        sbA0l.append(" #");
        sbA0l.append(0);
        sbA0l.append(" : ");
        Class<?> cls = this.A02.getClass();
        sbA0l.append(cls.getSimpleName());
        AnonymousClass001.A1C(cls, "{", sbA0l);
        return AnonymousClass001.A0e("}}", sbA0l);
    }

    public C0YQ(C0YU c0yu) {
        this.A02 = c0yu;
        if (c0yu.A01 != null) {
            throw AnonymousClass001.A0P("There is already a listener registered");
        }
        c0yu.A01 = this;
    }

    public void A03(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(0);
        printWriter.print(" mArgs=");
        printWriter.println((Object) null);
        printWriter.print(str);
        printWriter.print("mLoader=");
        C0YU c0yu = this.A02;
        printWriter.println(c0yu);
        c0yu.A03(AbstractC10760Rg.A0Z(str, "  "), fileDescriptor, printWriter, strArr);
        if (this.A01 != null) {
            printWriter.print(str);
            printWriter.print("mCallbacks=");
            printWriter.println(this.A01);
            this.A01.A00(printWriter, AbstractC10760Rg.A0Z(str, "  "));
        }
        printWriter.print(str);
        printWriter.print("mData=");
        Object value = getValue();
        StringBuilder sbA0l = AnonymousClass001.A0l(64);
        if (value == null) {
            str2 = StrictModeDI.empty;
        } else {
            Class<?> cls = value.getClass();
            sbA0l.append(cls.getSimpleName());
            AnonymousClass001.A1C(cls, "{", sbA0l);
            str2 = "}";
        }
        printWriter.println(AnonymousClass001.A0e(str2, sbA0l));
        printWriter.print(str);
        printWriter.print("mStarted=");
        printWriter.println(hasActiveObservers());
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(Observer observer) {
        super.removeObserver(observer);
        this.A00 = null;
        this.A01 = null;
    }

    @Override // androidx.lifecycle.LiveData
    public void setValue(Object obj) {
        super.setValue(obj);
    }
}
