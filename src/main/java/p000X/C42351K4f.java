package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;

/* renamed from: X.K4f */
/* loaded from: classes8.dex */
public final class C42351K4f implements InterfaceC90384Js {
    public C8W8 A00;
    public InterfaceC44505Kxn A01;
    public C2CD A02;
    public C2CD A03;
    public C0M4 A04;
    public Object A05;
    public boolean A06;
    public boolean A07;

    public void A00() {
        this.A07 = true;
        C8W3 c8w3 = this.A00.A01;
        if (c8w3 != null) {
            C41681s6 c41681s6 = c8w3.A01;
            int i = c8w3.A00;
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC22352AkD.A0U(AnonymousClass001.A1a(false, i), 1), "updateState:DownloadButtonWrapper.onUpdateTapToLoadState");
            }
        }
    }

    @Override // p000X.InterfaceC90384Js
    public /* bridge */ /* synthetic */ Object get() {
        Object obj;
        C2DT c2dt;
        EnumC49242Fa enumC49242Fa;
        C2FD c2fdA00;
        String str;
        C2CD c2cdA04;
        if (this.A07) {
            this.A06 = true;
            obj = this.A05;
            CallerContext callerContextA03 = CallerContext.A03((CallerContext) obj, "lazy_load");
            C0M4 c0m4 = this.A04;
            C2DT c2dt2 = (C2DT) c0m4.get();
            C2CD c2cd = this.A02;
            c2dt2.A0C(c2cd, callerContextA03);
            C2CD c2cd2 = this.A03;
            if (c2cd2 != null) {
                ArrayList arrayListA0u = AnonymousClass001.A0u(2);
                Object obj2 = c0m4.get();
                EnumC49242Fa enumC49242Fa2 = EnumC49242Fa.FULL_FETCH;
                InterfaceC44505Kxn interfaceC44505Kxn = this.A01;
                C2FD c2fdA002 = AbstractC40382JBz.A00(interfaceC44505Kxn);
                boolean z = interfaceC44505Kxn instanceof AbstractC37853Hys;
                String str2 = z ? ((K5N) interfaceC44505Kxn).A08 : null;
                C24750yX.A0G(c2cd, 0);
                arrayListA0u.add(new C42353K4h(obj, c2fdA002, c2cd, obj2, enumC49242Fa2, str2, 1));
                arrayListA0u.add(new C42353K4h(obj, AbstractC40382JBz.A00(interfaceC44505Kxn), c2cd2, c0m4.get(), enumC49242Fa2, z ? ((K5N) interfaceC44505Kxn).A08 : null, 1));
                return new C6F7(new C6F6(arrayListA0u, AnonymousClass001.A1U(((C2DT) c0m4.get()).A01.get())));
            }
            c2dt = (C2DT) c0m4.get();
            enumC49242Fa = EnumC49242Fa.FULL_FETCH;
            InterfaceC44505Kxn interfaceC44505Kxn2 = this.A01;
            c2fdA00 = AbstractC40382JBz.A00(interfaceC44505Kxn2);
            str = interfaceC44505Kxn2 instanceof AbstractC37853Hys ? ((K5N) interfaceC44505Kxn2).A08 : null;
            c2cdA04 = c2cd;
        } else {
            c2cdA04 = this.A03;
            if (c2cdA04 == null) {
                C2F8 c2f8A02 = C2F8.A02(this.A02);
                c2f8A02.A0B = EnumC49242Fa.DISK_CACHE;
                c2cdA04 = c2f8A02.A04();
            }
            c2dt = (C2DT) this.A04.get();
            obj = this.A05;
            enumC49242Fa = EnumC49242Fa.FULL_FETCH;
            InterfaceC44505Kxn interfaceC44505Kxn3 = this.A01;
            c2fdA00 = AbstractC40382JBz.A00(interfaceC44505Kxn3);
            str = interfaceC44505Kxn3 instanceof AbstractC37853Hys ? ((K5N) interfaceC44505Kxn3).A08 : null;
        }
        return c2dt.A07(c2fdA00, enumC49242Fa, c2cdA04, obj, str);
    }
}
