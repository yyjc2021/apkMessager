package p000X;

import android.util.Base64;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.14R */
/* loaded from: classes.dex */
public final class C14R {
    public int A00;
    public int A01;
    public String A02;
    public List A03;
    public List A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C14R c14r = (C14R) obj;
                if (!A00().equals(c14r.A00()) || !this.A02.equals(c14r.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public List A00() throws UnknownHostException {
        InetAddress byAddress;
        List list = this.A03;
        if (list != null) {
            return list;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            try {
                byAddress = InetAddress.getByAddress(Base64.decode(AnonymousClass001.A0h(it), 0));
            } catch (IllegalArgumentException | UnknownHostException unused) {
                byAddress = null;
            }
            if (byAddress != null) {
                arrayListA0t.add(byAddress);
            }
        }
        this.A03 = arrayListA0t;
        return arrayListA0t;
    }

    public int hashCode() {
        return (this.A02.hashCode() * 31) + A00().hashCode();
    }

    public C14R(String str, List list, int i, int i2) {
        this.A02 = str;
        this.A03 = list;
        if (list != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(Base64.encodeToString(((InetAddress) it.next()).getAddress(), 0));
            }
            this.A04 = arrayListA0t;
        }
        this.A01 = i;
        this.A00 = i2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AE{'");
        sbA0k.append(this.A02);
        sbA0k.append('\'');
        sbA0k.append(", ");
        AnonymousClass001.A1H(sbA0k, A00());
        sbA0k.append(", ");
        sbA0k.append(this.A01);
        sbA0k.append(", ");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0f(sbA0k);
    }

    public C14R() {
        this("", null, 0, 0);
    }
}
