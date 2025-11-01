package p000X;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120905mt {
    public int A00;
    public final C0K4 A02 = AnonymousClass016.A01(C120915mu.A00);
    public final C0K4 A03 = AnonymousClass016.A01(C120925mv.A00);
    public final List A01 = new ArrayList();
    public final C0K4 A04 = AnonymousClass016.A01(C120935mw.A00);

    public final void A00(C1GB c1gb) {
        A01(c1gb, null, null, false, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0044, code lost:
    
        if (r7 == null) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0055 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(C1GB c1gb, Integer num, Object obj, boolean z, boolean z2) {
        Object objA0V = obj;
        if (obj == null) {
            if (c1gb != null) {
                int i = c1gb.mTypeId;
                C0K4 c0k4 = this.A04;
                Map map = (Map) c0k4.getValue();
                Integer numValueOf = Integer.valueOf(i);
                C18N.A1N(numValueOf, map, C18P.A03(C18N.A0m(numValueOf, (Map) c0k4.getValue())) + 1);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(i);
                sbA0k.append(':');
                objA0V = AnonymousClass001.A0b(((Map) c0k4.getValue()).get(numValueOf), sbA0k);
            }
            int i2 = this.A00;
            this.A00 = i2 + 1;
            objA0V = AbstractC10760Rg.A0V("staticId:", i2);
            if (c1gb == null) {
            }
        } else if (c1gb == null) {
            return;
        }
        this.A01.add(new C120975n0(c1gb, num, objA0V, null, null, -1.0f, z, z2));
    }

    public final void A02(C1GB c1gb, Object obj) {
        A01(c1gb, null, obj, false, false);
    }

    public final void A03(Object obj, Function0 function0, Object[] objArr, float f, boolean z) {
        Object objA0V = obj;
        C24750yX.A0G(objArr, 5);
        if (obj == null) {
            int i = this.A00;
            this.A00 = i + 1;
            objA0V = AbstractC10760Rg.A0V("staticId:", i);
        }
        this.A01.add(new C120975n0(null, null, objA0V, new C22450Alq(function0, 7), objArr, f, false, z));
    }
}
