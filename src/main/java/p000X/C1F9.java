package p000X;

import android.text.TextUtils;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.1F9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1F9 {
    public final C1F2 A00;
    public final AbstractC63022tC A01;
    public final InterfaceC056402f A02;
    public volatile C3BG A03;

    public C1F9(C1F2 c1f2, AbstractC63022tC abstractC63022tC, InterfaceC056402f interfaceC056402f) {
        this.A02 = interfaceC056402f;
        this.A01 = abstractC63022tC;
        this.A00 = c1f2;
    }

    public void A00() {
        AbstractC63022tC abstractC63022tC = this.A01;
        if (!TextUtils.isEmpty(((C1F1) abstractC63022tC).A00.getString("__fs_policy_config_checksum__", ""))) {
            C3BG c3bg = new C3BG();
            c3bg.A01 = abstractC63022tC;
            c3bg.A02 = new C17340kF(200);
            if (this.A03 != null) {
                C3BG c3bg2 = this.A03;
                HashMap mapAYZ = this.A02.AYZ();
                C66372zR c66372zR = new C66372zR();
                c66372zR.A00 = mapAYZ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (c3bg2) {
                    c3bg2.A00 = c66372zR;
                }
            }
            this.A03 = c3bg;
        }
    }
}
