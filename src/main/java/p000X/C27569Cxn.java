package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Cxn */
/* loaded from: classes6.dex */
public final class C27569Cxn {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(long j, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_active_now_contact_click_event");
        if (c62112rgA0A.isSampled()) {
            C23263Azv c23263Azv = new C23263Azv();
            AbstractC22360AkL.A14(C2KN.A01, c23263Azv);
            c23263Azv.A01(EnumC131656Hr.A06, "entry_point");
            B00 b00 = new B00();
            AbstractC22358AkJ.A16(b00, j);
            C23266Azy c23266Azy = new C23266Azy();
            c23266Azy.A07("consistent_thread_fbid", str);
            C23265Azx c23265Azx = new C23265Azx();
            AbstractC22352AkD.A1A(C2KS.A0S, c23265Azx);
            c23265Azx.A02(b00, "user");
            AbstractC22363AkO.A1A(c23265Azx, c23266Azy, c23263Azv, c62112rgA0A, "message_thread");
        }
    }

    public final void A01(ImmutableList immutableList, long j, boolean z) {
        C24750yX.A0G(immutableList, 2);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_active_now_contact_impression_event");
        if (c62112rgA0A.isSampled()) {
            B01 b01 = new B01();
            AbstractC22360AkL.A14(C2KN.A01, b01);
            b01.A01(EnumC131656Hr.A06, "entry_point");
            B04 b04 = new B04();
            AbstractC22358AkJ.A16(b04, j);
            B03 b03 = new B03();
            AbstractC22352AkD.A1A(C2KS.A01, b03);
            b03.A02(b04, "user");
            c62112rgA0A.A0B();
            C62112rg.A01(b01, b03, c62112rgA0A);
            c62112rgA0A.A6X("is_presence_enabled", Long.valueOf(z ? 0L : 1L));
            c62112rgA0A.A6X("num_active_friends", C18N.A0l(immutableList.size()));
            c62112rgA0A.Beo();
        }
    }
}
