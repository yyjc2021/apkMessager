package p000X;

/* loaded from: classes8.dex */
public final class JV4 {
    public final synchronized void A00(InterfaceC44495Kxc interfaceC44495Kxc, AbstractC39659Isn abstractC39659Isn) {
        String str;
        if (!AbstractC39659Isn.A01) {
            abstractC39659Isn.A00 = interfaceC44495Kxc;
            boolean z = abstractC39659Isn instanceof C39658Ism;
            if (z) {
                C41862Jqi c41862Jqi = ((C39658Ism) abstractC39659Isn).A04;
                C41803Jns c41803Jns = c41862Jqi.A04;
                Integer num = c41862Jqi.A05.A05;
                EnumC56836SXz enumC56836SXzA00 = AbstractC41151Jd0.A00(num);
                EnumC40067Izh enumC40067Izh = EnumC40067Izh.WRITE;
                c41803Jns.A07(enumC40067Izh, enumC56836SXzA00, null);
                c41803Jns.A08(enumC40067Izh, AbstractC41151Jd0.A00(num), null);
            }
            InterfaceC44495Kxc interfaceC44495Kxc2 = abstractC39659Isn.A00;
            if (interfaceC44495Kxc2 != null) {
                interfaceC44495Kxc2.Bs7();
            }
            if (z) {
                ((C39658Ism) abstractC39659Isn).A00 = EnumC39955Ixc.A02;
                str = "WriteWithAIActivity";
            } else {
                str = "WidgetFullViewScreen";
            }
            AbstractC41978Jt9.A07(null, abstractC39659Isn, abstractC39659Isn.A0G(), str, z ? C43982KoZ.A00(abstractC39659Isn, 35) : C43991Kom.A01(abstractC39659Isn, 2));
            abstractC39659Isn.A0G();
            AbstractC39659Isn.A01 = true;
        }
    }
}
