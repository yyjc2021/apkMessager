package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class DMF implements E9O {
    public final /* synthetic */ C6UJ A00;

    public DMF(C6UJ c6uj) {
        this.A00 = c6uj;
    }

    @Override // p000X.E9O
    public void CSy(String str, String str2, String str3, boolean z) {
        C6UJ c6uj = this.A00;
        ThreadKey threadKeyBIw = c6uj.A09.BIw();
        if (threadKeyBIw != null) {
            C273418w.A0G(c6uj.A03);
            String strA00 = AbstractC93724aA.A00(1280);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_skin_tone_picker_save");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("picker_type", AbstractC93724aA.A00(162));
                c62112rgA0A.A7f("picker_location", strA00);
                c62112rgA0A.A7f("thread_key", threadKeyBIw.A0y());
                c62112rgA0A.A7f("new_skin_tone", str3);
                c62112rgA0A.Beo();
            }
        }
    }

    @Override // p000X.E9O
    public void CUV(String str, boolean z) {
        C6UJ c6uj = this.A00;
        ThreadKey threadKeyBIw = c6uj.A09.BIw();
        if (threadKeyBIw != null) {
            C273418w.A0G(c6uj.A03);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_skin_tone_picker_open");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("nav_source", null);
                c62112rgA0A.A7f("picker_type", AbstractC93724aA.A00(162));
                c62112rgA0A.A7f("thread_key", threadKeyBIw.A0y());
                c62112rgA0A.Beo();
            }
        }
    }
}
