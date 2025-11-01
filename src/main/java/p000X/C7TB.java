package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.7TB */
/* loaded from: classes4.dex */
public final class C7TB {
    public double A00;
    public double A01;
    public C132756Mc A02;
    public C7T7 A03;
    public C7T1 A04;
    public Integer A05;
    public boolean A06;

    public String toString() {
        String strA00;
        boolean zA02 = C6PJ.A02(this.A02);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{");
        sbA0k.append(zA02 ? "audio, " : "video, ");
        sbA0k.append("bitrate=");
        C7T1 c7t1 = this.A04;
        sbA0k.append(c7t1.A03);
        sbA0k.append(", risk=");
        sbA0k.append(c7t1);
        sbA0k.append(", reward=");
        sbA0k.append(this.A03);
        sbA0k.append(", risk thr=");
        sbA0k.append(this.A01);
        sbA0k.append(" (");
        Integer num = this.A05;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    strA00 = AbstractC76793hO.A00(265);
                    break;
                case 2:
                    strA00 = "NORMAL";
                    break;
                case 3:
                    strA00 = "AGGRESSIVE";
                    break;
                case 4:
                    strA00 = "VERY_AGGRESSIVE";
                    break;
                default:
                    strA00 = "VERY_CONSERVATIVE";
                    break;
            }
        } else {
            strA00 = StrictModeDI.empty;
        }
        sbA0k.append(strA00);
        sbA0k.append("), ratio=");
        sbA0k.append(this.A00);
        sbA0k.append(this.A06 ? ", too risky" : "");
        return AnonymousClass001.A0f(sbA0k);
    }
}
