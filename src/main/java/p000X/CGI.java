package p000X;

import com.facebook.p116ui.emoji.model.Emoji;

/* loaded from: classes6.dex */
public final class CGI extends CQ2 {
    public int A00;
    public int A01;
    public Emoji A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CGI) {
                CGI cgi = (CGI) obj;
                if (!C24750yX.areEqual(this.A02, cgi.A02) || this.A01 != cgi.A01 || this.A00 != cgi.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A06(this.A02) + this.A01) * 31) + this.A00;
    }
}
