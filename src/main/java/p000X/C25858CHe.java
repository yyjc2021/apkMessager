package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.CHe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25858CHe extends AbstractC28539DcT {
    public final /* synthetic */ Drawable A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC881248q A02;
    public final /* synthetic */ C27836D8t A03;
    public final /* synthetic */ C25270BtQ A04;
    public final /* synthetic */ float[] A05;

    public C25858CHe(Drawable drawable, FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C27836D8t c27836D8t, C25270BtQ c25270BtQ, float[] fArr) {
        this.A04 = c25270BtQ;
        this.A03 = c27836D8t;
        this.A02 = interfaceC881248q;
        this.A01 = fbUserSession;
        this.A05 = fArr;
        this.A00 = drawable;
    }

    @Override // p000X.InterfaceC44584Kz4
    public void CIz(int i, int i2) {
        Object value;
        String str;
        CJV cjv;
        boolean z;
        boolean z2;
        boolean z3;
        List list;
        List list2;
        CharSequence charSequence;
        boolean z4;
        if (i2 != i) {
            C25270BtQ c25270BtQ = this.A04;
            List list3 = c25270BtQ.A01.A04;
            BTO bto = (BTO) list3.get(i2);
            C27836D8t c27836D8t = this.A03;
            InterfaceC881248q interfaceC881248q = this.A02;
            FbUserSession fbUserSession = this.A01;
            float[] fArr = this.A05;
            c27836D8t.A01(C25270BtQ.A05(this.A00, fbUserSession, bto, interfaceC881248q, c25270BtQ, fArr), i2);
            c27836D8t.A01(C25270BtQ.A05(null, fbUserSession, (BTO) list3.get(i), interfaceC881248q, c25270BtQ, fArr), i);
            C23149Ay1 c23149Ay1 = ((C50) c25270BtQ.A02).A03;
            c23149Ay1.A0G.D60(Integer.valueOf(i));
            BTO btoA02 = c23149Ay1.A02();
            if (btoA02 != null) {
                BRD brd = (BRD) btoA02.A00;
                if (C24750yX.areEqual(brd, c23149Ay1.A0A)) {
                    c23149Ay1.A0A = null;
                    return;
                }
                C0WC c0wc = c23149Ay1.A0F;
                do {
                    value = c0wc.getValue();
                    C23937BRo c23937BRo = (C23937BRo) value;
                    str = brd.A01;
                    cjv = (str == null || str.length() == 0) ? CJV.A02 : CJV.A03;
                    z = c23937BRo.A08;
                    z2 = c23937BRo.A06;
                    z3 = c23937BRo.A07;
                    list = c23937BRo.A04;
                    list2 = c23937BRo.A03;
                    charSequence = c23937BRo.A01;
                    z4 = c23937BRo.A05;
                    C18P.A1K(list, list2);
                } while (!c0wc.AH4(value, new C23937BRo(cjv, charSequence, str, list, list2, z, z2, z3, z4)));
            }
        }
    }
}
