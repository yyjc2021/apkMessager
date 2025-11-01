package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes8.dex */
public final class JAV {
    public float A00;
    public float A01;
    public int A02;
    public Drawable A03;
    public JA3 A04;
    public Integer A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAV) {
                JAV jav = (JAV) obj;
                if (!C24750yX.areEqual(this.A03, jav.A03) || this.A02 != jav.A02 || Float.compare(this.A00, jav.A00) != 0 || Float.compare(this.A01, jav.A01) != 0 || this.A05 != jav.A05 || !C24750yX.areEqual(this.A04, jav.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA01 = C18N.A01(C18N.A01(((AnonymousClass001.A00(this.A03) * 31) + this.A02) * 31, this.A00), this.A01);
        int iIntValue = this.A05.intValue();
        switch (iIntValue) {
            case 1:
                str = "SHARK_FIN";
                break;
            case 2:
                str = "NONE";
                break;
            default:
                str = "DEFAULT";
                break;
        }
        return AbstractC93754aD.A05(str, iIntValue, iA01) + AbstractC93734aB.A02(this.A04);
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TooltipAttributes(backgroundDrawable=");
        sbA0k.append(this.A03);
        sbA0k.append(", borderColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", borderWidth=");
        sbA0k.append(this.A00);
        sbA0k.append(", cornerRadius=");
        sbA0k.append(this.A01);
        sbA0k.append(", arrowType=");
        Integer num = this.A05;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "SHARK_FIN";
                    break;
                case 2:
                    str = "NONE";
                    break;
                default:
                    str = "DEFAULT";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", shadow=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
