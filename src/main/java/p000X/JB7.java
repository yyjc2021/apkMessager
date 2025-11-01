package p000X;

import com.facebook.rsys.call.gen.CallModel;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class JB7 {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C1Ae A05;

    public final ImmutableList A00() {
        return C18N.A0d(C8R2.A07((CallModel) AbstractC186988qx.A04(CallModel.CONVERTER, ((C40561pr) this.A02.get()).A01())));
    }

    public final String A01() {
        return ((C40531pn) ((C49W) this.A03.get())).A0Q ? "rooms" : C8R2.A0L((CallModel) AbstractC186988qx.A04(CallModel.CONVERTER, ((C40561pr) this.A02.get()).A01())) ? "group" : "p2p";
    }

    public final String A02() {
        if (((C8IM) this.A01.get()).A01()) {
            return A04();
        }
        String strA00 = ((C32908Fea) this.A04.get()).A00();
        if (strA00 != null) {
            return AnonymousClass001.A0c(strA00, ((C34587Gby) this.A00.get()).A03);
        }
        return null;
    }

    @NeverInline
    public final String A03() {
        C0M4 c0m4 = this.A03;
        return ((C40531pn) ((C49W) c0m4.get())).A0N ? "" : ((C40531pn) ((C49W) c0m4.get())).A0j;
    }

    public final String A04() {
        C0M4 c0m4 = this.A03;
        return ((C40531pn) ((C49W) c0m4.get())).A0N ? ConstantsKt.CAMERA_ID_FRONT : ((C40531pn) ((C49W) c0m4.get())).A0F;
    }
}
