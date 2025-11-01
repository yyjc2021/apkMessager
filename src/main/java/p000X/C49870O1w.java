package p000X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.O1w, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49870O1w implements OXD {
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();
    public final /* synthetic */ OXD A01;
    public final /* synthetic */ Function1 A02;

    public C49870O1w(OXD oxd, Function1 function1) {
        this.A01 = oxd;
        this.A02 = function1;
    }

    @Override // p000X.OXD
    public void A6q(OVF ovf) {
        O21 o21 = new O21(ovf, this.A02, 1);
        this.A01.A6q(o21);
        this.A00.put(ovf, o21);
    }

    @Override // p000X.OXD
    public void ANd(OVF ovf) {
        OVF ovf2 = (OVF) C07260Aa.A02(this.A00).remove(ovf);
        if (ovf2 != null) {
            this.A01.ANd(ovf2);
        }
    }
}
