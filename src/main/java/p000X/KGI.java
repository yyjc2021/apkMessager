package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.util.Pair;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KGI implements C4FA {
    public C36662HbB A00;
    public CharSequence A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.C4FA
    /* renamed from: BX5 */
    public boolean isEquivalentTo(C4FA c4fa) {
        return AbstractC114055Wq.A00(this, c4fa);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    @Override // p000X.C4FA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2HS Bdb(C2HH c2hh, long j) {
        C36662HbB c36662HbB;
        Rect rect;
        JUF juf;
        int iMax;
        int iMax2;
        C24750yX.A0G(c2hh, 0);
        Object obj = c2hh.A02;
        J5H j5h = obj instanceof J5H ? (J5H) obj : null;
        if (!this.A03 || j5h == null) {
            Context context = c2hh.A00.A04;
            int iA03 = AbstractC49512Gc.A03(j);
            int iA02 = AbstractC49512Gc.A02(j);
            CharSequence charSequence = this.A01;
            c36662HbB = this.A00;
            Pair pairA02 = AbstractC36661HbA.A02(context, c36662HbB, charSequence, iA03, iA02, this.A02);
            C24750yX.A0F(pairA02);
            rect = (Rect) pairA02.first;
            juf = (JUF) pairA02.second;
            iMax = Math.max(rect.width(), C49502Gb.A03(j));
            iMax2 = Math.max(rect.height(), C49502Gb.A02(j));
            C24750yX.A0F(juf);
        } else {
            CharSequence charSequence2 = this.A01;
            c36662HbB = this.A00;
            JUF juf2 = j5h.A02;
            if (juf2.A05) {
                long j2 = j5h.A00;
                C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                if (j2 == j) {
                    C36662HbB c36662HbB2 = j5h.A03;
                    C18O.A1K(c36662HbB, 0, c36662HbB2);
                    if (c36662HbB.A0W == c36662HbB2.A0W && c36662HbB.A0B == c36662HbB2.A0B && C24750yX.areEqual(c36662HbB.A0b, c36662HbB2.A0b) && c36662HbB.A0X == c36662HbB2.A0X && juf2.A05) {
                        CharSequence text = juf2.A02.getText();
                        C24750yX.A0C(text);
                        CharSequence charSequence3 = c36662HbB.A0f;
                        if (charSequence3 == null) {
                            charSequence3 = "";
                        }
                        if (AbstractC18130li.A0S(text, charSequence3) && AbstractC18130li.A0T(charSequence2, text.subSequence(0, text.length() - charSequence3.length()))) {
                            rect = j5h.A01;
                            iMax = Math.max(rect.width(), C49502Gb.A03(j));
                            iMax2 = Math.max(rect.height(), C49502Gb.A02(j));
                            juf = j5h.A02;
                        }
                    }
                }
            }
        }
        C18P.A1J(juf, c36662HbB);
        J5H j5h2 = new J5H();
        j5h2.A02 = juf;
        j5h2.A01 = rect;
        j5h2.A03 = c36662HbB;
        j5h2.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C2HS(iMax, iMax2, j5h2);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC114055Wq.A00(this, (C4FA) obj);
    }
}
