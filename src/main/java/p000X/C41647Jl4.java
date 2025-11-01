package p000X;

import android.content.Context;
import android.util.Log;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.Jl4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41647Jl4 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Context context, C118825ig c118825ig, String str, String str2, String str3, Set set, InterfaceC09350Kg interfaceC09350Kg, C4D0 c4d0, EnumC1081956b enumC1081956b, C41647Jl4 c41647Jl4) {
        C43303Kcl c43303Kcl;
        Object obj;
        if (C43303Kcl.A00(4, interfaceC09350Kg)) {
            c43303Kcl = (C43303Kcl) interfaceC09350Kg;
            int i = c43303Kcl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                c43303Kcl.A00 = i2;
                obj = i2;
            } else {
                c43303Kcl = new C43303Kcl(c41647Jl4, interfaceC09350Kg, 4);
                obj = i;
            }
        }
        Object obj2 = c43303Kcl.A02;
        C0AY c0ay = C0AY.A02;
        int i3 = c43303Kcl.A00;
        String strA00 = AbstractC44809L6o.A00(231);
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                Object obj3 = c43303Kcl.A01;
                C0AX.A01(obj2);
                return obj3;
            }
            C0AX.A01(obj2);
            EnumC1081956b enumC1081956b2 = EnumC1081956b.A0H;
            if (enumC1081956b == enumC1081956b2 || set.contains(enumC1081956b2)) {
                Log.e(strA00, "Invalid AppSource or CredentialSource");
                return C17700kr.A00;
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C03G c03gA0x = AbstractC22352AkD.A0x();
            c03gA0x.element = AnonymousClass001.A0t();
            C50313OLt c50313OLt = new C50313OLt(context, c118825ig, null, str, str2, str3, arrayListA0t, set, null, c03gA0x, c4d0, enumC1081956b, c41647Jl4);
            c43303Kcl.A01 = arrayListA0t;
            c43303Kcl.A00 = 1;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC879847y.A00;
            Kq3 kq3 = new Kq3(c43303Kcl, c43303Kcl.getContext());
            return AbstractC42851uP.A00(kq3, c50313OLt, kq3) == c0ay ? c0ay : arrayListA0t;
        } catch (Exception e) {
            Log.e(strA00, "Read Auth Data Exception", e);
            return obj;
        }
    }

    @NeverInline
    public final void A01(C36624HaZ c36624HaZ, C44871L9k c44871L9k, String str, String str2) {
        C24750yX.A0G(str, 2);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        AbstractC42681u7.A02(null, null, new C29032Dlu(this, c36624HaZ, c44871L9k, str, str2, (InterfaceC09350Kg) null, 2), AbstractC42831uN.A02(AbstractC42631u1.A00), 3);
    }
}
