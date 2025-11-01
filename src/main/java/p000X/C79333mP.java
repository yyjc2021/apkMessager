package p000X;

import com.fasterxml.jackson.annotation.JsonIgnore;
import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.3mP */
/* loaded from: classes3.dex */
public class C79333mP extends AbstractC51869P7k {
    public static final long serialVersionUID = 3;
    public transient Closeable A00;
    public LinkedList _path;

    public C79333mP(Closeable closeable, String str, Throwable th) {
        C83703uc c83703ucA21;
        super(str, th);
        this._location = null;
        this.A00 = closeable;
        if (th instanceof C4S8) {
            c83703ucA21 = ((AbstractC79203mA) ((C4S8) th))._location;
        } else if (!(closeable instanceof AbstractC78133k5)) {
            return;
        } else {
            c83703ucA21 = ((AbstractC78133k5) closeable).A21();
        }
        this._location = c83703ucA21;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C79333mP A00(C91224Nr c91224Nr, Throwable th) {
        C79333mP c79333mP;
        if (th instanceof C79333mP) {
            c79333mP = (C79333mP) th;
        } else {
            String strA0A = C38991mN.A0A(th);
            if (strA0A == null || strA0A.isEmpty()) {
                strA0A = AbstractC10760Rg.A0k("(was ", AnonymousClass001.A0Y(th), ")");
            }
            if (th instanceof C4S8) {
                Object objA06 = ((C4S8) th).A06();
                Closeable closeable = objA06 instanceof Closeable ? (Closeable) objA06 : null;
                c79333mP = new C79333mP(closeable, strA0A, th);
            }
        }
        LinkedList linkedList = c79333mP._path;
        if (linkedList == null) {
            linkedList = new LinkedList();
            c79333mP._path = linkedList;
        }
        if (linkedList.size() < 1000) {
            linkedList.addFirst(c91224Nr);
        }
        return c79333mP;
    }

    public static C79333mP A01(IOException iOException) {
        return new C79333mP(null, String.format("Unexpected IOException (of type %s): %s", AnonymousClass001.A0Y(iOException), C38991mN.A0A(iOException)));
    }

    public static C79333mP A02(Object obj, String str, Throwable th) {
        C91224Nr c91224Nr = new C91224Nr();
        c91224Nr._index = -1;
        c91224Nr.A00 = obj;
        if (str == null) {
            throw AnonymousClass001.A0R("Cannot pass null fieldName");
        }
        c91224Nr._fieldName = str;
        return A00(c91224Nr, th);
    }

    public static C79333mP A03(Object obj, Throwable th, int i) {
        C91224Nr c91224Nr = new C91224Nr();
        c91224Nr.A00 = obj;
        c91224Nr._index = i;
        return A00(c91224Nr, th);
    }

    public static String A04(C79333mP c79333mP) {
        String message = super.getMessage();
        LinkedList linkedList = c79333mP._path;
        if (linkedList == null) {
            return message;
        }
        StringBuilder sbA0k = message == null ? AnonymousClass001.A0k() : new StringBuilder(message);
        sbA0k.append(" (through reference chain: ");
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sbA0k.append(it.next().toString());
            if (it.hasNext()) {
                sbA0k.append("->");
            }
        }
        sbA0k.append(')');
        return sbA0k.toString();
    }

    @Override // p000X.C4S8
    @JsonIgnore
    public Object A06() {
        return this.A00;
    }

    @Override // p000X.AbstractC51869P7k
    public void A08(Object obj, String str) {
        C91224Nr c91224Nr = new C91224Nr();
        c91224Nr._index = -1;
        c91224Nr.A00 = obj;
        if (str == null) {
            throw AnonymousClass001.A0R("Cannot pass null fieldName");
        }
        c91224Nr._fieldName = str;
        LinkedList linkedList = this._path;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this._path = linkedList;
        }
        if (linkedList.size() < 1000) {
            linkedList.addFirst(c91224Nr);
        }
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return A04(this);
    }

    @Override // p000X.AbstractC79203mA, java.lang.Throwable
    public String getMessage() {
        return A04(this);
    }

    @NeverInline
    public C79333mP(Closeable closeable, String str) {
        super(str);
        this.A00 = closeable;
        if (closeable instanceof AbstractC78133k5) {
            this._location = ((AbstractC78133k5) closeable).A21();
        }
    }
}
