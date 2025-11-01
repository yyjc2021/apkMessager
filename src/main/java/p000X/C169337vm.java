package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.7vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169337vm {
    public final C0K4 A00 = AnonymousClass016.A00(C0RG.A0C, C169347vn.A00);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002b  */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.8rA] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C169367vp A00(FbUserSession fbUserSession, C41681s6 c41681s6, C6BA c6ba, InterfaceC44335Kuv interfaceC44335Kuv, Capabilities capabilities, C5W2 c5w2, C169337vm c169337vm, AbstractC187958sr abstractC187958sr, AnonymousClass277 anonymousClass277, CharSequence charSequence, CharSequence charSequence2, Integer num, Integer num2, Integer num3, String str, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        boolean z10;
        C130956Dz c130956Dz;
        Object objA00;
        ?? A01;
        C5W2 c5w22 = c5w2;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c41681s6, c5w22, capabilities);
        C24750yX.A0G(c6ba, 6);
        InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(anonymousClass277, 22);
        if (z2) {
            z10 = C18N.A1X(interfaceC90164IoA0B, 36319897019170590L);
        }
        String str2 = c5w22.A03;
        boolean zA1X = z9 ? false : C18N.A1X(interfaceC90164IoA0B, 36315833978988856L);
        boolean z11 = c5w22.A04;
        if (z10) {
            String str3 = c5w22.A08;
            if (AbstractC18130li.A0Q(str3)) {
                if (abstractC187958sr != null && (A01 = abstractC187958sr.A01(capabilities, c5w22)) != 0) {
                    c5w22 = A01;
                }
                objA00 = c5w22.B09(C130946Dy.A00);
            } else {
                objA00 = ((C145766rE) c169337vm.A00.getValue()).A00(str3, new C22534AnD(32, capabilities, fbUserSession, abstractC187958sr, c169337vm, c5w22), new Object[0]);
            }
            c130956Dz = (C130956Dz) objA00;
            c5w22 = null;
        } else {
            c130956Dz = null;
        }
        return new C169367vp(fbUserSession, c6ba, num2 != null ? new C2H6(AbstractC165617oR.A08(c41681s6, num2.intValue())) : null, interfaceC44335Kuv, capabilities, c130956Dz, c5w22, abstractC187958sr, anonymousClass277, Boolean.valueOf(z11), Boolean.valueOf(zA1X), charSequence, charSequence2, null, num, num3, str, str2, i2, i, z, z3, z4, z5, z6, z7, z8);
    }
}
