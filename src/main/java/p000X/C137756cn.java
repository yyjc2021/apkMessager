package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6cn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137756cn {
    public final /* synthetic */ C866241k A00;
    public final /* synthetic */ C137606cY A01;

    public C137756cn(C866241k c866241k, C137606cY c137606cY) {
        this.A01 = c137606cY;
        this.A00 = c866241k;
    }

    public void A00() {
        C137606cY c137606cY = this.A01;
        c137606cY.A06.A05("");
        ((C136726b0) c137606cY.A08).A00.A0B.clearFocus();
    }

    public void A01(Integer num, Object obj, String str) {
        C137606cY c137606cY = this.A01;
        C113475Ty c113475Ty = c137606cY.A0J;
        if (!c113475Ty.A0C()) {
            c113475Ty.A0A(new C25823CEr(this, num, obj, str));
        } else {
            c137606cY.A08.ADI(num, obj, str);
            ((C136726b0) c137606cY.A08).A00.A0B.clearFocus();
        }
    }

    @NeverInline
    public void A02(String str, Integer num) {
        C137606cY c137606cY = this.A01;
        String strA0p = AbstractC93754aD.A0p(c137606cY);
        int iA0D = c137606cY.A0D(strA0p);
        c137606cY.A0F(str, ConstantsKt.CAMERA_ID_FRONT, iA0D, c137606cY.A0C(iA0D, str, null, strA0p), num);
    }
}
