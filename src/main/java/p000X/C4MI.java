package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;

/* renamed from: X.4MI, reason: invalid class name */
/* loaded from: classes3.dex */
public class C4MI {
    public long A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public static void A01(C4EW c4ew, long j, long j2) {
        long j3 = j | j2;
        c4ew.A00 = j3;
        C4EW.A00(c4ew, "/val", j3);
    }

    public void A02() {
        if (!(this instanceof C4EW)) {
            this.A02 = true;
            return;
        }
        C4EW c4ew = (C4EW) this;
        ((C4MI) c4ew).A02 = true;
        A01(c4ew, c4ew.A00, 1L);
    }

    public void A03() {
        this.A03 = true;
    }

    public void A04() {
        if (!(this instanceof C4EW)) {
            this.A04 = true;
            return;
        }
        C4EW c4ew = (C4EW) this;
        c4ew.A04 = true;
        A01(c4ew, c4ew.A00, 16L);
    }

    public void A05() {
        if (!(this instanceof C4EW)) {
            this.A05 = true;
            return;
        }
        C4EW c4ew = (C4EW) this;
        c4ew.A05 = true;
        A01(c4ew, c4ew.A00, 8L);
    }

    public void A06() {
        if (!(this instanceof C4EW)) {
            this.A06 = true;
            return;
        }
        C4EW c4ew = (C4EW) this;
        c4ew.A06 = true;
        A01(c4ew, c4ew.A00, 2L);
    }

    public void A07(FbUserSession fbUserSession) {
        if (!(this instanceof C4EW)) {
            this.A01 = true;
            return;
        }
        C4EW c4ew = (C4EW) this;
        C24750yX.A0G(fbUserSession, 0);
        ((C4MI) c4ew).A01 = true;
        A01(c4ew, c4ew.A00, 4L);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C4MI c4mi = (C4MI) obj;
                if (this.A00 != c4mi.A00 || this.A02 != c4mi.A02 || this.A06 != c4mi.A06 || this.A01 != c4mi.A01 || this.A04 != c4mi.A04 || this.A05 != c4mi.A05 || this.A03 != c4mi.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.A00), Boolean.valueOf(this.A02), Boolean.valueOf(this.A06), Boolean.valueOf(this.A01), Boolean.valueOf(this.A04), Boolean.valueOf(this.A05), Boolean.valueOf(this.A03), C18N.A0g()});
    }
}
