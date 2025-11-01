package p000X;

import com.facebook.user.model.User;
import java.util.Comparator;

/* renamed from: X.HFi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36118HFi implements Comparator {
    public C36131HFv A00;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        float f;
        boolean z;
        float f2;
        int iCompare;
        InterfaceC36419HRz interfaceC36419HRz = (InterfaceC36419HRz) obj;
        InterfaceC36419HRz interfaceC36419HRz2 = (InterfaceC36419HRz) obj2;
        Float fValueOf = null;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = interfaceC36419HRz instanceof EYC;
        if (z4) {
            z2 = true;
            f = ((EYC) interfaceC36419HRz).A06.A0A;
        } else {
            if (interfaceC36419HRz instanceof EYA) {
                z3 = true;
                f = ((EYA) interfaceC36419HRz).A02.A00;
            }
            Float fValueOf2 = null;
            boolean z5 = false;
            boolean z6 = false;
            z = interfaceC36419HRz2 instanceof EYC;
            if (z) {
                if (interfaceC36419HRz2 instanceof EYA) {
                    z6 = true;
                    f2 = ((EYA) interfaceC36419HRz2).A02.A00;
                }
                iCompare = Float.compare(fValueOf2.floatValue(), fValueOf.floatValue());
                if (iCompare != 0) {
                    return iCompare;
                }
                if (z3 && z6) {
                    return 0;
                }
                if (!z2) {
                    return 1;
                }
                if (!z5) {
                    return -1;
                }
                C36131HFv c36131HFv = this.A00;
                if (!z4) {
                    throw AnonymousClass001.A0L("Couldn't get user from user row");
                }
                User user = ((EYC) interfaceC36419HRz).A06;
                if (z) {
                    return c36131HFv.compare(user, ((EYC) interfaceC36419HRz2).A06);
                }
                throw AnonymousClass001.A0L("Couldn't get user from user row");
            }
            z5 = true;
            f2 = ((EYC) interfaceC36419HRz2).A06.A0A;
            fValueOf2 = Float.valueOf(f2);
            iCompare = Float.compare(fValueOf2.floatValue(), fValueOf.floatValue());
            if (iCompare != 0) {
            }
        }
        fValueOf = Float.valueOf(f);
        Float fValueOf22 = null;
        boolean z52 = false;
        boolean z62 = false;
        z = interfaceC36419HRz2 instanceof EYC;
        if (z) {
        }
        fValueOf22 = Float.valueOf(f2);
        iCompare = Float.compare(fValueOf22.floatValue(), fValueOf.floatValue());
        if (iCompare != 0) {
        }
    }
}
