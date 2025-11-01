package p000X;

import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;

/* renamed from: X.7az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157977az {
    public static final MediaResourceCameraPosition A00(int i) {
        return new MediaResourceCameraPosition(i != 1 ? i != 2 ? EnumC113705Vb.A04 : EnumC113705Vb.A02 : EnumC113705Vb.A03);
    }

    public static final C5VY A01(C6HV c6hv, int i, boolean z) {
        if (c6hv != null) {
            C6HW c6hw = C6HV.A00;
            if (C6HW.A05(c6hv)) {
                return (i == 3 && z) ? C5VY.A0c : C5VY.A0b;
            }
            if (c6hv == C6HV.A0C) {
                return C5VY.A0Q;
            }
            if (c6hv == C6HV.A0B) {
                return C5VY.A0p;
            }
            if (c6hv == C6HV.A0U) {
                return C5VY.A0i;
            }
            if (c6hv == C6HV.A0P) {
                return C5VY.A0O;
            }
            if (c6hv == C6HV.A08) {
                return C5VY.A0N;
            }
            if (c6hv == C6HV.A0D) {
                return C5VY.A0Z;
            }
            if (c6hv == C6HV.A0E) {
                return C5VY.A0a;
            }
            if (c6hv == C6HV.A0L) {
                return C5VY.A0f;
            }
            if (c6hv == C6HV.A0J) {
                return C5VY.A0d;
            }
            if (c6hv == C6HV.A16 || c6hv == C6HV.A17) {
                return C5VY.A0L;
            }
            if (c6hv == C6HV.A0w) {
                return C5VY.A0o;
            }
            if (c6hw.A09(c6hv)) {
                return (i == 3 && z) ? C5VY.A04 : C5VY.A03;
            }
        }
        return C5VY.A0q;
    }

    public static final C5VZ A02(int i, boolean z) {
        if (i == 1 || i == 2) {
            return C5VZ.A02;
        }
        if (i != 3) {
            if (i == 4) {
                return C5VZ.A03;
            }
            if (i != 5) {
                return i != 7 ? C5VZ.A08 : C5VZ.A04;
            }
        }
        return z ? C5VZ.A05 : C5VZ.A07;
    }
}
