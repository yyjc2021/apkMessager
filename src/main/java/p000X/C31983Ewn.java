package p000X;

import android.content.res.Resources;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Ewn */
/* loaded from: classes7.dex */
public final class C31983Ewn extends LithoView {
    public C0AF A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C206999rr A06;
    public FVR A07;
    public UBW A08;

    public static final S2B A05(C31983Ewn c31983Ewn, int i) {
        C0AF c0af = c31983Ewn.A00;
        S2B s2b = (S2B) AbstractC07690Bw.A00(c0af, i);
        if (s2b != null) {
            return s2b;
        }
        AEZ aez = new AEZ(i, 1, c31983Ewn);
        c0af.A08(i, aez);
        return aez;
    }

    public static final String A06(C31983Ewn c31983Ewn, AD2 ad2) throws Resources.NotFoundException {
        if (ad2.A0I) {
            String string = c31983Ewn.getResources().getString(2132032340);
            C24750yX.A0F(string);
            return string;
        }
        String str = ad2.A06;
        C24750yX.A0C(str);
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x003a, code lost:
    
        if (r5.intValue() == 7) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A09(C31983Ewn c31983Ewn, Integer num, int i, boolean z, boolean z2) throws Resources.NotFoundException {
        String string;
        int i2;
        if (num != null) {
            Resources resourcesA08 = AbstractC165607oQ.A08(c31983Ewn);
            int iIntValue = num.intValue();
            if (i > 0) {
                string = AbstractC93744aC.A0l(resourcesA08, Integer.valueOf(i), 2132032342);
            } else {
                if (z) {
                    i2 = 2132035480;
                } else {
                    if (iIntValue != 0) {
                        if (iIntValue == 2) {
                            i2 = 2132035459;
                        } else if (iIntValue == 3) {
                            i2 = 2132035484;
                        } else if (iIntValue == 6) {
                            i2 = 2132035455;
                        } else if (iIntValue != 7) {
                            switch (iIntValue) {
                                case 10:
                                    i2 = 2132035476;
                                    break;
                                case 11:
                                case 15:
                                    i2 = 2132035462;
                                    break;
                                case 12:
                                case 16:
                                    i2 = 2132035448;
                                    break;
                            }
                        } else {
                            i2 = 2132035450;
                        }
                    }
                    string = null;
                }
                string = resourcesA08.getString(i2);
            }
        } else {
            string = null;
        }
        if (ThreadKey.A0V(((C40531pn) ((C49W) AbstractC29061Hl.A06(AbstractC175878It.A01(c31983Ewn, "RosterSheetParticipantView"), 65713))).A05)) {
            if (string != null) {
                if (num != null) {
                }
            }
            Resources resourcesA082 = AbstractC165607oQ.A08(c31983Ewn);
            if (z2) {
                return resourcesA082.getString(2132035440);
            }
            return null;
        }
        if (num != null) {
            if (num.intValue() != 7) {
                return string;
            }
        }
        return null;
    }

    @Override // com.facebook.litho.LithoView, com.facebook.litho.BaseMountingView
    public void A0j() {
        JY9 jy9;
        super.A0j();
        FVR fvr = this.A07;
        if (fvr != null && (jy9 = fvr.A00) != null) {
            jy9.A05.A01();
        }
        this.A07 = null;
    }
}
