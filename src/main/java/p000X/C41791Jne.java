package p000X;

import android.graphics.Color;
import java.util.Arrays;

/* renamed from: X.Jne */
/* loaded from: classes8.dex */
public final class C41791Jne {
    public int A00;
    public int A01;
    public boolean A02;
    public float[] A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;

    public C41791Jne(int i, int i2) {
        this.A08 = Color.red(i);
        this.A07 = Color.green(i);
        this.A06 = Color.blue(i);
        this.A05 = i;
        this.A04 = i2;
    }

    private void A00() {
        int iA06;
        if (this.A02) {
            return;
        }
        int i = this.A05;
        int iA04 = AbstractC43351vP.A04(4.5f, -1, i);
        int iA042 = AbstractC43351vP.A04(3.0f, -1, i);
        if (iA04 == -1 || iA042 == -1) {
            int iA043 = AbstractC43351vP.A04(4.5f, -16777216, i);
            int iA044 = AbstractC43351vP.A04(3.0f, -16777216, i);
            if (iA043 == -1 || iA044 == -1) {
                this.A00 = iA04 != -1 ? AbstractC43351vP.A06(-1, iA04) : AbstractC43351vP.A06(-16777216, iA043);
                iA06 = iA042 != -1 ? AbstractC43351vP.A06(-1, iA042) : AbstractC43351vP.A06(-16777216, iA044);
            } else {
                this.A00 = AbstractC43351vP.A06(-16777216, iA043);
                iA06 = AbstractC43351vP.A06(-16777216, iA044);
            }
        } else {
            this.A00 = AbstractC43351vP.A06(-1, iA04);
            iA06 = AbstractC43351vP.A06(-1, iA042);
        }
        this.A01 = iA06;
        this.A02 = true;
    }

    public float[] A01() {
        float[] fArr = this.A03;
        if (fArr == null) {
            fArr = new float[3];
            this.A03 = fArr;
        }
        AbstractC43351vP.A08(this.A08, this.A07, this.A06, fArr);
        return fArr;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C41791Jne c41791Jne = (C41791Jne) obj;
                if (this.A04 != c41791Jne.A04 || this.A05 != c41791Jne.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A05 * 31) + this.A04;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(AnonymousClass001.A0X(this));
        sb.append(" [RGB: #");
        C18N.A1Q(sb, this.A05);
        sb.append(']');
        sb.append(" [HSL: ");
        sb.append(Arrays.toString(A01()));
        sb.append(']');
        sb.append(" [Population: ");
        sb.append(this.A04);
        sb.append(']');
        sb.append(" [Title Text: #");
        A00();
        C18N.A1Q(sb, this.A01);
        sb.append(']');
        sb.append(" [Body Text: #");
        A00();
        C18N.A1Q(sb, this.A00);
        return AnonymousClass001.A0g(sb, ']');
    }
}
